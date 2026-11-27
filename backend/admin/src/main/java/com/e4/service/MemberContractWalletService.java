package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberContractWalletMapper;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.MemberWallet;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class MemberContractWalletService extends ServiceImpl<MemberContractWalletMapper, MemberContractWallet> {

    public BigDecimal getSwapWalletBalance(long memberId) {
        MemberContractWallet memberContractWallet = this.baseMapper.findUSDTWalletByMemberId(memberId);
        BigDecimal all = new BigDecimal(0);
        if (memberContractWallet!=null) {

            all = memberContractWallet.getCoinBalance();
        }

        return all;
    }

    public MemberContractWallet saveMemberContractWallet(MemberContractWallet memberContractWallet){
        int result=baseMapper.insert(memberContractWallet);
        if (result>0){
            Long id= memberContractWallet.getId();
            memberContractWallet.setId(id);
        }
        return memberContractWallet;

    }

    public MemberContractWallet findUSDTWalletByMemberId(Long memberId){
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id",memberId);

        return this.baseMapper.selectOne(wrapper);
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

    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;

    public List<MemberContractWallet> selectPage(Integer pageNo, Integer pageSize, String coinname, Long memberId){
        return this.memberContractWalletMapper.selectPage(pageNo,pageSize,coinname,memberId,null);
    }
    public Integer selectCount(@Param("coinname") String coinname, @Param("memberId") Long memberId){
        return this.memberContractWalletMapper.selectCount(coinname,memberId);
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

            this.memberContractWalletMapper.update(updateWrapper);
        }
    }
    public MemberContractWallet findByMemberIdAndContractCoin(Long memberId, String  coinname) {
        QueryWrapper<MemberContractWallet> wrapper = new QueryWrapper<>();

        wrapper.eq("member_id",memberId);
        wrapper.eq("coinname",coinname);
        return this.baseMapper.selectOne(wrapper);
    }
}
