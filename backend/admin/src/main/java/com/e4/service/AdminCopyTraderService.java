package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.CopyTraderMapper;
import com.e4.dao.CopyTraderMemberMapper;
import com.e4.entity.CopyTrader;
import com.e4.entity.CopyTraderMember;
import com.e4.entity.Member;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class AdminCopyTraderService extends ServiceImpl<CopyTraderMapper, CopyTrader> {
    @Resource
    private CopyTraderMemberMapper copyTraderMemberMapper;
    public Long getFollowersCount(@Param("traderId") Long traderId) {
        LambdaQueryWrapper<CopyTraderMember> lambdaQuery = new LambdaQueryWrapper<>();
        lambdaQuery.eq(CopyTraderMember::getTraderId, traderId); // 使用Lambda表达式构建查询条件

        return copyTraderMemberMapper.selectCount(lambdaQuery);
    }
    //查询6个合约交易员
    public List<Member> getFutureTraderList()
    {
        List<Member>  list= this.baseMapper.getFutureTraderList();

        return list;
    }

    //查询6个外汇交易员
    public List<Member> getForexTraderList()
    {
        List<Member>  list= this.baseMapper.getForexTraderList();

        return list;
    }
    //
    public List<CopyTrader> selectPageFn(@Param("trader_category")String trader_category,
                                         @Param("status") Integer status,
                                         Integer pageNo,
                                         Integer pageSize,
                                         String account){
        return this.baseMapper.selectPageFn(trader_category,status,pageNo,pageSize,account);
    }
    public Integer selectCountFn(@Param("trader_category")String trader_category,@Param("status") Integer status,String account){
        return this.baseMapper.selectCountFn(trader_category,status,account);
    }
}
