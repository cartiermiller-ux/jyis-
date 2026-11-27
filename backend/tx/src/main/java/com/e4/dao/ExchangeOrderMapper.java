package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.ExchangeOrder;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
public interface ExchangeOrderMapper extends BaseMapper<ExchangeOrder> {
    IPage<ExchangeOrder> selectSpotOrderPage(IPage<ContractOrderEntrust> page,
                                             @Param("memberId") Long memberId,
                                             @Param("symbol") String symbol,
                                             @Param("direction") Integer direction,
                                             @Param("type") Integer type,
                                             @Param("status") Integer status,
                                             @Param("account")String account
    );

    @Select("select *  from   exchange_order  where member_id = #{memberId}  and  coin_symbol = #{symbol} and status =0  order  by  create_date  desc")
    List<ExchangeOrder>  spotTrustList(@Param("memberId") Long memberId, @Param("symbol") String symbol);

    @Select("select *  from   exchange_order  where member_id = #{memberId}  and  coin_symbol = #{symbol} and ( status =1  or status =2 )  order  by  create_date  desc")
    List<ExchangeOrder>  spotHistoryTrustList(@Param("memberId") Long memberId, @Param("symbol") String symbol);


}
