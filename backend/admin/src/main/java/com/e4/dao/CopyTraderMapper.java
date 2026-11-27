package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.CopyTrader;
import com.e4.entity.Member;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface CopyTraderMapper extends BaseMapper<CopyTrader> {

    @Select("select  nickname,id,avatar,uid  from  copy_trader where  trader_category=0 limit 0,6")
    List<Member> getFutureTraderList();//查询6个合约交易员

    @Select("select  nickname,id,avatar,uid  from  copy_trader where  trader_category=1 limit 0,6")
    List<Member> getForexTraderList();//查询6个外汇交易员

    //
    List<CopyTrader> selectPageFn(@Param("trader_category")String trader_category,
                                @Param("status") Integer status,
                                @Param("pageNo")Integer pageNo,
                                @Param("pageSize")Integer pageSize,
                                  @Param("account")String account
                                );

    Integer selectCountFn(@Param("trader_category")String trader_category,@Param("status") Integer status,@Param("account")String account);
}
