package com.e4.controller;

import com.e4.teach.TeachingScenarioService;

import com.e4.entity.Stock;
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

    @org.springframework.beans.factory.annotation.Autowired
    private TeachingScenarioService teachingScenarioService;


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
    @RequestMapping("/getGoldList")
    public MessageResult getGoldList() {
        List<ForexVO> stockHqList = new ArrayList<>();
        ValueOperations valueOperations = redisTemplate.opsForValue();

        ForexVO aapl = teachingScenarioService.applyForexOverride("GOLD", (ForexVO) valueOperations.get("GOLD"));
        if (aapl != null) {
            stockHqList.add(aapl);
        }
        ForexVO usoil = teachingScenarioService.applyForexOverride("USOIL", (ForexVO) valueOperations.get("USOIL"));
        if (usoil != null) {
            stockHqList.add(usoil);
        }
        ForexVO ngas = teachingScenarioService.applyForexOverride("NGAS", (ForexVO) valueOperations.get("NGAS"));
        if (ngas != null) {
            stockHqList.add(ngas);
        }
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(stockHqList);
        return messageResult;
    }

    @ResponseBody
    @RequestMapping("/getForexList")
    public MessageResult getForexList() {

        List<ForexVO> stockHqList = new ArrayList<>();
        ValueOperations valueOperations = redisTemplate.opsForValue();


        ForexVO googl = teachingScenarioService.applyForexOverride("USDCAD", (ForexVO) valueOperations.get("USDCAD"));
        if (googl != null) {
            stockHqList.add(googl);
        }

        ForexVO tsla = teachingScenarioService.applyForexOverride("AUDJPY", (ForexVO) valueOperations.get("AUDJPY"));
        if (tsla != null) {
            stockHqList.add(tsla);
        }

        ForexVO eurusd = teachingScenarioService.applyForexOverride("EURUSD", (ForexVO) valueOperations.get("EURUSD"));
        if (eurusd != null) {
            stockHqList.add(eurusd);
        }


        ForexVO usdchf = teachingScenarioService.applyForexOverride("EURCHF", (ForexVO) valueOperations.get("EURCHF"));
        if (usdchf != null) {
            stockHqList.add(usdchf);
        }

        ForexVO usdhkd = teachingScenarioService.applyForexOverride("EURAUD", (ForexVO) valueOperations.get("EURAUD"));
        if (usdhkd != null) {
            stockHqList.add(usdhkd);
        }


        ForexVO usdsgd = teachingScenarioService.applyForexOverride("CADCHF", (ForexVO) valueOperations.get("CADCHF"));
        if (usdsgd != null) {
            stockHqList.add(usdsgd);
        }


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(stockHqList);
        return messageResult;
    }


}
