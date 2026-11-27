package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.e4.dao.C2cOrderMapper;
import com.e4.dao.MemberWalletFundMapper;
import com.e4.entity.C2cAdvertisement;
import com.e4.dao.C2cAdvertisementMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.entity.C2cOrder;
import com.e4.entity.MemberWalletDerivatives;
import com.e4.entity.MemberWalletFund;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class C2cAdvertisementService extends ServiceImpl<C2cAdvertisementMapper, C2cAdvertisement> {
    public List<C2cAdvertisement> selectPage(@Param("pageNo") Integer pageNo, @Param("pageSize") Integer pageSize, @Param("direction") Integer direction,@Param("currencyId") String currencyId
    ){
        List list= this.baseMapper.selectPage(pageNo,pageSize,direction,currencyId,null);
        return list;
    }
    public Integer selectCount(@Param("direction") Integer direction,String currencyId){
        Integer count= this.baseMapper.selectCount(direction,currencyId);
        return count;
    }
    public C2cAdvertisement findOne(Long id){
        return  this.baseMapper.selectById(id);
    }

    @Resource
    private C2cOrderMapper c2cOrderMapper;

    @Resource
    private MemberWalletFundMapper memberWalletFundMapper;


    @Transactional
    public Long  saveSellOrder(C2cOrder order, MemberWalletFund memberWalletFund){
        //
        BigDecimal amount= order.getAmount();
        LambdaUpdateWrapper<MemberWalletFund> memberWalletFundUpdateWrapper = new LambdaUpdateWrapper<>();

        memberWalletFundUpdateWrapper.eq(MemberWalletFund::getId, memberWalletFund.getId()) // 设置更新条件
                .setSql("`balance` = `balance` - " + amount);
        // 执行更新操作
        memberWalletFundMapper.update(memberWalletFundUpdateWrapper);
        order.setStatus(0);
        this.c2cOrderMapper.insert(order);
        Long orderId=order.getId();
        //
        if (orderId>0){
            //1.剩余数量-购买数量
            Long  advertisementId= order.getAdvertisementId();
            amount= order.getAmount();

            LambdaUpdateWrapper<C2cAdvertisement> updateWrapper = new LambdaUpdateWrapper<>();

            updateWrapper.eq(C2cAdvertisement::getId, advertisementId) // 设置更新条件
                    .setSql("`surplus_amount` = `surplus_amount` - " + amount);

            // 执行更新操作
            this.baseMapper.update(updateWrapper);


        }

        return orderId;
    }


    @Transactional
    public Long  saveBuyOrder(C2cOrder order){
        order.setStatus(0);
        this.c2cOrderMapper.insert(order);
        Long orderId=order.getId();
        //
        if (orderId>0){
            //1.剩余数量-购买数量
            Long  advertisementId= order.getAdvertisementId();
            BigDecimal amount= order.getAmount();

            LambdaUpdateWrapper<C2cAdvertisement> updateWrapper = new LambdaUpdateWrapper<>();

            updateWrapper.eq(C2cAdvertisement::getId, advertisementId) // 设置更新条件
                    .setSql("`surplus_amount` = `surplus_amount` - " + amount);

            // 执行更新操作
            update(updateWrapper);


        }

        return orderId;
    }
}
