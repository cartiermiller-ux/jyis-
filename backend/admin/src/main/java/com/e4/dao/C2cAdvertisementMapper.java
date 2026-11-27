package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.C2cAdvertisement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface C2cAdvertisementMapper extends BaseMapper<C2cAdvertisement> {
    List<C2cAdvertisement> selectPage(@Param("pageNo") Integer pageNo,
                                      @Param("pageSize") Integer pageSize,
                                      @Param("direction") Integer direction,
                                      @Param("merchantName") String merchantName,
                                      @Param("id") Long id,
                                      @Param("currencyName") String currencyName,
    @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount(@Param("direction") Integer direction,
                        @Param("merchantName") String merchantName,
                        @Param("id") Long id,
                        @Param("currencyName") String currencyName
    );

    @Select("select count(1) as  cnt  from  c2c_advertisement  where uid= #{uid}")
    Integer selectCountByMerchantUid(@Param("uid") Long  uid);
}
