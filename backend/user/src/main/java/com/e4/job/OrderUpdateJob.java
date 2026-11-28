package com.e4.job;


import com.alibaba.fastjson.JSON;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;



import com.e4.entity.UserBalance;
import com.e4.service.UserService;
import com.e4.utils.HttpClientUtil;
import com.e4.vo.ForexVO;
import com.e4.vo.SecondOrderVO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Slf4j
@Component
public class OrderUpdateJob {



    @Resource
    private RedisTemplate redisTemplate;



    @Resource
    private UserService userService;

    // 1秒检查一次超时订单
    @Scheduled(fixedRate = 1000)
    public void autoCancelOrder(){
        //log.info("Log**定时器处理秒合约订单结算开始...");
        try {

            ValueOperations valueOperations = redisTemplate.opsForValue();

            long now = Instant.now().toEpochMilli();
            List<Long> secondOrderIds = redisTemplate.opsForList().range("secondOrderIds", 0, -1);
            if (secondOrderIds != null && secondOrderIds.size() > 0) {

                //log.info("Log**定时器处理秒合约订单结算#############待处理订单==>" + secondOrderIds.size());
            } else {

                //log.info("Log.**定时器处理秒合约订单结算#############待处理订单==>0 ");
            }
            if (secondOrderIds != null && secondOrderIds.size() > 0) {
                for (Long secondOrderId : secondOrderIds) {

                    //log.info("定时器处理秒合约订单结算#############订单ID==> " + secondOrderId);
                    Object obj = valueOperations.get(secondOrderId);
                    if (obj != null) {
                        SecondOrderVO vo = (SecondOrderVO) obj;
                        long endTime = vo.getEndTime();
                        //log.info("定时器处理秒合约订单结算#############订单endTime==> " + endTime+"  now==>"+now);

                        if (now >= endTime) {
                            try {
                                //处理具体盈亏
                                String coinName = vo.getCoinName();
                                coinName = coinName.toLowerCase();
                                Integer category = vo.getCategory();//0:虚拟币 1：股票外汇

                                //log.info("定时器处理秒合约订单结算#############订单category==> " + category);
//                                if (category == 0) {
//
//                                    BigDecimal close = this.getCoinClose(coinName);
//                                    log.info("定时器处理秒合约订单结算#############订单category==> " + category+ "close==>"+close);
//                                    executeCoinOrder(vo, close);//处理虚拟币秒合约订单
//                                }
                                //if (category == 1) {

                                    BigDecimal close = getStockClose(coinName);

                                    //log.info("定时器处理秒合约订单结算#############股票外汇.订单close==> " + close);
                                    executeCoinOrder(vo, new BigDecimal(close.toString()));
                                //}
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                            //到期最后从redis删除
                            try {
                                redisTemplate.opsForList().remove("secondOrderIds", 0, secondOrderId);//从列表删除
                                valueOperations.getOperations().delete(secondOrderId);//删除对象订单
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                    }


                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }


    }


    public BigDecimal getStockClose(String code){
        ValueOperations valueOperations = redisTemplate.opsForValue();
        ForexVO data = (ForexVO) valueOperations.get(code);
        if (data!=null) {
            String close = data.getClose();
            return new BigDecimal(close);
        }
        return new BigDecimal(0);
    }
    public BigDecimal  getCoinClose(String coin){
        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin="+coin.toLowerCase();
        String result= HttpClientUtil.get(url,null,null);
        //log.info("币种价格=>"+result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin=jsonObject.getJSONObject("data");
        BigDecimal price=null;//下单时价格
        if(resultCoin!=null) {
            price = resultCoin.getBigDecimal("close");
            return price;
        }
        return null;
    }




    public Integer getControlResult(SecondOrderVO vo){
        Double amount=vo.getAmount();
        ValueOperations valueOperations = redisTemplate.opsForValue();
        Object o=valueOperations.get("controlOrder");
        if (o!=null){
            String str=o.toString();
            JSONArray array=JSONArray.parseArray(str);
            if (array!=null&&array.size()>0){
                for (int i=0;i<array.size();i++){
                    JSONObject jo=array.getJSONObject(i);
                    Integer min=jo.getInteger("min");
                    Integer max=jo.getInteger("max");
                    Integer result=jo.getInteger("result");
                    if(amount>=min &&amount<=max){
                        return result;
                    }

                }
            }
        }
        return -2;
    }


    /** 订单控制 > 单控 > 会员控制 > 全局概率（教学/运营用，可在后台配置） */
    public Integer resolveControl(SecondOrderVO vo) {
        try {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            // 1) 订单控制：按订单金额区间匹配输赢
            Integer ruleResult = this.getControlResult(vo);
            if (ruleResult != null && (ruleResult == 1 || ruleResult == -1)) {
                log.info("[option-control] order-rule result={} amount={}", ruleResult, vo.getAmount());
                return ruleResult;
            }
            // 2) 单控：按会员控制类型（1盈利 2亏损 3买涨盈利 4买跌盈利）
            Object personObj = valueOperations.get("optionPersonControlMap");
            if (personObj != null) {
                JSONObject personMap = JSONObject.parseObject(personObj.toString());
                if (personMap != null) {
                    String ct = personMap.getString(String.valueOf(vo.getMemberId()));
                    if (ct != null && ct.length() > 0) {
                        int type = Integer.parseInt(ct);
                        Integer result = null;
                        if (type == 1) {
                            result = 1;
                        } else if (type == 2) {
                            result = -1;
                        } else if (type == 3) {
                            result = (vo.getType() != null && vo.getType() == 1) ? 1 : -1;
                        } else if (type == 4) {
                            result = (vo.getType() != null && vo.getType() == 2) ? 1 : -1;
                        }
                        if (result != null) {
                            log.info("[option-control] person-control member={} type={} result={}", vo.getMemberId(), ct, result);
                            return result;
                        }
                    }
                }
            }
            // 3) 会员控制（member.controlVal 订单快照）
            if (vo.getControlVa() != null && vo.getControlVa() != 0) {
                log.info("[option-control] member-control member={} result={}", vo.getMemberId(), vo.getControlVa());
                return vo.getControlVa();
            }
            // 4) 全局控制：按金额区间 + 盈利概率
            Object globalObj = valueOperations.get("optionGlobalControlList");
            if (globalObj != null) {
                JSONArray globalArr = JSONArray.parseArray(globalObj.toString());
                if (globalArr != null) {
                    for (int i = 0; i < globalArr.size(); i++) {
                        JSONObject jo = globalArr.getJSONObject(i);
                        if (jo == null) continue;
                        Double minMoney = jo.getDouble("minMoney");
                        Double maxMoney = jo.getDouble("maxMoney");
                        Double probability = jo.getDouble("probability");
                        Double amount = vo.getAmount();
                        if (minMoney == null || maxMoney == null || amount == null) continue;
                        if (amount >= minMoney && amount <= maxMoney) {
                            double p = probability == null ? 0 : probability;
                            int result = (Math.random() * 100 < p) ? 1 : -1;
                            log.info("[option-control] global-control range={}-{} probability={} result={}", minMoney, maxMoney, p, result);
                            return result;
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.warn("[option-control] resolveControl failed: {}", e.getMessage());
        }
        return 0;
    }

    public void executeCoinOrder(SecondOrderVO vo,BigDecimal close){
        //log.info("  181行..close==>"+close);
        try {
            Long orderId = vo.getOrderId();
            Integer type = vo.getType();// 1.买涨    2.买跌
            BigDecimal openPrice = vo.getOpenPrice();
            Double amount = vo.getAmount();
            Date updatedAt = new Date();
            Long memberId = vo.getMemberId();
            log.info("  189行..vo.getMemberId()="+vo.getMemberId());
            //MemberWalletOption acceptCoinWallet = memberWalletOptionService.findUSDTWalletByMemberId(vo.getMemberId());
            UserBalance userBalance= userService.findUSDTByMemberId(vo.getMemberId());
            log.info("  191行..");
            Integer controlVal = resolveControl(vo);
            if (controlVal==null){
                controlVal=0;
            }
            if (controlVal==-1){
                Double lossRatio = vo.getLossRatio();
                lossRatio = lossRatio / 100;
                Double loss = amount * lossRatio;

                //更新订单
                log.info("203控制亏损");

                log.info("memberId==>" + memberId + "  orderId=>" + orderId + "  loss=>" + loss + "  updatedAt=>" + updatedAt.getTime());
                this.userService.updateOrder(memberId, orderId, -1, new BigDecimal(loss), updatedAt.getTime(),close);
                //logger.info("acceptCoinWallet.getId()==>" + acceptCoinWallet.getId() + "  new BigDecimal(amount-loss)==>" + new BigDecimal(amount - loss));


                userService.increaseBalance(userBalance.getId(), new BigDecimal(amount - loss),new BigDecimal(amount));
            }
            if (controlVal==1) {
                Double profitRatio = vo.getProfitRatio();
                profitRatio = profitRatio / 100;
                Double profit = amount * profitRatio;
                log.info("203行  profit==>" + profit);


                this.userService.updateOrder(memberId, orderId, 1, new BigDecimal(profit), updatedAt.getTime(),close);

                log.info("acceptCoinWallet.getId()==>" + userBalance.getId() + "  new BigDecimal(amount  + profit)==>" + new BigDecimal(amount + profit));

                userService.increaseBalance(userBalance.getId(), new BigDecimal(amount + profit),new BigDecimal(amount));
            }

            /**暂时隐藏按照订单控制
            Integer controlOrderResult = this.getControlResult(vo);
            if (controlOrderResult == 1 || controlOrderResult == -1) {//订单优先
                controlVal = controlOrderResult;
            }
             **/
            log.info("type==>" + type + "  openPrice==>" + openPrice);

            if (controlVal==0) {
                if (type == 1) {//买涨
                    log.info(" 进入type=1");
                    if (close.doubleValue() < openPrice.doubleValue()) {  //实际跌 亏损处理
                        log.info(" 进入type=198行");
                        Double lossRatio = vo.getLossRatio();
                        lossRatio = lossRatio / 100;
                        Double loss = amount * lossRatio;

                        //更新订单
                        log.info(" 进入type=204行");

                        log.info("memberId==>" + memberId + "  orderId=>" + orderId + "  loss=>" + loss + "  updatedAt=>" + updatedAt.getTime());
                        this.userService.updateOrder(memberId, orderId, -1, new BigDecimal(loss), updatedAt.getTime(),close);
                        log.info("acceptCoinWallet.getId()==>" + userBalance.getId() + "  new BigDecimal(amount-loss)==>" + new BigDecimal(amount - loss));
                        //walletService.increaseBalance(acceptCoinWallet.getId(), new BigDecimal(amount-loss));

                        userService.increaseBalance(userBalance.getId(), new BigDecimal(amount - loss),new BigDecimal(amount));

                    } else if (close.doubleValue() > openPrice.doubleValue()) {//买涨 实际涨 盈利
                        Double profitRatio = vo.getProfitRatio();
                        profitRatio = profitRatio / 100;
                        Double profit = amount * profitRatio;
                        log.info("203行  profit==>" + profit);


                        this.userService.updateOrder(memberId, orderId, 1, new BigDecimal(profit), updatedAt.getTime(),close);

                        log.info("acceptCoinWallet.getId()==>" + userBalance.getId() + "  new BigDecimal(amount  + profit)==>" + new BigDecimal(amount + profit));

                        userService.increaseBalance(userBalance.getId(), new BigDecimal(amount + profit),new BigDecimal(amount));

                    } else if (close.doubleValue() == openPrice.doubleValue()) {//买涨 实际涨 盈利
                        Double profitRatio = vo.getProfitRatio();
                        profitRatio = profitRatio / 100;
                        Double profit = amount * profitRatio;
                        profit = 0D;
                        log.info("216行  profit==>" + 0);
                        this.userService.updateOrder(memberId, orderId, 11, new BigDecimal(profit), updatedAt.getTime(),close);
                        userService.increaseBalance(userBalance.getId(), new BigDecimal(amount),new BigDecimal(amount));

                    }


                } else {//买跌
                    log.info(" 进入type=241行");
                    if (close.doubleValue() < openPrice.doubleValue()) {//实际跌 实际跌 盈利
                        log.info(" 进入type=243行");
                        Double lossRatio = vo.getProfitRatio();
                        lossRatio = lossRatio / 100;
                        Double profit = amount * lossRatio;
                        //更新订单
                        log.info("229行...memberId=" + memberId + "orderId=" + orderId + " profit=>" + new BigDecimal(profit) + "updatedAt==>" + updatedAt.getTime());
                        this.userService.updateOrder(memberId, orderId, 1, new BigDecimal(profit), updatedAt.getTime(),close);

                        log.info("acceptCoinWallet.getId()==>" + userBalance.getId() + "  new BigDecimal(amount + profit)" + new BigDecimal(amount + profit));

                        userService.increaseBalance(userBalance.getId(), new BigDecimal(amount + profit),new BigDecimal(amount));

                    } else if (close.doubleValue() >= openPrice.doubleValue()) {//买跌  实际涨 亏损
                        Double lossRatio = vo.getLossRatio();
                        lossRatio = lossRatio / 100;
                        Double loss = amount * lossRatio;

                        log.info("239行...memberId=" + memberId + "orderId=" + orderId + " loss=>" + new BigDecimal(loss) + "updatedAt==>" + updatedAt.getTime());

                        this.userService.updateOrder(memberId, orderId, -1, new BigDecimal(loss), updatedAt.getTime(),close);

                        log.info("acceptCoinWallet.getId()==>" + userBalance.getId() + new BigDecimal(amount - loss));

                        userService.increaseBalance(userBalance.getId(), new BigDecimal(amount - loss),new BigDecimal(amount));

                    } else if (close.doubleValue() == openPrice.doubleValue()) {//买跌  实际涨 亏损
                        Double lossRatio = vo.getLossRatio();
                        lossRatio = lossRatio / 100;
                        Double loss = amount * lossRatio;
                        loss = 0D;
                        log.info("平======250行");
                        this.userService.updateOrder(memberId, orderId, 11, new BigDecimal(loss), updatedAt.getTime(),close);
                        userService.increaseBalance(userBalance.getId(), new BigDecimal(amount - 0),new BigDecimal(amount));
                    }


                }
            }





        }catch (Exception ex){
            ex.printStackTrace();
            log.info(ex.getMessage());
        }

    }





}
