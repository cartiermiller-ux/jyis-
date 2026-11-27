package com.e4.dao;

import com.e4.entity.MemberApplication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface MemberApplicationMapper extends BaseMapper<MemberApplication> {
    @Select("select * from  member_application  where member_id=#{memberId}")
    MemberApplication  getMemberApplicationByMemberId(@Param("memberId") Long memberId);

    @Select(value = "select count(1) from member_application where  id_card = #{idCard} and audit_status=0")
    int queryByIdCard(@Param("idCard") String idCard);
}
