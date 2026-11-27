package com.e4.service;

import com.e4.entity.PlatformWallet;
import com.e4.dao.PlatformWalletMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatformWalletService extends ServiceImpl<PlatformWalletMapper, PlatformWallet> {
    public PlatformWallet findByChainName(String chainName) {
        return this.baseMapper.findByChainName(chainName);
    }
    public List<PlatformWallet> findAll(){
        return this.baseMapper.findAll();
    }
}
