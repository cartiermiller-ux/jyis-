package com.e4.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.AppConfig;


import java.util.Map;

public interface AppConfigMapper extends BaseMapper<AppConfig> {
    IPage<AppConfig> selectPage(IPage<AppConfig> page,
                                           Map<String,Object> params
    );
}
