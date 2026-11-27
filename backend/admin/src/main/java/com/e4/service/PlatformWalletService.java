package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.PlatformWalletMapper;
import com.e4.entity.PlatformWallet;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlatformWalletService extends ServiceImpl<PlatformWalletMapper, PlatformWallet> {

    public List<PlatformWallet> selectPage(@Param("pageNo") Integer pageNo,
                                    @Param("pageSize") Integer pageSize,
                                    @Param("ew") LambdaQueryWrapper queryWrapper
    ){
        return baseMapper.selectPage(pageNo, pageSize, queryWrapper);
    }
    public Integer selectCount(){
        return baseMapper.selectCount();
    }





    public PlatformWallet findByChainName(String chainName) {
        return this.baseMapper.findByChainName(chainName);
    }

    @Transactional
    public void saveAndFlush(PlatformWallet po){
        baseMapper.insert(po);
    }

    public List<PlatformWallet> findAllWallet() {
        LambdaQueryWrapper<PlatformWallet> wrapper = new LambdaQueryWrapper<>();
        return baseMapper.selectList(wrapper);
    }



    //==================

    public List<PlatformWallet> findAll(){
        List<PlatformWallet> list=this.baseMapper.selectList(null);
        return list;
    }
    public PlatformWallet findOne(Long id) {
        return baseMapper.selectById(id);
    }

}
