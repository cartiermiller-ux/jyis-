package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AdminAccessLogMapper;
import com.e4.dao.CurrencyMapper;
import com.e4.entity.AdminAccessLog;
import com.e4.entity.Currencys;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminCurrencyService  extends ServiceImpl<CurrencyMapper, Currencys> {


    public List<Currencys> findAll(){
        LambdaQueryWrapper<Currencys> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Currencys::getIsDisplay,1);
        queryWrapper.orderByAsc(Currencys::getSort);
        return this.baseMapper.selectList(queryWrapper);
    }

    public List<Currencys> findCurrenciesByDisplay_home(){


        return this.baseMapper.findCurrenciesByDisplay_home();
    }

    public Currencys findOne(Long id){
        return this.baseMapper.selectById(id);
    }
    public Currencys findByName(String name){
        return this.baseMapper.findByName(name);
    }

    public List<Currencys> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("name") String name, @Param("id") Long id){
        return baseMapper.selectPage(pageNo,pageSize,name,id,null);
    }

    public Integer selectCount(@Param("name") String name, @Param("id") Long id){
        return baseMapper.selectCount(name,id);
    }


}
