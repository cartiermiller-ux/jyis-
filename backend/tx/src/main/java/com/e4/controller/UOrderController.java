package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.e4.constant.WalletLogEnum;
import com.e4.entity.AppConfig;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.WalletLog;
import com.e4.service.*;
import com.e4.utils.*;
import com.e4.vo.UOrderVO;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;


@Slf4j
@RestController
@RequestMapping("/uorder")
public class UOrderController {
    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private MemberWalletService walletService;

    @Resource
    private CoinService coinService;

    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    @Value("${exchange.max-cancel-times:-1}")
    private int maxCancelTimes;

    @Resource
    private LocaleMessageSourceService msService;

    @Resource
    private MemberService memberService;

    @Resource
    private ContractCoinService contractCoinService;

    @Resource
    private ContractOrderEntrustService contractOrderEntrustService;

//    @Resource
//    private MemberTransactionService memberTransactionService;

    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    private RestTemplate restTemplate;

//    @Resource
//    private ContractCoinMatchFactory contractCoinMatchFactory; // 合约引擎工厂

    @Resource
    private AppConfigService dAppConfigService;


    /**
     * 合约下单（开仓）- U本位
     * 二种操作类型：买入开多，卖出开多
     *
     *
     *
     */
    @RequestMapping("open")
    public MessageResult openOrder(
                                   @RequestParam(value = "contractCoinId") Long contractCoinId,// 合约交易对
                                   @RequestParam(value = "direction") Integer direction,// 1：买（平空）  2：卖（平多）
                                   @RequestParam(value = "type") Integer type,// 0：市价 1：限价 2：计划委托
                                   @RequestParam(value = "triggerPrice", required = false) BigDecimal triggerPrice,// 触发价格
                                   @RequestParam(value = "entrustPrice") BigDecimal entrustPrice,// 委托价格(计划委托时如为0：市价成交)
                                   @RequestParam(value = "leverage") Integer leverage,// 杠杆
                                   @RequestParam(value = "volume") BigDecimal volume,//直接输入USDT
                                   @RequestParam(value = "currency_name")String currency_name,
                                   HttpServletRequest request

    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        String lang=request.getParameter("lang");


        MemberContractWallet memberContractWallet= memberContractWalletService.findUSDTWalletByMemberId(uid);
        BigDecimal balance=memberContractWallet.getCoinBalance();//余额
        String  orignalSymbol="" ;//原始平台币

        if ("LSH".equals(currency_name)){
            orignalSymbol="LSH";
            currency_name="LTC";
        }
        if ("WWZ".equals(currency_name)){
            orignalSymbol="WWZ";
            currency_name="BCH";
        }
        if ("LZBF".equals(currency_name)){
            orignalSymbol="LZBF";
            currency_name="ETC";
        }
        if ("XGFC".equals(currency_name)){
            orignalSymbol="XGFC";
            currency_name="DASH";
        }
        if ("PMBM".equals(currency_name)){
            orignalSymbol="PMBM";
            currency_name="SOL";
        }

        String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin="+currency_name.toLowerCase();
        String result= HttpClientUtil.get(url,null,null);
        log.info("币种返回=>"+result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin=jsonObject.getJSONObject("data");
        BigDecimal currentPrice=null;//下单时价格
        if(resultCoin!=null) {
            currentPrice = resultCoin.getBigDecimal("close");
        }




        // 输入合法性检查
        if (direction == null || type == null || leverage == null || volume == null) {
            return MessageResult.error(500, "ILLEGAL_ARGUMENT");
        }
        if (direction != 0 && direction != 1) {
            return MessageResult.error(500, "ILLEGAL_ARGUMENT");
        }
        if (type != 0 && type != 1 && type != 2) {
            return MessageResult.error(500, "ILLEGAL_ARGUMENT");
        }



        // 获取合约倍数

        // 限价单及计划委托单需要输入委托价格
        if (type == 1 || type == 2) {
            if (entrustPrice == null) {
                return MessageResult.error(500, "INPUT_COMMISSION_PRICE");
            }
        }

//        // 用户是否被禁止交易
//        if (authMember.getTransactionStatus().equals(BooleanEnum.IS_FALSE)) {
//            return MessageResult.error(500, msService.getMessage("CANNOT_TRADE"));
//        }




        // 开仓，检查保证金是否足够
        /**
         * 本段代码涉及到合约保证金的计算
         * 在开仓操作下，需要计算所有持仓订单和委托订单的保证金，不局限于本币种
         *
         */
        // 0、计算当前开仓订单所需保证金
        // 合约张数 * 合约面值 / 合约倍数 （该计算方式适合于金本位，即USDT作为保证金模式）
        BigDecimal principalAmount = volume.divide(new BigDecimal(leverage), 2, BigDecimal.ROUND_HALF_UP);

        String open_swap_order_fee="0";
        try {
            AppConfig dAppConfig = dAppConfigService.findOne(8L);
            open_swap_order_fee = dAppConfig.getValue();
        }catch (Exception e){
            e.printStackTrace();
        }


        // 1、计算开仓手续费(合约张数 * 合约面值 * 开仓费率）
        BigDecimal openFee = principalAmount.multiply(new BigDecimal(open_swap_order_fee));

        // 当前账户为逐仓模式时，只需比较可用余额
        BigDecimal principalAmountAll=principalAmount.add(openFee);
        log.info("principalAmountAll==>"+principalAmountAll+"  balance==>"+balance);
        if (principalAmountAll.compareTo(balance) > 0|| balance.doubleValue() <=0) {
            if ("zh".equals(lang)){
                return MessageResult.error(500, "合约账户余额不足");
            }else {
                return MessageResult.error(500, "Insufficient balance in the contract account");
            }
        }


        // 计划委托中的触发价格需要大于0
//        if(type == 2) {
//            if(triggerPrice.compareTo(BigDecimal.ZERO) <= 0) {
//                return MessageResult.error(500, "TRIGGER_PRICE1");
//            }
//            if(entrustPrice.compareTo(BigDecimal.ZERO) < 0) {
//                return MessageResult.error(500, "TRIGGER_PRICE2");
//            }
//        }
        // 新建合约委托单
        ContractOrderEntrust orderEntrust = new ContractOrderEntrust();
        orderEntrust.setOrignalSymbol(orignalSymbol);
        orderEntrust.setCategory(0);

        orderEntrust.setContractId(contractCoinId); // 股票外汇ID
        orderEntrust.setMemberId(uid); // 用户ID
        orderEntrust.setSymbol(currency_name); // 交易对符号

        orderEntrust.setCoinSymbol(currency_name); // 币种符号
        orderEntrust.setDirection(direction); // 开仓方向：做多/做空
        orderEntrust.setContractOrderEntrustId(GeneratorUtil.getOrderId("S"));
        orderEntrust.setVolume(volume); // 开仓张数
        orderEntrust.setTradedVolume(BigDecimal.ZERO); // 已交易数量
        orderEntrust.setTradedPrice(BigDecimal.ZERO); // 成交价格
        orderEntrust.setPrincipalUnit("USDT"); // 保证金单位
        orderEntrust.setPrincipalAmount(principalAmount); // 保证金数量
        orderEntrust.setCreateTime(DateUtil.getTimeMillis()); // 开仓时间
        orderEntrust.setType(type);
        orderEntrust.setTriggerPrice(triggerPrice); // 触发价
        orderEntrust.setEntrustPrice(entrustPrice); // 委托价格
        orderEntrust.setEntrustType(0); // 0:开仓 1:平仓
        orderEntrust.setTriggeringTime(0L); // 触发时间，暂时无效

        orderEntrust.setProfitAndLoss(BigDecimal.ZERO); // 盈亏（仅平仓计算）
        //orderEntrust.setPatterns(memberContractWallet.getUsdtPattern()); // 仓位模式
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

        try {
            String targetProfitPrice = request.getParameter("targetProfitPrice");
            if (StringUtils.isNotEmpty(targetProfitPrice)) {
                orderEntrust.setTargetProfitPrice(new BigDecimal(targetProfitPrice));
            }else{
                orderEntrust.setTargetProfitPrice(new BigDecimal("0.00"));
            }
        }catch (Exception ex){
            ex.printStackTrace();
            orderEntrust.setTargetProfitPrice(new BigDecimal("0.00"));
        }

        try {
            String stopLossPrice = request.getParameter("stopLossPrice");
            if (StringUtils.isNotEmpty("stopLossPrice")) {
                stopLossPrice=stopLossPrice.trim();
                System.out.println("stopLossPrice==>"+stopLossPrice);
                if (!stopLossPrice.isEmpty()) {
                    orderEntrust.setStopLossPrice(new BigDecimal(stopLossPrice));
                }
            }else{
                orderEntrust.setStopLossPrice(new BigDecimal("0.00"));
            }
        }catch (Exception e){
            e.printStackTrace();
            orderEntrust.setStopLossPrice(new BigDecimal("0.00"));
        }
        orderEntrust.setOvernightMoney(new BigDecimal(0));
        Integer isFutureTrader= this.memberService.isFutureTrader(uid);
        if (isFutureTrader!=null&&isFutureTrader==1) {//合约交易员
            orderEntrust.setTraderOrderType(1);//0:普通订单  1：交易员订单   2：其他跟随的订单
        }
        String account= this.memberService.getAccount(uid);
        orderEntrust.setAccount(account);
        // 保存委托单


        // 冻结保证金 + 手续费(限价或者市价时，冻结资金，计划委托不冻结资金)
        //if(type == ContractOrderType.LIMIT_PRICE || type == ContractOrderType.MARKET_PRICE) {
        //BigDecimal  principalAmount1= principalAmount.add(openFee);

        Long walletId= memberContractWallet.getId();
        log.info("钱包id="+walletId);
        this.memberContractWalletService.decreaseUsdtBalance(walletId, principalAmountAll);
        ContractOrderEntrust retObj = contractOrderEntrustService.save(orderEntrust);

        this.memberContractWalletService.handleFee(uid, openFee);

        if (retObj != null) {

            if (isFutureTrader!=null&&isFutureTrader==1) {//合约交易员
                // 发送消息至Kafka系统
                kafkaTemplate.send("swap-trader-open", JSON.toJSONString(retObj));
            }

            String url2 = "http://127.0.0.1:6004/market/v2/uorder/submit2Redis";
            //
            UOrderVO vo = new UOrderVO();
            vo.setCategory(0);
            vo.setId(retObj.getId());
            vo.setDirection(retObj.getDirection());
            vo.setPrincipalAmount(principalAmount);//保证金 不包括手续费
            vo.setVolume(volume);
            vo.setLeverage(retObj.getLeverage());
            vo.setOpenPrice(retObj.getOpenPrice());
            vo.setCoinSymbol(retObj.getCoinSymbol());


            if (retObj.getTargetProfitPrice()!=null&&retObj.getTargetProfitPrice().doubleValue()>0) {
                vo.setTargetProfitPrice(retObj.getTargetProfitPrice());
            }else {
                vo.setTargetProfitPrice(BigDecimal.ZERO);
            }

            if (retObj.getStopLossPrice()!=null&&retObj.getStopLossPrice().doubleValue()>0) {
                vo.setStopLossPrice(retObj.getStopLossPrice());
            }else {
                vo.setStopLossPrice(BigDecimal.ZERO);
            }





            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Object> entity = new HttpEntity<>(vo, headers);
            restTemplate.postForEntity(url2, entity, String.class);

            /**
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("symbol", currency_name);
            jsonObj.put("walletId", memberContractWallet.getId());
            kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));
             **/

            log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>isFutureTrader=="+isFutureTrader);
            // 返回结果
            MessageResult result1 = MessageResult.success(msService.getMessage("SWAP_SUCCESS"));
            result1.setData(retObj);
            return result1;
        } else {
            // 返回结果
            MessageResult result2 = MessageResult.error(msService.getMessage("SWAP_FAILED"));
            result2.setData(null);
            return result2;
        }
    }

}
