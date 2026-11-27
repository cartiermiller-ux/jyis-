package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.CopyTraderMember;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CopyTraderMemberMapper extends BaseMapper<CopyTraderMember> {

    @Select("select count(1) cnt  from copy_trader_member  where  trader_id = #{traderId} and uid= #{uid} ")
    Integer hasFollow(@Param("uid")Long uid,@Param("traderId")Long traderId);

    //外汇
    @Select("select *  from copy_trader_member  where  trader_id = #{traderId} and category = 1")
    List<CopyTraderMember> findFollowerList(@Param("traderId") Long traderId);


    @Select("select *  from copy_trader_member  where  uid = #{uid}")
    List<CopyTraderMember> myFollowerList(@Param("uid") Long uid);
    //
    IPage<CopyTraderMember> followUserPage(IPage<CopyTraderMember> page,
                                               @Param("traderId") Long traderId



    );
}
