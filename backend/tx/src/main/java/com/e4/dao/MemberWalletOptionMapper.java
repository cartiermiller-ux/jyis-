package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberWalletOption;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface MemberWalletOptionMapper extends BaseMapper<MemberWalletOption> {
    @Select("select *  from  member_wallet_option where  coinname='USDT'  and member_id = #{memberId} ")
    MemberWalletOption findUSDTWalletByMemberId(@Param("memberId") Long memberId);
}
