package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WithdrawRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WithdrawRecordMapper extends BaseMapper<WithdrawRecord> {
    List<WithdrawRecord> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("account") String account, @Param("memberId") Long memberId,
                                      @Param("orderNo")String orderNo,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("account") String account,@Param("memberId") Long memberId,@Param("orderNo")String orderNo);

}
