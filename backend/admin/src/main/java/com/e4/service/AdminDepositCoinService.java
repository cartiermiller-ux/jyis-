package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.DepositCoinMapper;
import com.e4.dto.DepositCoinPageQueryDTO;
import com.e4.entity.DepositCoin;

import io.lettuce.core.dynamic.annotation.Param;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminDepositCoinService extends ServiceImpl<DepositCoinMapper, DepositCoin> {
    public List<DepositCoin> finaAllByMemberId(@Param("userId") Long userId) {
        return baseMapper.finaAllByMemberId(userId);
    }

    public Page page(DepositCoinPageQueryDTO depositCoinPageQueryDTO) {
        Page<DepositCoin> page = Page.of(depositCoinPageQueryDTO.getPage(), depositCoinPageQueryDTO.getPageSize());
        //2.构造查询条件
        LambdaQueryWrapper<DepositCoin> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(depositCoinPageQueryDTO.getAccount())) {
            wrapper.like(DepositCoin::getTruename, depositCoinPageQueryDTO.getAccount());
        }
        if (StringUtils.isNotBlank(depositCoinPageQueryDTO.getOrderNo())) {
            wrapper.like(DepositCoin::getOrderNo, depositCoinPageQueryDTO.getOrderNo());
        }
        if (depositCoinPageQueryDTO.getStatus()!=null) {
            wrapper.eq(DepositCoin::getStatus, depositCoinPageQueryDTO.getStatus());
        }

        Page<DepositCoin> p = baseMapper.selectPage(page, wrapper);

        return p;


    }

    public Integer  auditRechargeRecord(Long uid,Integer status,String updatedAt,String memoStr){
        return this.baseMapper.auditRechargeRecord(status, updatedAt, memoStr,uid);
    }
}
