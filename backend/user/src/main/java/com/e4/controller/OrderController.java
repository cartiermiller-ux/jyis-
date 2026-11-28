package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.MessageResult;
import com.e4.vo.ForexVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController extends BaseController {
    @PostMapping("resetTPSL")
    public MessageResult resetTPSL(
            HttpServletRequest request,
            @RequestParam(value = "orderId") Long orderId//订单ID

    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Position order=positionService.getById(orderId);
        String tp=request.getParameter("tp");
        if (StringUtils.isNotBlank(tp)) {
            order.setTargetProfitPrice(new BigDecimal(tp));
        }
        String sl=request.getParameter("sl");
        if (StringUtils.isNotBlank(sl)) {
            order.setStopLossPrice(new BigDecimal(sl));
        }
        this.positionService.updateById(order);
        return MessageResult.success();
    }

    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    @Resource
    private AppConfigService appConfigService;

    @RequestMapping("openFeeRatio")
    public MessageResult  openFeeRatio(){
        AppConfig dAppConfig = appConfigService.findOne(8L);
        String feeVal = dAppConfig.getValue();
        MessageResult messageResult = new MessageResult();
        messageResult.setData(feeVal);
        return messageResult;
    }

    @PostMapping("/closePosition")
    public MessageResult closePosition(@RequestParam("positionId") Long positionId,@RequestParam("symbol")String symbol) {
        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();
            BigDecimal currentPrice= this.getPrice(symbol);

            MemberContractWallet memberWallet = memberContractWalletService.findUSDTWalletByMemberId(memberId);

            // [外汇单控] 若该订单设置了单控且控制未到期，则按单控收益率平仓
            try {
                Object controlObj = redisTemplate.opsForValue().get("forexOrderControl:" + positionId);
                if (controlObj != null) {
                    JSONObject cfg = JSONObject.parseObject(controlObj.toString());
                    if (cfg.getLongValue("endMs") > System.currentTimeMillis()) {
                        Position position = this.positionService.getById(positionId);
                        if (position != null && position.getMemberId() != null
                                && position.getMemberId().equals(memberId)
                                && position.getStatus() != null && position.getStatus() == 1) {
                            BigDecimal principal = position.getPrincipalAmount();
                            BigDecimal rate = BigDecimal.valueOf(cfg.getDoubleValue("targetRate"));
                            BigDecimal forced = principal.multiply(rate).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
                            boolean ok = this.positionService.closePositionControlled(positionId, memberWallet.getId(), forced, currentPrice);
                            if (ok) {
                                redisTemplate.delete("forexOrderControl:" + positionId);
                                return MessageResult.success();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            boolean result = this.positionService.closePosition(positionId,memberWallet.getId(),currentPrice);

            if (result) {
                MessageResult messageResult = MessageResult.success();
                return messageResult;
            }else {
                MessageResult messageResult = MessageResult.error(502, "Closing position failed");
                return messageResult;
            }
        } else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }


    @Resource
    private PositionService positionService;

    @Resource
    private MemberService memberService;

    @Resource
    private RedisTemplate redisTemplate;

    public BigDecimal getBond(BigDecimal volume,Integer leverage,String  coin) {
        ValueOperations valueOperations = redisTemplate.opsForValue();
        coin=coin.toUpperCase();
        if (coin.startsWith("USD")){  //直接标的例如 USDJPY
            BigDecimal unit=new BigDecimal(100000);
            BigDecimal principalAmount=volume.multiply(unit).divide(new BigDecimal(leverage));
            return principalAmount;
        }else if (coin.endsWith("USD")){  //间接标的例如 AUDUSD
            Object obj=null;
            BigDecimal unit=new BigDecimal(100000);


            BigDecimal bidPrice=this.getPrice(coin);
            unit=unit.multiply(bidPrice);
            BigDecimal principalAmount=volume.multiply(unit).divide(new BigDecimal(leverage));
            log.info(coin+"保证金====>"+principalAmount);
            return principalAmount;
        }else {//例如AUDJPY这种没有USD的
            //          double bzj= 0.01*100000*96.809/200;//  AUDJPY  手数*100000*价格/杠杆/支付币对USD汇率
//        System.out.println("保证金==>"+bzj/149.114);
            BigDecimal unit=new BigDecimal(100000);
            Object obj=null;
            obj = valueOperations.get(coin);
            BigDecimal bidPrice=this.getPrice(coin);
            unit=unit.multiply(bidPrice);
            //
            String rightCoin= coin.substring(3,6);
            String newCoin= rightCoin+"USD";

            BigDecimal newBidPrice=this.getPrice(newCoin);

            BigDecimal principalAmount=volume.multiply(unit).divide(new BigDecimal(leverage));
            principalAmount=principalAmount.divide(newBidPrice);
            return principalAmount;
        }




    }


    @Resource
    private ForexService forexService;

    @Resource
    private MemberContractWalletService memberContractWalletService;


    @RequestMapping("/submitOrder")
    public MessageResult submitOrder(HttpServletRequest request,
                                     @RequestParam("direction") Integer direction,//1:买入 2:卖出
                                     @RequestParam("entrustType") Integer entrustType,//0:市价 1:限价
                                     @RequestParam("volume") BigDecimal volume,
                                     @RequestParam("symbol")String symbol,
                                     @RequestParam("sl") BigDecimal sl,
                                     @RequestParam("leverage") Integer leverage,
                                     @RequestParam("tp") BigDecimal tp) {
        ValueOperations valueOperations = redisTemplate.opsForValue();

        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();
            Member member= this.memberService.findOne(memberId);
            if (member==null){
                MessageResult messageResult = MessageResult.error(4000, "User Not Found");
            }


            //
            Long currentUid = StpUtil.getLoginIdAsLong();
            MemberContractWallet data= memberContractWalletService.findUSDTWalletByMemberId(currentUid);
            BigDecimal balance= data.getCoinBalance();
            //
            Position position=new Position();

            if (entrustType==1) {
                String entrustPrice = request.getParameter("entrustPrice");//限价时的价格
                position.setEntrustPrice(new BigDecimal(entrustPrice));
                position.setEntrustType(1);//限价
            }else {
                position.setEntrustType(0);//市价
            }

            position.setDirection(direction);

            Forex forex= this.forexService.findByCode(symbol);

            position.setDigits(forex.getDigits());

            position.setVolume(volume);//多少手

            BigDecimal principalAmount=new BigDecimal(0);
            if ("GOLD".equals(symbol)||"XAUUSD".equals(symbol)){//黄金
                //double a=0.01*100*2648/200;//黄金保证金 手数*100盎司*当前买入卖出价/杠杆
                //System.out.println(a);

                BigDecimal bidPrice=this.getPrice("GOLD");

                principalAmount=volume.multiply(BigDecimal.valueOf(100)).multiply(bidPrice);
                principalAmount=principalAmount.divide(BigDecimal.valueOf(leverage));

            }else {
                principalAmount = getBond(volume, leverage, symbol);
            }
            if (balance==null||balance.doubleValue()< volume.doubleValue()){
                return MessageResult.error(502, "Insufficient account balance");
            }


            position.setPrincipalAmount(principalAmount);//保证金

            position.setMemberId(memberId);
            position.setLogin(member.getEmail());

            position.setSymbol(symbol);

            position.setCreateDate(new Date());




            BigDecimal openPrice=this.getPrice(symbol);
                position.setOpenPrice(openPrice);//开仓价
                position.setClosePrice(openPrice);//当前价
                position.setCurrentPrice(openPrice);


            if (sl!=null&&sl.doubleValue()>0){
                position.setStopLossPrice(sl);
            }else {
                position.setStopLossPrice(new BigDecimal(0));
            }
            if (tp!=null&&tp.doubleValue()>0){
                position.setTargetProfitPrice(tp);
            }else {
                position.setTargetProfitPrice(new BigDecimal(0));
            }

            position.setComment("Open New Trade");
            position.setCreateDate(new Date());
            position.setStatus(1);
            if (leverage==null||leverage==0){
                leverage=100;//默认100倍杠杆
            }
            position.setLeverage(leverage);
            //
            AppConfig dAppConfig = appConfigService.findOne(8L);
            String feeRatio = dAppConfig.getValue();
            if (StringUtils.isBlank(feeRatio)){
                feeRatio="0";
            }


            BigDecimal openFee = principalAmount.multiply(new BigDecimal(feeRatio));
            BigDecimal  principalAmount1= principalAmount.add(openFee);
            position.setOpenFee(openFee);
            MemberContractWallet memberWallet = memberContractWalletService.findUSDTWalletByMemberId(memberId);
            this.memberContractWalletService.decreaseUsdtBalance(memberWallet.getId(), principalAmount1);
            //
            Integer isFutureTrader= this.memberService.isForexTrader(memberId);
            if (isFutureTrader!=null&&isFutureTrader==1) {//合约交易员
                position.setTraderOrderType(1);//0:普通订单  1：交易员订单   2：其他跟随的订单
            }

            boolean result=positionService.savePosition(position, member,principalAmount);
            if (result) {
                //
                if (isFutureTrader!=null&&isFutureTrader==1) {//合约交易员
                    // 发送消息至Kafka系统
                    kafkaTemplate.send("forex-trader-open", JSON.toJSONString(position));
                }

                return MessageResult.success();
            }else {
                return MessageResult.error(502,"Failed to submit order");
            }

        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }

    @Resource
    WalletLogService walletLogService;

    @RequestMapping("/getPositionList")
    public MessageResult getPositionList(@RequestParam("status") Integer status,HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();
            String symbol = request.getParameter("symbol");
            List<Position> list = this.positionService.getPositionList(status, memberId,symbol);

            // [外汇单控] 控制窗口内，持仓列表返回按目标收益率计算的盈亏
            try {
                ValueOperations valueOperations = redisTemplate.opsForValue();
                long nowMs = System.currentTimeMillis();
                if (list != null && list.size() > 0) {
                    for (Position position : list) {
                        if (position.getStatus() == null || position.getStatus() != 1) {
                            continue;
                        }
                        Object obj = valueOperations.get("forexOrderControl:" + position.getId());
                        if (obj == null) {
                            continue;
                        }
                        JSONObject cfg = JSONObject.parseObject(obj.toString());
                        long endMs = cfg.getLongValue("endMs");
                        if (endMs > nowMs && position.getPrincipalAmount() != null) {
                            BigDecimal pnl = position.getPrincipalAmount()
                                    .multiply(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")))
                                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
                            position.setProfitAndLoss(pnl);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            MessageResult messageResult = MessageResult.success();
            messageResult.setData(list);
            return messageResult;
        } else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }
    @RequestMapping("/getPositionHistoryList")
    public MessageResult getPositionHistoryList(@RequestParam("status") Integer status,HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();
            String symbol = request.getParameter("symbol");
            List<Position> list = this.positionService.getPositionList(status, memberId,symbol);
            if (list!=null&&list.size()>0){
                for (Position position:list){
                    Date createDate= position.getCreateDate();
                    if (createDate!=null){
                        position.setCreateTime(createDate.getTime());
                    }
                }
            }
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(list);
            return messageResult;
        } else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }




}
