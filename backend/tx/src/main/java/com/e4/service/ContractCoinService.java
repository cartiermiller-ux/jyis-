package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.dao.ContractCoinMapper;
import com.e4.entity.ContractCoin;

import jakarta.annotation.Resource;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractCoinService {


    @Resource
    private MongoTemplate mongoTemplate;

    @Resource
    ContractCoinMapper contractCoinMapper;


    //获取所有可显示币种
    public List<ContractCoin> findAllVisible() {

        QueryWrapper<ContractCoin> wrapper = new QueryWrapper<>();
        wrapper.select("id", "coin_symbol", "symbol");
        wrapper.eq("enable",1)
                .eq("visible",1)
                //.in("age",Arrays.asList(19,25,29))
                .orderByDesc("sort");

        List<ContractCoin> list = contractCoinMapper.selectList(wrapper);
        return list;


    }

    public ContractCoin findOne(Long id) {
        return contractCoinMapper.selectById(id);
    }


    public Integer save(ContractCoin contractCoin) {
        return contractCoinMapper.insert(contractCoin);
    }



    /**
     * 获取合约交易对，如果引入多类型合约，使用该函数的地方都需要更改为：findBySymbolAndCategory
     * @param symbol
     * @return
     */
    public ContractCoin findBySymbol(String symbol) {
        QueryWrapper<ContractCoin> wrapper = new QueryWrapper<>();
        //设置条件
        wrapper.eq("coin_symbol",symbol);

        ContractCoin coin = contractCoinMapper.selectOne(wrapper);
        return coin;
    }
}
