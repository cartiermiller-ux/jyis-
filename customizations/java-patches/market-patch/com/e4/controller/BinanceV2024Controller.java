package com.e4.controller;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import com.e4.connector.client.WebSocketStreamClient;
import com.e4.connector.client.enums.DefaultUrls;
import com.e4.connector.client.impl.WebSocketStreamClientImpl;
import com.e4.service.UOrderWSService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import com.e4.entity.Currencys;
import com.e4.service.BIBMarketService;
import com.e4.service.CurrencyService;
import com.e4.utils.MessageResult;
import com.e4.vo.BIBCoin;
import com.e4.vo.BIBKline;
import com.e4.ws.WebSocket2;
import com.e4.teach.TeachingScenarioService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.math.BigDecimal;
import java.util.*;


@Slf4j
@RestController
public class BinanceV2024Controller {

    @Resource
    private CurrencyService currencyService;
    @Resource
    private SimpMessagingTemplate messagingTemplate;


    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private WebSocket2 webSocket;

    @Autowired
    private TeachingScenarioService teachingScenarioService;

    public Map<String, List> getReallyJSONDepth(String event) {
        JSONObject jo = JSONObject.parseObject(event);
        com.alibaba.fastjson.JSONArray bids = jo.getJSONArray("bids");
        List<String[]> bidList = new ArrayList<>();
        if (bids != null && bids.size() > 0) {
            for (int i = 0; i < bids.size(); i++) {
                com.alibaba.fastjson.JSONArray jsonArray = bids.getJSONArray(i);
                String price = jsonArray.getString(0);
                String amount = jsonArray.getString(1);
                String[] po = new String[2];
                po[0] = price;
                po[1] = amount;

                bidList.add(po);
            }
        }

        com.alibaba.fastjson.JSONArray asks = jo.getJSONArray("asks");

        List<String[]> askList = new ArrayList<>();
        if (asks != null && asks.size() > 0) {
            for (int i = 0; i < asks.size(); i++) {
                JSONArray jsonArray = asks.getJSONArray(i);
                String price = jsonArray.getString(0);
                String amount = jsonArray.getString(1);

                String[] po = new String[2];
                po[0] = price;
                po[1] = amount;

                askList.add(po);
            }
        }

        Map<String, List> map = new HashMap<>();
        map.put("bids", bidList);
        map.put("asks", askList);

        return map;

    }

    @Resource
    BIBMarketService bibMarketService;

    @Resource
    private UOrderWSService uOrderWSService;


    private static final int speed = 1000;
    private static final int levels = 20;

    //部署在测试服务器  https://book.rceexchange.co/market/binance/kline/startBook
    @RequestMapping("/binance/kline/startBook")
    public MessageResult startBinanceBook() {
            WebSocketStreamClient client = new WebSocketStreamClientImpl(DefaultUrls.MARKET_WS_URL);

        List<Currencys> coinList = currencyService.findAll();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        //////////以下是深度推送
        for (Currencys currency : coinList) {
            String coinName = currency.getName();
            coinName = coinName.toLowerCase();
            final String currencyName = coinName;

            client.partialDepthStream(coinName + "usdt", levels, speed, ((event) -> {
                if("cake".equals(currencyName)) {
                    log.info("BTC深度==>" + event);
                }
                //messagingTemplate.convertAndSend("/topic/binance/depth/" + currencyName + "usdt", event);//h5推送
                JSONObject obj = new JSONObject();
                obj.put("cmd", "depth");//业务类型
                obj.put("coin", currencyName);//消息id
                obj.put("msgTxt", event);//消息内容
                webSocket.sendAllMessage(obj.toJSONString());//uniapp打包app推送

                //                {
                //                    Map<String, List> map = getReallyJSONDepth(event.toString());
                //                    JSONObject obj2 = new JSONObject();
                //                    obj2.put("cmd", "depth");//业务类型
                //                    obj2.put("coin", currencyName);//消息id
                //                    obj2.put("msgTxt", map);//消息内容
                //                    //hawkPushService.pushMsg(NettyCacheUtils.getChannel("SYMBOL_THUMB"), NettyCommand.PUSH_EXCHANGE_PLATE, JSONObject.toJSONString(obj2).getBytes());
                //                    //hawkPushService.pushMsg(NettyCacheUtils.getChannel("SYMBOL_THUMB"), NettyCommand.PUSH_EXCHANGE_DEPTH, JSONObject.toJSONString(obj2).getBytes());
                //                }


            }));






        }


        return MessageResult.success();
    }

    //  http://127.0.0.1:6004/market/binance/kline/startKlineV2024
    @RequestMapping("/binance/kline/startKlineV2024")
    public MessageResult startBinanceKline2() {
            WebSocketStreamClient client = new WebSocketStreamClientImpl(DefaultUrls.MARKET_WS_URL);

        List<Currencys> coinList = currencyService.findAll();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        //////////以下是深度推送
        for (Currencys currency : coinList) {
            String coinName = currency.getName();
            coinName = coinName.toLowerCase();
            final String currencyName = coinName;
            /**
             client.partialDepthStream(coinName + "usdt", levels, speed, ((event) -> {
             if("cake".equals(currencyName)) {
             log.info("BTC深度==>" + event);
             }
             //messagingTemplate.convertAndSend("/topic/binance/depth/" + currencyName + "usdt", event);//h5推送
             JSONObject obj = new JSONObject();
             obj.put("cmd", "depth");//业务类型
             obj.put("coin", currencyName);//消息id
             obj.put("msgTxt", event);//消息内容
             webSocket.sendAllMessage(obj.toJSONString());//uniapp打包app推送

             //                {
             //                    Map<String, List> map = getReallyJSONDepth(event.toString());
             //                    JSONObject obj2 = new JSONObject();
             //                    obj2.put("cmd", "depth");//业务类型
             //                    obj2.put("coin", currencyName);//消息id
             //                    obj2.put("msgTxt", map);//消息内容
             //                    //hawkPushService.pushMsg(NettyCacheUtils.getChannel("SYMBOL_THUMB"), NettyCommand.PUSH_EXCHANGE_PLATE, JSONObject.toJSONString(obj2).getBytes());
             //                    //hawkPushService.pushMsg(NettyCacheUtils.getChannel("SYMBOL_THUMB"), NettyCommand.PUSH_EXCHANGE_DEPTH, JSONObject.toJSONString(obj2).getBytes());
             //                }


             }));
             **/

            client.klineStream(currencyName + "usdt", "1m", ((event) -> {
                try {

                    String tmp = event.toString();

                    log.info(currencyName + "行情==>>"+tmp);

                    JSONObject parent = JSONObject.parseObject(tmp);
                    JSONObject k = parent.getJSONObject("k");
                    String time = k.get("t").toString();


                    {
                        JSONObject jo = JSONObject.parseObject(event);
                        String e = jo.getString("e");
                        k = jo.getJSONObject("k");
                        Map<String, Object> map = new HashMap<>();

                        BigDecimal c = k.getBigDecimal("c");
                        BigDecimal o = k.getBigDecimal("o");
                        //double change=c.subtract(o).divide(o).doubleValue();
                        map.put("e", "kline");
                        map.put("c", c);
                        map.put("o", o);
                        //map.put("change",change);


                        Map<String, Object> newMap = new HashMap<>();
                        try {
                            BIBCoin tmpBTC = (BIBCoin) valueOperations.get(currencyName);
                            if (tmpBTC != null) {
                                newMap.put("change", tmpBTC.getChange());//消息内容

                                newMap.put("v", tmpBTC.getVolume());//消息内容
                                //
                                newMap.put("low", tmpBTC.getLow());//消息内容
                                newMap.put("height", tmpBTC.getHigh());//消息内容
                            }


                            //log.info(currencyName+"测试Redis涨跌幅===>"+tmpBTC.getChange());
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                        //


                        newMap.put("pushData", event);

                        //messagingTemplate.convertAndSend("/topic/bibi/kline/" + currencyName + "usdt", newMap);
                    }


                    {
                        BIBCoin targetPO = null;
                        try {
                            targetPO = (BIBCoin) valueOperations.get(currencyName);
                            if (targetPO == null) {

                                targetPO = new BIBCoin();
                                String currencyNameBig = currencyName;


                                currencyNameBig = currencyNameBig.toUpperCase();
                                targetPO.setCurrencyName(currencyNameBig);
                                targetPO.setId(currency.getId());


                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }

                        BigDecimal c = k.getBigDecimal("c");
                        if (targetPO != null) {
                            targetPO.setClose(c);
                            String logo = currency.getLogo();
                            if (StringUtils.isNotEmpty(logo)) {
                                targetPO.setLogo(logo);
                            }
                            if (targetPO.getId() == null) {
                                targetPO.setId(currency.getId());
                            }


                            //修补趋势图
                            String currencyNameKline = currencyName.toLowerCase() + "kline";
                            String kline = targetPO.getKline();
                            if (StringUtils.isBlank(kline)) {
                                Object klineObj = valueOperations.get(currencyNameKline);
                                if (klineObj != null) {
                                    targetPO.setKline(klineObj.toString());
                                }
                            }


                            valueOperations.getOperations().delete(currencyName);
                            valueOperations.set(currencyName, targetPO);
                            //处理爆仓
                            if("btc".equals(currencyName)||"eth".equals(currencyName)||"ltc".equals(currencyName)
                                    ||"fil".equals(currencyName)||"trump".equals(currencyName)||"trx".equals(currencyName)
                                    ||"bnb".equals(currencyName)||"ordi".equals(currencyName)||"uni".equals(currencyName)) {
                                uOrderWSService.scanOrders(targetPO);
                            }

                        }
                        //


                    }



                    JSONObject obj = new JSONObject();
                    obj.put("cmd", "kline");//业务类型
                    obj.put("coin", currencyName);//消息id
                    obj.put("msgTxt", event);//消息内容

                    BIBCoin tmpBTC = null;
                    try {
                        tmpBTC = (BIBCoin) valueOperations.get(currencyName);
                        if (tmpBTC != null) {
                            obj.put("change", tmpBTC.getChange());//消息内容
                            obj.put("v", tmpBTC.getVolume());//消息内容

                            //
                            try {
                                obj.put("lowV2", tmpBTC.getLow());//消息内容
                            } catch (Exception e) {

                            }
                            try {
                                obj.put("heighV2", tmpBTC.getHigh());//消息内容
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }


                    } catch (Exception e) {
                        e.printStackTrace();
                    }


                    // [教学行情模拟] 若存在生效中的模拟场景，用模拟价替换真实行情推送，避免真实行情覆盖模拟价
                    try {
                        if (teachingScenarioService.isActive("coin", currencyName.toLowerCase())) {
                            teachingScenarioService.rewriteKlineMessage(obj, currencyName);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    webSocket.sendAllMessage(obj.toJSONString());

                    //log.info("time===>111111111111");
                    if ("AGLD".equals(currencyName) || "agld".equals(currencyName)) {
                        log.info(currencyName + "行情==>>"+tmp);
                        //log.info("time===>2222222222");

                            //log.info("time===>333333");
                            time = k.get("t").toString();
                            //BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(time));
                            BIBKline kline = bibMarketService.findBIBineById(Long.valueOf(time),"hc","1m");
                            //log.info("time===>"+time);
                            /// /
                            BigDecimal _c=BigDecimal.ZERO;
                            BigDecimal _o=BigDecimal.ZERO;
                            BigDecimal _h=BigDecimal.ZERO;
                            BigDecimal _l=BigDecimal.ZERO;
                            if (kline != null) {
                                //log.info("找到time===>" + time);
                                BigDecimal c = kline.getClose();
                                Random random=new Random();
                                float randomNumber = random.nextFloat() * 2 - 1;

                                if (c != null && c.doubleValue() > 0) {
                                    //Double closeVal=c.doubleValue()+randomNumber;
                                    Double closeVal=c.doubleValue();
                                    k.put("c", "" + closeVal);
                                    _c=c;

                                }
                                BigDecimal o = kline.getOpen();
                                if (o != null && o.doubleValue() > 0) {
                                    k.put("o", "" + o.doubleValue());
                                    _o=o;

                                }
                                BigDecimal h = kline.getHigh();
                                if (h != null && h.doubleValue() > 0) {
                                    k.put("h", "" + h.doubleValue());
                                    _h=h;
                                }

                                BigDecimal low = kline.getLow();
                                if (low != null && low.doubleValue() > 0) {
                                    k.put("l", "" + low.doubleValue());
                                    _l=low;

                                }
                                parent.put("k",k);
                            }

                            /// /

                            JSONObject objV2 = new JSONObject();
                            objV2.put("cmd", "kline");//业务类型
                            objV2.put("coin", "HC");//消息id
                            objV2.put("msgTxt", parent.toJSONString());//消息内容


                            BIBCoin hc = null;
                            try {
                                hc = (BIBCoin) valueOperations.get("hc");
                                if (hc == null) {
                                    hc = new BIBCoin();
                                    hc.setCurrencyName("HC");
                                    hc.setSymbol("HC");
                                    if (_c.doubleValue() > 0) {
                                        hc.setClose(_c);
                                    }else {
                                        hc.setClose(tmpBTC.getClose());
                                    }

                                    if (_o.doubleValue() > 0) {
                                        hc.setOpen(_o);
                                    }else {
                                        hc.setOpen(tmpBTC.getOpen());
                                    }

                                    if (_l.doubleValue() > 0) {
                                        hc.setLow(_l);
                                    }else {
                                        hc.setLow(tmpBTC.getLow());
                                    }

                                    if (_h.doubleValue() > 0) {
                                        hc.setHigh(_h);
                                    }else {
                                        hc.setHigh(tmpBTC.getHigh());
                                    }
                                    hc.setVolume(tmpBTC.getVolume());

                                    try {
                                        if(hc.getOpen()!=null&&hc.getOpen().doubleValue()>0) {
                                            BigDecimal _chang = hc.getClose().subtract(hc.getOpen()).divide(hc.getOpen());
                                            hc.setChange(_chang.doubleValue() * 100);
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    String currencyNameBig = currencyName;
                                    currencyNameBig = currencyNameBig.toUpperCase();
                                    hc.setCurrencyName(currencyNameBig);
                                } else {
                                    if (_c.doubleValue() > 0) {
                                        hc.setClose(_c);
                                    }else {
                                        hc.setClose(tmpBTC.getClose());
                                    }

                                    if (_o.doubleValue() > 0) {
                                        hc.setOpen(_o);
                                    }else {
                                        hc.setOpen(tmpBTC.getOpen());
                                    }

                                    if (_l.doubleValue() > 0) {
                                        hc.setLow(_l);
                                    }else {
                                        hc.setLow(tmpBTC.getLow());
                                    }

                                    if (_h.doubleValue() > 0) {
                                        hc.setHigh(_h);
                                    }else {
                                        hc.setHigh(tmpBTC.getHigh());
                                    }

                                    hc.setVolume(tmpBTC.getVolume());
                                    try {
                                        BigDecimal _chang=hc.getClose().subtract(hc.getOpen()).divide(hc.getOpen());
                                        hc.setChange(_chang.doubleValue()*100);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }


                                }

                                objV2.put("change", hc.getChange());//消息内容
                                objV2.put("v", hc.getVolume());//消息内容
                                log.info("新币测试Redis涨跌幅===>" + tmpBTC.getChange());

                                try {
                                    objV2.put("lowV2", hc.getLow());//消息内容
                                } catch (Exception e) {

                                }
                                try {
                                    objV2.put("heighV2", hc.getHigh());//消息内容
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            log.info("新币测试hc涨跌幅===>" + hc.getClose());
                            valueOperations.getOperations().delete("hc");
                            hc.setCurrencyName("HC");
                            valueOperations.set("hc", hc);

                            log.info("新币测试hc推送#####******===>" + objV2.toJSONString());

                            webSocket.sendAllMessage(objV2.toJSONString());



                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }


            }));


            client.miniTickerStream(currencyName + "usdt", ((event) -> {
                JSONObject jo = JSONObject.parseObject(event);

                BigDecimal c = jo.getBigDecimal("c");
                BigDecimal o = jo.getBigDecimal("o");
                BigDecimal l = jo.getBigDecimal("l");
                double change = c.subtract(o).divide(o, BigDecimal.ROUND_CEILING).doubleValue();


                {

                    BIBCoin targetPO = null;
                    try {
                        targetPO = (BIBCoin) valueOperations.get(currencyName);
                        if (targetPO == null) {

                            targetPO = new BIBCoin();
                            String currencyNameBig = currencyName;


                            currencyNameBig = currencyNameBig.toUpperCase();
                            targetPO.setCurrencyName(currencyNameBig);
                            targetPO.setId(currency.getId());


                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }


                    targetPO.setClose(c);

                    targetPO.setOpen(o);
                    BigDecimal h = jo.getBigDecimal("h");
                    targetPO.setHigh(h);

                    if (l != null) {
                        targetPO.setLow(l);
                    }

                    try {
                        targetPO.setChange(change * 100);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    BigDecimal volume = jo.getBigDecimal("v");
                    if (volume != null && volume.doubleValue() > 0) {
                        targetPO.setVolume(volume);
                    }

                    String logo = currency.getLogo();
                    if (StringUtils.isNotEmpty(logo)) {
                        targetPO.setLogo(logo);
                    }
                    if (targetPO.getId() == null) {
                        targetPO.setId(currency.getId());
                    }
                    //修补趋势图
                    String currencyNameKline = currencyName.toLowerCase() + "kline";
                    String kline = targetPO.getKline();
                    if (StringUtils.isBlank(kline)) {
                        Object klineObj = valueOperations.get(currencyNameKline);
                        if (klineObj != null) {
                            targetPO.setKline(klineObj.toString());
                        }
                    }


                    valueOperations.getOperations().delete(currencyName);
                    valueOperations.set(currencyName, targetPO);
                    try {
                        BIBCoin tmpBTC = (BIBCoin) valueOperations.get(currencyName);
                        if (tmpBTC != null) {

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }


                //client.closeAllConnections();
            }));




        }


        return MessageResult.success();
    }
}
