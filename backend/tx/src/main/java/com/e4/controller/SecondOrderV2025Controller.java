package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.SecondOrderVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Slf4j
@RestController
@RequestMapping("/v2/second_contract")
public class SecondOrderV2025Controller extends BaseController {

    @RequestMapping("getOrder")
    public MessageResult getOrder(HttpServletRequest request) {
        Long id=Long.valueOf(request.getParameter("id"));
        SecondOrders data=secondContractService.findOne(id);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);
        return messageResult;
    }

    //秒合约订单
    @RequestMapping("optionOrderList")
    public MessageResult optionOrderList(HttpServletRequest request) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long memberId = StpUtil.getLoginIdAsLong();
        Map<String, Object> params = new HashMap<>();
        params.put("member_id", memberId);
        String symbol=request.getParameter("symbol");
        //params.put("symbol", symbol);
        try {
            if ("LSH".equals(symbol)) {
                //booleanExpressions.add(QSecondOrder.secondOrder.orignalSymbol.eq(coinId));
            } else if ("WWZ".equals(symbol)) {
                //booleanExpressions.add(QSecondOrder.secondOrder.orignalSymbol.eq(coinId));
            }else if ("LZBF".equals(symbol)) {
                //booleanExpressions.add(QSecondOrder.secondOrder.orignalSymbol.eq(coinId));
            }else if ("XGFC".equals(symbol)) {
                //booleanExpressions.add(QSecondOrder.secondOrder.orignalSymbol.eq(coinId));
            }else if ("PMBM".equals(symbol)) {
                //booleanExpressions.add(QSecondOrder.secondOrder.orignalSymbol.eq(coinId));
            }else{
                if (StringUtils.isNotEmpty(symbol)&&symbol.length()>0) {
                    //booleanExpressions.add(QSecondOrder.secondOrder.coinId.eq(coinId));
                }
            }

        }catch (Exception e){
            e.printStackTrace();
        }


        String inProgress=request.getParameter("inProgress");


        if ("1".equals(inProgress)){
            //booleanExpressions.add(QSecondOrder.secondOrder.profitResult.isNull());//正在进行中的秒合约订单 profitResult=null
            params.put("status", 0);
        }
        if ("-1".equals(inProgress)){
            //booleanExpressions.add(QSecondOrder.secondOrder.profitResult.isNotNull());//历史订单
            params.put("status", 1);
        }
        //
        QueryWrapper<Member> queryWrapper = new QueryWrapper<>();
        queryWrapper.allEq(params);

        List<SecondOrders> list = secondContractService.findAll(params);
        MessageResult mr = new MessageResult(0, "SUCCESS");
        mr.setData(list);
        return mr;
    }

    @Resource
    private SecondContractService secondContractService;

    @Resource
    private MemberService memberService;

    @Resource
    private RedisTemplate redisTemplate;


    @Resource
    CoinService coinService;


    @RequestMapping("seconds")
    public MessageResult seconds(){
        List<MicroSeconds> list=secondContractService.findAllSecondList();
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }

    @Resource
    private MemberWalletOptionService memberWalletOptionService;
    @Resource
    private AppConfigService dAppConfigService;



    @RequestMapping("submitV2")
    public MessageResult submitV2(
                                  @RequestParam(value = "lang",required = false)String lang,
                                  @RequestParam("type") Integer type,
                                  @RequestParam("currencyName")String currencyName,
                                  @RequestParam(value = "coinUnit",required = false)String coinUnit,
                                  @RequestParam(value = "symbolId",required = false)String symbolId,
                                  @RequestParam("seconds")Integer seconds,
                                  @RequestParam("amount")BigDecimal amount
                                  )
    {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }

        BigDecimal u=amount;
        ValueOperations valueOperations = redisTemplate.opsForValue();

        Long uid = StpUtil.getLoginIdAsLong();
        Member user = this.memberService.findOne(uid);
//        if (user.getTransactionStatus().equals(BooleanEnum.IS_FALSE)) {
//            return MessageResult.error(sourceService.getMessage("CANNOT_TRADE"));
//        }

        MemberWalletOption acceptCoinWallet = memberWalletOptionService.findUSDTWalletByMemberId(uid);
        BigDecimal balanceUSDT = acceptCoinWallet.getBalance().subtract(u);//可用余额
        BigDecimal moneyBig = u;
        if (balanceUSDT.compareTo(moneyBig) < 0) {
            if ("zh".equals(lang)) {
                return MessageResult.error(506, "秒合约可用USDT余额不足");
            }else {
                return MessageResult.error(506, "The available USDT balance for the second contract is insufficient");
            }
        }


        try {
            //进行基本验证

            //$insurance_end = Setting::getValueByKey('insurance_end','12:00');

//            Settings settings2=  secondContractService.findSettingsByKey("insurance_end");
//            if (settings2!=null) {
//                String insurance_end = settings2.getValue();
//            }

            //$insurance_start_datetime = Carbon::parse(date("Y-m-d {$insurance_start}:00"));
            //$insurance_end_datetime = Carbon::parse(date("Y-m-d {$insurance_end}:00"));
            //$use_insurance = 0;//是否使用受保金额
            //$currency = Currency::find($currency_id);
            Currencys coin=this.coinService.findByUnit(coinUnit);
            if(coin==null){
                //throw new \Exception(trans('microorder.wzdgbz'));
            }



            //throw new \Exception("===>>".$currencyName);



            String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin="+coinUnit.toLowerCase();
            String result= HttpClientUtil.get(url,null,null);
            log.info("币种返回=>"+result.toString());
            JSONObject jsonObject = JSONObject.parseObject(result);
            JSONObject resultCoin=jsonObject.getJSONObject("data");
            BigDecimal price=null;//下单时价格
            if(resultCoin!=null) {
                price = resultCoin.getBigDecimal("close");
            }






//            if (mt_rand(0, 1)) {   2023-05-19注释掉
//                $price = bc_add($price, $float_diff);
//            } else {
//                $price = bc_sub($price, $float_diff);
//            }
            amount=amount.divide(price, BigDecimal.ROUND_HALF_DOWN);
//            $order_data = [
//            'u' =>$number,
//                    'user_id' => $user_id,
//                    'type' => $type,
//                    'match_id' => $match_id,
//                    'currency_id' => $currency_id,
//                    'seconds' => $seconds,
//                    'price' => $price,
//                    'number' => $amount,
//                    'use_insurance' => $use_insurance,
//            ];
            SecondOrders po=new SecondOrders();
            po.setCompleteAt(LocalDateTime.now());

            po.setAccount(user.getEmail());//会员账号Email方便后台搜索使用

            po.setCategory(0);//0默认是虚拟币秒合约订单   1：股票 2：外汇 3：其他待定
            po.setMemberId(uid);
            po.setSeconds(seconds);
            po.setAmount(amount);
            po.setU(u);
            po.setOpenPrice(price);
            po.setStatus(1);

            MicroSeconds microSeconds=this.secondContractService.findBySeconds(seconds);
            Double profitRatio= microSeconds.getProfitRatio();
            Double lossRatio=microSeconds.getLossRatio();

            po.setProfitRatio(profitRatio);
            po.setLossRatio(lossRatio);
            po.setType(type);



            po.setEndPrice(price);//提交订单 和初始价格一样

            String option_order_fee="0";
            try {
                AppConfig dAppConfig = dAppConfigService.findOne(5L);
                option_order_fee = dAppConfig.getValue();
            }catch (Exception e){
                e.printStackTrace();
            }

            BigDecimal option_order_feeRatio=new BigDecimal(option_order_fee);
            BigDecimal fee=u.multiply(option_order_feeRatio);

            po.setFee(fee);
            po.setFactProfits(new BigDecimal(0));
            po.setStatus(0);//0:进行中 1：盈利  2：亏损

            try {
                String orignalSymbol = "";//原始平台币
                if ("LSH".equals(currencyName)) {
                    orignalSymbol = "LSH";
                    currencyName = "LTC";
                }
                if ("WWZ".equals(currencyName)) {
                    orignalSymbol = "WWZ";
                    currencyName = "BCH";
                }
                if ("LZBF".equals(currencyName)) {
                    orignalSymbol = "LZBF";
                    currencyName = "ETC";
                }
                if ("XGFC".equals(currencyName)) {
                    orignalSymbol = "XGFC";
                    currencyName = "DASH";
                }
                if ("PMBM".equals(currencyName)) {
                    orignalSymbol = "PMBM";
                    currencyName = "SOL";
                }
                po.setOrignalSymbol(orignalSymbol);
            }catch (Exception e){
                e.printStackTrace();
            }

            if (StringUtils.isNotBlank(currencyName)) {
                po.setSymbol(currencyName);
            }


            if (StringUtils.isNoneBlank(symbolId)) {
                po.setCoinId(symbolId);
            }


            po.setCreatedAt(LocalDateTime.now());
            //
            Instant now = Instant.now();
            Duration duration = Duration.ofSeconds(seconds);
            // 将 Duration 对象添加到当前时间戳
            Instant futureInstant = now.plus(duration);
            // 将 Instant 对象转换为毫秒时间戳
            long endTime = futureInstant.toEpochMilli();
            Date completeAt = new Date(endTime);
            po.setCompleteAt(LocalDateTime.now());

            SecondOrders order=this.secondContractService.saveOrder(po);

            memberWalletOptionService.deductBalance(acceptCoinWallet, u);

            Long orderId=order.getId();
            //orderId openPrice type endTime 放入内存 redis



            SecondOrderVO vo=new SecondOrderVO();

            vo.setMemberId(user.getId());//2024-08-11

            vo.setOrderId(orderId);
            vo.setOpenPrice(price);
            vo.setType(type);

            vo.setEndTime(endTime);
            vo.setCategory(0);//虚拟币

            vo.setCoinName(currencyName);

            vo.setAmount(u.doubleValue());
            vo.setProfitRatio(profitRatio);
            vo.setLossRatio(lossRatio);

            try {
                Integer controlVal = this.memberService.getControlVal(uid);
                vo.setControlVa(controlVal);
            }catch (Exception e){
                e.printStackTrace();
            }



            //valueOperations.set(orderId,vo);//订单关键信息放入redis

            //redisTemplate.opsForList().rightPush("secondOrderIds", orderId);

            String url2 = "http://127.0.0.1:6004/market/v2/second_contract/submit2Redis";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Object> entity = new HttpEntity<>(vo, headers);
            restTemplate.postForEntity(url2, entity, String.class);








            //$order = MicroTradeLogic::addOrder($order_data);
            //Redis::set('micro_tip_count', 1);
            MessageResult messageResult=MessageResult.success();
            messageResult.setData(order);
            return messageResult;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return MessageResult.error("提交订单失败");


    }
    @Resource
    private RestTemplate restTemplate;

}
