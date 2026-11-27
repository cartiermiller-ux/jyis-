package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.C2cMerchantMapper;
import com.e4.entity.C2cMerchant;
import com.e4.entity.CopyTrader;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class C2cMerchantService extends ServiceImpl<C2cMerchantMapper, C2cMerchant> {
    public C2cMerchant selectByUid(Long uid){
        return baseMapper.selectByUid(uid);
    }

    public List<C2cMerchant> selectPageFn(@Param("trader_category")String trader_category,
                                         @Param("status") Integer status,
                                         Integer pageNo,
                                         Integer pageSize,
                                         String account){
        return this.baseMapper.selectPageFn(trader_category,status,pageNo,pageSize,account);
    }
    public Integer selectCountFn(@Param("trader_category")String trader_category,@Param("status") Integer status,String account){
        return this.baseMapper.selectCountFn(trader_category,status,account);
    }
}
