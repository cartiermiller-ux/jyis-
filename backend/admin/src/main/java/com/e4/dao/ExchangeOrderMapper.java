package com.e4.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.ExchangeOrder;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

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
}
