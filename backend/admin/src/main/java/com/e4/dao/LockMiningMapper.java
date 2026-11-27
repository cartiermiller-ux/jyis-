package com.e4.dao;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.LockMining;
import com.e4.entity.LockMiningOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface LockMiningMapper extends BaseMapper<LockMining> {
    List<LockMining> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("title") String title,
                                     @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("title") String title);
}
