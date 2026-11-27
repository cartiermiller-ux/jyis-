package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.UserBalance;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

/**
 * <p>
 * 用户余额表 Mapper 接口
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2025-01-03
 */
@Mapper
public interface UserBalanceMapper extends BaseMapper<UserBalance> {
    @Select("select  *  from user_balance  where user_id = #{uid} ")
    UserBalance findUSDTByMemberId(@Param("uid") Long uid);

    @Update("update user_balance set contract = contract + #{amount},contract_freeze=0 where id = #{walletId}")
    int increaseBalance(@Param("walletId") long walletId, @Param("amount") BigDecimal amount,@Param("bond")BigDecimal bond);

}
