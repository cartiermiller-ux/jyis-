package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.e4.dao.CurrencyMapper;
import com.e4.entity.Currency;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyService {
    @Resource
    public CurrencyMapper currencyDao;

    public String findLogoByUnit(String name){
         return this.currencyDao.findLogoByUnit(name);
    }


}
