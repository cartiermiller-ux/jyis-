package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.C2cMerchant;
import com.e4.entity.CopyTrader;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface C2cMerchantMapper extends BaseMapper<C2cMerchant> {
    @Select("select *  from c2c_merchant where uid= #{uid}")
    C2cMerchant selectByUid(@Param("uid") Long uid);

    List<C2cMerchant> selectPageFn(@Param("trader_category")String trader_category,
                                  @Param("status") Integer status,
                                  @Param("pageNo")Integer pageNo,
                                  @Param("pageSize")Integer pageSize,
                                  @Param("account")String account
    );

    Integer selectCountFn(@Param("trader_category")String trader_category,@Param("status") Integer status,@Param("account")String account);
}
