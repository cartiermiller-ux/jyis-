package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.CopyTraderMapper;
import com.e4.entity.CopyTrader;
import com.e4.entity.Member;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CopyTraderService extends ServiceImpl<CopyTraderMapper, CopyTrader> {
    public CopyTrader getTraderOne(Long uid){
        return baseMapper.getTraderOne(uid);
    }

    //查询6个合约交易员
    public List<CopyTrader> getFutureTraderList()
    {
        List<CopyTrader>  list= this.baseMapper.getFutureTraderList();

        return list;
    }

    //查询6个外汇交易员
    public List<CopyTrader> getForexTraderList()
    {
        List<CopyTrader>  list= this.baseMapper.getForexTraderList();

        return list;
    }


    //
    public List<CopyTrader> selectPage(Integer pageNo, Integer pageSize
    ){
         return this.baseMapper.selectPage(pageNo,pageSize,null);
    }
    public Integer selectCount(){
        return this.baseMapper.selectCount();
    }
}
