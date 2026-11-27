package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Forex;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ForexMapper extends BaseMapper<Forex> {
    List<Forex> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("code") String code,
                            @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("code") String code);
}
