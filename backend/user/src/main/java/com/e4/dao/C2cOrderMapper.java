package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.e4.entity.C2cOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface C2cOrderMapper extends BaseMapper<C2cOrder> {
    List<C2cOrder> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("uid") Long uid,@Param("orderStatus") String orderStatus,@Param("direction") Integer direction,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("uid") Long uid,@Param("orderStatus") String orderStatus,@Param("direction") Integer direction);
}
