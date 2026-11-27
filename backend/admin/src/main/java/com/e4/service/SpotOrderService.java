package com.e4.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.dao.ExchangeOrderMapper;
import com.e4.dao.MemberWalletMapper;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.ExchangeOrder;
import com.e4.entity.MemberWallet;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Slf4j
public class SpotOrderService {
    @Resource
    private MemberWalletMapper memberWalletMapper;

    @Transactional(rollbackFor = Exception.class)
    public void cancelOrder(ExchangeOrder order) {
        //1.修改订单状态
        order.setStatus(2);//0:TRADING,1:COMPLETED,2:CANCELED,3:OVERTIMED;
        exchangeOrderMapper.updateById(order);
        //2.(USDT或者 BTC等)退到钱包
        Integer direction = order.getDirection();//0:BUY   1:SELL
        Integer type = order.getType();
        Long memberId = order.getMemberId();
        if (type == 1)
            if (direction == 0) {//买入
                BigDecimal uamount=order.getUamount();//买入时的USDT冻结金额
                MemberWallet memberWallet=this.memberWalletMapper.findOneByCoinNameAndMemberId(memberId,"USDT");
                this.memberWalletMapper.increaseBalanceV3(memberWallet.getId(),uamount);


            }
        if (direction == 1) {//卖出
            BigDecimal coinamount=order.getCoinamount();//卖出时BTC ETH等冻结金额
            String coinname=order.getCoinSymbol();
            MemberWallet memberWallet=this.memberWalletMapper.findOneByCoinNameAndMemberId(memberId,coinname);
            this.memberWalletMapper.increaseBalanceV3(memberWallet.getId(),coinamount);
        }


    }

    @Resource
    private ExchangeOrderMapper exchangeOrderMapper;

    public IPage<ExchangeOrder> selectSpotOrderPage(IPage<ContractOrderEntrust> page,
                                                    @Param("memberId") Long memberId,
                                                    @Param("symbol") String symbol,
                                                    @Param("direction") Integer direction,
                                                    @Param("type") Integer type,
                                                    @Param("status") Integer status,
                                                    @Param("account") String account
    ) {
        return this.exchangeOrderMapper.selectSpotOrderPage(page, memberId, symbol, direction, type, status, account);
    }

    public ExchangeOrder findOne(String id) {
        return this.exchangeOrderMapper.selectById(id);
    }
}
