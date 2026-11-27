package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.dao.ExchangeCoinMapper;
import com.e4.entity.ExchangeCoin;
import com.e4.entity.Member;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class ExchangeCoinService {
    @Resource
    private ExchangeCoinMapper exchangeCoinMapper;
    public IPage<ExchangeCoin> selectSpotCoinPage(IPage<ExchangeCoin> page,
                                                  String symbol,
                                                  Integer status
    ){
        return exchangeCoinMapper.selectSpotCoinPage(page,symbol,status);
    }

    public int updateSymbol(ExchangeCoin exchangeCoin){
        return exchangeCoinMapper.updateById(exchangeCoin);
    }
    public int saveSymbol(ExchangeCoin exchangeCoin){
        return exchangeCoinMapper.insert(exchangeCoin);
    }

    public boolean selectBysymbol(String symbol){
        ExchangeCoin member = exchangeCoinMapper.selectBysymbol(symbol);
        if (member!=null){
            return true;
        }
        return false;
    }
}
