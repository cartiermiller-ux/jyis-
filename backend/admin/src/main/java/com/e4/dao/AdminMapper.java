package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AdminMapper extends BaseMapper<Admin> {
    List<Admin> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize,
                               @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount();
}
