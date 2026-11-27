package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberWalletMapper;
import com.e4.entity.MemberWallet;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
public class MemberWalletService extends ServiceImpl<MemberWalletMapper, MemberWallet>{
    public MemberWallet findOneByCoinNameAndMemberId(String coinname,Long memberId){
        return baseMapper.findOneByCoinNameAndMemberId(memberId,coinname);
    }


    public int subtractBalanceV3(long walletId, BigDecimal amount){
        return baseMapper.subtractBalanceV3(walletId,amount);
    }
    public int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount){
        return baseMapper.increaseBalanceV3(walletId,amount);
    }

}
