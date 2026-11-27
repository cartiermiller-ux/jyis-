package com.e4;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.e4.connector.client.SpotClient;
import com.e4.connector.client.impl.SpotClientImpl;
import com.e4.entity.Currencys;
import com.e4.entity.Forex;
import com.e4.service.BIBMarketService;
import com.e4.service.CurrencyService;
import com.e4.service.ForexService;
import com.e4.utils.AppConfig;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.BIBCoin;
import com.e4.vo.ForexVO;
import com.e4.vo.Kline;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
public class TrendChartEvent  implements ApplicationListener<ContextRefreshedEvent> {
    @Resource
    private MongoTemplate mongoTemplate;

    @Resource
    ForexService forexService;

    @Resource
    private BIBMarketService bibMarketService;

    @Autowired
    private CurrencyService currencyService;

    @Autowired
    private RedisTemplate redisTemplate;


    public String kline(String coin) {
        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
        coin = coin.toUpperCase();
        parameters.put("symbol", coin+"USDT");
        parameters.put("interval", "1w");
        String limit="7";
        parameters.put("limit", Integer.valueOf(limit));


        String result = client.createMarket().klines(parameters);
        result = StringUtils.replace(result, "\\", "");//去掉反斜杠
        return result;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent contextRefreshedEvent) {
        String apiKey = AppConfig.ALLTICK_TOKEN;
        List<Forex> forexList = forexService.findAll();
        ValueOperations valueOperations = redisTemplate.opsForValue();
        if(forexList!=null&&forexList.size()>0) {
            for (Forex forex : forexList) {
                try {
                    String code = forex.getCode();
                    String interval = interval = "30min";//30min
                    int kline_type = 4;//默认是30分钟

                    JSONObject jo = new JSONObject();
                    String trace = GeneratorUtil.getUUID();
                    jo.put("trace", trace);

                    JSONObject data = new JSONObject();

                    data.put("code", code);
                    data.put("kline_type", kline_type);//k线类型，1分钟K，2为5分钟K，3为15分钟K，4为30分钟K，5为小时K，6为2小时K，7为4小时K，8为日K，9为周K，10为月K
                    data.put("kline_timestamp_end", 0);
                    data.put("query_kline_num", 20);
                    data.put("adjust_type", 0);//复权类型,对于股票类的code才有效，例如：0:除权,1:前复权
                    jo.put("data", data);

                    String queryData = URLEncoder.encode(jo.toJSONString());
                    //https://quote.tradeswitcher.com/quote-b-api/kline?token=你的token&query=queryData

                    String url = "https://quote.tradeswitcher.com/quote-b-api/kline?token=" + apiKey + "&query=" + queryData;
                    System.out.println("URL==>" + url);
                    String result = HttpClientUtil.get(url);
                    System.out.println("行情数据==>" + result);

                    JSONObject valuesJO = JSONObject.parseObject(result);

                    JSONObject dataJO = valuesJO.getJSONObject("data");
                    JSONArray kline_list = dataJO.getJSONArray("kline_list");

                    String kline=kline_list.toJSONString();
                    Object obj = valueOperations.get(code);
                    if (obj != null) {
                        ForexVO stock = (ForexVO) obj;
                        stock.setKline(kline);

                        valueOperations.getOperations().delete(code);
                        valueOperations.set(code, stock);
                    }




                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        List<Currencys> coinList=currencyService.findHomeAll();

        if(coinList!=null&&coinList.size()>0) {


            for (Currencys currencys:coinList) {
                String coinName = currencys.getName();
                coinName = coinName.toLowerCase();
                try {
                    BIBCoin coin = (BIBCoin) valueOperations.get(coinName);//0
                    if (coin != null) {
                        valueOperations.getOperations().delete(coinName);
                        //
                         //获取K线
                        String kline= this.kline(coinName);

                        coin.setKline(kline);




                        //
                        valueOperations.set(coinName, coin);
                        valueOperations.set(coinName+"kline", kline);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }




    }
}
