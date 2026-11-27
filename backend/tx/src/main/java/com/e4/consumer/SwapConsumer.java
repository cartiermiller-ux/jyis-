package com.e4.consumer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.AppConfig;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.CopyTraderMember;
import com.e4.entity.MemberContractWallet;
import com.e4.service.AppConfigService;
import com.e4.service.ContractOrderEntrustService;
import com.e4.service.CopyTraderMemberService;
import com.e4.service.MemberContractWalletService;
import com.e4.utils.ContractOrderEntrustStatus;
import com.e4.utils.DateUtil;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Component
public class SwapConsumer {
    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    @Resource
    private AppConfigService dAppConfigService;

    @Resource
    private ContractOrderEntrustService contractOrderEntrustService;
    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    private CopyTraderMemberService copyTraderMemberService;
    @KafkaListener(topics = {"swap-trader-open"},groupId = "swap")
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
        BigDecimal entrustPrice=json.getBigDecimal("entrustPrice");
        BigDecimal triggerPrice=json.getBigDecimal("triggerPrice");
        Long id=json.getLong("id");

        String open_swap_order_fee="0";
        try {
            AppConfig dAppConfig = dAppConfigService.findOne(8L);
            open_swap_order_fee = dAppConfig.getValue();
        }catch (Exception e){
            e.printStackTrace();
        }
        //查询跟单用户
        List<CopyTraderMember> copyTraderMemberList= this.copyTraderMemberService.findFollowerList(traderUid,0);
        if (copyTraderMemberList!=null&&copyTraderMemberList.size()>0){
            for (CopyTraderMember copyTraderMember : copyTraderMemberList) {
                Long  uid=copyTraderMember.getUid();//普通用户UID
                BigDecimal  allInvestAmount=copyTraderMember.getAllInvestAmount();//投资总金额
                Integer followerCategory= copyTraderMember.getFollowerCategory();//0:固定金额 1：固定比例
                BigDecimal amountPerOrder= copyTraderMember.getAmountPerOrder();

                BigDecimal sl= copyTraderMember.getSl();//止损价
                BigDecimal tp= copyTraderMember.getTp();

                //
                BigDecimal volume=BigDecimal.ZERO;
                if (followerCategory==0){
                    volume=amountPerOrder;
                }

                ContractOrderEntrust orderEntrust = new ContractOrderEntrust();
                orderEntrust.setCopyId(id);

                orderEntrust.setOrignalSymbol("");
                orderEntrust.setCategory(0);//0:虚拟币 1：股票 2：外汇 3：其他待定

                orderEntrust.setContractId(contractId); // 股票外汇ID
                orderEntrust.setMemberId(uid); // 用户ID
                orderEntrust.setSymbol(symbol); // 交易对符号

                orderEntrust.setCoinSymbol(symbol); // 币种符号
                orderEntrust.setDirection(direction); // 开仓方向：做多/做空
                orderEntrust.setContractOrderEntrustId(GeneratorUtil.getOrderId("S"));
                orderEntrust.setVolume(volume); // 开仓张数
                orderEntrust.setTradedVolume(BigDecimal.ZERO); // 已交易数量
                orderEntrust.setTradedPrice(BigDecimal.ZERO); // 成交价格
                orderEntrust.setPrincipalUnit("USDT"); // 保证金单位
                orderEntrust.setPrincipalAmount(volume); // 保证金数量
                orderEntrust.setCreateTime(DateUtil.getTimeMillis()); // 开仓时间
                orderEntrust.setType(type);
                if (triggerPrice!=null) {
                    orderEntrust.setTriggerPrice(triggerPrice); // 触发价
                }else {
                    orderEntrust.setTriggerPrice(BigDecimal.ZERO);
                }

                if (type == 1 || type == 2) {
                    orderEntrust.setEntrustPrice(entrustPrice); // 委托价格
                }
                orderEntrust.setEntrustType(0); // 0:开仓 1:平仓
                orderEntrust.setTriggeringTime(0L); // 触发时间，暂时无效

                orderEntrust.setProfitAndLoss(BigDecimal.ZERO); // 盈亏（仅平仓计算）
                //orderEntrust.setPatterns(memberContractWallet.getUsdtPattern()); // 仓位模式

                BigDecimal openFee = volume.multiply(new BigDecimal(open_swap_order_fee));
                orderEntrust.setOpenFee(openFee); // 开仓手续费
                if (type == 0) {
                    orderEntrust.setStatus(3);//委托成功
                }else {
                    orderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_ING); // 委托状态：委托中
                }
                orderEntrust.setCurrentPrice(currentPrice);
                orderEntrust.setOpenPrice(currentPrice);//开仓价
                orderEntrust.setIsBlast(0); // 不是爆仓单
                orderEntrust.setCloseStatus(0);//没有平仓

                orderEntrust.setLeverage(leverage);//杠杆倍数 07-17

                if(type == 2) { // 是否是计划委托单
                    orderEntrust.setIsFromSpot(1);
                }else{
                    orderEntrust.setIsFromSpot(0);
                }

                if (tp!=null&&tp.doubleValue()>0) {
                    try {
                        BigDecimal targetProfitPrice=BigDecimal.ZERO;
                        if (tp.doubleValue()>0){
                            if (tp.doubleValue()>=1){//tp是  20%这样的数字
                                tp=tp.divide(new BigDecimal(100));
                            }
                            targetProfitPrice= tp.add(BigDecimal.ONE).multiply(openPrice);
                        }
                        orderEntrust.setTargetProfitPrice(targetProfitPrice);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        orderEntrust.setTargetProfitPrice(new BigDecimal("0.00"));
                    }
                }else {
                    orderEntrust.setTargetProfitPrice(new BigDecimal("0.00"));
                }

                if (sl!=null&&sl.doubleValue()>0) {
                    try {
                        BigDecimal stopLossPrice=BigDecimal.ZERO;
                        if (sl.doubleValue()>0){
                            if (sl.doubleValue()>=1){//tp是  20%这样的数字
                                sl=sl.divide(new BigDecimal(100));
                            }
                            stopLossPrice= BigDecimal.ONE.subtract(sl).multiply(openPrice);
                        }
                        orderEntrust.setStopLossPrice(stopLossPrice);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        orderEntrust.setStopLossPrice(new BigDecimal("0.00"));
                    }
                }else {
                    orderEntrust.setStopLossPrice(new BigDecimal("0.00"));
                }

                orderEntrust.setOvernightMoney(new BigDecimal(0));
                orderEntrust.setTraderUid(traderUid);
                orderEntrust.setTraderOrderType(2);//0:普通订单  1：交易员订单   2：其他跟随的订单

                MemberContractWallet memberContractWallet= memberContractWalletService.findUSDTWalletByMemberId(uid);
                BigDecimal principalAmount = volume;

                BigDecimal balance=memberContractWallet.getCoinBalance();//余额
                BigDecimal  principalAmount1= principalAmount.add(openFee);
                log.info("principalAmount本金={},balance余额={}",principalAmount1,balance);
                if (principalAmount1.compareTo(balance) <= 0) {
                    log.info("跟单开始扣款...");
                    this.memberContractWalletService.decreaseUsdtBalance(memberContractWallet.getId(), principalAmount1);
                    log.info("跟单开始保存订单...");
                    contractOrderEntrustService.save(orderEntrust);
                }


            }
        }





    }
}
