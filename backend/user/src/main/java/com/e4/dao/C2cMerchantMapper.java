package com.e4.dao;

import com.e4.entity.C2cMerchant;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface C2cMerchantMapper extends BaseMapper<C2cMerchant> {
    @Select("select *  from c2c_merchant where uid= #{uid}")
    C2cMerchant selectByUid(@Param("uid") Long uid);
}
