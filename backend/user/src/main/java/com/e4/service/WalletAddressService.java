package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.ConfigMapper;
import com.e4.dao.WalletAddressMapper;
import com.e4.entity.Config;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WalletAddress;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class WalletAddressService extends ServiceImpl<WalletAddressMapper, WalletAddress> {
    @Resource
    private WalletAddressMapper paymentMethodDao;

    public WalletAddress findOne(Long  id) {
        return this.paymentMethodDao.selectById(id);
    }


    public List<WalletAddress> findAll(Long uid, String coin) {
        LambdaUpdateWrapper<WalletAddress> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(WalletAddress::getUid, uid);

        if ("USDT".equals(coin)){
            wrapper.eq(WalletAddress::getCoin, "USDT");
        }
        if ("BTC".equals(coin)){
            wrapper.eq(WalletAddress::getCoin, "BTC");
        }
        if ("ETH".equals(coin)){
            wrapper.eq(WalletAddress::getCoin, "ETH");
        }
        return paymentMethodDao.selectList(wrapper);

    }
}
