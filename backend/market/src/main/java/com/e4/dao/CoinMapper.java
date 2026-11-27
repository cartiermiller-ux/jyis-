package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Coin;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface CoinMapper extends BaseMapper<Coin> {
    @Select("select *  from  coin where  name= #{name} ")
    Coin findByUnit(@Param("name") String name);
}
