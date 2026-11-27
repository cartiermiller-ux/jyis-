package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.WalletLogMapper;
import com.e4.entity.WalletLog;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminWalletLogService extends ServiceImpl<WalletLogMapper, WalletLog> {
    public List<WalletLog> selectPage(Integer pageNo, Integer pageSize, String account,Long memberId,String fromDate,String endDate) {
        return this.baseMapper.selectPage(pageNo,pageSize,account,memberId,fromDate,endDate,null);
    }
    public Integer selectCount(String account,Long memberId,String fromDate,String endDate){
        return this.baseMapper.selectCount(account,memberId,fromDate,endDate);
    }
}
