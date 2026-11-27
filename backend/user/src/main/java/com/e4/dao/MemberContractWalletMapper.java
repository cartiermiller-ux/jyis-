package com.e4.dao;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberContractWallet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface MemberContractWalletMapper extends BaseMapper<MemberContractWallet> {
    @Select(value = "select m.*  from  member_contract_wallet m where m.member_id = #{memberId} and  m.coinname='USDT' ")
    MemberContractWallet findUSDTWalletByMemberId(@Param("memberId") Long memberId);

    @Select(value="select * from member_contract_wallet a where a.coinname in ('BTC','ETH','USDT') and a.member_id = #{memberId} ")
    List<MemberContractWallet> getSwapWalletListV3(@Param("memberId") Long memberId);

    @Update("update member_contract_wallet wallet set wallet.coin_balance = wallet.coin_balance + #{amount} where wallet.id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    @Select(value = "select m.*  from  member_contract_wallet m where m.member_id = #{memberId} and  m.coinname= #{coinname}")
    MemberContractWallet findWalletByMemberIdV3(@Param("memberId") Long memberId,@Param("coinname")String coinname);

    @Update("update member_contract_wallet wallet set wallet.coin_balance = wallet.coin_balance - #{amount} where wallet.id = #{walletId} and wallet.coin_balance >= #{amount}")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);
}
