package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.SecondOrders;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

public interface SecondOrdersMapper extends BaseMapper<SecondOrders> {

    IPage<SecondOrders> selectPage(IPage<SecondOrders> page, Map<String,Object> params);


    @Select("update SecondOrder o set o.preProfitResult = :preProfitResult,o.endPrice = #{endPrice} where o.coinId = #{coinId}  ")
    void newPrice(@Param("preProfitResult") Integer preProfitResult, @Param("endPrice") BigDecimal endPrice, @Param("coinId") Long coinId);


    @Select("update SecondOrder o set o.profitResult = :profitResult,o.factProfits = :factProfits,o.updatedAt= :updatedAt,o.handledAt= #{updatedAt}  where o.id = #{orderId}  ")
    void updateOrder(@Param("orderId") Long orderId, @Param("profitResult") Integer profitResult, @Param("factProfits") BigDecimal factProfits, @Param("updatedAt") Date updatedAt);

    @Select(value = "select sum(a.fact_profits) as allmoney from second_orders a where a.member_id = #{memberId}  and  a.profit_result <> 0 ")
    BigDecimal getSecondProfitLost(@Param("memberId") Long memberId);

    @Select(value = "select sum(a.profit_and_loss) as allmoney from contract_order_entrust a where a.member_id = #{memberId}  ")
    BigDecimal getSwapProfitLost(@Param("memberId") Long memberId);
}
