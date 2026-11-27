package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.MemberWallet;
import com.e4.entity.MemberWalletFund;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface MemberWalletMapper extends BaseMapper<MemberWallet> {
    //币币钱包总量
    @Select(value="select a.balance,a.frozen_balance,a.coinname from member_wallet a where a.member_id = #{memberId} and a.balance>0 ")
    List<MemberWallet> getSpotWalletBalance(@Param("memberId") long memberId);


    @Select(value="select * from member_wallet a where 1=1 and a.member_id = #{memberId} and  a.coinname !='FUN'  and a.coinname !='CREAM'  and a.coinname !='LZBF' " +
            " and a.coinname !='MAX' and a.coinname !='CNY' and a.coinname !='WWZ' and a.coinname !='EUR' and a.coinname !='GBP'  and a.coinname !='INR'   " +

            "  and a.coinname !='ALCX'  and a.coinname !='DCR' and a.coinname !='DATA' and a.coinname !='AGLD' ")
    List<MemberWallet> getSpotWalletListV3(@Param("memberId") Long memberId);

    @Select(value="select * from member_wallet a where ( a.coinname=#{targetCoin} or a.coinname = 'USDT') and a.member_id = #{memberId} ")
    List<MemberWallet> getSpotWalletAssetsList(@Param("memberId") Long memberId,@Param("targetCoin")String targetCoin);



    @Update("update member_wallet wallet set wallet.balance = wallet.balance + #{amount} where wallet.id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);


    @Update("update member_wallet wallet set wallet.balance = wallet.balance - #{amount} where wallet.id = #{walletId} and wallet.balance >= #{amount}")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);


    @Select(value = "select  *  from  member_wallet m where m.member_id = #{memberId} and  m.coinname= #{coinname}")
    MemberWallet findOneByCoinNameAndMemberId(@Param("memberId") Long memberId, @Param("coinname")String coinname);





}
