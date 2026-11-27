package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberLoginLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MemberLoginLogMapper extends BaseMapper<MemberLoginLog> {
    List<MemberLoginLog> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("account") String account,
                            @Param("uid") Long uid,
                            @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("account") String account,@Param("uid") Long uid);
}
