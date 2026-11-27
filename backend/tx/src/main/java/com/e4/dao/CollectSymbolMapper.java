package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.CollectSymbol;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CollectSymbolMapper extends BaseMapper<CollectSymbol> {
    @Select("select *  from collect_symbol where member_id = #{memberId} and  symbol = #{symbol}")
    CollectSymbol findByMemberIdAndSymbol(Long memberId,String symbol);
    @Select("select *  from collect_symbol where member_id = #{memberId}")
    List<CollectSymbol> findAllByMemberId(Long memberId);
}
