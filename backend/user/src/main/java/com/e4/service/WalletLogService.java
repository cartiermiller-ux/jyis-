package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.WalletLogMapper;
import com.e4.entity.WalletLog;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class WalletLogService extends ServiceImpl<WalletLogMapper, WalletLog> {
    @Resource
    private WalletLogMapper walletLogMapper;

    public List<WalletLog> findAll(Long uid,String businessType) {
        List<WalletLog> list = this.walletLogMapper.selectList(new LambdaQueryWrapper<WalletLog>().eq(WalletLog::getUserId, uid).eq(WalletLog::getBusinessType,businessType));
        return list;
    }
    public List<WalletLog> selectPage(Integer pageNo, Integer pageSize,
                                       Integer catId,Long uid
    ){

        return this.baseMapper.selectPage(pageNo,pageSize,catId,uid);
    }

    public Integer selectCount(Integer catId,Long uid){
        return this.baseMapper.selectCount(catId,uid);
    }


    //
    public List<WalletLog> selectOrderPage(Integer pageNo, Integer pageSize,
                                      Long uid
    ){

        return this.baseMapper.selectOrderPage(pageNo,pageSize,uid);
    }

    public Integer selectOrderCount(Long uid){
        return this.baseMapper.selectOrderCount(uid);
    }

}
