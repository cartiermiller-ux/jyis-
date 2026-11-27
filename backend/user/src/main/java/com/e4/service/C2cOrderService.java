package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.e4.dao.MemberWalletFundMapper;
import com.e4.entity.C2cOrder;
import com.e4.dao.C2cOrderMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.entity.MemberWalletDerivatives;
import com.e4.entity.MemberWalletFund;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class C2cOrderService extends ServiceImpl<C2cOrderMapper, C2cOrder> {
    public List<C2cOrder> selectPage(Integer pageNo, Integer pageSize,Long uid, @Param("orderStatus") String orderStatus
    ){
        List list= this.baseMapper.selectPage(pageNo,pageSize,uid,orderStatus,null,null);
        return list;
    }
    public Integer selectCount(Long uid,String orderStatus){
        Integer count= this.baseMapper.selectCount(uid,orderStatus,null);
        return count;
    }



    @Resource
    private MemberWalletFundMapper memberWalletFundMapper;
    public C2cOrder findOne(Long orderId){
        return this.baseMapper.selectById(orderId);
    }

    @Transactional
    public int pay(Long orderId){
        C2cOrder c2cOrder=new C2cOrder();
        c2cOrder.setId(orderId);
        c2cOrder.setStatus(1);//已经付款
        c2cOrder.setPayTime(new Date());
        Integer result= this.baseMapper.updateById(c2cOrder);
        return result;
    }
    //确认已经收到款项,放行
    @Transactional
    public int confirmReceiveMoney(Long orderId,Long currentUid){
        C2cOrder c2cOrder=this.baseMapper.selectById(orderId);
        c2cOrder.setStatus(8);//已经收到款项 放行
        c2cOrder.setConfirmReceiveTime(new Date());
        Integer result= this.baseMapper.updateById(c2cOrder);

        //2.把币真正转给对方 更新对方钱包
        String currencyName= c2cOrder.getCurrencyName();
        if (currentUid==c2cOrder.getUserId()){
            Long targetUid= c2cOrder.getMerchantUid();
            BigDecimal amount= c2cOrder.getAmount();
            //
            LambdaQueryWrapper<MemberWalletFund> wrapper = new LambdaQueryWrapper<>();
            //支持链式写法
            wrapper.eq(MemberWalletFund::getMemberId, targetUid).eq(MemberWalletFund::getCoinname,currencyName);
            List<MemberWalletFund> memberWalletFundList = memberWalletFundMapper.selectList(wrapper);
            MemberWalletFund memberWalletFund= memberWalletFundList.get(0);
            //


            LambdaUpdateWrapper<MemberWalletFund> memberWalletFundUpdateWrapper = new LambdaUpdateWrapper<>();

            memberWalletFundUpdateWrapper.eq(MemberWalletFund::getId, memberWalletFund.getId()) // 设置更新条件
                    .setSql("`balance` = `balance` + " + amount);
            // 执行更新操作
            result = memberWalletFundMapper.update(memberWalletFundUpdateWrapper);

        }else {
            Long targetUid= c2cOrder.getUserId();

            BigDecimal amount= c2cOrder.getAmount();
            //
            LambdaQueryWrapper<MemberWalletFund> wrapper = new LambdaQueryWrapper<>();
            //支持链式写法
            wrapper.eq(MemberWalletFund::getMemberId, targetUid).eq(MemberWalletFund::getCoinname,currencyName);
            List<MemberWalletFund> memberWalletFundList = memberWalletFundMapper.selectList(wrapper);
            MemberWalletFund memberWalletFund= memberWalletFundList.get(0);
            //
            LambdaUpdateWrapper<MemberWalletFund> memberWalletFundUpdateWrapper = new LambdaUpdateWrapper<>();

            memberWalletFundUpdateWrapper.eq(MemberWalletFund::getId, memberWalletFund.getId()) // 设置更新条件
                    .setSql("`balance` = `balance` + " + amount);
            // 执行更新操作
            result = memberWalletFundMapper.update(memberWalletFundUpdateWrapper);
        }

        //3.从redis里面删除这个待处理订单

        return result;
    }

}
