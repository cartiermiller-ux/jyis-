package com.e4.dao;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.AppConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AppConfigMapper extends BaseMapper<AppConfig> {
    List<AppConfig> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("remark") String remark,
                           @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("remark") String remark);
}
