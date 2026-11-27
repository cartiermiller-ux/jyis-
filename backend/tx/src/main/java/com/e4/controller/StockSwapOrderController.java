package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.*;
import com.e4.entity.AppConfig;
import com.e4.service.*;
import com.e4.utils.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.math.BigDecimal;


@Slf4j
@RestController
@RequestMapping("/stockSwapOrder")
public class StockSwapOrderController {


    @Resource
    private StockService stockService;

    @Resource
    private AppConfigService dAppConfigService;

    /**
     * 合约下单（开仓）- U本位
     * 二种操作类型：买入开多，卖出开多
     *
     *
     * @return
     */
    @RequestMapping("open")
    public MessageResult openOrder(
                                   @RequestParam(value = "contractCoinId") Long contractCoinId,// 合约交易对
                                   @RequestParam(value = "direction") Integer direction,// 1：买（平空）  2：卖（平多）
                                   @RequestParam(value = "type") Integer type,// 0：市价 1：限价 2：计划委托
                                   @RequestParam(value = "triggerPrice", required = false) BigDecimal triggerPrice,// 触发价格
                                   @RequestParam(value = "entrustPrice") BigDecimal entrustPrice,// 委托价格(计划委托时如为0：市价成交)
                                   @RequestParam(value = "leverage") Integer leverage,//杠杆
                                   @RequestParam(value = "volume") BigDecimal volume,// 委托数量（张）
                                   @RequestParam("currencyName")String currencyName,
                                   @RequestParam("category")Integer category,
                                   HttpServletRequest request

    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long currentUid = StpUtil.getLoginIdAsLong();

        MemberContractWallet memberWallet = memberContractWalletService.findUSDTWalletByMemberId(currentUid);
        BigDecimal balance=memberWallet.getCoinBalance();

        String url = "http://127.0.0.1:6004/market/stock/redis/getStock?code="+currencyName;
        String result= HttpClientUtil.get(url,null,null);
        System.out.println("币种返回=>"+result.toString());
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONObject resultCoin=jsonObject.getJSONObject("data");
        System.out.println("resultCoin==>"+resultCoin.toJSONString());
        BigDecimal currentPrice=null;
        if(resultCoin!=null) {
            currentPrice = resultCoin.getBigDecimal("close");
        }
        Stock stock=this.stockService.findOne(currencyName);



        // 输入合法性检查
        if (direction == null || type == null || leverage == null || volume == null) {
            return MessageResult.error(500, msService.getMessage("ILLEGAL_ARGUMENT"));
        }
        if (direction != ContractOrderDirection.BUY && direction != ContractOrderDirection.SELL) {
            return MessageResult.error(500, msService.getMessage("ILLEGAL_ARGUMENT"));
        }
        if (type != ContractOrderType.MARKET_PRICE && type != ContractOrderType.LIMIT_PRICE && type != ContractOrderType.SPOT_LIMIT) {
            return MessageResult.error(500, msService.getMessage("ILLEGAL_ARGUMENT"));
        }



        // 获取合约倍数

        // 限价单及计划委托单需要输入委托价格
        if (type == ContractOrderType.LIMIT_PRICE || type == ContractOrderType.SPOT_LIMIT) {
            if (entrustPrice == null) {
                return MessageResult.error(500, msService.getMessage("INPUT_COMMISSION_PRICE"));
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
        BigDecimal principalAmount = volume;

        AppConfig dAppConfig = dAppConfigService.findOne(8L);
        String open_swap_order_fee = dAppConfig.getValue();

        // 1、计算开仓手续费(合约张数 * 合约面值 * 开仓费率）
        BigDecimal openFee = volume.multiply(new BigDecimal(open_swap_order_fee));

        // 当前账户为逐仓模式时，只需比较可用余额

            if (principalAmount.add(openFee).compareTo(balance) > 0) {
                return MessageResult.error(500, msService.getMessage("SWAP_BALANCE_NOT_ENOUGH"));
            }


        // 计划委托中的触发价格需要大于0
        if(type == ContractOrderType.SPOT_LIMIT) {
            if(triggerPrice.compareTo(BigDecimal.ZERO) <= 0) {
                return MessageResult.error(500, msService.getMessage("TRIGGER_PRICE1"));
            }
            if(entrustPrice.compareTo(BigDecimal.ZERO) < 0) {
                return MessageResult.error(500, msService.getMessage("TRIGGER_PRICE2"));
            }
        }
        // 新建合约委托单
        ContractOrderEntrust orderEntrust = new ContractOrderEntrust();
        orderEntrust.setCategory(category);

        orderEntrust.setContractId(stock.getId()); // 股票外汇ID
        orderEntrust.setMemberId(currentUid); // 用户ID
        orderEntrust.setSymbol(currencyName); // 交易对符号

        orderEntrust.setCoinSymbol(currencyName); // 币种符号
        orderEntrust.setDirection(direction); // 开仓方向：做多/做空
        orderEntrust.setContractOrderEntrustId(GeneratorUtil.getOrderId("S"));
        orderEntrust.setVolume(volume); // 开仓张数
        orderEntrust.setTradedVolume(BigDecimal.ZERO); // 已交易数量
        orderEntrust.setTradedPrice(BigDecimal.ZERO); // 成交价格
        orderEntrust.setPrincipalUnit("USDT"); // 保证金单位
        orderEntrust.setPrincipalAmount(volume); // 保证金数量
        orderEntrust.setCreateTime(DateUtil.getTimeMillis()); // 开仓时间
        orderEntrust.setType(type);
        orderEntrust.setTriggerPrice(triggerPrice); // 触发价
        orderEntrust.setEntrustPrice(entrustPrice); // 委托价格
        orderEntrust.setEntrustType(ContractOrderEntrustType.OPEN); // 开仓
        orderEntrust.setTriggeringTime(0L); // 触发时间，暂时无效

        orderEntrust.setProfitAndLoss(BigDecimal.ZERO); // 盈亏（仅平仓计算）
        //orderEntrust.setPatterns(memberContractWallet.getUsdtPattern()); // 仓位模式
        orderEntrust.setOpenFee(openFee); // 开仓手续费
        orderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_ING); // 委托状态：委托中
        orderEntrust.setCurrentPrice(currentPrice);
        orderEntrust.setOpenPrice(currentPrice);//开仓价
        orderEntrust.setIsBlast(0); // 不是爆仓单

        orderEntrust.setLeverage(leverage);//杠杆倍数 07-17

        if(type == ContractOrderType.SPOT_LIMIT) { // 是否是计划委托单
            orderEntrust.setIsFromSpot(1);
        }else{
            orderEntrust.setIsFromSpot(0);
        }

        try {
            String targetProfitPrice = request.getParameter("targetProfitPrice");
            if (StringUtils.isNotEmpty(targetProfitPrice)) {
                orderEntrust.setTargetProfitPrice(new BigDecimal(targetProfitPrice));
            }else{
                orderEntrust.setTargetProfitPrice(new BigDecimal(0.00));
            }
        }catch (Exception ex){
            ex.printStackTrace();
            orderEntrust.setTargetProfitPrice(new BigDecimal(0.00));
        }

        try {
            String stopLossPrice = request.getParameter("stopLossPrice");
            if (StringUtils.isNotEmpty("stopLossPrice")) {
                orderEntrust.setStopLossPrice(new BigDecimal(stopLossPrice));
            }else{
                orderEntrust.setStopLossPrice(new BigDecimal(0.00));
            }
        }catch (Exception e){
            e.printStackTrace();
            orderEntrust.setStopLossPrice(new BigDecimal(0.00));
        }
        orderEntrust.setOvernightMoney(new BigDecimal(0));

        // 保存委托单
        ContractOrderEntrust retObj = contractOrderEntrustService.save(orderEntrust);

        // 冻结保证金 + 手续费(限价或者市价时，冻结资金，计划委托不冻结资金)
        //if(type == ContractOrderType.LIMIT_PRICE || type == ContractOrderType.MARKET_PRICE) {
            BigDecimal  principalAmount1= principalAmount.add(openFee);
            this.memberContractWalletService.decreaseUsdtBalance(memberWallet.getId(), principalAmount1);
        //}

        if (retObj != null) {
            // 发送消息至Exchange系统
            kafkaTemplate.send("swap-order-open", JSON.toJSONString(retObj));

            //通知钱包变更
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("symbol", currencyName);
            jsonObj.put("walletId", memberWallet.getId());
            kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));

            log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>");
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
    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private MemberContractWalletService memberContractWalletService;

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

    @Resource
    private MemberTransactionService memberTransactionService;




    @Resource
    private RestTemplate restTemplate;



}
