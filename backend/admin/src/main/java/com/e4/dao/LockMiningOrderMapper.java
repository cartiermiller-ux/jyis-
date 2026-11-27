package com.e4.dao;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Forex;
import com.e4.entity.LockMiningOrder;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
public interface LockMiningOrderMapper extends BaseMapper<LockMiningOrder> {
    @Update(value = "update lock_mining_order set status = #{status} where id= #{orderId} ")
    public void updateByStatus(@Param("status") Integer status, @Param("orderId") Long orderId);

    @Update(value = "update lock_mining_order set interest = #{interest} where id= #{orderId} ")
    void updateLockMiningOrderInterest(@Param("orderId")Long orderId,@Param("interest") BigDecimal interest);

    @Select("select *  from  lock_mining_order status = #{status}")
    List<LockMiningOrder> findAllByStatus(@Param("status") Integer status);

    @Select(value="select count(a.id) as orderCnt from lock_mining_order a where a.member_id = #{memberId}  and  status=0 ")
    Integer getOrderCount(@Param("memberId") Long memberId);

    @Select(value="select sum(a.interest) as allInterest from lock_mining_order a where a.member_id = #{memberId}  and  status=0 ")
    Double getAllInterest(@Param("memberId") Long memberId);

    @Select("select *  from  lock_mining_order")
    List<LockMiningOrder>findAll();

    @Select(value="select sum(a.money) as allmoney from lock_mining_order a where a.member_id = #{memberId}  and  status=0 ")
    Double getAllAiMoney(@Param("memberId") Long memberId);

    @Update(value = "update lock_mining_order set status = 7, completeAt= #{now} where id= #{orderId} ")
    void updateLockMiningOrder(@Param("orderId")Long orderId,@Param("now") long now);
    ///

    List<LockMiningOrder> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("account") String code,
                           @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("account") String code);

}
