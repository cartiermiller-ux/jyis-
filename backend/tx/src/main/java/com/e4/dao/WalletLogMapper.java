package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.WalletLog;

import java.util.Map;

public interface WalletLogMapper extends BaseMapper<WalletLog> {
    IPage<WalletLog> selectPage(IPage<WalletLog> page,
                                Map<String,Object> params
    );
}
