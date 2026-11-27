package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.CurrencyMapper;
import com.e4.entity.Announcement;
import com.e4.entity.Currency;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CoinService extends ServiceImpl<CurrencyMapper, Currency> {
    public Currency findByUnit(@Param("name") String name){
        return this.baseMapper.findByUnit(name);
    }
    public List<Currency> findAll(){
        LambdaQueryWrapper<Currency> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Currency::getIsDisplay,1);
        return this.baseMapper.selectList(queryWrapper);
    }

    public List<Currency> findAll2(){
        return this.baseMapper.findAll();
    }
}
