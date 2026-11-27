package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Member;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

public interface MemberMapper extends BaseMapper<Member> {

    @Update(value = "update t_member set today_profit = today_profit + #{ai} where id= #{uid} ")
    void updateMemberAi(@Param("uid")Long uid, @Param("ai") BigDecimal ai);


}
