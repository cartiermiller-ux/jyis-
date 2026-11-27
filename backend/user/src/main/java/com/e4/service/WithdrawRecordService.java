package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.AnnouncementMapper;
import com.e4.dao.WithdrawLegalMapper;
import com.e4.dao.WithdrawRecordMapper;
import com.e4.entity.Announcement;
import com.e4.entity.WithdrawLegal;
import com.e4.entity.WithdrawRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WithdrawRecordService extends ServiceImpl<WithdrawRecordMapper, WithdrawRecord> {
    @Resource
    private WithdrawRecordMapper withdrawRecordMapper;

    public WithdrawRecord insert(WithdrawRecord withdrawApply) {
        int i= baseMapper.insert(withdrawApply);
        if (i>0){
            return withdrawApply;
        }
        return withdrawApply;
    }
    public List<WithdrawRecord> findAll(Long userId) {
        LambdaQueryWrapper<WithdrawRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WithdrawRecord::getMemberId,userId);

        return baseMapper.selectList(wrapper);
    }
    @Resource
    private WithdrawLegalMapper withdrawLegalMapper;
    public List<WithdrawLegal>  getWithdrawLegalList(){
        LambdaQueryWrapper<WithdrawLegal> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WithdrawLegal::getStatus,1);


        return withdrawLegalMapper.selectList(wrapper);
    }
}
