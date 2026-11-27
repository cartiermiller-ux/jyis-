package com.e4.controller;

import com.e4.utils.MessageResult;
import com.e4.vo.BIBCoin;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Slf4j
@RestController()
public class TradeConvertController {
    @Resource
    private RedisTemplate redisTemplate;

    @RequestMapping("/convert/getPrice")
    public MessageResult findKlineByTimeRange(@RequestParam("fromUnit") String fromUnit, @RequestParam("toUnit") String toUnit) {
        fromUnit = fromUnit.toLowerCase();
        toUnit = toUnit.toLowerCase();
        BigDecimal fromPrice;
        BigDecimal toPrice;
        ValueOperations valueOperations = redisTemplate.opsForValue();

        log.info("fromUnit==>"+fromUnit+" toUnit=>"+toUnit);

        if (!"usdt".equals(fromUnit)) {
            BIBCoin fromCoin = (BIBCoin) valueOperations.get(fromUnit);
            fromPrice = fromCoin.getClose();
        }else{
            fromPrice=new BigDecimal(1);
        }

        if (!"usdt".equals(toUnit)) {
            BIBCoin toCoin = (BIBCoin) valueOperations.get(toUnit);
            toPrice = toCoin.getClose();
        }else{
            toPrice=new BigDecimal(1);
        }


        BigDecimal data = fromPrice.divide(toPrice, 8, RoundingMode.UP);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(""+data);

        return messageResult;
    }
}
