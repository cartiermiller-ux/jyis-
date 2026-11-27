package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.MemberLoginLogMapper;
import com.e4.entity.MemberLoginLog;
import org.springframework.stereotype.Service;

@Service
public class MemberLoginLogService extends ServiceImpl<MemberLoginLogMapper, MemberLoginLog> {
    public void insert(MemberLoginLog log){
        this.baseMapper.insert(log);
    }
}
