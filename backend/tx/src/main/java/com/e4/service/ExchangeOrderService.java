package com.e4.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.e4.constant.ExchangeOrderDirection;
import com.e4.constant.ExchangeOrderStatus;
import com.e4.constant.ExchangeOrderType;

import com.e4.dao.AppConfigMapper;
import com.e4.dao.ExchangeOrderMapper;

import com.e4.dao.MemberWalletMapper;
import com.e4.entity.AppConfig;
import com.e4.entity.ExchangeOrder;
import com.e4.entity.MemberWallet;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

@Slf4j
@Service
public class ExchangeOrderService extends ServiceImpl<ExchangeOrderMapper, ExchangeOrder> {
    @Resource
    private MemberWalletService memberWalletService;

    @Resource
    private LocaleMessageSourceService msService;

    @Resource
    private ExchangeOrderMapper exchangeOrderMapper;

    @Resource
    private MemberWalletMapper memberWalletMapper;

    @Resource
    private AppConfigMapper appConfigMapper;

    /**
     * 添加委托订单
     *
     * @param memberId
     * @param order
     * @return
     */
    @Transactional
    public MessageResult addOrder(Long memberId, ExchangeOrder order,String lang) {
        order.setTime(Calendar.getInstance().getTimeInMillis());
        order.setTradedAmount(BigDecimal.ZERO);
        order.setOrderId(GeneratorUtil.getOrderId("E"));
        log.info("97行-------------打印添加订单--------ExchangeOrderService--------BaseSymbol: "+order.getBaseSymbol()+"---memberId:"+memberId);
        log.info("add order:{}", order);

        AppConfig appConfig= appConfigMapper.selectById(72);
        String fee= appConfig.getValue();
        Double feeRatio= Double.parseDouble(fee);
        BigDecimal feeRatioBig= BigDecimal.valueOf(feeRatio);

        if (order.getDirection() == ExchangeOrderDirection.BUY) {
            MemberWallet wallet = memberWalletService.findOneByCoinNameAndMemberId(order.getBaseSymbol(), memberId);
//            if(wallet.getIsLock().equals(1)){
//                log.info("102行-------------打印添加订单--------ExchangeOrderService--------买方  锁仓原因");
//                return MessageResult.error(500,"WALLET LOCKED");
//            }
            BigDecimal turnover;

            if (order.getType() == ExchangeOrderType.MARKET_PRICE) {
                turnover = order.getAmount();
                turnover = turnover.multiply(BigDecimal.ONE.add(feeRatioBig));
            } else {
                turnover = order.getAmount().multiply(order.getPrice());
                turnover = turnover.multiply(BigDecimal.ONE.add(feeRatioBig));
            }
            log.info("数量===>>", order.getAmount());
            log.info("价格===>>", order.getPrice());
            log.info("钱包余额===>>", wallet.getBalance());
            if (wallet.getBalance().compareTo(turnover) < 0) {



                log.info("112行-------------打印添加订单--------ExchangeOrderService--------买方  余额小余0原因 Balance:"+turnover+" ----- memberId: "+memberId+" ----- BaseSymbol: "+order.getBaseSymbol());
                return MessageResult.error(500, "" + "" + order.getBaseSymbol());
            } else {
                int result = memberWalletMapper.subtractBalanceV3(wallet.getId(), turnover);//冻结钱包
                if (result == 0) {
                    log.info("117行-------------打印添加订单--------ExchangeOrderService--------买方  冻结钱包原因");
                    if ("zh".equals(lang)) {
                        return MessageResult.error(500, order.getBaseSymbol()+"余额不足");
                    }else {
                        return MessageResult.error(500, "INSUFFICIENT COIN" + order.getBaseSymbol());
                    }
                }
                //新增买入的新币
                String exCoin = order.getCoinSymbol();
                if ("AGLD".equals(exCoin)){
                    exCoin="HC";
                }

                MemberWallet exCoinWallet = memberWalletService.findOneByCoinNameAndMemberId(exCoin, memberId);
                BigDecimal amount=order.getAmount();
                BigDecimal targetAmount=amount.divide(order.getPrice(),6,BigDecimal.ROUND_HALF_UP);

                memberWalletMapper.increaseBalanceV3(exCoinWallet.getId(), targetAmount);



            }
        } else if (order.getDirection() == ExchangeOrderDirection.SELL) {
            String coinSymbol=order.getCoinSymbol();
            if ("AGLD".equals(coinSymbol)){
                coinSymbol="HC";
            }
            MemberWallet wallet = memberWalletService.findOneByCoinNameAndMemberId(coinSymbol, memberId);
            if(wallet.getIsLock().equals(1)){
                log.info("125行-------------打印添加订单--------ExchangeOrderService--------卖方 冻结钱包原因");
                return MessageResult.error(500,"WALLET LOCKED");
            }
            if (wallet.getBalance().compareTo(order.getAmount()) < 0) {
                log.info("129行-------------打印添加订单--------ExchangeOrderService--------卖方 余额小余0原因");
                if ("zh".equals(lang)) {
                    return MessageResult.error(500, order.getCoinSymbol()+"余额不足");
                }else {
                    return MessageResult.error(500, "INSUFFICIENT COIN " + order.getCoinSymbol());
                }
            } else {
                BigDecimal amount=order.getAmount();
                amount = amount.multiply(BigDecimal.ONE.add(feeRatioBig));
                Integer result = memberWalletService.subtractBalanceV3(wallet.getId(), amount);
                if (result == 0) {
                    log.info("134行-------------打印添加订单--------ExchangeOrderService--------卖方 冻结钱包原因");
                    if ("zh".equals(lang)) {
                        return MessageResult.error(500, order.getCoinSymbol()+"余额不足");
                    }else {
                        return MessageResult.error(500, "INSUFFICIENT COIN " + order.getCoinSymbol());
                    }
                }
                //
                //新增USDT新币
                String exCoin = order.getBaseSymbol();
                MemberWallet exCoinWallet = memberWalletService.findOneByCoinNameAndMemberId(exCoin, memberId);

                BigDecimal targetAmount=order.getAmount().multiply(order.getPrice());
                targetAmount.setScale(2, BigDecimal.ROUND_HALF_DOWN);
                memberWalletMapper.increaseBalanceV3(exCoinWallet.getId(), targetAmount);
            }
        }
        boolean orderResult = this.save(order);
        if (orderResult) {
            return MessageResult.success(msService.getMessage("EX_CORE_SUCCESS"));
        } else {
            log.info("143行-------------打印添加订单--------ExchangeOrderService--------保存订单失败"+order);
            return MessageResult.error(500,  "EX CORE ERROR");
        }
    }

    /**
     * 添加限价委托订单
     *
     * @param memberId
     * @param order
     * @return
     */
    @Transactional
    public MessageResult addLimitPriceOrder(Long memberId, ExchangeOrder order,String lang) {
        order.setTime(Calendar.getInstance().getTimeInMillis());
        order.setStatus(ExchangeOrderStatus.TRADING);
        order.setTradedAmount(BigDecimal.ZERO);
        order.setOrderId(GeneratorUtil.getOrderId("E"));
        log.info("97行-------------打印添加订单--------ExchangeOrderService--------BaseSymbol: "+order.getBaseSymbol()+"---memberId:"+memberId);
        log.info("add order:{}", order);

        AppConfig appConfig= appConfigMapper.selectById(72);
        String fee= appConfig.getValue();
        Double feeRatio= Double.parseDouble(fee);
        BigDecimal feeRatioBig= BigDecimal.valueOf(feeRatio);


        if (order.getDirection() == ExchangeOrderDirection.BUY) {
            MemberWallet wallet = memberWalletService.findOneByCoinNameAndMemberId(order.getBaseSymbol(), memberId);
            if(wallet.getIsLock().equals(1)){
                log.info("102行-------------打印添加订单--------ExchangeOrderService--------买方  锁仓原因");
                return MessageResult.error(500,"WALLET LOCKED");
            }
            BigDecimal turnover= order.getAmount();

            turnover = turnover.multiply(BigDecimal.ONE.add(feeRatioBig));

            log.info("数量===>>"+order.getAmount());
            log.info("价格===>>"+order.getPrice());
            log.info("钱包余额===>>"+wallet.getBalance());

            if (wallet.getBalance().compareTo(turnover) < 0) {
                log.info("155行-------------打印添加订单--------ExchangeOrderService--------买方  余额小余0原因 需要保证金:"+turnover+" ----- memberId: "+memberId+" ----- BaseSymbol: "+order.getBaseSymbol());
                return MessageResult.error(500, "USDT现货资产余额不足");
            } else {
                int result = memberWalletMapper.subtractBalanceV3(wallet.getId(), turnover);//冻结钱包
                if (result == 0) {
                    log.info("117行-------------打印添加订单--------ExchangeOrderService--------买方  冻结钱包原因");
                    if ("zh".equals(lang)) {
                        return MessageResult.error(500, order.getBaseSymbol()+"余额不足");
                    }else {
                        return MessageResult.error(500, "INSUFFICIENT COIN" + order.getBaseSymbol());
                    }
                }
                //新增买入的新币撮合时再新增 目标币
                /**
                String exCoin = order.getCoinSymbol();
                MemberWallet exCoinWallet = memberWalletService.findOneByCoinNameAndMemberId(exCoin, memberId);
                BigDecimal amount=order.getAmount();
                BigDecimal targetAmount=amount.divide(order.getPrice(),6,BigDecimal.ROUND_HALF_UP);

                memberWalletMapper.increaseBalanceV3(exCoinWallet.getId(), targetAmount);
                 **/



            }
        } else if (order.getDirection() == ExchangeOrderDirection.SELL) {
            MemberWallet wallet = memberWalletService.findOneByCoinNameAndMemberId(order.getCoinSymbol(), memberId);
            if(wallet.getIsLock().equals(1)){
                log.info("125行-------------打印添加订单--------ExchangeOrderService--------卖方 冻结钱包原因");
                return MessageResult.error(500,"WALLET LOCKED");
            }
            if (wallet.getBalance().compareTo(order.getAmount()) < 0) {
                log.info("129行-------------打印添加订单--------ExchangeOrderService--------卖方 余额小余0原因");
                if ("zh".equals(lang)) {
                    return MessageResult.error(500, order.getCoinSymbol()+"余额不足");
                }else {
                    return MessageResult.error(500, "INSUFFICIENT COIN " + order.getCoinSymbol());
                }
            } else {

                BigDecimal amount=order.getAmount();
                amount = amount.multiply(BigDecimal.ONE.add(feeRatioBig));

                Integer result = memberWalletService.subtractBalanceV3(wallet.getId(), amount);
                if (result == 0) {
                    log.info("134行-------------打印添加订单--------ExchangeOrderService--------卖方 冻结钱包原因");
                    if ("zh".equals(lang)) {
                        return MessageResult.error(500, order.getCoinSymbol()+"余额不足");
                    }else {
                        return MessageResult.error(500, "INSUFFICIENT COIN " + order.getCoinSymbol());
                    }
                }
            }
        }
        boolean orderResult = this.save(order);
        if (orderResult) {
            return MessageResult.success(msService.getMessage("EX_CORE_SUCCESS"));
        } else {
            log.info("143行-------------打印添加订单--------ExchangeOrderService--------保存订单失败"+order);
            return MessageResult.error(500,  "EX CORE ERROR");
        }
    }

    public List<ExchangeOrder> spotTrustList(@Param("memberId") Long memberId, @Param("symbol") String symbol){
        return this.exchangeOrderMapper.spotTrustList(memberId,symbol);
    }
    public List<ExchangeOrder> spotHistoryTrustList(@Param("memberId") Long memberId, @Param("symbol") String symbol){
        return this.exchangeOrderMapper.spotHistoryTrustList(memberId,symbol);
    }
}
