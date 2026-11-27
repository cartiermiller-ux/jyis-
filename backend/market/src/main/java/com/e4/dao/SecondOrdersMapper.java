package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.Orders;
import com.e4.entity.SecondOrders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

/**
 * <p>
 * 创新订单 Mapper 接口
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2025-01-03
 */
@Mapper
public interface SecondOrdersMapper extends BaseMapper<SecondOrders> {

    @Update("update second_orders  set status =1,profit_result = #{profitResult},fact_profits = #{factProfits},updatetime= #{updatedAt},end_price= #{endPrice} where id = #{orderId}  ")
    void updateOrder(@Param("orderId")Long orderId, @Param("profitResult") Integer  profitResult, @Param("factProfits") BigDecimal factProfits, @Param("updatedAt") Long updatedAt,
                     @Param("endPrice") BigDecimal endPrice);

}
