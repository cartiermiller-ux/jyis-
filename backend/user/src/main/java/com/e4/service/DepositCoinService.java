package com.e4.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AnnouncementMapper;
import com.e4.dao.DepositCoinMapper;
import com.e4.entity.Announcement;
import com.e4.entity.DepositCoin;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepositCoinService extends ServiceImpl<DepositCoinMapper, DepositCoin> {
    public List<DepositCoin> finaAllByMemberId(@Param("userId") Long userId){
        return baseMapper.finaAllByMemberId(userId);
    }
}
