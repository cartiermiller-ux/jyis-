package com.e4.service;

import com.e4.dao.LockMiningMapper;
import com.e4.dao.LockMiningOrderMapper;
import com.e4.entity.Forex;
import com.e4.entity.LockMining;
import com.e4.entity.LockMiningOrder;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class LockMiningService {
    @Resource
    private LockMiningMapper lockMiningMapper;
    @Resource
    private LockMiningOrderMapper lockMiningOrderMapper;

    public List<LockMiningOrder> selectOrderPage(Integer pageNo, Integer pageSize, String code) {
        return this.lockMiningOrderMapper.selectPage(pageNo,pageSize,code,null);
    }
    public Integer selectOrderCount(String code){
        return this.lockMiningOrderMapper.selectCount(code);
    }
    ///
    ///
    public int updateProduct(LockMining po){
        return lockMiningMapper.updateById(po);
    }
    public List<LockMining> selectProductPage(Integer pageNo, Integer pageSize, String code) {
        return this.lockMiningMapper.selectPage(pageNo,pageSize,code,null);
    }
    public Integer selectProductCount(String code){
        return this.lockMiningMapper.selectCount(code);
    }
}
