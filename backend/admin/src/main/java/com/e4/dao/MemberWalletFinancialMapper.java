package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWalletFinancial;
import com.e4.entity.MemberWalletFund;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface MemberWalletFinancialMapper extends BaseMapper<MemberWalletFinancial> {
    @Select(value="select * from member_wallet_financial a where a.coinname in ('BTC','ETH','USDT') and a.member_id = #{memberId} ")
    List<MemberWalletFinancial> findAllByMemberIdAndCoinname(@Param("memberId") Long memberId);

    @Select(value="select * from member_wallet_financial a where 1=1 and a.member_id = #{memberId} ")
    List<MemberWalletFinancial> getFinancialWalletListV3(@Param("memberId") Long memberId);

    @Update("update member_wallet_financial wallet set wallet.balance = wallet.balance + #{amount} where wallet.id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);


    @Select(value="select * from member_wallet_financial a where a.coinname = #{coinUnit} and a.member_id = #{memberId} ")
    MemberWalletFinancial findByCoinUnitAndMemberId(String coinUnit, Long memberId);

    @Update("update member_wallet_financial wallet set wallet.balance = wallet.balance - #{amount} where wallet.id = #{walletId} and wallet.balance >= #{amount} ")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);
    //
    List<MemberWalletFinancial> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("coinname") String coinname, @Param("memberId") Long memberId,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("coinname") String coinname,@Param("memberId") Long memberId);


}
