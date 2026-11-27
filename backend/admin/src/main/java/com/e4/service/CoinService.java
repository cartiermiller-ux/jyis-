package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.CoinMapper;
import com.e4.entity.Coin;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CoinService extends ServiceImpl<CoinMapper, Coin> {
    public Coin findByUnit(@Param("name") String name){
        return this.baseMapper.findByUnit(name);
    }
}
