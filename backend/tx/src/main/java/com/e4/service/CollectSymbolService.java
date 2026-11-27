package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.CollectSymbolMapper;
import com.e4.entity.CollectSymbol;
import com.e4.utils.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CollectSymbolService extends ServiceImpl<CollectSymbolMapper, CollectSymbol> {
    public CollectSymbol add(Long memberId, String symbol) {
        CollectSymbol favor = new CollectSymbol();
        favor.setMemberId(memberId);
        favor.setAddTime(DateUtil.getDateTime());
        favor.setSymbol(symbol);
        this.baseMapper.insert(favor);
        return favor;
    }

    /**
     * 删除自选
     *
     * @param memberId
     * @param symbol
     */
    public void delete(Long memberId, String symbol) {
        LambdaQueryWrapper<CollectSymbol> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CollectSymbol::getMemberId, memberId);
        wrapper.eq(CollectSymbol::getSymbol, symbol);
        baseMapper.delete(wrapper);

    }

    /**
     * 查询会员所有的自选
     *
     * @param memberId
     * @return
     */
    public List<CollectSymbol> findByMemberId(Long memberId) {
        return baseMapper.findAllByMemberId(memberId);
    }

    /**
     * 查询某个自选
     *
     * @param memberId
     * @param symbol
     * @return
     */
    public CollectSymbol findByMemberIdAndSymbol(Long memberId, String symbol) {
        return baseMapper.findByMemberIdAndSymbol(memberId, symbol);
    }
}
