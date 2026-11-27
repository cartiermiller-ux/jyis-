package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberApplication;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MemberApplicationMapper extends BaseMapper<MemberApplication> {
    @Select("select * from  member_application  where member_id=#{memberId}")
    MemberApplication  getMemberApplicationByMemberId(@Param("memberId") Long memberId);

    @Select(value = "select count(1) from member_application where  id_card = #{idCard} and audit_status=0")
    int queryByIdCard(@Param("idCard") String idCard);

    List<MemberApplication> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("account") String account, @Param("memberId") Long memberId,@Param("cardNo")String cardNo,
                                       @Param("ew") LambdaQueryWrapper queryWrapper);
    Integer selectCount(@Param("account") String account, @Param("memberId") Long memberId,@Param("cardNo")String cardNo);
}
