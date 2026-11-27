package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.CopyTrader;
import com.e4.entity.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CopyTraderMapper extends BaseMapper<CopyTrader> {



    @Select("select  nickname,id,avatar,uid,earning_rate,win_rate,tran_count,income,total_rate  from  copy_trader where  status=1 and trader_category=0 limit 0,6")
    List<CopyTrader> getFutureTraderList();//查询6个合约交易员

    @Select("select  nickname,id,avatar,uid,earning_rate,win_rate,tran_count,income,total_rate  from  copy_trader where    status=1 and trader_category=1 limit 0,6")
    List<CopyTrader> getForexTraderList();//查询6个外汇交易员

    //
    List<CopyTrader> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize,
                                @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount();

    @Select("select  *  from  copy_trader where  uid= #{uid} limit 0,1")
    CopyTrader getTraderOne(Long uid);
}
