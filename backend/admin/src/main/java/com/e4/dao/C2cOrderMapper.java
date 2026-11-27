package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.C2cOrder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface C2cOrderMapper extends BaseMapper<C2cOrder> {
    //从交易员广告-》订单
    List<C2cOrder> selectByAdvPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("uid") Long uid,@Param("orderStatus") String orderStatus,@Param("advId") Long advId,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectByAdvCount(@Param("uid") Long uid,@Param("orderStatus") String orderStatus,@Param("advId") Long advId);

    //用户订单
    List<C2cOrder> selectPage(@Param("pageNo") Integer pageNo,
                              @Param("pageSize") Integer pageSize,
                              @Param("orderNo") String orderNo,
                              @Param("account") String account,
                              @Param("orderStatus") String orderStatus,
                              @Param("direction") Integer direction,


                              @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("orderNo") String orderNo,@Param("account") String account,@Param("orderStatus") String orderStatus,@Param("direction") Integer direction);
}
