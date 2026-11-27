package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface MemberMapper extends BaseMapper<Member> {
    List<Member> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("email") String email,
                            @Param("memberType") String memberType,
                            @Param("ew")LambdaQueryWrapper queryWrapper
                            );
    Integer selectCount(@Param("email") String email,@Param("memberType") String memberType);

    @Select(value = "select  email from t_member where id= #{uid} ")
    String getAccount(@Param("uid") Long uid);

    @Select(value = "select  id,email from t_member")
    List<Member> findAll();

}
