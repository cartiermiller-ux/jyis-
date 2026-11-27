package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ExchangeCoin;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Singapore International Financial Research and Development Co., Ltd
 * @since 2024-10-09
 */
public interface ExchangeCoinMapper extends BaseMapper<ExchangeCoin> {
    IPage<ExchangeCoin> selectSpotCoinPage(IPage<ExchangeCoin> page,
                                             @Param("symbol") String symbol,
                                             @Param("status") Integer status
    );
}
