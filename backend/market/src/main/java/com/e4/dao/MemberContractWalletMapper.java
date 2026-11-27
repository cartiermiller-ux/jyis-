package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.MemberContractWallet;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MemberContractWalletMapper extends BaseMapper<MemberContractWallet> {
    @Select("select * from  member_contract_wallet where  member_id = #{uid} ")
  List<MemberContractWallet> findAllByMemberId(@Param("uid") Long uid);
}
