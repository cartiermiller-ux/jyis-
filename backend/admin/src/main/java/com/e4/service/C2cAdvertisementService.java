package com.e4.service;

import com.e4.dao.C2cAdvertisementMapper;
import com.e4.entity.C2cAdvertisement;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class C2cAdvertisementService {
    @Resource
    private C2cAdvertisementMapper baseMapper;

    public Integer selectCountByMerchantUid(Long  uid){
          return baseMapper.selectCountByMerchantUid(uid);
    }
    public List<C2cAdvertisement> selectPage(@Param("pageNo") Integer pageNo,
                                             @Param("pageSize") Integer pageSize,
                                             @Param("direction") Integer direction,
                                             @Param("merchantName") String merchantName,
                                             @Param("id") Long id,
                                             @Param("currencyName") String currencyName
    ){
        List list= this.baseMapper.selectPage(pageNo,pageSize,direction,merchantName,id,currencyName,null);
        return list;
    }
    public Integer selectCount(@Param("direction") Integer direction,
                               @Param("merchantName") String merchantName,
                               @Param("id") Long id,
                               @Param("currencyName") String currencyName){
        Integer count= this.baseMapper.selectCount(direction,merchantName,id,currencyName);
        return count;
    }
}
