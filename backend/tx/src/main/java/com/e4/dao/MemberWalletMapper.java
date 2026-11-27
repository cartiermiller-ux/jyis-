package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWallet;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

public interface MemberWalletMapper extends BaseMapper<MemberWallet> {
    @Select(value = "select  *  from  member_wallet m where m.member_id = #{memberId} and  m.coinname= #{coinname}")
    MemberWallet findOneByCoinNameAndMemberId(@Param("memberId") Long memberId, @Param("coinname")String coinname);

    @Update("update member_wallet wallet set wallet.balance = wallet.balance - #{amount} where wallet.id = #{walletId} and wallet.balance >= #{amount}")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    @Update("update member_wallet wallet set wallet.balance = wallet.balance + #{amount} where wallet.id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);
}
