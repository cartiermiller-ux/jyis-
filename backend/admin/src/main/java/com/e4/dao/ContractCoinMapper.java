package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.C2cOrder;
import com.e4.entity.ContractCoin;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


public interface ContractCoinMapper extends BaseMapper<ContractCoin> {
    @Select("select *  from  contract_coin  where coin_symbol = #{symbol}")
    ContractCoin findBySymbol(@Param("symbol") String symbol);


    List<ContractCoin> selectPage(@Param("pageNo") Integer pageNo,
                              @Param("pageSize") Integer pageSize,
                              @Param("symbol") String symbol,



                              @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("symbol") String symbol);


}
