package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWalletFinancial;
import com.e4.entity.MemberWalletOption;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface MemberWalletOptionMapper extends BaseMapper<MemberWalletOption> {
    @Select("select *  from  member_wallet_option where  coinname= #{coinName}  and member_id = #{memberId} ")
    MemberWalletOption findUSDTWalletByMemberId(@Param("memberId") Long memberId,@Param("coinName") String coinName);


    @Select(value="select * from member_wallet_option a where a.coinname in ('BTC','ETH','USDT') and a.member_id = #{memberId} ")
    List<MemberWalletOption> getOptionWalletListV3(@Param("memberId") Long memberId);

    @Update("update member_wallet_option wallet set wallet.balance = wallet.balance + #{amount} where wallet.id = #{walletId} ")
    int increaseBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);

    @Update("update MemberWalletOption wallet set wallet.balance = wallet.balance - :amount where wallet.id = :walletId and wallet.balance >= :amount")
    int subtractBalanceV3(@Param("walletId") long walletId, @Param("amount") BigDecimal amount);
    //
    //
    List<MemberWalletOption> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("coinname") String coinname, @Param("memberId") Long memberId,
                                           @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("coinname") String coinname,@Param("memberId") Long memberId);
}
