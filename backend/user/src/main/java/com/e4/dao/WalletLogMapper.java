package com.e4.dao;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.e4.entity.WalletLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface WalletLogMapper extends BaseMapper<WalletLog> {


    List<WalletLog> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("catId") Integer catId,@Param("uid") Long uid
    );

    Integer selectCount(@Param("catId") Integer catId,@Param("uid") Long uid);


    //
    List<WalletLog> selectOrderPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("uid") Long uid
    );

    Integer selectOrderCount(@Param("uid") Long uid);

}
