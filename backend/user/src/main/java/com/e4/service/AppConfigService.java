package com.e4.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.dao.AppConfigMapper;
import com.e4.entity.AppConfig;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class AppConfigService {
    @Resource
    private AppConfigMapper appConfigMapper;

    //======================================
    public AppConfig findOne(Long id){
        return this.appConfigMapper.selectById(id);
    }

    public int update(AppConfig po){
        return this.appConfigMapper.updateById(po);
    }
}
