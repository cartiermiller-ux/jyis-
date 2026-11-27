package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.BankcardMapper;
import com.e4.entity.Bankcard;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Service
public class BankcardService extends ServiceImpl<BankcardMapper, Bankcard> {
    public Bankcard getBankcardByUid(@Param("uid") Long  uid){
        return baseMapper.getBankcardByUid(uid);
    }
    public Bankcard getBankcardByUid(@Param("uid") Long  uid,@Param("legal") String legal){
        return baseMapper.getBankcardByUid(uid,legal);
    }
}
