package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.LeagalWalletMapper;
import com.e4.entity.LegalWallet;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Service
public class LegalWalletService extends ServiceImpl<LeagalWalletMapper, LegalWallet> {
    public LegalWallet findByCoin(@Param("coin") String  coin){
        return baseMapper.findByCoin(coin);
    }
}
