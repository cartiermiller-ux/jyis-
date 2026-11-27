package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWallet;
import com.e4.entity.MemberWalletFund;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface MemberWalletFundMapper extends BaseMapper<MemberWalletFund> {
    @Select(value="select * from member_wallet_fund a where a.coinname in ('BTC','ETH','USDT') and a.member_id = #{memberId} ")
    List<MemberWalletFund> findAllByMemberIdAndCoinname(@Param("memberId") Long memberId);

    @Update("update member_wallet_fund wallet set wallet.balance = wallet.balance + #{amount} where wallet.id = #{walletId} ")
    int increaseBalance(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);



    List<MemberWalletFund> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("coinname") String coinname, @Param("memberId") Long memberId,
                                  @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("coinname") String coinname,@Param("memberId") Long memberId);


    @Select(value="select * from member_wallet_fund a where a.coinname= #{coinname} and a.member_id = #{memberId} ")
    MemberWalletFund findByCoinAndMemberId(@Param("coinname")String coinname,@Param("memberId") Long memberId);

    @Update("update member_wallet_fund wallet set wallet.balance = wallet.balance - #{amount} where wallet.id = #{walletId} and wallet.balance >= #{amount}")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    //划转
    @Update(value = "update member_wallet_fund set balance = balance + #{amount} where id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    @Select(value = "select  *  from  member_wallet_fund m where m.member_id = #{memberId} and  m.coinname= #{coinname}")
    MemberWalletFund findByCoinNameAndMemberId(@Param("memberId") Long memberId,@Param("coinname")String coinname);
}
