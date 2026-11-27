package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.MemberWallet;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MemberContractWalletMapper extends BaseMapper<MemberContractWallet> {
    @Select("select * from  member_contract_wallet where  member_id = #{uid} ")
    List<MemberContractWallet> findAllByMemberId(@Param("uid") Long uid);

    List<MemberContractWallet> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("coinname") String coinname, @Param("memberId") Long memberId,
                                          @Param("ew") LambdaQueryWrapper queryWrapper
    );

    Integer selectCount(@Param("coinname") String coinname, @Param("memberId") Long memberId);

    @Select(value = "select m.*  from  member_contract_wallet m where m.member_id = #{memberId} and  m.coinname='USDT' ")
    MemberContractWallet findUSDTWalletByMemberId(@Param("memberId") Long memberId);
}
