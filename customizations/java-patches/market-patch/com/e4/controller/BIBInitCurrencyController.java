package com.e4.controller;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.e4.PrivateConfig;
import com.e4.connector.client.SpotClient;
import com.e4.connector.client.impl.SpotClientImpl;
import com.e4.entity.Currencys;
import com.e4.service.CurrencyService;
import com.e4.teach.TeachingScenarioService;
import com.e4.utils.MessageResult;

import com.e4.vo.BIBCoin;
import com.e4.vo.DepthListInfo;
import com.e4.ws.WebSocket2;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.repository.query.Param;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;


@Slf4j
@RestController
public class BIBInitCurrencyController {

    @Autowired
    private TeachingScenarioService teachingScenarioService;

    @RequestMapping("/binance/redis/getHomeQuotations")
    public MessageResult getHomeQuotations() {
        List<Currencys> coinList=currencyService.findHomeAll();

        List<BIBCoin> list = new ArrayList<>();
        list.clear();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        if(coinList!=null&&coinList.size()>0) {


            for (Currencys currencys:coinList) {
                String coinName = currencys.getName();
                coinName = coinName.toLowerCase();


                try {
                    BIBCoin coin = teachingScenarioService.applyCoinOverride(coinName, (BIBCoin) valueOperations.get(coinName));//0
                    if (coin != null) {
                        list.add(coin);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }



    // http://127.0.0.1:6004/market/binance/redis/getLatestQuotations
    @RequestMapping("/binance/redis/getLatestQuotations")
    public MessageResult getLatestQuotations() {
        List<Currencys> coinList=currencyService.findAll();

        List<BIBCoin> list = new ArrayList<>();
        list.clear();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        if(coinList!=null&&coinList.size()>0) {


            for (Currencys currencys:coinList) {
                String coinName = currencys.getName();
                coinName = coinName.toLowerCase();


                try {
                    BIBCoin coin = teachingScenarioService.applyCoinOverride(coinName, (BIBCoin) valueOperations.get(coinName));//0
                    if (coin != null) {
                        list.add(coin);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }

    //   https://api.ucoin.pro/market/binance/redis/getHomeLatestQuotationsV2024
    //https://api.ucoin.site/market/binance/redis/getHomeLatestQuotationsV2024
    @RequestMapping("/binance/redis/getHomeLatestQuotationsV2024")
    public MessageResult getHomeLatestQuotationsV2024() {
        List<Currencys> list = this.currencyService.findCurrenciesByDisplay_home();

        List<BIBCoin> newList=new ArrayList<>();

        ValueOperations valueOperations = redisTemplate.opsForValue();
        if (list!=null&&list.size()>0) {
            for (Currencys coin:list) {
                String name=coin.getName();
                name=name.toLowerCase();
                try {
                    BIBCoin redisCoin = teachingScenarioService.applyCoinOverride(name, (BIBCoin) valueOperations.get(name));
                    if (redisCoin != null) {
                        newList.add(redisCoin);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(newList);
        return messageResult;



    }

    @RequestMapping("/binance/redis/updateCoin")
    public MessageResult getLatestQuotation(@Param("coin") String coin,@Param("showHome") Integer showHome) {
        ValueOperations valueOperations=redisTemplate.opsForValue();
        BIBCoin resultCoin = (BIBCoin) valueOperations.get(coin);
        resultCoin.setZone(showHome);

        valueOperations.getOperations().delete(coin);

        valueOperations.set(coin, resultCoin);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(resultCoin);
        return messageResult;
    }



    @Resource
    WebSocket2 ws;


    @RequestMapping("/binance/stomp/push")
    public MessageResult msgstompPush(HttpServletRequest request) {
        JSONObject obj = new JSONObject();
        String cmd=request.getParameter("cmd");
        if (StringUtils.isNotEmpty(cmd)){
            obj.put("cmd",cmd);
        }else {
            obj.put("cmd", "msgNotification");
        }
        String msg=request.getParameter("msg");
        if (StringUtils.isNotEmpty(msg)){
            obj.put("msg",msg);
        }

        //messagingTemplate.convertAndSend("/topic/binance/notification", obj);

        MessageResult messageResult = MessageResult.success();
        return messageResult;
    }

    @RequestMapping("/binance/msg/push")
    public MessageResult msgPush(HttpServletRequest request) {
        JSONObject obj = new JSONObject();
        String cmd=request.getParameter("cmd");
        if (StringUtils.isNotEmpty(cmd)){
            obj.put("cmd",cmd);
        }else {
            obj.put("cmd", "msgNotification");
        }

        ws.sendAllMessage(obj.toJSONString());

        MessageResult messageResult = MessageResult.success();
        return messageResult;
    }

    @RequestMapping("/binance/spot/depth2")
    public MessageResult depth2(HttpServletRequest request) {
        String symbol=request.getParameter("symbol");
        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);

        parameters.put("symbol", symbol);
        parameters.put("limit",20);
        String result = client.createMarket().depth(parameters);
        /////
        JSONObject jo=JSONObject.parseObject(result);
        String lastUpdateId=jo.getString("lastUpdateId");

        System.out.println("lastUpdateId==>"+lastUpdateId);

        JSONArray bids=jo.getJSONArray("bids");


        List<String[]> bidList=new ArrayList<>();
        if (bids!=null&&bids.size()>0){
            for (int i=0;i<bids.size();i++){
                JSONArray jsonArray=bids.getJSONArray(i);
                String  price=jsonArray.getString(0);
                String  amount=jsonArray.getString(1);
                String[] po=new String[2];
                po[0]=price;
                po[1]=amount;

                bidList.add(po);
            }
        }

        JSONArray asks=jo.getJSONArray("asks");

        List<String[]> askList=new ArrayList<>();
        if (asks!=null&&asks.size()>0){
            for (int i=0;i<asks.size();i++){
                JSONArray jsonArray=asks.getJSONArray(i);
                String  price=jsonArray.getString(0);
                String  amount=jsonArray.getString(1);

                String[] po=new String[2];
                po[0]=price;
                po[1]=amount;

                askList.add(po);
            }
        }

        Map<String,List> map=new HashMap<>();
        map.put("bids",bidList);
        map.put("asks",askList);



        MessageResult messageResult = MessageResult.success();
        messageResult.setData(map);
        return messageResult;
    }



    public static void main3(String[] args) {
        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl();

        parameters.put("symbol", "BTCUSDT");
        parameters.put("limit",50);
        String result = client.createMarket().trades(parameters);
        System.out.println(result);
    }
    //  https://go2023.shop/market/binance/spot/trades?symbol=BTCUSDT&limit=20
    //[{"id":3293398202,"price":"37536.01000000","qty":"0.00601000","quoteQty":"225.59142010","time":1700812835084,"isBuyerMaker":false,"isBestMatch":true},{"id":3293398203,"price":"37536.01000000","qty":"0.00060000",
    @RequestMapping("/binance/spot/trades")
    public MessageResult trades(HttpServletRequest request) {
        String symbol=request.getParameter("symbol");
        String limit=request.getParameter("limit");
        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl();

        parameters.put("symbol", symbol);
        parameters.put("limit",limit);
        String result = client.createMarket().trades(parameters);
        System.out.println(result);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(result);
        return messageResult;
    }

    //  https://go2023.shop/market/binance/spot/depth?symbol=BTCUSDT
    @RequestMapping("/binance/spot/depth")
    public MessageResult depth(HttpServletRequest request) {
        String symbol=request.getParameter("symbol");
        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);

        parameters.put("symbol", symbol);
        parameters.put("limit",20);
        String result = client.createMarket().depth(parameters);
        /////
        JSONObject jo=JSONObject.parseObject(result);
        String lastUpdateId=jo.getString("lastUpdateId");

        System.out.println("lastUpdateId==>"+lastUpdateId);

        JSONArray bids=jo.getJSONArray("bids");


        List<DepthListInfo> bidList=new ArrayList<>();
        if (bids!=null&&bids.size()>0){
            for (int i=0;i<bids.size();i++){
                DepthListInfo po=new DepthListInfo();
                JSONArray jsonArray=bids.getJSONArray(i);
                String  price=jsonArray.getString(0);
                String  amount=jsonArray.getString(1);

                po.setPrice(price);
                po.setAmount(amount);

                bidList.add(po);
            }
        }

        JSONArray asks=jo.getJSONArray("asks");

        List<DepthListInfo> askList=new ArrayList<>();
        if (asks!=null&&asks.size()>0){
            for (int i=0;i<asks.size();i++){
                DepthListInfo po=new DepthListInfo();
                JSONArray jsonArray=asks.getJSONArray(i);
                String  price=jsonArray.getString(0);
                String  amount=jsonArray.getString(1);

                po.setPrice(price);
                po.setAmount(amount);

                askList.add(po);
            }
        }

        Map<String,List> map=new HashMap<>();
        map.put("bids",bidList);
        map.put("asks",askList);



        MessageResult messageResult = MessageResult.success();
        messageResult.setData(map);
        return messageResult;
    }

    //https://code2028.xyz/market/binance/redis/getHomeLatestQuotations
    @RequestMapping("/binance/redis/getHomeLatestQuotations")
    public MessageResult getHomeLatestQuotations() {
        List<BIBCoin> list = new ArrayList<>();
        ValueOperations valueOperations=redisTemplate.opsForValue();
        try {
            BIBCoin btc = teachingScenarioService.applyCoinOverride("btc", (BIBCoin) valueOperations.get("btc"));//0
            if (btc!=null) {
                list.add(btc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin eth = teachingScenarioService.applyCoinOverride("eth", (BIBCoin) valueOperations.get("eth"));//1
            if (eth!=null) {
                list.add(eth);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin trump = teachingScenarioService.applyCoinOverride("trump", (BIBCoin) valueOperations.get("trump"));//5
            if (trump==null){
                trump=new BIBCoin();
                trump.setCurrencyName("TRUMP");
                trump.setId(100L);
            }
            list.add(trump);
        }catch (Exception e){
            e.printStackTrace();
        }


        try {
            BIBCoin ltc = teachingScenarioService.applyCoinOverride("ltc", (BIBCoin) valueOperations.get("ltc"));//4
            if (ltc!=null) {
                list.add(ltc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }




        try {
            BIBCoin etc = teachingScenarioService.applyCoinOverride("etc", (BIBCoin) valueOperations.get("etc"));
            if (etc!=null) {
                list.add(etc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        try{
            BIBCoin bnb=(BIBCoin) valueOperations.get("bnb");
            list.add(bnb);
        }catch (Exception e){
            e.printStackTrace();
        }









        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }



    // https://okx0920.myshop0816.shop/market/binance/redis/clearLatestQuotations

    @RequestMapping("/binance/redis/clearLatestQuotations")
    public MessageResult clearLatestQuotations() {

        ValueOperations valueOperations=redisTemplate.opsForValue();

        try{

            valueOperations.getOperations().delete("lsh");
        }catch (Exception e){
            e.printStackTrace();
        }


        try {
            valueOperations.getOperations().delete("wwz");

        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("lzbf");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            valueOperations.getOperations().delete("xgfc");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("pmbm");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("ltc");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("ada");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("doge");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("iota");
        }catch (Exception e){
            e.printStackTrace();
        }

        try {

            valueOperations.getOperations().delete("etc");
        }catch (Exception e){
            e.printStackTrace();
        }

        try {

            valueOperations.getOperations().delete("eos");
        }catch (Exception e){
            e.printStackTrace();
        }
        try {

            valueOperations.getOperations().delete("fil");
        }catch (Exception e){
            e.printStackTrace();
        }

        try{

            valueOperations.getOperations().delete("dash");
        }catch (Exception e){
            e.printStackTrace();
        }

        try{

            valueOperations.getOperations().delete("bnb");
        }catch (Exception e){
            e.printStackTrace();
        }

        try{

            valueOperations.getOperations().delete("sun");
        }catch (Exception e){
            e.printStackTrace();
        }

        MessageResult messageResult = MessageResult.success();

        return messageResult;
    }

    // https://qhq12ta.shop/market/binance/redis/getLatestQuotation?coin=BTC
    @RequestMapping("/binance/redis/getLatestQuotation")
    public MessageResult getLatestQuotation(@Param("coin") String coin) {
        ValueOperations valueOperations=redisTemplate.opsForValue();
        BIBCoin resultCoin = teachingScenarioService.readCoin(coin, valueOperations);


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(resultCoin);
        return messageResult;
    }


    //http://107.148.52.49:18472/files  play.fo
    // https://api.ucoin.site/market/binance/redis/getLatestQuotations
    //@RequestMapping("/binance/redis/getLatestQuotations")
    public MessageResult getLatestQuotations0() {
        List<BIBCoin> list = new ArrayList<>();
        list.clear();
        ValueOperations valueOperations=redisTemplate.opsForValue();
        try {
            BIBCoin btc = teachingScenarioService.applyCoinOverride("btc", (BIBCoin) valueOperations.get("btc"));//0
            if (btc!=null) {
                list.add(btc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin eth = teachingScenarioService.applyCoinOverride("eth", (BIBCoin) valueOperations.get("eth"));//1
            if (eth!=null) {
                list.add(eth);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin shib = teachingScenarioService.applyCoinOverride("shib", (BIBCoin) valueOperations.get("shib"));//2
            if (shib!=null) {
                list.add(shib);
            }else{
                shib=new BIBCoin();
                shib.setCurrencyName("SHIB");
                shib.setId(42L);
                shib.setClose(BigDecimal.valueOf(0.0000077d));
                shib.setHigh(BigDecimal.valueOf(0.00000780d));
                shib.setLow(BigDecimal.valueOf(0.00000750d));
                shib.setVolume(BigDecimal.valueOf(1829477578365L));
                list.add(shib);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin trx = teachingScenarioService.applyCoinOverride("trx", (BIBCoin) valueOperations.get("trx"));//3
            if (trx!=null) {
                list.add(trx);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin ltc = teachingScenarioService.applyCoinOverride("ltc", (BIBCoin) valueOperations.get("ltc"));//4
            if (ltc!=null) {
                list.add(ltc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin ada = teachingScenarioService.applyCoinOverride("ada", (BIBCoin) valueOperations.get("ada"));//5
            if (ada==null){
                ada=new BIBCoin();
                ada.setCurrencyName("ADA");
                ada.setId(46L);
            }
            list.add(ada);
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin doge = teachingScenarioService.applyCoinOverride("doge", (BIBCoin) valueOperations.get("doge"));//6
            if (doge==null){
                doge=new BIBCoin();
                doge.setId(47L);

                doge.setClose(BigDecimal.valueOf(0.06359d));
                doge.setHigh(BigDecimal.valueOf(0.06464d));
                doge.setLow(BigDecimal.valueOf(0.06248d));
                doge.setVolume(BigDecimal.valueOf(637791376L));

                doge.setCurrencyName("DOGE");
            }
            list.add(doge);
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin iota = teachingScenarioService.applyCoinOverride("iota", (BIBCoin) valueOperations.get("iota"));//7
            if (iota!=null){
                iota.setCurrencyName("IOTA");
                iota.setId(77L);
            }
            list.add(iota);
        }catch (Exception e){
            e.printStackTrace();
        }

        try {
            BIBCoin etc = teachingScenarioService.applyCoinOverride("etc", (BIBCoin) valueOperations.get("etc"));
            if (etc!=null) {
                list.add(etc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin sol = teachingScenarioService.applyCoinOverride("sol", (BIBCoin) valueOperations.get("sol"));
            if (sol!=null) {
                list.add(sol);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        try {
            BIBCoin eos = teachingScenarioService.applyCoinOverride("eos", (BIBCoin) valueOperations.get("eos"));
            if (eos!=null) {
                list.add(eos);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            BIBCoin fil = teachingScenarioService.applyCoinOverride("fil", (BIBCoin) valueOperations.get("fil"));
            if (fil!=null) {
                list.add(fil);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        try{
            BIBCoin dash=(BIBCoin) valueOperations.get("dash");
            if (dash!=null) {
                list.add(dash);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        try{
            BIBCoin bnb=(BIBCoin) valueOperations.get("bnb");
            if (bnb!=null) {
                list.add(bnb);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try{
            BIBCoin apt=(BIBCoin) valueOperations.get("apt");
            if (apt!=null) {
                list.add(apt);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        try{
            BIBCoin sun=(BIBCoin) valueOperations.get("sun");
            if (sun!=null) {
                list.add(sun);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        ////
        try{
            BIBCoin usdc=(BIBCoin) valueOperations.get("usdc");
            if (usdc!=null) {
                list.add(usdc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        try{
            BIBCoin avax=(BIBCoin) valueOperations.get("avax");
            if (avax!=null) {
                list.add(avax);
            }
        }catch (Exception e){
            e.printStackTrace();
        }



        try{
            BIBCoin blz=(BIBCoin) valueOperations.get("blz");
            if (blz!=null) {
                list.add(blz);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        try{
            BIBCoin xlm=(BIBCoin) valueOperations.get("xlm");
            if (xlm!=null) {
                list.add(xlm);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        try{
            BIBCoin xmr=(BIBCoin) valueOperations.get("xmr");
            if (xmr!=null) {
                list.add(xmr);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        try{
            BIBCoin tusdt=(BIBCoin) valueOperations.get("tusdt");
            if (tusdt!=null) {
                list.add(tusdt);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        try{
            BIBCoin hbar=(BIBCoin) valueOperations.get("hbar");
            if (hbar!=null) {
                list.add(hbar);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try{
            BIBCoin cvc=(BIBCoin) valueOperations.get("cvc");
            if (cvc!=null) {
                list.add(cvc);
            }
        }catch (Exception e){
            e.printStackTrace();
        }



        try{
            BIBCoin matic=(BIBCoin) valueOperations.get("matic");
            if (matic!=null) {
                list.add(matic);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try{
            BIBCoin mass=(BIBCoin) valueOperations.get("mass");
            if (mass!=null) {
                list.add(mass);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        try{
            BIBCoin icp=(BIBCoin) valueOperations.get("icp");
            if (icp!=null) {
                list.add(icp);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try{
            BIBCoin xrp=(BIBCoin) valueOperations.get("xrp");
            if (xrp!=null) {
                list.add(xrp);
            }
        }catch (Exception e){
            e.printStackTrace();
        }



        try{
            BIBCoin near=(BIBCoin) valueOperations.get("near");
            if (near!=null) {
                list.add(near);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        //
        //

        try{
            BIBCoin imx=(BIBCoin) valueOperations.get("imx");
            if (imx!=null) {
                list.add(imx);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        //

        try{
            BIBCoin atom=(BIBCoin) valueOperations.get("atom");
            if (atom!=null) {
                list.add(atom);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try{
            BIBCoin ldo=(BIBCoin) valueOperations.get("ldo");
            if (ldo!=null) {
                list.add(ldo);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try{
            BIBCoin yfi=(BIBCoin) valueOperations.get("yfi");
            if (yfi!=null) {
                list.add(yfi);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        try{
            BIBCoin link=(BIBCoin) valueOperations.get("link");
            if (link!=null) {
                list.add(link);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

//        try{
//            BIBCoin lpq=(BIBCoin) valueOperations.get("lpq");//平台币
//            if (lpq==null){
//                lpq.setCurrencyName("LPQ");
//                lpq.setClose(BigDecimal.valueOf(62.86d));
//                lpq.setId(92L);
//                lpq.setHigh(BigDecimal.valueOf(63.91d));
//                lpq.setLow(BigDecimal.valueOf(61.36d));
//                lpq.setVolume(BigDecimal.valueOf(463274.03d));
//            }
//            list.add(lpq);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
        //
        try{
            BIBCoin cct=(BIBCoin) valueOperations.get("cct");//平台币
            log.info("init.获取最新行情接口"+cct.getCurrencyName());
            if (cct==null){
                cct=new BIBCoin();
                cct.setCurrencyName("CCT");
                cct.setClose(BigDecimal.valueOf(62.86d));
                cct.setId(94L);
                cct.setHigh(BigDecimal.valueOf(63.91d));
                cct.setLow(BigDecimal.valueOf(61.36d));
                cct.setVolume(BigDecimal.valueOf(463274.03d));
            }
            list.add(cct);
        }catch (Exception e){
            e.printStackTrace();
        }




        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }

    @Autowired
    private CurrencyService currencyService;

    @Autowired
    private RedisTemplate redisTemplate;
    // https://hk-bicoglobal.shop/market/binance/redis/initKlineData
// http://192.168.1.100:6004/market/binance/redis/initKlineData
    @RequestMapping("/binance/redis/initKlineData")
    public MessageResult init() {
        List<Currencys> list = currencyService.findAll();
        List<BIBCoin> newList = new ArrayList<>();
        for (Currencys c : list) {
            BIBCoin po = new BIBCoin();
            po.setCurrencyName(c.getName());
            po.setLogo(c.getLogo());
            po.setId(c.getId());

            String clone_name=c.getCloneName();
            if (StringUtils.isNotEmpty(clone_name)){
                po.setCloneName(clone_name);
            }else{
                po.setCloneName("");
            }

            newList.add(po);

        }
        redisTemplate.opsForList().rightPushAll("hqList", newList);
        redisTemplate.opsForList().rightPushAll("reallyHqList", newList);

//        List<BIBCoin> tmpList=redisTemplate.opsForList().range("hqList",0,50);
//        for (BIBCoin c:tmpList){
//            System.out.println(c.getCurrencyName());
//        }
//        //
//        BIBCoin newCoin=null;
//        redisTemplate.opsForList().set("hqList",0,newCoin);


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(newList);
        return messageResult;
    }

}
