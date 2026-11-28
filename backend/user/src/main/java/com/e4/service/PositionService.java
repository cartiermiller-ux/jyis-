package com.e4.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.e4.constant.OrderStatus;
import com.e4.dao.MemberContractWalletMapper;
import com.e4.dao.MemberWalletFundMapper;
import com.e4.dao.PositionMapper;
import com.e4.entity.*;
import com.e4.dao.MemberMapper;

import com.e4.vo.ForexVO;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PositionService extends ServiceImpl<PositionMapper, Position> {
    @Resource
    private MemberMapper memberMapper;

    @Resource
    private MemberContractWalletMapper memberContractWalletMapper;

    @Resource
    private RedisTemplate redisTemplate;

    public BigDecimal getProfitLoss(Position position,BigDecimal closePrice){
        String code = position.getSymbol();
        BigDecimal bidPrice = closePrice;
        BigDecimal volume= position.getVolume();
        if (code.endsWith("USD")) {// AUDUSD
            //let profitAndLoss = (askPrice - position.getOpenPrice()) * volume * 100000;
            //item.profitAndLoss = profitAndLoss;
            BigDecimal profitAndLoss= bidPrice.subtract(position.getOpenPrice()).multiply(volume).multiply(BigDecimal.valueOf(100000));
            return profitAndLoss;
        }
        if (code.startsWith("USD")) {// USDAUD
            if ("USDJPY".equals(code)) {
//                BigDecimal dot = volume * 0.01 * 100000 / bidPrice;
//                let cha = (bidPrice - item.openPrice) * leverage;
//                console.log("USDJPY盈亏 cha=>" + cha);
//                let hh = dot * cha;
//                item.profitAndLoss = hh;
                BigDecimal profitAndLoss = volume.multiply(BigDecimal.valueOf(0.01)).multiply(BigDecimal.valueOf(100000)).divide(bidPrice);
                return profitAndLoss;
            } else {
//                Double x=(1.40229-1.40242)*0.01*100000/1.40229;
//                System.out.println("USD加元盈亏 cha=>" + x);
                BigDecimal profitAndLoss = bidPrice.subtract(position.getOpenPrice()).multiply(volume).multiply(BigDecimal.valueOf(100000)).divide(bidPrice);
                return profitAndLoss;
            }
        }
        if (code=="GOLDD"){//黄金实时盈亏不需要考虑杠杆倍数
            //let profitAndLossStr = (bidPrice - item.openPrice)*volume*100;
            //item.profitAndLoss = profitAndLossStr;
            BigDecimal profitAndLossStr=bidPrice.subtract(position.getOpenPrice()).multiply(volume).multiply(BigDecimal.valueOf(100));
            return profitAndLossStr;
        }
        return new BigDecimal(0);
    }

    @Transactional
    public boolean closePosition(Long positionId, Long walletId,BigDecimal closePrice) {
        Position position= this.baseMapper.selectById(positionId);

        BigDecimal profitAndLoss= this.getProfitLoss(position,closePrice);

        UpdateWrapper<Position> updateWrapper = Wrappers.update();
        updateWrapper.set("status", OrderStatus.CLOSED);
        updateWrapper.eq("id", positionId);
        updateWrapper.set("update_date", new Date());

        updateWrapper.set("profit_and_loss", profitAndLoss);

        updateWrapper.set("close_price", closePrice);

        int result = this.baseMapper.update(updateWrapper);
        if (result > 0) {


            BigDecimal principalAmount= position.getPrincipalAmount();
            principalAmount= principalAmount.add(profitAndLoss);

            LambdaUpdateWrapper<MemberContractWallet> contractWalletLambdaUpdateWrapper = new LambdaUpdateWrapper<>();

                contractWalletLambdaUpdateWrapper.eq(MemberContractWallet::getId, walletId) // 设置更新条件
                        .setSql("`coin_balance` = `coin_balance` + " + principalAmount);

                this.memberContractWalletMapper.update(contractWalletLambdaUpdateWrapper);


            return true;
        }
        return false;
    }


    /** 外汇单控：按指定盈亏平仓（收益率由后台单控决定） */
    @Transactional
    public boolean closePositionControlled(Long positionId, Long walletId, BigDecimal forcedProfitAndLoss, BigDecimal closePrice) {
        Position position = this.baseMapper.selectById(positionId);
        if (position == null) {
            return false;
        }
        UpdateWrapper<Position> updateWrapper = Wrappers.update();
        updateWrapper.set("status", OrderStatus.CLOSED);
        updateWrapper.eq("id", positionId);
        updateWrapper.set("update_date", new Date());
        updateWrapper.set("profit_and_loss", forcedProfitAndLoss);
        updateWrapper.set("close_price", closePrice);
        int result = this.baseMapper.update(updateWrapper);
        if (result > 0) {
            BigDecimal principalAmount = position.getPrincipalAmount().add(forcedProfitAndLoss);
            LambdaUpdateWrapper<MemberContractWallet> contractWalletLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
            contractWalletLambdaUpdateWrapper.eq(MemberContractWallet::getId, walletId)
                    .setSql("`coin_balance` = `coin_balance` + " + principalAmount);
            this.memberContractWalletMapper.update(contractWalletLambdaUpdateWrapper);
            return true;
        }
        return false;
    }

    @Transactional
    public boolean savePosition(Position position, Member member, BigDecimal principalAmount) {
        try {
            this.baseMapper.insert(position);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }


    }

    public List<Position> getPositionList(Integer status, Long memberId,String symbol) {
//       QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
//       queryWrapper.eq("status", status);
//       queryWrapper.eq(Order::getMemberId, memberId);
        //
        QueryWrapper<Position> queryWrapper = new QueryWrapper<>();
        Map<String, Object> map = new HashMap<>();
        if (status==1) {
            map.put("status", 1);
            map.put("entrust_type", 0);
        }
        if (status==2) {//限价委托
            map.put("status", 1);
            map.put("entrust_type", 1);
        }
        if (status==3) {//历史委托
            map.put("status", 7);
            map.put("entrust_type", 1);
        }
        if (status==4) {//历史委托
            map.put("status", 7);
        }

        if (StringUtils.isNoneBlank(symbol)){
            map.put("symbol", symbol);
        }
        map.put("member_id", memberId);
        queryWrapper.allEq(map);
        return this.baseMapper.selectList(queryWrapper);
    }
}
