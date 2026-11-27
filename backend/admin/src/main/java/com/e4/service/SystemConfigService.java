package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AdminAccessLogMapper;
import com.e4.dao.SystemConfigMapper;
import com.e4.entity.AdminAccessLog;
import com.e4.entity.SystemConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SystemConfigService extends ServiceImpl<SystemConfigMapper, SystemConfig> {
}
