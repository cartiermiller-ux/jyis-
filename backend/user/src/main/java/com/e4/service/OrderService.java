package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.entity.Order;
import com.e4.dao.OrderMapper;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService extends ServiceImpl<OrderMapper, Order> {
    @Resource
    private OrderMapper orderMapper;

    public boolean  saveOrder(Order order){
        int r=this.orderMapper.insert(order);
        if (r>0){
            return true;
        }
        return false;
    }

    public List<Order> getOrderList(Integer status, Long memberId) {
//       QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
//       queryWrapper.eq("status", status);
//       queryWrapper.eq(Order::getMemberId, memberId);
        //
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        map.put("status", status);
        map.put("member_id", memberId);
        queryWrapper.allEq(map);
        return this.orderMapper.selectList(queryWrapper);
    }
}
