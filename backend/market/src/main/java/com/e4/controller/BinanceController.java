package com.e4.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import com.e4.PrivateConfig;
import com.e4.connector.client.SpotClient;
import com.e4.connector.client.impl.SpotClientImpl;
import com.e4.service.BIBMarketService;
import com.e4.teach.TeachingScenarioService;
import com.e4.utils.DateUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.BIBKline;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.logging.Logger;


@Slf4j
@RestController
public class BinanceController {

    @Resource
    private BIBMarketService bibMarketService;

    @Autowired
    private TeachingScenarioService teachingScenarioService;

    //     http://192.168.1.4:6004/market/binance/history/kline1mJob  http://192.168.41.2/#/
    //    https://hq.shmall.xyz/market/binance/history/kline1mJob
    @RequestMapping("/binance/history/kline1mJob")
    public MessageResult klineJob() {

        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);

            String coin = "ltcusdt";//LTC
            if ("wwz".equals(coinVal)){
                coin = "bchusdt";
            }
            if ("lzbf".equals(coinVal)){
                coin = "etcusdt";
            }
            if ("xgfc".equals(coinVal)){
                coin = "dashusdt";
            }
            if ("pmbm".equals(coinVal)){
                coin = "solusdt";
            }

            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "1m");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal);
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);
                    //1分钟
                    try {
                        kline.setPeriod("1m");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //  https://hq.shmall.xyz/market/binance/history/kline5mJob
    @RequestMapping("/binance/history/kline5mJob")
    public MessageResult kline5mJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "5m");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"5m");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    //5分钟

                    try {
                        kline.setPeriod("5m");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }
    //  https://hq.shmall.xyz/market/binance/history/kline15mJob
    @RequestMapping("/binance/history/kline15mJob")
    public MessageResult kline15mJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "15m");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"15m");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    //5分钟

                    try {
                        kline.setPeriod("15m");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //  https://hq.shmall.xyz/market/binance/history/kline30mJob
    @RequestMapping("/binance/history/kline30mJob")
    public MessageResult kline30mJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "30m");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"30m");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    //5分钟

                    try {
                        kline.setPeriod("30m");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //  https://hq.shmall.xyz/market/binance/history/kline1hJob
    @RequestMapping("/binance/history/kline1hJob")
    public MessageResult kline1hJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "1h");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"1h");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    //5分钟

                    try {
                        kline.setPeriod("1h");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //  https://hq.shmall.xyz/market/binance/history/kline1dJob
    @RequestMapping("/binance/history/kline1dJob")
    public MessageResult kline1dJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "1d");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"1d");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    try {
                        kline.setPeriod("1d");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //  https://hq.shmall.xyz/market/binance/history/kline1wJob
    @RequestMapping("/binance/history/kline1wJob")
    public MessageResult kline1wJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "1w");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"1w");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    try {
                        kline.setPeriod("1w");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //  https://hq.shmall.xyz/market/binance/history/kline1MJob
    @RequestMapping("/binance/history/kline1MJob")
    public MessageResult kline1MJob() {
        String[] coins = {"lsh","wwz","lzbf","xgfc","pmbm"};

        for (int i = 0; i < coins.length; i++) {
            String coinVal = coins[i];
            Map<String, Object> parameters = new LinkedHashMap<>();
            SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
            String coin = "ltcusdt";
            coin = coin.toUpperCase();
            parameters.put("symbol", coin);
            parameters.put("interval", "1M");

            String result = client.createMarket().klines(parameters);
            result = StringUtils.replace(result, "\\", "");//去掉反斜杠
            System.out.println(result);
            JSONArray array = JSONArray.parseArray(result);
            for (int j = 0; j < array.size(); j++) {
                JSONArray item = (JSONArray) array.get(j);
                String idStr = item.get(0).toString();

                BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(idStr), coinVal,"1M");
                if (kline != null && kline.getClose().doubleValue() > 0) {
                    kline.setSymbol(coinVal);
                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    //kline.setOpen(open);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    //String lowStr = item.get(3).toString();
                    //BigDecimal low = new BigDecimal(lowStr);
                    //kline.setLow(low);
                    //kline.setPeriod("1m");
                    try {
                        this.bibMarketService.updateKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    kline = new BIBKline();
                    kline.setSymbol(coinVal);
                    long time = Long.valueOf(item.get(0).toString());
                    kline.setTime(time);

                    String closeStr = item.get(4).toString();
                    BigDecimal close = new BigDecimal(closeStr);
                    kline.setClose(close);

                    String openStr = item.get(1).toString();
                    BigDecimal open = new BigDecimal(openStr);
                    kline.setOpen(open);


                    String highStr = item.get(2).toString();
                    BigDecimal high = new BigDecimal(highStr);
                    kline.setHigh(high);

                    String volumeStr = item.get(5).toString();
                    BigDecimal volume = new BigDecimal(volumeStr);
                    kline.setVolume(volume);

                    String lowStr = item.get(3).toString();
                    BigDecimal low = new BigDecimal(lowStr);
                    kline.setLow(low);


                    Calendar cal = Calendar.getInstance();
                    cal.setTimeInMillis(Long.valueOf(item.get(0).toString()));
                    Date date = cal.getTime();
                    kline.setTimeStr(DateUtil.dateToString(date));
                    kline.setControl(0);

                    try {
                        kline.setPeriod("1M");
                        this.bibMarketService.saveKLine(kline);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                }

            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);

        return messageResult;

    }

    //    http://127.0.0.1:6004/market/binance/history/kline?period=1D&coin=trxusdt
    @RequestMapping("/binance/history/kline")
    public MessageResult kline(HttpServletRequest request) {
        String period = request.getParameter("period");
        String coin = request.getParameter("coin");

        if ("1min".equalsIgnoreCase(period)) {
            period = "1m";
        }else if ("5min".equalsIgnoreCase(period)) {
            period = "5m";
        } else if ("15min".equalsIgnoreCase(period)) {
            period = "15m";
        } else if ("30min".equalsIgnoreCase(period)) {
            period = "30m";
        } else if ("60min".equalsIgnoreCase(period)) {
            period = "1h";
        } else if ("1day".equalsIgnoreCase(period) || "1d".equalsIgnoreCase(period)) {
            period = "1d";
        } else if ("1week".equalsIgnoreCase(period) || "1w".equalsIgnoreCase(period)) {
            period = "1w";
        } else if ("1mon".equalsIgnoreCase(period) || "1M".equalsIgnoreCase(period)) {
            period = "1M";
        }

        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
        coin = coin.toUpperCase();
        parameters.put("symbol", coin);
        parameters.put("interval", period);

        String limit=request.getParameter("limit");
        if (StringUtils.isNotEmpty(limit)){
            parameters.put("limit", Integer.valueOf(limit));
        }

        String result = client.createMarket().klines(parameters);
        result = StringUtils.replace(result, "\\", "");//去掉反斜杠
        //System.out.println(result);
        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);
        messageResult.setData(result);
        return messageResult;
    }


    //https://no2.myshop0816.shop//market/binance/history/controlKline?platformCoin=lshusdt&period=30min&coin=ltcusdt
    @RequestMapping("/binance/history/controlKline")
    public MessageResult controlKline(@Param("coin") String coin, HttpServletRequest request) {
        String period = request.getParameter("period");
        if (StringUtils.isEmpty(period)) {
            MessageResult messageResult = MessageResult.error("period can't null");
            return messageResult;
        }
        if (StringUtils.isEmpty(coin)) {
            MessageResult messageResult = MessageResult.error("coin can't null");
            return messageResult;
        }

        if ("1min".equalsIgnoreCase(period)) {
            period = "1m";
        } else if ("30min".equalsIgnoreCase(period)) {
            period = "30m";
        } else if ("15min".equalsIgnoreCase(period)) {
            period = "15m";
        }

        else if ("60min".equalsIgnoreCase(period)) {
            period = "1h";
        } else if ("1day".equalsIgnoreCase(period) || "1d".equalsIgnoreCase(period)) {
            period = "1d";
        } else if ("1week".equalsIgnoreCase(period) || "1w".equalsIgnoreCase(period)) {
            period = "1w";
        } else if ("1mon".equalsIgnoreCase(period) || "1M".equalsIgnoreCase(period)) {
            period = "1M";
        }

        //前端用户查询K线数据

        //List<BIBKline> list = this.bibMarketService.findKlineByTimeRange(coin, period, 0);
        String fromYear="2024";
        String fromMonth="09";
        String fromDay="20";
        String fromH="00";
        String fromMinute="00";


        String fromTime=fromYear+"-"+fromMonth+"-"+fromDay+" "+fromH+":"+fromMinute+":00";
        Date fromDate=DateUtil.strToDate(fromTime);
        long  fromDateLong=fromDate.getTime();

        Date now=new Date();
        DateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String nowStr=sdf.format(now);

        Date nowDate=DateUtil.strToDate(nowStr);


        long endDateLong=nowDate.getTime();
        //////
        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
        coin = coin.toUpperCase();
        parameters.put("symbol", coin);
        parameters.put("interval", period);

        String limit=request.getParameter("limit");
        if (StringUtils.isNotEmpty(limit)){
            parameters.put("limit", Integer.valueOf(limit));
        }

        String result = client.createMarket().klines(parameters);
        result = StringUtils.replace(result, "\\", "");//去掉反斜杠
        JSONArray jsonArray=JSONArray.parseArray(result);



        //过去24小时插针数据
        long last24H=now.getTime()-86400000;
        String destSymbol=StringUtils.replace(coin, "usdt", "");//去掉反斜杠
        destSymbol=destSymbol.toLowerCase();
        // [教学行情模拟] 若该币种存在生效中的模拟场景，则把K线覆盖为模拟走势
        String teachSymbolFinal = null;
        try {
            String teachSymbol = destSymbol == null ? null : destSymbol.toUpperCase();
            if (teachSymbol != null && teachSymbol.endsWith("USDT")) {
                teachSymbol = teachSymbol.substring(0, teachSymbol.length() - 4);
            }
            teachSymbolFinal = teachSymbol == null ? null : teachSymbol.toLowerCase();
            jsonArray = teachingScenarioService.overlayCoinKline(teachSymbolFinal, jsonArray);
        } catch (Exception e) {
            e.printStackTrace();
        }
        log.info("查询条件destSymbol==>"+destSymbol+"  period=>"+period+"  last24H==>"+last24H+"  now.getTime()=>"+now.getTime());
        String platformCoin= request.getParameter("platformCoin");
        List<BIBKline> list=null;
        if ("ruskusdt".equals(platformCoin)) {
            list = this.bibMarketService.findKlineByTimeRangeV2(platformCoin, period, last24H, now.getTime());
        }
        boolean  hasChazhen=false;
        long fromT=0L;
        long toT=0L;
        if (list!=null&& list.size()>0) {
            log.info("插针数量==>"+list.size());
            hasChazhen=true;
            toT=list.get(0).getTime();
            fromT=list.get(list.size()-1).getTime();
        }
        //需要对起始时间 结束时间判断
        if (fromT> toT){
            long tmp= toT;
            toT= fromT;
            fromT=tmp;
        }
        log.info("K线替换起始时间=>"+this.date2Str(fromT)+"结束时间=>"+this.date2Str(toT));



        for (int i=0;i<jsonArray.size();i++) {
            JSONArray jo = jsonArray.getJSONArray(i);
            long time = (Long) jo.get(0);

            log.info("K线替换起始时间====>" + this.date2Str(time) + "  fromT=>" + this.date2Str(fromT) + " toT=>" + this.date2Str(toT));
            if (time >= fromT && time <= toT) {
                log.info("找到时间点====>" + time);
                BIBKline bibKline = this.isInChazhenArr(time, list);
                if (bibKline != null) {
                    log.info("找到价格====>" + time + "  bibKline.getClose()=>" + bibKline.getClose());
                    try {
                        jo.set(4, bibKline.getClose());
                        jo.set(1, bibKline.getOpen());
                        jo.set(2, bibKline.getHigh());
                        jo.set(3, bibKline.getLow());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            //替换第499
            if (i==jsonArray.size()-1) {
                log.info("修复最新价格1====>");
                Long nowLong = new Date().getTime();
                BIBKline bibKline = this.bibMarketService.findBIBineById(nowLong, "rusk", "1m");//必须是1m的当前分钟线
                if(bibKline!=null) {
                    log.info("修复最新价格2====>"+jo.get(4));
                    JSONArray jo0 = jsonArray.getJSONArray(0);
                    BigDecimal v=jo0.getBigDecimal(5);
                    jo.set(5, v);
                    jo.set(4, bibKline.getClose());
                    jo.set(1, bibKline.getOpen());
                    jo.set(2, bibKline.getHigh());
                    jo.set(3, bibKline.getLow());
                }

            }
        }



        // [教学行情模拟] 上面的“修复最新价格”逻辑会覆盖模拟价，最后再叠加一次教学场景
        if (teachSymbolFinal != null) {
            try {
                jsonArray = teachingScenarioService.overlayCoinKline(teachSymbolFinal, jsonArray);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setCode(0);
        messageResult.setData(jsonArray);
        return messageResult;
    }
    public String date2Str(long  time){
        Date date = new Date(time); // 将时间戳转换为Date对象
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm"); // 日期格式
        String formattedDate = sdf.format(date); // 将Date对象格式化为字符串
        return formattedDate;
    }
    public BIBKline isInChazhenArr(long destTime,List<BIBKline> list){
        if (list!=null&&list.size()>0) {
            for (BIBKline bibKline : list) {
                long time = bibKline.getTime();

                Date date = new Date(time); // 将时间戳转换为Date对象
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm"); // 日期格式
                String formattedDate = sdf.format(date); // 将Date对象格式化为字符串

                Date destTimeDate=new Date(destTime);
                String destTimeStr = sdf.format(destTimeDate); // 将Date对象格式化为字符串
                formattedDate=formattedDate.substring(0,16);
                destTimeStr= destTimeStr.substring(0,16);
               log.info("time==>"+formattedDate+"  destTimeStr==>"+destTimeStr); // 输出转换后的日期
                //2024-09-19 12:28:56  destTimeStr==>2024-09-19 12:28:00


                if (formattedDate.equals(destTimeStr)) {
                    return bibKline;
                }
            }
        }
        return null;
    }
}
