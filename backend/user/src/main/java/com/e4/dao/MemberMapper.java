package com.e4.dao;

import com.e4.entity.Member;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface MemberMapper extends BaseMapper<Member> {

    @Update(value = "update t_member set today_profit = today_profit + #{ai} where id= #{uid} ")
    void updateMemberAi(@Param("uid")Long uid, @Param("ai") BigDecimal ai);

    @Select(value = "select  forex_trader from t_member where id= #{uid} ")
    Integer isForexTrader(@Param("uid") Long uid);

}
