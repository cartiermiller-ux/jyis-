package com.e4.controller;

import com.e4.utils.MessageResult;
import com.e4.vo.SecondOrderVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v2/second_contract")
public class SecondOrderV2025Controller {
    @Resource
    private RedisTemplate redisTemplate;

    @RequestMapping("submit2Redis")
    public MessageResult submit2Redis(@RequestBody SecondOrderVO vo){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        Long orderId= vo.getOrderId();

        valueOperations.set(orderId,vo);//订单关键信息放入redis

        redisTemplate.opsForList().rightPush("secondOrderIds", orderId);

        return MessageResult.success();
    }
}
