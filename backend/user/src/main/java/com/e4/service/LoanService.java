package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.e4.dao.LoanOrderMapper;
import com.e4.dao.LoanProductMapper;
import com.e4.entity.IEO;
import com.e4.entity.LoanOrder;
import com.e4.entity.LoanProduct;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class LoanService {
    @Resource
    private LoanProductMapper loanProductMapper;

    public List<LoanProduct> getLoadList() {
        QueryWrapper<LoanProduct> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");
        wrapper.le("isdel", 0);
        return loanProductMapper.selectList(wrapper);
    }

    @Resource
    private LoanOrderMapper loanOrderMapper;


    public int saveOrder(LoanOrder loanOrder) {
        return loanOrderMapper.insert(loanOrder);
    }

    public List<LoanOrder> getLoadOrderList(Long memberId) {
        QueryWrapper<LoanOrder> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("id");
        wrapper.le("uid", memberId);
        return loanOrderMapper.selectList(wrapper);
    }

}
