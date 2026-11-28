package com.e4.controller;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.Forex;
import com.e4.service.ForexService;
import com.e4.utils.AppConfig;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.ForexVO;
import com.e4.vo.SecondOrderVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/market")
public class ForexController {
    //  http://127.0.0.1:9999/uc/market/submitV2
    @RequestMapping("submitV2")
    public MessageResult submitV2(
                                  @RequestParam(value = "uid", required = false) Long uid,
                                  @RequestParam(value = "orderId") Long orderId,
                                  @RequestParam("profitRatio") Double profitRatio,
                                  @RequestParam(value = "currencyName", required = false) String currencyName,
                                  @RequestParam(value = "controlVal", required = false) Integer controlVal,
                                  @RequestParam("seconds") Integer seconds,
                                  @RequestParam("amount") Double amount,
                                  @RequestParam("lossRatio") Double lossRatio,
                                  @RequestParam("type") Integer type
    ) {
        ValueOperations valueOperations = redisTemplate.opsForValue();
        ForexVO data = (ForexVO) valueOperations.get(currencyName);
        BigDecimal price = new BigDecimal(data.getClose());





        SecondOrderVO vo = new SecondOrderVO();
        vo.setMemberId(uid);
        vo.setOrderId(orderId);
        vo.setOpenPrice(price);

        Instant now = Instant.now();
        // 创建一个 Duration 对象，代表 30 秒
        Duration duration = Duration.ofSeconds(seconds);
        // 将 Duration 对象添加到当前时间戳
        Instant futureInstant = now.plus(duration);
        // 将 Instant 对象转换为毫秒时间戳
        long endTime = futureInstant.toEpochMilli();
        vo.setEndTime(endTime);
        vo.setCategory(1);
        vo.setType(type);
        vo.setCoinName(currencyName);
        vo.setProfitRatio(profitRatio);
        vo.setLossRatio(lossRatio);
        vo.setAmount(amount);

        vo.setControlVa(controlVal);


        valueOperations.set(orderId, vo);//订单关键信息放入redis

        redisTemplate.opsForList().rightPush("secondOrderIds", orderId);


        //$order = MicroTradeLogic::addOrder($order_data);
        //Redis::set('micro_tip_count', 1);
        MessageResult messageResult = MessageResult.success();

        return messageResult;


    }


    @Resource
    private ForexService forexService;
    @Autowired
    private RedisTemplate redisTemplate;


    @RequestMapping("/forex/getPrice2")
    public MessageResult getPrice2(@RequestParam("code") String code){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        ForexVO data = (ForexVO) valueOperations.get(code);

        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);
        return messageResult;
    }

    //  /uc/market/forex/getPrice?code=
    @RequestMapping("/forex/getPrice")
    public MessageResult getPrice(@RequestParam("code") String code){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        ForexVO data = (ForexVO) valueOperations.get(code);
        Forex forex= this.forexService.findByCode(code);
        Integer digits= forex.getDigits();
        data.setDigits(digits);

        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);
        return messageResult;
    }

    @RequestMapping("/stock/getAllForexList")
    public MessageResult findAll(){
        List<Forex> data=forexService.findAll();
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);
        return messageResult;
    }

    //   https://api.myshop2025.shop/uc/market/stock/getInitForexListData
    @RequestMapping("/stock/getInitForexListData")
    public MessageResult getInitForexListData() {
        List<ForexVO> stockHqList = new ArrayList<>();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        List<Forex> data = forexService.findAll();
        if(data!=null&&data.size()>0) {
            for (Forex stock:data) {
                String code=stock.getCode();
                ForexVO stockRedis = (ForexVO) valueOperations.get(code);
                if (stockRedis != null) {
                    Integer digits= 5;//保留几位小数
                    if (digits>0){
                        stockRedis.setDigits(digits);
                    }else {
                        stockRedis.setDigits(3);
                    }
                    stockRedis.setId(stock.getId());

                    stockRedis.setForex(stock.getIsForex());

                    stockHqList.add(stockRedis);
                }
            }
        }


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(stockHqList);
        return messageResult;
    }



    private String apiKey= AppConfig.ALLTICK_TOKEN;
    // http://127.0.0.1:6004/market/forex/v3/kline?symbol=EURUSD&interval=30min
    @RequestMapping("/forex/v3/kline")
    public MessageResult forexOtherKline(HttpServletRequest request) {
        try {
            String code = request.getParameter("symbol");
            String interval = request.getParameter("interval");
            int kline_type=4;//默认是30分钟
            if (StringUtils.isEmpty(interval)) {
                interval = "30min";//30min
            }
            if ("1min".equals(interval)){
                kline_type=1;
            }

            // [教学行情模拟] 优先走 market 的K线接口，market 端会叠加教学模拟价（拉盘/砸盘）
            try {
                String marketUrl = "http://127.0.0.1:6004/market/market/forex/v3/kline?symbol="
                        + java.net.URLEncoder.encode(code, "UTF-8") + "&interval="
                        + java.net.URLEncoder.encode(interval, "UTF-8");
                String marketResp = HttpClientUtil.get(marketUrl);
                JSONObject marketJo = JSONObject.parseObject(marketResp);
                JSONArray marketList = marketJo == null ? null : marketJo.getJSONArray("data");
                if (marketList != null && !marketList.isEmpty()) {
                    MessageResult mr = MessageResult.success();
                    mr.setData(marketList);
                    return mr;
                }
            } catch (Exception ignore) {
                // market 不可用时回退到原外部行情接口
            }

            JSONObject jo=new JSONObject();
            String trace= GeneratorUtil.getUUID();
            jo.put("trace",trace);

            JSONObject data=new JSONObject();

            data.put("code",code);
            data.put("kline_type",kline_type);//k线类型，1分钟K，2为5分钟K，3为15分钟K，4为30分钟K，5为小时K，6为2小时K，7为4小时K，8为日K，9为周K，10为月K
            data.put("kline_timestamp_end",0);
            data.put("query_kline_num",100);
            data.put("adjust_type",0);//复权类型,对于股票类的code才有效，例如：0:除权,1:前复权
            jo.put("data",data);

            String queryData= URLEncoder.encode(jo.toJSONString());
            //https://quote.tradeswitcher.com/quote-b-api/kline?token=你的token&query=queryData

            String url = "https://quote.tradeswitcher.com/quote-b-api/kline?token="+apiKey+"&query="+queryData;
            System.out.println("URL==>"+url);
            String result = HttpClientUtil.get(url);
            System.out.println("行情数据==>"+result);

            JSONObject valuesJO=JSONObject.parseObject(result);
            Integer ret=valuesJO.getInteger("ret");
            JSONObject dataJO=valuesJO.getJSONObject("data");
            JSONArray kline_list = dataJO.getJSONArray("kline_list");
//            for (int i = 0; i < kline_list.size(); i++) {
//                JSONObject kline = kline_list.getJSONObject(i);
//                Date datetime = kline.getDate("datetime");
//                Long datetimeLong = datetime.getTime();
//                kline.put("datetime", datetimeLong);
//            }
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(kline_list);
            return messageResult;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return MessageResult.success();
    }


}
