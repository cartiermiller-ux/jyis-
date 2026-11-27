package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Coin;
import com.e4.entity.Currencys;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface CurrencyMapper extends BaseMapper<Currencys> {
    @Select("select *  from  currency where  name= #{name} ")
    Currencys findByUnit(@Param("name") String name);
}
