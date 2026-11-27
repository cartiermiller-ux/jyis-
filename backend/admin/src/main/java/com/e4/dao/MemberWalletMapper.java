package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWallet;
import com.e4.entity.WalletLog;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface MemberWalletMapper extends BaseMapper<MemberWallet> {

    @Select("select *  from member_wallet where member_id=#{memberId}")
    List<MemberWallet> findAllByMemberId(Long memberId);


    List<MemberWallet> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("coinname") String coinname,@Param("memberId") Long memberId,
                               @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("coinname") String coinname,@Param("memberId") Long memberId);

    @Update("update member_wallet wallet set wallet.balance = wallet.balance + #{amount} where wallet.id = #{walletId}")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);


    @Update("update member_wallet wallet set wallet.balance = wallet.balance - #{amount} where wallet.id = #{walletId} and wallet.balance >= #{amount}")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    @Select(value = "select  *  from  member_wallet m where m.member_id = #{memberId} and  m.coinname= #{coinname}")
    MemberWallet findOneByCoinNameAndMemberId(@Param("memberId") Long memberId, @Param("coinname")String coinname);

    //币币钱包总量
    @Select(value="select a.balance,a.frozen_balance,a.coinname from member_wallet a where a.member_id = #{memberId} and a.balance>0 ")
    List<MemberWallet> getSpotWalletBalance(@Param("memberId") long memberId);

}
