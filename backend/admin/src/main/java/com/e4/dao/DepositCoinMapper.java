package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.DepositCoin;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface DepositCoinMapper extends BaseMapper<DepositCoin> {
    @Select("select *  from  deposit_coin  where user_id = #{userId}  order by  id  desc")
    List<DepositCoin> finaAllByMemberId(@Param("userId") Long userId);

    @Update(value = "update deposit_coin set status = #{status}, updated_at = #{updatedAt},memo = #{memoStr} where id= #{orderId} ")
    Integer  auditRechargeRecord(@Param("status") Integer status,@Param("updatedAt") String updatedAt,@Param("memoStr") String memoStr,@Param("orderId")Long orderId);

}
