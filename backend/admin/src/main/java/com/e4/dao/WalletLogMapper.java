package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.WalletLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WalletLogMapper extends BaseMapper<WalletLog> {
    List<WalletLog> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("account") String account,
                               @Param("memberId") Long memberId,
                               @Param("fromDate") String fromDate,@Param("endDate") String endDate,
                            @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("account") String account,@Param("memberId") Long memberId,@Param("fromDate") String fromDate,@Param("endDate") String endDate);
}
