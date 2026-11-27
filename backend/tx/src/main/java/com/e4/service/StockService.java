package com.e4.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.dao.StockMapper;

import com.e4.entity.Stock;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StockService {
    @Resource
    private StockMapper stockDao;

    public List<Stock>  findAllByIsForex(Integer isForex){
        QueryWrapper<Stock> queryWrapper = new QueryWrapper<>();
        return  stockDao.selectList(queryWrapper);
    }


    ////admin
    public IPage<Stock> findAll(Map map) {
        return stockDao.selectPage(map);
    }

    public Stock findOne(String code) {
        QueryWrapper<Stock> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        map.put("code", code);
        queryWrapper.allEq(map);
        return this.stockDao.selectOne(queryWrapper);
    }
    public int deleteByCode(String code){
        QueryWrapper<Stock> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        map.put("code", code);
        queryWrapper.allEq(map);
        return this.stockDao.delete(queryWrapper);
    }

}
