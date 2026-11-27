package com.e4.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberContractWalletMapper;
import com.e4.entity.MemberContractWallet;
import com.e4.utils.HttpClientUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Slf4j
public class MemberContractWalletService extends ServiceImpl<MemberContractWalletMapper, MemberContractWallet> {
    public MemberContractWallet findUSDTWalletByMemberId(Long memberId){
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id",memberId);

        return this.baseMapper.selectOne(wrapper);
    }
    /**
     * 增加余额
     * @param walletId
     * @param amount
     */
    public void increaseUsdtBalance(Long walletId, BigDecimal amount){
        LambdaUpdateWrapper<MemberContractWallet> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue()>0) {
            updateWrapper.eq(MemberContractWallet::getId, walletId) // 设置更新条件
                    .setSql("`coin_balance` = `coin_balance` + " + amount);

            this.baseMapper.update(updateWrapper);
        }
    }
    /**
     * 减少余额
     * @param walletId
     * @param amount
     */
    public void decreaseUsdtBalance(Long walletId, BigDecimal amount) {
        LambdaUpdateWrapper<MemberContractWallet> updateWrapper = new LambdaUpdateWrapper<>();
        if (amount.doubleValue()>0) {
            updateWrapper.eq(MemberContractWallet::getId, walletId) // 设置更新条件
                    .setSql("`coin_balance` = `coin_balance` - " + amount);
            this.baseMapper.update(updateWrapper);
        }
    }

    public MemberContractWallet getMemberContractWallet(Long memberId, String currencyName){
        LambdaQueryWrapper<MemberContractWallet> wrapper = new LambdaQueryWrapper<>();
        //支持链式写法
        wrapper.eq(MemberContractWallet::getMemberId, memberId).eq(MemberContractWallet::getCoinname,currencyName);
        List<MemberContractWallet> memberWalletFundList = baseMapper.selectList(wrapper);
        return memberWalletFundList.get(0);

    }

    public BigDecimal getSwapWalletBalance(long memberId) {
        MemberContractWallet memberContractWallet = this.baseMapper.findUSDTWalletByMemberId(memberId);
        BigDecimal all = new BigDecimal(0);
        if (memberContractWallet!=null) {

            all = memberContractWallet.getCoinBalance();
        }

        return all;
    }
}
