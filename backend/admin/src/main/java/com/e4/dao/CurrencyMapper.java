package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Currencys;
import com.e4.entity.MemberApplication;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CurrencyMapper extends BaseMapper<Currencys> {
    @Select("select  *  from currency  where  name= #{name}")
    Currencys findByName(@Param("name") String name);

    @Select("select  *  from currency  where  display_home=1 ")
    List<Currencys> findCurrenciesByDisplay_home();

    List<Currencys> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("name") String name, @Param("id") Long id,
                                       @Param("ew") LambdaQueryWrapper queryWrapper);
    Integer selectCount(@Param("name") String name, @Param("id") Long id);
}
