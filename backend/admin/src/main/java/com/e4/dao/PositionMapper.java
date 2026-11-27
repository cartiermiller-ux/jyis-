package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Position;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PositionMapper extends BaseMapper<Position> {
    List<Position> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("login") String login,@Param("winLose")String winLose,
                                    @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("login") String login,@Param("winLose")String winLose);
}
