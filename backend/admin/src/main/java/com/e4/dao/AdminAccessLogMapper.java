package com.e4.dao;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.AdminAccessLog;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AdminAccessLogMapper extends BaseMapper<AdminAccessLog> {
    List<AdminAccessLog> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("param") String param,
                               @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("param") String param);
}
