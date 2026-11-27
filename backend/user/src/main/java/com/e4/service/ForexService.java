package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.entity.Forex;
import com.e4.dao.ForexMapper;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ForexService extends ServiceImpl<ForexMapper, Forex> {
    @Resource
    private ForexMapper forexMapper;

    public Forex findByCode(String code) {
        QueryWrapper<Forex> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        map.put("code", code);

        queryWrapper.allEq(map);

        Forex forex = forexMapper.selectOne(queryWrapper);

        return forex;

    }

    public List<Forex> findAll() {
        QueryWrapper<Forex> queryWrapper = new QueryWrapper<>();

        List<Forex> list = forexMapper.selectList(queryWrapper);

        return list;

    }
}
