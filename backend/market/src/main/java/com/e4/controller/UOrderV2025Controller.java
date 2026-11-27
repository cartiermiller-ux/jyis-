package com.e4.controller;

import com.e4.utils.MessageResult;
import com.e4.vo.UOrderVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/v2/uorder")
public class UOrderV2025Controller {
    @Resource
    private RedisTemplate redisTemplate;

    @RequestMapping("delFromRedis")
    public MessageResult delFromRedis(@RequestBody UOrderVO vo){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        Long orderId= vo.getId();
        String uOrderKey="uorder"+orderId;
        log.info("从redis删除=>"+uOrderKey);

        try {
            redisTemplate.opsForList().remove("uOrderIds", 0, uOrderKey);//从列表删除
            valueOperations.getOperations().delete(orderId);//删除对象订单
        } catch (Exception e) {
            e.printStackTrace();
        }

        return MessageResult.success();
    }

    @RequestMapping("submit2Redis")
    public MessageResult submit2Redis(@RequestBody UOrderVO vo){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        Long orderId= vo.getId();
        String uOrderKey="uorder"+orderId;
        log.info("提交合约订单到redis=>"+uOrderKey);

        valueOperations.set(uOrderKey,vo);//订单关键信息放入redis

        redisTemplate.opsForList().rightPush("uOrderIds", uOrderKey);

        return MessageResult.success();
    }
}
