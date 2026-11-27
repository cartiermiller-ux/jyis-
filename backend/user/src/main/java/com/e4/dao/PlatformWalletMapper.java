package com.e4.dao;

import com.e4.entity.PlatformWallet;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.catalina.LifecycleState;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PlatformWalletMapper extends BaseMapper<PlatformWallet> {
    @Select("select * from  platform_wallet  where  name = #{chainName}")
    PlatformWallet findByChainName(@Param("chainName") String  chainName);

    @Select("select *  from  platform_wallet  where  status = 1 ")
    List<PlatformWallet>  findAll();
}
