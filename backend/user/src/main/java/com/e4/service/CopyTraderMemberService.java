package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.CopyTraderMemberMapper;
import com.e4.dao.MemberContractWalletMapper;
import com.e4.entity.CopyTraderMember;
import com.e4.entity.MemberContractWallet;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CopyTraderMemberService extends ServiceImpl<CopyTraderMemberMapper, CopyTraderMember> {
    public List<CopyTraderMember> myFollowerList(@Param("uid") Long uid){
        return baseMapper.myFollowerList(uid);
    }



    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;
    public List<CopyTraderMember> findFollowerList(Long  traderId){
       return baseMapper.findFollowerList(traderId);
    }

    public Integer hasFollow(Long uid,Long traderId){
         return this.baseMapper.hasFollow(uid,traderId);
    }
    @Transactional
    public Integer saveFollowers(CopyTraderMember po, MemberContractWallet memberContractWallet) {
        Integer result = this.baseMapper.insert(po);
        //1.如果是智能跟单 需要读取系统配置的最低金额
        LambdaUpdateWrapper<MemberContractWallet> wrapper = new LambdaUpdateWrapper<>();
        BigDecimal allInvestAmount = po.getAllInvestAmount();
        wrapper.eq(MemberContractWallet::getId, memberContractWallet.getId()) // 设置更新条件
                .setSql("`coin_balance` = `coin_balance` - " + allInvestAmount);
        // 执行更新操作
        result = memberContractWalletMapper.update(wrapper);
        return result;


    }
    //扣除单次跟单金额
    public void decreaseUsdtBalance(Long copyTraderId, BigDecimal amount) {
        LambdaUpdateWrapper<CopyTraderMember> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue()>0) {
            updateWrapper.eq(CopyTraderMember::getId, copyTraderId) // 设置更新条件
                    .setSql("`balance` = `balance` - " + amount);
            this.baseMapper.update(updateWrapper);
        }
    }
}
