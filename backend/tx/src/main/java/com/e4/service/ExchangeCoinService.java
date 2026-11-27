package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.dao.ExchangeCoinMapper;
import com.e4.entity.ExchangeCoin;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public ExchangeCoin findBySymbol(String symbol){
      LambdaQueryWrapper<ExchangeCoin> queryWrapper = new LambdaQueryWrapper<>();
      queryWrapper.eq(ExchangeCoin::getSymbol,symbol);
      return exchangeCoinMapper.selectOne(queryWrapper);
    }
    public List<ExchangeCoin> findAll(){
        LambdaQueryWrapper<ExchangeCoin> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByAsc(ExchangeCoin::getSort);
        return exchangeCoinMapper.selectList(queryWrapper);
    }
}
