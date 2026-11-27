package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.dao.CurrencyMapper;
import com.e4.entity.Currencys;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyService {
    @Resource
    public CurrencyMapper currencyDao;
    public List<Currencys> findHomeAll(){
        LambdaQueryWrapper<Currencys> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Currencys::getDisplayHome,1);
        queryWrapper.orderByAsc(Currencys::getSort);
        return this.currencyDao.selectList(queryWrapper);
    }

    public List<Currencys> findAll(){
        LambdaQueryWrapper<Currencys> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Currencys::getIsDisplay,1);
        queryWrapper.orderByAsc(Currencys::getSort);
        return this.currencyDao.selectList(queryWrapper);
    }
    public List<Currencys> findAll2(){
        LambdaQueryWrapper<Currencys> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Currencys::getIsDisplay,1);
        queryWrapper.orderByAsc(Currencys::getSort);
        return this.currencyDao.selectList(queryWrapper);
    }

    public List<Currencys> findCurrenciesByDisplay_home(){


        return this.currencyDao.findCurrenciesByDisplay_home();
    }

    public Currencys findOne(Long id){
        return this.currencyDao.selectById(id);
    }
    public Currencys findByName(String name){
        return this.currencyDao.findByName(name);
    }


}
