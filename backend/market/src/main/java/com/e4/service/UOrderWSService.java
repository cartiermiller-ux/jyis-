package com.e4.service;

import com.e4.dao.ContractOrderEntrustMapper;
import com.e4.entity.ContractOrderEntrust;
import com.e4.utils.ContractOrderEntrustStatus;
import com.e4.vo.BIBCoin;
import com.e4.vo.SecondOrderVO;
import com.e4.vo.UOrderVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class UOrderWSService {
    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private ContractOrderEntrustMapper contractOrderEntrustMapper;

    public void scanOrders(BIBCoin redisCoin) {
        log.info("Log20250407**合约订单爆仓...");
        try {

            ValueOperations valueOperations = redisTemplate.opsForValue();

            long now = Instant.now().toEpochMilli();
            List<String> uOrderIds = redisTemplate.opsForList().range("uOrderIds", 0, -1);
            if (uOrderIds != null && uOrderIds.size() > 0) {
                log.info("1.**合约订单爆仓#############待处理订单==>" + uOrderIds.size());
            } else {
                log.info("2.**合约订单爆仓#############待处理订单==>0 ");
            }
            if (uOrderIds != null && uOrderIds.size() > 0) {
                for (String orderId : uOrderIds) {

                    log.info("3.#############订单ID==> " + orderId);
                    Object obj = valueOperations.get(orderId);
                    if (obj != null) {
                        UOrderVO vo = (UOrderVO) obj;


                        try {
                            //处理具体盈亏
                            String coinName = vo.getCoinSymbol();
                            String redisCoinName = redisCoin.getCurrencyName();
                            Integer category = vo.getCategory();//0:虚拟币 1：股票外汇

                            log.info("4.合约订单爆仓#############订单category==> " + category+"  redisCoinName==>"+redisCoinName+"  coinName==>"+coinName);
                            if (category == 0 && redisCoinName.equals(coinName)) {
                                log.info("5.有推送过来coinName=>" + coinName + "close==>" + redisCoin.getClose());
                                executeOrderFn(vo, redisCoin.getClose());//处理虚拟币秒合约订单
                            }
                            //if (category == 1) {

                            //BigDecimal close = getStockClose(coinName);

                            //log.info("定时器处理秒合约订单结算#############股票外汇.订单close==> " + close);
                            //executeCoinOrder(vo, new BigDecimal(close.toString()));
                            //}
                        } catch (Exception e) {
                            e.printStackTrace();
                        }



                    }


                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }


    public void executeOrderFn(UOrderVO order, BigDecimal newPrice) {
        ValueOperations valueOperations = redisTemplate.opsForValue();

        Double ratio = 0.0;
        Integer leverage = order.getLeverage();

        if (leverage == 400) {
            ratio = 0.1 * 0.01;
        } else if (leverage >= 300) {
            ratio = 0.2 * 0.01;
        } else if (leverage >= 200) {
            ratio = 0.3 * 0.01;
        } else if (leverage >= 125) {
            ratio = 0.4 * 0.01;
        } else if (leverage >= 100) {
            ratio = 0.5 * 0.01;
        } else if (leverage >= 75) {
            ratio = 0.65 * 0.01;
        } else if (leverage >= 50) {
            ratio = 1 * 0.01;
        } else if (leverage >= 25) {
            ratio = 1 * 0.02;
        } else if (leverage >= 20) {
            ratio = 1 * 0.025;
        } else if (leverage >= 10) {
            ratio = 1 * 0.05;
        } else if (leverage >= 5) {
            ratio = 1 * 0.1;
        } else if (leverage >= 4) {
            ratio = 1 * 0.125;
        } else if (leverage >= 3) {
            ratio = 1 * 0.15;
        } else if (leverage >= 2) {
            ratio = 1 * 0.25;
        } else if (leverage >= 1) {
            ratio = 1 * 0.5;
        }

        //多头仓位：
        //强制平仓价格 = 30,000 * (1 - (0.01 - 0.005)) = 30,000 * (1 - 0.005) = 30,000 * 0.995 = 29,850 USDT
        BigDecimal openPrice = order.getOpenPrice();
        //起始保证金率
        BigDecimal initialMarginRate = BigDecimal.ONE.divide(new BigDecimal(leverage), 8, BigDecimal.ROUND_HALF_UP);
        BigDecimal maintainMarginRate = new BigDecimal(ratio);

        BigDecimal cha = initialMarginRate.subtract(maintainMarginRate);
        //
        BigDecimal targetProfitPrice = order.getTargetProfitPrice();
        if (targetProfitPrice != null && targetProfitPrice.doubleValue() > 0 && newPrice.doubleValue() >= targetProfitPrice.doubleValue()) {//止盈处理

        }
        BigDecimal stopLossPrice = order.getStopLossPrice();
        if (stopLossPrice != null && stopLossPrice.doubleValue() > 0 && newPrice.doubleValue() <= stopLossPrice.doubleValue()) {//止损处理

        }

        Integer direction = order.getDirection();
        log.info("6A.真爆仓了!!!!!!! 最新价"+newPrice+"   direction===>"+direction);
        if (direction == 0) {//多头仓位
            //强制平仓价格
            BigDecimal mandatoryLiquidationPrice = openPrice.multiply(BigDecimal.ONE.subtract(cha));
            log.info("7A.最新价"+newPrice+"   orderId===>"+order.getId()+"  mandatoryLiquidationPrice=>"+mandatoryLiquidationPrice);

            if (newPrice.doubleValue() <= mandatoryLiquidationPrice.doubleValue()) {
                Long orderId = order.getId();
                log.info("8A.真爆仓了!!!!!!! 最新价"+newPrice+"   orderId===>"+orderId);
                //爆仓处理

                ContractOrderEntrust contractOrderEntrust=this.contractOrderEntrustMapper.selectById(orderId);
                contractOrderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_CLOSE);
                contractOrderEntrust.setCloseStatus(1);//设置订单已经平仓
                BigDecimal pl=BigDecimal.ZERO.subtract(contractOrderEntrust.getProfitAndLoss());
                contractOrderEntrust.setProfitAndLoss(pl);
                contractOrderEntrust.setIsBlast(1);
                contractOrderEntrust.setBlastDate(new Date());


                this.contractOrderEntrustMapper.updateById(contractOrderEntrust);
                //
                //到期最后从redis删除
                String uOrderKey="uorder"+orderId;
                try {
                    redisTemplate.opsForList().remove("uOrderIds", 0, uOrderKey);//从列表删除
                    valueOperations.getOperations().delete(orderId);//删除对象订单
                } catch (Exception e) {
                    e.printStackTrace();
                }


            }
        } else {
            //空头仓位：
            //强制平仓价格 = 30,000 * (1 + (0.01 - 0.005)) = 30,000 * (1 + 0.005) = 30,000 * 1.005 = 30,150 USDT
            BigDecimal mandatoryLiquidationPrice = openPrice.multiply(BigDecimal.ONE.add(cha));
            if (newPrice.doubleValue() >= mandatoryLiquidationPrice.doubleValue()) {
                //爆仓处理
                Long orderId = order.getId();
                log.info("7.真爆仓了!!!!!!! 最新价"+newPrice+"   orderId===>"+orderId);

                ContractOrderEntrust contractOrderEntrust=this.contractOrderEntrustMapper.selectById(orderId);
                contractOrderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_CLOSE);
                contractOrderEntrust.setCloseStatus(1);//设置订单已经平仓
                BigDecimal pl=BigDecimal.ZERO.subtract(contractOrderEntrust.getProfitAndLoss());
                contractOrderEntrust.setProfitAndLoss(pl);
                contractOrderEntrust.setIsBlast(1);
                contractOrderEntrust.setBlastDate(new Date());


                this.contractOrderEntrustMapper.updateById(contractOrderEntrust);

                //到期最后从redis删除
                String uOrderKey="uorder"+orderId;
                try {
                    redisTemplate.opsForList().remove("uOrderIds", 0, uOrderKey);//从列表删除
                    valueOperations.getOperations().delete(orderId);//删除对象订单
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        }


    }
}
