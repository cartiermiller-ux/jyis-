package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.Stock;

import java.util.Map;

public interface StockMapper extends BaseMapper<Stock> {
    IPage<Stock> selectPage(Map map);
}
