package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Currency;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CurrencyMapper extends BaseMapper<Currency> {
    @Select("select *  from  currency where  name= #{name}   limit 0,1")
    Currency findByUnit(@Param("name") String name);

    @Select("select logo  from  currency where  name= #{name}   limit 0,1")
    String findLogoByUnit(@Param("name") String name);

    @Select("select name  from  currency where  is_display=1  or  name='USDT' ")
    List<Currency> findAll();


}
