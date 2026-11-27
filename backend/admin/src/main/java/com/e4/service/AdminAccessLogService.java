package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AdminAccessLogMapper;
import com.e4.entity.AdminAccessLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AdminAccessLogService extends ServiceImpl<AdminAccessLogMapper, AdminAccessLog> {
    public List<AdminAccessLog> selectPage(Integer pageNo, Integer pageSize, String param) {
        return this.baseMapper.selectPage(pageNo, pageSize, param, null);
    }

    public Integer selectCount(String param) {
        return this.baseMapper.selectCount(param);
    }
}
