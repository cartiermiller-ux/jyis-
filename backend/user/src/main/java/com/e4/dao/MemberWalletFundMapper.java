package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWalletFund;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface MemberWalletFundMapper extends BaseMapper<MemberWalletFund> {
    //@Select(value="select * from member_wallet_fund a where a.coinname in ('BTC','ETH','USDT') and a.member_id = #{memberId} ")
    @Select(value="select * from member_wallet_fund a where  a.member_id = #{memberId}  and a.coinname!='AGLD'  and a.coinname!='CREAM'  ")
    List<MemberWalletFund> findAllByMemberIdAndCoinname(@Param("memberId") Long memberId);

    @Select(value = "select  *  from  member_wallet_fund m where m.member_id = #{memberId} and  m.coinname= #{coinname}")
    MemberWalletFund findByCoinNameAndMemberId(@Param("memberId") Long memberId,@Param("coinname")String coinname);

    @Update("update member_wallet_fund wallet set wallet.balance = wallet.balance - #{amount} where wallet.id = #{walletId} and wallet.balance >= #{amount}")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    //划转
    @Update(value = "update member_wallet_fund set balance = balance + #{amount} where id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);
}
