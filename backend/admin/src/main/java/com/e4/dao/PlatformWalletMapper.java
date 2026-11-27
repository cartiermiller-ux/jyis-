package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.C2cAdvertisement;
import com.e4.entity.PlatformWallet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PlatformWalletMapper extends BaseMapper<PlatformWallet> {
    @Select("select * from  platform_wallet  where  chain_name = #{chainName}")
    PlatformWallet findByChainName(@Param("chainName") String  chainName);

    List<PlatformWallet> selectPage(@Param("pageNo") Integer pageNo,
                                      @Param("pageSize") Integer pageSize,
                                      @Param("ew") LambdaQueryWrapper queryWrapper
    );
    Integer selectCount();
}
