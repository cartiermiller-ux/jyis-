package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.DepositCoin;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface DepositCoinMapper extends BaseMapper<DepositCoin> {
    @Select("select *  from  deposit_coin  where user_id = #{userId}  order by  id  desc")
    List<DepositCoin> finaAllByMemberId(@Param("userId") Long userId);
}
