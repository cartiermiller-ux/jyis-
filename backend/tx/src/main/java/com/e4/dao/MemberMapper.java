package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Member;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface MemberMapper extends BaseMapper<Member> {
    @Select("select *  from  t_member where  id = #{memberId} ")
    Member findOne(@Param("memberId") Long memberId);

    @Select(value = "select  control_val from t_member where id= #{uid} ")
    Integer getControlVal(@Param("uid") Long uid);

    @Select(value = "select  future_trader from t_member where id= #{uid} ")
    Integer isFutureTrader(@Param("uid") Long uid);

    @Select(value = "select  forex_trader from t_member where id= #{uid} ")
    Integer isForexTrader(@Param("uid") Long uid);

    @Select(value = "select  email from t_member where id= #{uid} ")
    String getAccount(@Param("uid") Long uid);
}
