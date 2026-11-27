package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.ContractCoin;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;


public interface ContractCoinMapper extends BaseMapper<ContractCoin> {
    @Select("select *  from  contract_coin  where coin_symbol = #{symbol}")
    ContractCoin findBySymbol(@Param("symbol") String symbol);
}
