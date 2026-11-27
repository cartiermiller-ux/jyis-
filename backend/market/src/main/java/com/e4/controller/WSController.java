package com.e4.controller;

import com.alibaba.fastjson.JSONObject;
import com.e4.connector.client.WebSocketStreamClient;
import com.e4.connector.client.impl.WebSocketStreamClientImpl;
import com.e4.entity.Currencys;
import com.e4.service.CurrencyService;
import com.e4.utils.MessageResult;
import com.e4.vo.BIBCoin;
import com.e4.ws.WebSocket2;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
public class WSController {
    @Resource
    private CurrencyService currencyService;
    @Resource
    private SimpMessagingTemplate messagingTemplate;


    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private WebSocket2 webSocket;

    //  http://127.0.0.1:6004/market/binance/kline2/startKline
    @RequestMapping("/binance/kline2/startKline")
    public MessageResult startKline() {
        WebSocketStreamClient client = new WebSocketStreamClientImpl();

        List<Currencys> coinList = currencyService.findAll();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        //////////以下是深度推送
        ArrayList<String> combinedStreams = new ArrayList();
        for (Currencys currency : coinList) {
            String coinName = currency.getName();
            coinName = coinName.toLowerCase();
            final String currencyName = coinName;
            combinedStreams.add(currencyName+"usdt@kline_1m");
            combinedStreams.add(currencyName+"usdt@depth20@100ms");
        }

        client.combineStreams(combinedStreams, ((event) -> {
            System.out.println(event);
        }));

//        client.combineStreams(combinedStreams, (stream) => {
//        if (stream.data.e) {
//            // 处理K线数据
//            if (stream.data.e === 'kline') {
//                console.log('Kline data:', stream.data);
//            }
//            // 处理深度数据
//            else if (stream.data.e === 'depthUpdate') {
//                console.log('Depth data:', stream.data);
//            }
//        }
//});


        return MessageResult.success();
    }
}
