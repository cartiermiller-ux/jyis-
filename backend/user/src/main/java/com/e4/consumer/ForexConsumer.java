package com.e4.consumer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.*;
import com.e4.service.*;

import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Slf4j
@Component
public class ForexConsumer {
    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    @Resource
    private AppConfigService dAppConfigService;
    @Resource
    private AppConfigService appConfigService;

    @Resource
    private PositionService positionService;

    @Resource
    private MemberContractWalletService memberContractWalletService;
    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private MemberService memberService;

    @Resource
    private CopyTraderMemberService copyTraderMemberService;
    @KafkaListener(topics = {"forex-trader-open"},groupId = "forex")
    public void handle(String content) {
        log.info("合约跟单-跟单用户swap-trader-open,data={}", content);

        JSONObject json = JSON.parseObject(content);
        Long traderUid=json.getLong("memberId");
        String coinSymbol=json.getString("coinSymbol");
        Long contractId=json.getLong("contractId");
        BigDecimal currentPrice=json.getBigDecimal("currentPrice");
        String symbol=json.getString("symbol");
        BigDecimal openPrice=json.getBigDecimal("openPrice");
        Integer direction=json.getInteger("direction");
        Integer leverage=json.getInteger("leverage");
        Integer type = json.getInteger("type");// 0：市价 1：限价 2：计划委托
        Integer digits=json.getInteger("digits");
        Integer entrustType=json.getInteger("entrustType");

        BigDecimal entrustPrice=json.getBigDecimal("entrustPrice");

        String open_swap_order_fee="0";
        try {
            AppConfig dAppConfig = dAppConfigService.findOne(8L);
            open_swap_order_fee = dAppConfig.getValue();
        }catch (Exception e){
            e.printStackTrace();
        }
        //查询跟单用户
        List<CopyTraderMember> copyTraderMemberList= this.copyTraderMemberService.findFollowerList(traderUid);
        if (copyTraderMemberList!=null&&copyTraderMemberList.size()>0){
            for (CopyTraderMember copyTraderMember : copyTraderMemberList) {
                Long copyTraderId=copyTraderMember.getTraderId();
                Long  memberId=copyTraderMember.getUid();//普通用户UID
                Member member=memberService.findOne(memberId);

                BigDecimal  allInvestAmount=copyTraderMember.getAllInvestAmount();//投资总金额
                Integer followerCategory= copyTraderMember.getFollowerCategory();//0:固定金额 1：固定比例
                BigDecimal amountPerOrder= copyTraderMember.getAmountPerOrder();

                BigDecimal sl= copyTraderMember.getSl();//止损价
                BigDecimal tp= copyTraderMember.getTp();

                BigDecimal balance= copyTraderMember.getBalance();

                //
                BigDecimal volume=BigDecimal.ZERO;
                if (followerCategory==0){
                    volume=amountPerOrder;
                }

                Position position=new Position();
                if (entrustType==2) {
                    position.setEntrustPrice(entrustPrice);
                    position.setEntrustType(2);//限价
                }else {
                    position.setEntrustType(1);//市价
                }

                position.setDirection(direction);

                position.setDigits(digits);
                position.setVolume(volume);//多少手

                BigDecimal principalAmount=new BigDecimal(0);
                if ("GOLD".equals(symbol)||"XAUUSD".equals(symbol)){//黄金
                    //double a=0.01*100*2648/200;//黄金保证金 手数*100盎司*当前买入卖出价/杠杆
                    //System.out.println(a);


                    principalAmount=volume.multiply(BigDecimal.valueOf(100)).multiply(openPrice);
                    principalAmount=principalAmount.divide(BigDecimal.valueOf(leverage));

                }else {
                    principalAmount = getBond(volume, leverage, symbol);
                }

                if (balance.doubleValue() >= volume.doubleValue()) {


                    position.setPrincipalAmount(principalAmount);//保证金

                    position.setMemberId(memberId);
                    position.setLogin(member.getEmail());

                    position.setSymbol(symbol);

                    position.setCreateDate(new Date());


                    position.setOpenPrice(openPrice);//开仓价
                    position.setClosePrice(openPrice);//当前价
                    position.setCurrentPrice(openPrice);


                    if (sl != null && sl.doubleValue() > 0) {
                        position.setStopLossPrice(sl);
                    } else {
                        position.setStopLossPrice(new BigDecimal(0));
                    }
                    if (tp != null && tp.doubleValue() > 0) {
                        position.setTargetProfitPrice(tp);
                    } else {
                        position.setTargetProfitPrice(new BigDecimal(0));
                    }

                    position.setComment("Open New Trade");
                    position.setCreateDate(new Date());
                    position.setStatus(1);
                    if (leverage == null || leverage == 0) {
                        leverage = 100;//默认100倍杠杆
                    }
                    position.setLeverage(leverage);
                    //
                    AppConfig dAppConfig = appConfigService.findOne(8L);
                    String feeRatio = dAppConfig.getValue();
                    if (StringUtils.isBlank(feeRatio)) {
                        feeRatio = "0";
                    }


                    BigDecimal openFee = principalAmount.multiply(new BigDecimal(feeRatio));
                    BigDecimal principalAmount1 = principalAmount.add(openFee);
                    position.setOpenFee(openFee);

                    this.copyTraderMemberService.decreaseUsdtBalance(copyTraderId, principalAmount1);
                    //

                    position.setTraderOrderType(2);//0:普通订单  1：交易员订单   2：其他跟随的订单


                    boolean result = positionService.savePosition(position, member, principalAmount);
                }



            }
        }





    }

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
    public BigDecimal getPrice(String code) {
        String url = "http://127.0.0.1:6004/market/market/forex/getPrice2?code=" + code;
        String result = HttpClientUtil.get(url, null, null);
        log.info("币种返回=>" + result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin = jsonObject.getJSONObject("data");
        BigDecimal currentPrice = null;//下单时价格
        if (resultCoin != null) {
            currentPrice = resultCoin.getBigDecimal("close");
        }
        return currentPrice;
    }
}
