package com.e4.controller;

import com.e4.utils.MessageResult;
import com.e4.vo.ForexVO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
public class MarketHomeController {

    @ResponseBody
    @RequestMapping("/stock/getOneStockForex")
    public MessageResult getOneStockForex(HttpServletRequest request) {
        String code = request.getParameter("code");

        ValueOperations valueOperations = redisTemplate.opsForValue();

        ForexVO data = (ForexVO) valueOperations.get(code);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);
        return messageResult;
    }

    @Autowired
    private RedisTemplate redisTemplate;

    @ResponseBody
    @RequestMapping("/stock/getHomeStockForexList")
    public MessageResult getHomeStockForexList() {

        List<ForexVO> stockHqList = new ArrayList<>();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        ForexVO aapl = (ForexVO) valueOperations.get("GOLD");
        if (aapl != null) {
            stockHqList.add(aapl);
        }


        ForexVO googl = (ForexVO) valueOperations.get("GOOG.US");
        if (googl != null) {
            stockHqList.add(googl);
        }

        ForexVO tsla = (ForexVO) valueOperations.get("TSLA.US");
        if (tsla != null) {
            stockHqList.add(tsla);
        }

        ForexVO eurusd = (ForexVO) valueOperations.get("EURUSD");
        if (eurusd != null) {
            stockHqList.add(eurusd);
        }


        ForexVO usdchf = (ForexVO) valueOperations.get("EURCHF");
        if (usdchf != null) {
            stockHqList.add(usdchf);
        }

        ForexVO usdhkd = (ForexVO) valueOperations.get("AUDJPY");
        if (usdhkd != null) {
            stockHqList.add(usdhkd);
        }


        ForexVO usdsgd = (ForexVO) valueOperations.get("CADCHF");
        if (usdsgd != null) {
            stockHqList.add(usdsgd);
        }


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(stockHqList);
        return messageResult;
    }


}
