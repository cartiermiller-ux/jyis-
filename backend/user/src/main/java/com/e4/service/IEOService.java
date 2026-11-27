package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.dao.IEOMapper;
import com.e4.dao.IEOOrderMapper;
import com.e4.entity.IEO;
import com.e4.entity.IEOOrder;
import com.e4.entity.MemberWalletFinancial;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class IEOService extends ServiceImpl<IEOMapper, IEO> {


    @Resource
    private MemberWalletFinancialService memberWalletFinancialService;
    @Transactional(rollbackFor = Exception.class)
    public MessageResult saveSGOrder(Long memberId, IEOOrder order, BigDecimal allMoney) {
        MemberWalletFinancial wallet = memberWalletFinancialService.findByCoinUnitAndMemberId("USDT", memberId);
        if(wallet.getIsLock()==1){
            return MessageResult.error("WALLET_LOCKED");
        }


        // 更新Activity参与信息
        IEO activity = baseMapper.selectById(order.getShengouId());
        if (activity == null) {
            return MessageResult.error(500, "ILLEGAL_ACTIVITIES");
        }

        Double  alreadyOrderCnt= this.getParticipateOrderCount(activity.getId());
        if (alreadyOrderCnt==null){
            alreadyOrderCnt=0d;
        }
        BigDecimal allCount=activity.getAllCount();
        if (alreadyOrderCnt+order.getBuyCount().doubleValue()<allCount.doubleValue()){
            activity.setAlreadySoldCnt(alreadyOrderCnt+order.getBuyCount().doubleValue());
        }

        // 更新Activity表
        int result=baseMapper.updateById(activity);
        if(result == 0) {
            return MessageResult.error(500,"UPDATE_ACTIVITY_FAILED");
        }

        int orderResult=ieoOrderMapper.insert(order);

        memberWalletFinancialService.deductBalance(wallet, allMoney);//冻结金额

        if (orderResult != 0) {
            return MessageResult.success("success");
        } else {
            return MessageResult.error(500, "error");
        }
    }


    @Resource
    private IEOOrderMapper ieoOrderMapper;


    public Double getParticipateOrderCount(@Param("activityId") Long activityId){
        return baseMapper.getParticipateOrderCount(activityId);
    }
    public List<IEO> shenGouPage(int pageNo, int pageSize, Integer step) {
        QueryWrapper<IEO> wrapper = new QueryWrapper<>();
        wrapper.orderByDesc("create_time");

        Date now=new Date();
        if(step == 0) {//即将开始
            wrapper.ge("start_time",now);
        }
        if(step == 1) {
            wrapper.le("start_time",now);
            wrapper.gt("end_time",now);

        }
        if(step == 2) {//派发中
            wrapper.eq("full",1);
        }
        if(step == 3) {//已结束
            wrapper.le("end_time",now);
        }


        return baseMapper.selectList(wrapper);
    }
}
