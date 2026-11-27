package com.e4.service;

import com.e4.entity.C2cMerchant;
import com.e4.dao.C2cMerchantMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Service
public class C2cMerchantService extends ServiceImpl<C2cMerchantMapper, C2cMerchant> {
    public C2cMerchant selectByUid(Long uid){
        return baseMapper.selectByUid(uid);
    }
}
