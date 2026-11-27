package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AdminLoginLogMapper;
import com.e4.entity.AdminLoginLog;
import org.springframework.stereotype.Service;


@Service
public class AdminLoginLogService extends ServiceImpl<AdminLoginLogMapper, AdminLoginLog> {
    public void insert(AdminLoginLog log){
        this.baseMapper.insert(log);
    }


}
