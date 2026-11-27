package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractCoin;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.Member;
import com.e4.entity.MemberContractWallet;
import com.e4.service.*;
import com.e4.utils.*;
import com.e4.vo.BIBCoin;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

/**
 * 委托订单处理类2025-01-29
 */
@Slf4j
@RestController
@RequestMapping("/swapOrder")
public class AdminSwapOrderController extends BaseController {



    @RequestMapping("symbol-thumb-v2")
    public MessageResult findSymbolThumbV2() {
        List<ContractCoin> coins = contractCoinService.findAllVisible();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(coins);
        return messageResult;
    }

    //后台合约订单查询2025-02-15
    @RequestMapping("getPositionListV2")
    public MessageResult getPositionListV2(
            HttpServletRequest request,
            int pageNo,
            int pageSize,
            @RequestBody Map<String, Object> params
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long memberId =0L;
        String uidStr = request.getParameter("memberId");
        if (StringUtils.isNotBlank(uidStr)) {
            memberId = Long.parseLong(uidStr);
        }

        Long contractCoinId=0L;
        String contractCoinIdStr=request.getParameter("contractCoinId");
        if (StringUtils.isNotBlank(contractCoinIdStr)) {
            contractCoinId=Long.valueOf(contractCoinIdStr);
        }
        Integer status=-1;
        String statusStr=request.getParameter("status");
        if (StringUtils.isNotBlank(statusStr)) {
            status=Integer.valueOf(statusStr);
        }



        Integer  direction=-1;
        String directionStr=request.getParameter("direction");
        if (StringUtils.isNotBlank(directionStr)) {
            direction=Integer.valueOf(directionStr);
        }
        Integer type=-1;
        String typeStr =request.getParameter("type");//0：市价 1：限价 2：计划委托
        if (StringUtils.isNotBlank(typeStr)) {
            type=Integer.valueOf(typeStr);
        }
        String account=request.getParameter("email");
        if (StringUtils.isBlank(account)) {
            account=null;
        }

        IPage<ContractOrderEntrust> iPage = contractOrderEntrustService.selectOrderPageV2(memberId, contractCoinId, pageNo, pageSize,-1,status,direction,type,account);

        // [永续合约单控] 附加单控信息，供后台列表显示
        try {
            org.springframework.data.redis.core.ValueOperations valueOperations = redisTemplate.opsForValue();
            long nowMs = System.currentTimeMillis();
            if (iPage != null && iPage.getRecords() != null) {
                for (ContractOrderEntrust order : iPage.getRecords()) {
                    Object obj = valueOperations.get("contractOrderControl:" + order.getId());
                    if (obj == null) {
                        continue;
                    }
                    JSONObject cfg = JSONObject.parseObject(obj.toString());
                    long endMs = cfg.getLongValue("endMs");
                    order.setControlEndMs(endMs);
                    order.setControlTargetPrice(BigDecimal.valueOf(cfg.getDoubleValue("targetPrice")).setScale(4, RoundingMode.HALF_UP));
                    order.setControlTargetRate(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")).setScale(2, RoundingMode.HALF_UP));
                    order.setControlTrend("up".equals(cfg.getString("trend")) ? "拉高" : "拉低");
                    order.setControlStatus(endMs > nowMs ? "控制中" : "已到期");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage);
        return messageResult;
    }


    @PostMapping("resetTPSL")
    public MessageResult resetTPSL(
            HttpServletRequest request,
            @RequestParam(value = "orderId") Long orderId//订单ID

    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        ContractOrderEntrust order=contractOrderEntrustService.findOne(orderId);
        String tp=request.getParameter("tp");
        if (StringUtils.isNotBlank(tp)) {
            order.setTargetProfitPrice(new BigDecimal(tp));
        }
        String sl=request.getParameter("sl");
        if (StringUtils.isNotBlank(sl)) {
            order.setStopLossPrice(new BigDecimal(sl));
        }
        this.contractOrderEntrustService.updateById(order);
        return MessageResult.success();
    }

    @Resource
    private AppConfigService appConfigService;

    //客户自己点击  撤销限价委托
    @RequestMapping("cancelEntrust")
    public MessageResult cancelEntrust(
            @RequestParam(value = "orderId") Long orderId//订单ID
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        /**
        //close_swap_order_fee
        AppConfig dAppConfig=appConfigService.findOne(14L);
        String feeStr=dAppConfig.getValue();
        Double fee=Double.valueOf(feeStr);
         **/


        Member member = memberService.findOne(uid);
        if (member == null) return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));

        if (member.getTransactionStatus()==-1) {
            return MessageResult.error(500, msService.getMessage("CANNOT_TRADE"));
        }
        // 获取账户
        MemberContractWallet memberContractWallet = memberContractWalletService.findUSDTWalletByMemberId(uid);
        if (memberContractWallet == null) {
            return MessageResult.error(500, msService.getMessage("NONSUPPORT_COIN"));
        }
        //
        ContractOrderEntrust order=contractOrderEntrustService.findOne(orderId);
        order.setEntrustType(ContractOrderEntrustType.CLOSE);

        contractOrderEntrustService.cancelEntrust(order);


        //通知钱包变更
        /**
         JSONObject jsonObj = new JSONObject();
         jsonObj.put("symbol", contractCoin.getSymbol());
         jsonObj.put("walletId", memberContractWallet.getId());
         kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));
         **/

        log.info(">>>>>>>>>>操作完成>>>>>>>>>>");
        // 返回结果
        MessageResult result = MessageResult.success(msService.getMessage("SWAP_SUCCESS"));
        result.setData(order);
        return result;



    }

    @RequestMapping("getClosedList")
    public MessageResult getClosedList(
                                       Long contractCoinId, // 合约交易对
                                       int pageNo,
                                       int pageSize
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        IPage<ContractOrderEntrust> iPage = contractOrderEntrustService.getClosedList(uid, contractCoinId, pageNo, pageSize,-1);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage.getRecords());
        return messageResult;
    }





    @Resource
    private MemberWalletService walletService;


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
    private MemberContractWalletService memberContractWalletService;

//    @Resource
//    private RestTemplate restTemplate;

    @Resource
    private RedisTemplate redisTemplate;


    private SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    /**
     * 合约平仓
     * 四种操作类型：买入平空，卖出平多
     *
     *
     * @return
     */
    @RequestMapping("close")
    public MessageResult closeOrder(
            @RequestParam(value = "contractCoinId") Long contractCoinId,// 合约交易对
            @RequestParam(value = "direction") Integer direction,// 1：买（平空）  2：卖（平多）
            @RequestParam(value = "type") Integer type,//0：市价 1：限价 2：计划委托
            @RequestParam(value = "triggerPrice", required = false) BigDecimal triggerPrice,// 触发价格
            @RequestParam(value = "entrustPrice") BigDecimal entrustPrice,// 委托价格(计划委托时如为0：市价成交)
            @RequestParam(value = "volume") BigDecimal volume// 委托数量（张）
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long currentUid = StpUtil.getLoginIdAsLong();

        // 输入合法性检查
        if (contractCoinId == null || direction == null || type == null || volume == null) {
            return MessageResult.error(500, msService.getMessage("ILLEGAL_ARGUMENT"));
        }
        // 检查合约是否存在
        ContractCoin contractCoin = contractCoinService.findOne(contractCoinId);
        if (contractCoin == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
        }
        // 限价单及计划委托单需要输入委托价格
        if (type == ContractOrderType.LIMIT_PRICE || type == ContractOrderType.SPOT_LIMIT) {
            if (entrustPrice == null) {
                return MessageResult.error(500, msService.getMessage("INPUT_COMMISSION_PRICE"));
            }
        }
        // 检查用户合法性
        Member member = memberService.findOne(currentUid);
        if (member == null) return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));
        // 用户是否被禁止交易
        if (member.getTransactionStatus()==-1) {
            return MessageResult.error(500, msService.getMessage("CANNOT_TRADE"));
        }

        // 获取账户
        MemberContractWallet memberContractWallet = memberContractWalletService.findByMemberIdAndContractCoin(currentUid, contractCoin.getCoinSymbol());
        if (memberContractWallet == null) {
            return MessageResult.error(500, msService.getMessage("NONSUPPORT_COIN"));
        }

        if (volume.compareTo(BigDecimal.ONE) < 0)
            return MessageResult.error(500, msService.getMessage("INCORRECT_NUMBER_CLOSING_POSITIONS"));//小于1张
        if (BigDecimal.valueOf(volume.intValue()).compareTo(volume) != 0)
            return MessageResult.error(500, msService.getMessage("INCORRECT_NUMBER_CLOSING_POSITIONS")); // 含有小数

        if (direction == ContractOrderDirection.BUY) {
            // 买入平空，检查空仓仓位是否足够
            if (memberContractWallet.getUsdtSellPosition().compareTo(volume) < 0) {
                return MessageResult.error(500, msService.getMessage("WRONG_AMOUNT_COMMISSION"));
            }
        } else {
            // 卖出平多，检查多仓仓位是否足够
            if (memberContractWallet.getUsdtBuyPosition().compareTo(volume) < 0) {
                return MessageResult.error(500, msService.getMessage("WRONG_AMOUNT_COMMISSION"));
            }
        }

        BigDecimal currentPrice = this.getClose(contractCoin.getSymbol());

        // 委托价格是否太高或太低(限价单需要在2%的价格范围内下单)
        if (type == ContractOrderType.LIMIT_PRICE) {
            if (entrustPrice.compareTo(currentPrice.multiply(BigDecimal.ONE.add(BigDecimal.valueOf(0.02)))) > 0
                    || entrustPrice.compareTo(currentPrice.multiply(BigDecimal.ONE.subtract(BigDecimal.valueOf(0.02)))) < 0) {
                return MessageResult.error(500, msService.getMessage("ORDER_PRICE_OVERRUN"));
            }
        }

        // 1、计算开仓手续费(合约张数 * 合约面值 * 开仓费率）
        BigDecimal closeFee = volume.multiply(contractCoin.getShareNumber()).multiply(contractCoin.getCloseFee());

        // 新建合约委托单
        ContractOrderEntrust orderEntrust = new ContractOrderEntrust();
        orderEntrust.setContractId(contractCoin.getId()); // 合约ID
        orderEntrust.setMemberId(member.getId()); // 用户ID
        orderEntrust.setSymbol(contractCoin.getSymbol()); // 交易对符号
        orderEntrust.setBaseSymbol(contractCoin.getSymbol().split("/")[1]); // 基币/结算币
        orderEntrust.setCoinSymbol(contractCoin.getSymbol().split("/")[0]); // 币种符号
        orderEntrust.setDirection(direction); // 平仓方向：平空/平多
        orderEntrust.setContractOrderEntrustId(GeneratorUtil.getOrderId("CE"));
        orderEntrust.setVolume(volume); // 平仓张数
        orderEntrust.setTradedVolume(BigDecimal.ZERO); // 已交易数量
        orderEntrust.setTradedPrice(BigDecimal.ZERO); // 成交价格
        orderEntrust.setPrincipalUnit("USDT"); // 保证金单位
        orderEntrust.setPrincipalAmount(BigDecimal.ZERO); // 保证金数量
        orderEntrust.setCreateTime(DateUtil.getTimeMillis()); // 开仓时间
        orderEntrust.setType(type);
        orderEntrust.setTriggerPrice(triggerPrice); // 触发价
        orderEntrust.setEntrustPrice(entrustPrice); // 委托价格
        orderEntrust.setEntrustType(ContractOrderEntrustType.CLOSE); // 开仓
        orderEntrust.setTriggeringTime(0L); // 触发时间，暂时无效
        orderEntrust.setShareNumber(contractCoin.getShareNumber());
        orderEntrust.setProfitAndLoss(BigDecimal.ZERO); // 盈亏（仅平仓计算）
        orderEntrust.setPatterns(memberContractWallet.getUsdtPattern()); // 仓位模式
        orderEntrust.setCloseFee(closeFee);
        orderEntrust.setCurrentPrice(currentPrice);
        orderEntrust.setIsBlast(0); // 不是爆仓单
        if (type == ContractOrderType.SPOT_LIMIT) { // 是否是计划委托单
            orderEntrust.setIsFromSpot(1);
        } else {
            orderEntrust.setIsFromSpot(0);
        }
        //计算平仓应该扣除多少保证金(平仓量/（可平仓量+冻结平仓量） *  保证金总量）
        if (type != ContractOrderType.SPOT_LIMIT) {
            if (direction == ContractOrderDirection.BUY) { // 买入平空
                BigDecimal mPrinc = volume.divide(memberContractWallet.getUsdtSellPosition().add(memberContractWallet.getUsdtFrozenSellPosition()), 8, RoundingMode.HALF_UP).multiply(memberContractWallet.getUsdtSellPrincipalAmount());
                orderEntrust.setPrincipalAmount(mPrinc);
            } else {
                BigDecimal mPrinc = volume.divide(memberContractWallet.getUsdtBuyPosition().add(memberContractWallet.getUsdtFrozenBuyPosition()), 8, RoundingMode.HALF_UP).multiply(memberContractWallet.getUsdtBuyPrincipalAmount());
                orderEntrust.setPrincipalAmount(mPrinc);
            }
        }

        // 计算滑点成交价（市价下单时用此价格）
        BigDecimal dealPrice = currentPrice;
        if (direction == ContractOrderDirection.BUY) { // 买入平空，滑点计算，更低价格
            if (contractCoin.getSpreadType() == 1) { // 滑点类型：百分比
                dealPrice = currentPrice.add(currentPrice.multiply(contractCoin.getSpread())); // 已当前价成交（或滑点价成交）
            } else { // 滑点类型：固定额
                dealPrice = currentPrice.add(contractCoin.getSpread());
            }
        } else { // 卖出，滑点计算，做空，更低价格成交
            if (contractCoin.getSpreadType() == 1) { // 滑点类型：百分比
                dealPrice = currentPrice.subtract(currentPrice.multiply(contractCoin.getSpread())); // 已当前价成交（或滑点价成交）
            } else { // 滑点类型：固定额
                dealPrice = currentPrice.subtract(contractCoin.getSpread());
            }
        }
        //
        if (dealPrice.compareTo(BigDecimal.ZERO) <= 0) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_ENGINE_ERROR"));
        }

        // 限价或市价下单时，需要冻结仓位，计划委托下单则无需冻结
        if (type == ContractOrderType.LIMIT_PRICE || type == ContractOrderType.MARKET_PRICE) {
            // 冻结持仓量
            if (direction == ContractOrderDirection.BUY) {
                // 冻结空仓持仓
                memberContractWalletService.decreaseUsdtBalance(memberContractWallet.getId(), volume);
            } else {
                // 冻结多仓持仓
                memberContractWalletService.decreaseUsdtBalance(memberContractWallet.getId(), volume);
            }
        }

        // 保存委托单
        orderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_ING); // 委托状态：委托中
        ContractOrderEntrust retObj = contractOrderEntrustService.save(orderEntrust);

        if (retObj != null) {
            // 发送消息至Exchange系统
            kafkaTemplate.send("swap-order-close", JSON.toJSONString(retObj));


            //通知钱包变更
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("symbol", contractCoin.getSymbol());
            jsonObj.put("walletId", memberContractWallet.getId());
            kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));

            log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>");
            // 返回结果
            MessageResult result = MessageResult.success(msService.getMessage("SWAP_SUCCESS"));
            result.setData(retObj);
            return result;
        } else {
            // 返回结果
            MessageResult result = MessageResult.error(msService.getMessage("SWAP_FAILED"));
            result.setData(null);
            return result;
        }
    }

    /**
     * 一键平仓（市价全平）
     *
     *
     * @param contractCoinId
     * @param type           0:市价平多  1:市价平空  2:市价平多+平空
     * @return
     */
    @RequestMapping("close-all")
    public MessageResult closeAll(Long contractCoinId, Integer type) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long currentUid = StpUtil.getLoginIdAsLong();

        Assert.notNull(contractCoinId, msService.getMessage("CONTRACT_ID"));
        Assert.notNull(type, msService.getMessage("CLOSING_TYPE"));

        Member member = memberService.findOne(currentUid);
        Assert.notNull(member, msService.getMessage("ACCOUNT_NOT_EXIST"));

        ContractCoin contractCoin = contractCoinService.findOne(contractCoinId);
        Assert.notNull(contractCoin, msService.getMessage("CONTRACT_NOT_EXIST"));

        MemberContractWallet wallet = memberContractWalletService.findByMemberIdAndContractCoin(currentUid, contractCoin.getCoinSymbol());
        Assert.notNull(wallet, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));

        BigDecimal volumeBuy = BigDecimal.ZERO;
        BigDecimal volumeSell = BigDecimal.ZERO;
        if (type == 0) { // 平多
            // 检查多仓是否存在
            if (wallet.getUsdtFrozenBuyPosition().compareTo(BigDecimal.ZERO) > 0) {
                return MessageResult.error(msService.getMessage("CANCEL_CLOSING_ORDERS1"));
            }
            if (wallet.getUsdtBuyPosition().compareTo(BigDecimal.ZERO) <= 0) {
                return MessageResult.error(msService.getMessage("NO_LONG_ORDER"));
            }
            volumeBuy = wallet.getUsdtBuyPosition();
        } else if (type == 1) {
            if (wallet.getUsdtFrozenSellPosition().compareTo(BigDecimal.ZERO) > 0) {
                return MessageResult.error(msService.getMessage("CANCEL_CLOSING_ORDERS2"));
            }
            if (wallet.getUsdtSellPosition().compareTo(BigDecimal.ZERO) <= 0) {
                return MessageResult.error(msService.getMessage("NO_SHORT_ORDER"));
            }
            volumeSell = wallet.getUsdtSellPosition();
        } else if (type == 2) {
            if (wallet.getUsdtFrozenSellPosition().compareTo(BigDecimal.ZERO) > 0 || wallet.getUsdtFrozenBuyPosition().compareTo(BigDecimal.ZERO) > 0) {
                return MessageResult.error(msService.getMessage("CANCEL_CLOSING_ORDERS3"));
            }
            if (wallet.getUsdtBuyPosition().compareTo(BigDecimal.ZERO) <= 0 && wallet.getUsdtSellPosition().compareTo(BigDecimal.ZERO) <= 0) {
                return MessageResult.error(msService.getMessage("NO_LONG_SHORT_ORDERS"));
            }
            volumeBuy = wallet.getUsdtBuyPosition();
            volumeSell = wallet.getUsdtSellPosition();
        }

        BigDecimal currentPrice = getClose(contractCoin.getSymbol());

        // 多仓平仓
        if (type == 0 || type == 2) {
            BigDecimal volume = volumeBuy;
            // 1、计算平仓手续费(合约张数 * 合约面值 * 开仓费率）
            BigDecimal closeFee = volume.multiply(contractCoin.getShareNumber()).multiply(contractCoin.getCloseFee());

            // 新建合约委托单
            ContractOrderEntrust orderEntrust = new ContractOrderEntrust();
            orderEntrust.setContractId(contractCoin.getId()); // 合约ID
            orderEntrust.setMemberId(member.getId()); // 用户ID
            orderEntrust.setSymbol(contractCoin.getSymbol()); // 交易对符号
            orderEntrust.setBaseSymbol(contractCoin.getSymbol().split("/")[1]); // 基币/结算币
            orderEntrust.setCoinSymbol(contractCoin.getSymbol().split("/")[0]); // 币种符号
            orderEntrust.setDirection(ContractOrderDirection.SELL); // 平仓方向：平空/平多
            orderEntrust.setContractOrderEntrustId(GeneratorUtil.getOrderId("CE"));
            orderEntrust.setVolume(volume); // 平仓张数
            orderEntrust.setTradedVolume(BigDecimal.ZERO); // 已交易数量
            orderEntrust.setTradedPrice(BigDecimal.ZERO); // 成交价格
            orderEntrust.setPrincipalUnit("USDT"); // 保证金单位
            orderEntrust.setPrincipalAmount(BigDecimal.ZERO); // 保证金数量
            orderEntrust.setCreateTime(DateUtil.getTimeMillis()); // 开仓时间
            orderEntrust.setType(ContractOrderType.MARKET_PRICE);
            orderEntrust.setTriggerPrice(BigDecimal.ZERO); // 触发价
            orderEntrust.setEntrustPrice(BigDecimal.ZERO); // 委托价格
            orderEntrust.setEntrustType(ContractOrderEntrustType.CLOSE); // 平仓
            orderEntrust.setTriggeringTime(0L); // 触发时间，暂时无效
            orderEntrust.setShareNumber(contractCoin.getShareNumber());
            orderEntrust.setProfitAndLoss(BigDecimal.ZERO); // 盈亏（仅平仓计算）
            orderEntrust.setPatterns(wallet.getUsdtPattern()); // 仓位模式
            orderEntrust.setCloseFee(closeFee);
            orderEntrust.setCurrentPrice(currentPrice);
            orderEntrust.setIsBlast(0); // 不是爆仓单
            orderEntrust.setIsFromSpot(0);
            orderEntrust.setPrincipalAmount(wallet.getUsdtBuyPrincipalAmount()); // 全部多仓保证金

            memberContractWalletService.decreaseUsdtBalance(wallet.getId(), volume);

            // 保存委托单
            orderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_ING); // 委托状态：委托中
            ContractOrderEntrust retObj = contractOrderEntrustService.save(orderEntrust);

            if (retObj != null) {
                // 发送消息至Exchange系统
                kafkaTemplate.send("swap-order-close", JSON.toJSONString(retObj));

                //通知钱包变更
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("symbol", contractCoin.getSymbol());
                jsonObj.put("walletId", wallet.getId());
                kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));

                log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>");
                // 返回结果
                MessageResult result = MessageResult.success(msService.getMessage("SWAP_SUCCESS"));
                result.setData(retObj);
                return result;
            } else {
                // 返回结果
                MessageResult result = MessageResult.error(msService.getMessage("SWAP_FAILED"));
                result.setData(null);
                return result;
            }
        }


        // 空仓平仓
        if (type == 1 || type == 2) {
            BigDecimal volume = volumeSell;
            // 1、计算平仓手续费(合约张数 * 合约面值 * 开仓费率）
            BigDecimal closeFee = volume.multiply(contractCoin.getShareNumber()).multiply(contractCoin.getCloseFee());

            // 新建合约委托单
            ContractOrderEntrust orderEntrust = new ContractOrderEntrust();
            orderEntrust.setContractId(contractCoin.getId()); // 合约ID
            orderEntrust.setMemberId(member.getId()); // 用户ID
            orderEntrust.setSymbol(contractCoin.getSymbol()); // 交易对符号
            orderEntrust.setBaseSymbol(contractCoin.getSymbol().split("/")[1]); // 基币/结算币
            orderEntrust.setCoinSymbol(contractCoin.getSymbol().split("/")[0]); // 币种符号
            orderEntrust.setDirection(ContractOrderDirection.BUY); // 平仓方向：平空/平多
            orderEntrust.setContractOrderEntrustId(GeneratorUtil.getOrderId("CE"));
            orderEntrust.setVolume(volume); // 平仓张数
            orderEntrust.setTradedVolume(BigDecimal.ZERO); // 已交易数量
            orderEntrust.setTradedPrice(BigDecimal.ZERO); // 成交价格
            orderEntrust.setPrincipalUnit("USDT"); // 保证金单位
            orderEntrust.setPrincipalAmount(BigDecimal.ZERO); // 保证金数量
            orderEntrust.setCreateTime(DateUtil.getTimeMillis()); // 开仓时间
            orderEntrust.setType(ContractOrderType.MARKET_PRICE);
            orderEntrust.setTriggerPrice(BigDecimal.ZERO); // 触发价
            orderEntrust.setEntrustPrice(BigDecimal.ZERO); // 委托价格
            orderEntrust.setEntrustType(ContractOrderEntrustType.CLOSE); // 平仓
            orderEntrust.setTriggeringTime(0L); // 触发时间，暂时无效
            orderEntrust.setShareNumber(contractCoin.getShareNumber());
            orderEntrust.setProfitAndLoss(BigDecimal.ZERO); // 盈亏（仅平仓计算）
            orderEntrust.setPatterns(wallet.getUsdtPattern()); // 仓位模式
            orderEntrust.setCloseFee(closeFee);
            orderEntrust.setCurrentPrice(currentPrice);
            orderEntrust.setIsBlast(0); // 不是爆仓单
            orderEntrust.setIsFromSpot(0);
            orderEntrust.setPrincipalAmount(wallet.getUsdtSellPrincipalAmount()); // 全部多仓保证金

            memberContractWalletService.decreaseUsdtBalance(wallet.getId(), volume);

            // 保存委托单
            orderEntrust.setStatus(ContractOrderEntrustStatus.ENTRUST_ING); // 委托状态：委托中
            ContractOrderEntrust retObj = contractOrderEntrustService.save(orderEntrust);

            if (retObj != null) {
                // 发送消息至Exchange系统
                kafkaTemplate.send("swap-order-close", JSON.toJSONString(retObj));

                //通知钱包变更
                JSONObject jsonObj = new JSONObject();
                jsonObj.put("symbol", contractCoin.getSymbol());
                jsonObj.put("walletId", wallet.getId());
                kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));

                log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>");
                // 返回结果
                MessageResult result = MessageResult.success(msService.getMessage("SWAP_SUCCESS"));
                result.setData(retObj);
                return result;
            } else {
                // 返回结果
                MessageResult result = MessageResult.error(msService.getMessage("SWAP_FAILED"));
                result.setData(null);
                return result;
            }
        }

        return MessageResult.error(msService.getMessage("UNABLE_CLOSE_POSITION"));
    }

    /**
     * 合约撤销单
     *
     *
     * @param entrustId
     * @return
     */
    @RequestMapping("cancel")
    public MessageResult cancelOrder(
            Long entrustId
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        ContractOrderEntrust entrustOrder = contractOrderEntrustService.findOne(entrustId);
        if (entrustOrder == null) {
            return MessageResult.error(500, msService.getMessage("ORDER_NO_EXIST"));
        }
        if (entrustOrder.getMemberId() != uid) {
            return MessageResult.error(500, msService.getMessage("ILLEGAL_OPERATION"));
        }
        if (entrustOrder.getStatus() != ContractOrderEntrustStatus.ENTRUST_ING) {
            return MessageResult.error(500, msService.getMessage("DELEGATE_STATUS_ERROR"));
        }

        // 发送消息至Exchange系统
        kafkaTemplate.send("swap-order-cancel", JSON.toJSONString(entrustOrder));

        log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>");
        // 返回结果
        MessageResult result = MessageResult.success(msService.getMessage("CANCELLATION_SUCCESSFUL"));
        result.setData(entrustOrder);
        return result;
    }

    /**
     * 合约撤销单(撤销所有委托，限价+计划+市价)
     *
     *
     * @param contractCoinId
     * @return
     */
    @RequestMapping("cancel-all")
    public MessageResult cancelAllOrder(
            Long contractCoinId
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        List<ContractOrderEntrust> orderList = contractOrderEntrustService.queryEntrustOpeningOrdersBySymbol(uid, contractCoinId);
        if (orderList != null && orderList.size() > 0) {
            for (int i = 0; i < orderList.size(); i++) {
                ContractOrderEntrust entrustOrder = orderList.get(i);
                if (entrustOrder.getMemberId() != uid) {
                    continue;
                }
                if (entrustOrder.getStatus() != ContractOrderEntrustStatus.ENTRUST_ING) {
                    continue;
                }

                // 发送消息至Exchange系统
                kafkaTemplate.send("swap-order-cancel", JSON.toJSONString(entrustOrder));
            }
        }
        log.info(">>>>>>>>>>撤销所有委托成功>>>>>>>>>>");
        // 返回结果
        MessageResult result = MessageResult.success(msService.getMessage("CANCELLATION_SUCCESSFUL"));
        return result;
    }

    /**
     * 获取当前持仓列表-->已经委托成功单子的  比如市价单
     *
     *
     * @return
     */
    @RequestMapping("position-list")
    public MessageResult positionList(
            Long contractCoinId, // 合约交易对
            int pageNo,
            int pageSize,
            HttpServletRequest request
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        Member member = memberService.findOne(uid);
        if (member == null) {
            return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));
        }
        Integer status=-1;
        String statusStr=request.getParameter("status");
        if (StringUtils.isNotBlank(statusStr)) {
            status=Integer.valueOf(statusStr);
        }
        Integer  direction=-1;
        String directionStr=request.getParameter("direction");
        if (StringUtils.isNotBlank(directionStr)) {
            direction=Integer.valueOf(directionStr);
        }

        Integer type=-1;
        String typeStr =request.getParameter("type");//0：市价 1：限价 2：计划委托
        if (StringUtils.isNotBlank(typeStr)) {
            type=Integer.valueOf(typeStr);
        }


        IPage<ContractOrderEntrust> contractOrderEntrustOrders = contractOrderEntrustService.selectOrderPageV2(uid, contractCoinId, pageNo, pageSize,-1,status,direction,type,null);

        List list = contractOrderEntrustOrders.getRecords();
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;

    }

    /**
     * 获取当前持仓详情
     *
     *
     * @return
     */
    @RequestMapping("position-detail")
    public MessageResult positionDetail(Long contractCoinId) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        Member member = memberService.findOne(uid);
        if (member == null) {
            return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));
        }
        ContractCoin coin = contractCoinService.findOne(contractCoinId);
        if (coin == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
        }
        MemberContractWallet wallet = memberContractWalletService.findByMemberIdAndContractCoin(uid, coin.getName());
        if (wallet == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));
        }

        // 计算账户权益
        BigDecimal currentPrice = this.getClose(coin.getSymbol());

        // 计算金本位权益（多仓 + 空仓）
        BigDecimal usdtTotalProfitAndLoss = BigDecimal.ZERO;
        // 多仓计算方法：（当前价格 / 开仓均价 - 1）* （可用仓位 + 冻结仓位） * 合约面值
        if (wallet.getUsdtBuyPrice().compareTo(BigDecimal.ZERO) > 0) {
            usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(currentPrice.divide(wallet.getUsdtBuyPrice(), 4, BigDecimal.ROUND_DOWN).subtract(BigDecimal.ONE).multiply(wallet.getUsdtBuyPosition().add(wallet.getUsdtFrozenBuyPosition())).multiply(wallet.getUsdtShareNumber()));
        }
        // 空仓计算方法：（1 - 当前价格 / 开仓均价）* （可用仓位 + 冻结仓位） * 合约面值
        if (wallet.getUsdtSellPrice().compareTo(BigDecimal.ZERO) > 0) {
            usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(BigDecimal.ONE.subtract(currentPrice.divide(wallet.getUsdtSellPrice(), 4, BigDecimal.ROUND_DOWN)).multiply(wallet.getUsdtSellPosition().add(wallet.getUsdtFrozenSellPosition())).multiply(wallet.getUsdtShareNumber()));
        }

        //wallet.setUsdtTotalProfitAndLoss(usdtTotalProfitAndLoss);

        MessageResult result = MessageResult.success("success");
        result.setData(wallet);
        return result;
    }

    /**
     * 获取当前委托列表
     *
     *
     * @return
     */
    @RequestMapping("getCurrentEntrustList")
    public MessageResult getCurrentEntrustList(
            Long contractCoinId, // 合约交易对
            int pageNo,
            int pageSize
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        log.info("委托列表.....查询");

        IPage<ContractOrderEntrust> contractOrderEntrustOrders = contractOrderEntrustService.getCurrentEntrustList(uid, contractCoinId, pageNo, pageSize,-1);

        List list = contractOrderEntrustOrders.getRecords();
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(list);
        return messageResult;
    }

    /**
     * 获取历史委托列表
     *
     *
     * @return
     */
    @RequestMapping("history")
    public MessageResult entrustListHistory(
            Long contractCoinId, // 合约交易对
            int pageNo,
            int pageSize
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        IPage<ContractOrderEntrust> iPage = contractOrderEntrustService.queryPageEntrustHistoryOrdersBySymbol(uid, contractCoinId, pageNo, pageSize);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage.getRecords());
        return messageResult;
    }

    /**
     * 是否能够切换持仓模式（全仓、逐仓）
     * 需要查询是否有逐仓/全仓订单（有则不能下单）
     *
     *
     * @param targetPattern 目标模式（1：全仓， 2：逐仓）
     * @return
     */
    @RequestMapping("can-switch-pattern")
    public MessageResult canSwitchPattern(@RequestParam("contractCoinId") Long contractCoinId, @RequestParam("targetPattern") Integer targetPattern) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        ContractCoin contractCoin = contractCoinService.findOne(contractCoinId);
        if (contractCoin == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
        }
        MemberContractWallet wallet = memberContractWalletService.findByMemberIdAndContractCoin(uid, contractCoin.getSymbol());
        if (wallet == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));
        }

        Integer temPattern = targetPattern == ContractOrderPattern.CROSSED ? ContractOrderPattern.FIXED : ContractOrderPattern.CROSSED;
        // 查询所有委托的订单
        long sizeEntrustOrder = contractOrderEntrustService.queryEntrustingOrdersCountByContractCoinIdAndPattern(uid, contractCoinId, temPattern);
        if (sizeEntrustOrder > 0) {
            return MessageResult.error(500, msService.getMessage("CLOSE_WITHDRAW"));
        }
        MessageResult result = MessageResult.success("success");
        result.setData(null);
        return result;
    }

    /**
     * 更改持仓模式
     * 因本合约是金本位合约，因此切换持仓模式会切换所有交易对的仓位模式，所以会查询所有非目标持仓模式的订单，从而进行判断是否能够切换仓位
     *
     *
     * @param contractCoinId
     * @param targetPattern
     * @return
     */
    @RequestMapping("switch-pattern")
    public MessageResult switchPattern(@RequestParam("contractCoinId")Long contractCoinId, @RequestParam("targetPattern") Integer targetPattern) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        ContractCoin contractCoin = contractCoinService.findOne(contractCoinId);
        if (contractCoin == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
        }
        MemberContractWallet memberContractWallet = memberContractWalletService.findByMemberIdAndContractCoin(uid, contractCoin.getSymbol());
        if (memberContractWallet == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));
        }

        if (targetPattern != ContractOrderPattern.FIXED && targetPattern != ContractOrderPattern.CROSSED) {
            return MessageResult.error(500, msService.getMessage("ILLEGAL_ARGUMENT"));
        }
        //ContractOrderPattern temPattern = targetPattern == ContractOrderPattern.CROSSED ? ContractOrderPattern.FIXED : ContractOrderPattern.CROSSED;
        // 查询当前合约是否有正在委托的单
        long sizeEntrustOrder = contractOrderEntrustService.queryEntrustingOrdersCountByContractCoinIdAndPattern(uid, contractCoinId, targetPattern);
        if (sizeEntrustOrder > 0) {
            return MessageResult.error(500, msService.getMessage("CANCEL_FIRST"));
        }

        memberContractWallet.setUsdtPattern(targetPattern);
        memberContractWallet = memberContractWalletService.saveMemberContractWallet(memberContractWallet);

        if (memberContractWallet != null) {

            //通知钱包变更
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("symbol", contractCoin.getSymbol());
            jsonObj.put("walletId", memberContractWallet.getId());
            kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));

            MessageResult result = MessageResult.success(msService.getMessage("POSITION_MODE1"));
            result.setData(memberContractWallet);
            return result;
        } else {
            return MessageResult.error(500, msService.getMessage("POSITION_MODE2"));
        }
    }

    /**
     * 修改指定交易对的合约倍数
     * 调整合约倍数理论上应该会将现有持仓订单中的多余保证金释放出来，但是本系统暂未实现此功能，留待后续需要再实现
     * 调整合约其实仅仅会影响用户相同保证金能开多少张合约的计算
     *
     *
     * @param contractCoinId
     * @param leverage
     * @param direction
     * @return
     */
    @RequestMapping("modify-leverage")
    public MessageResult modifyLeverage(
                                        Long contractCoinId,
                                        BigDecimal leverage,
                                        Integer direction) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        ContractCoin contractCoin = contractCoinService.findOne(contractCoinId);
        if (contractCoin == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
        }
        MemberContractWallet memberContractWallet = memberContractWalletService.findByMemberIdAndContractCoin(uid, contractCoin.getSymbol());
        if (memberContractWallet == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));
        }

        // 合约倍数是否在规定范围
        if (contractCoin.getLeverageType() == 1) { // 分离倍数
            String[] leverageArr = contractCoin.getLeverage().split(",");
            boolean isExist = false;
            for (String str : leverageArr) {
                if (BigDecimal.valueOf(Integer.parseInt(str)).compareTo(leverage) == 0) {
                    isExist = true;
                }
            }
            if (!isExist) {
                return MessageResult.error(500, msService.getMessage("CONTRACT_MULTIPLE_NOT_EXIST"));
            }
        } else { // 范围倍数
            String[] leverageArr = contractCoin.getLeverage().split(",");
            if (leverageArr.length != 2)
                return MessageResult.error(500, msService.getMessage("CONTRACT_MULTIPLE_ERROR"));

            BigDecimal low = BigDecimal.valueOf(Integer.parseInt(leverageArr[0]));
            BigDecimal high = BigDecimal.valueOf(Integer.parseInt(leverageArr[1]));
            if (leverage.compareTo(low) < 0 || leverage.compareTo(high) > 0) {
                return MessageResult.error(500, msService.getMessage("CONTRACT_MULTIPLE_NOT_ALLOWED"));
            }
        }

        // 查询当前合约是否有正在委托的单
        long sizeEntrustOrder = contractOrderEntrustService.queryEntrustingOrdersCountByContractCoinId(uid, contractCoinId);
        if (sizeEntrustOrder > 0) {
            return MessageResult.error(500, msService.getMessage("CANCEL_FIRST"));
        }

        // 如果当前是逐仓模式，需要追加保证金的场合（合约倍数增加），要检查保证金是否足够
        if (memberContractWallet.getUsdtPattern() == ContractOrderPattern.FIXED) {
            if (direction == ContractOrderDirection.BUY) { // 调整多仓合约倍数
                if (leverage.compareTo(memberContractWallet.getUsdtBuyLeverage()) > 0) { // 如果合约加大
                    // 计算保证金
                    BigDecimal needPrinAmount = memberContractWallet.getUsdtBuyPosition().multiply(memberContractWallet.getUsdtShareNumber()).divide(leverage, 8, BigDecimal.ROUND_DOWN);
                    if (needPrinAmount.compareTo(memberContractWallet.getUsdtBuyPrincipalAmount()) > 0) {
                        // 调整保证金(如果余额不足以支付保证金，报错)
                        if (memberContractWallet.getUsdtBalance().compareTo(needPrinAmount.subtract(memberContractWallet.getUsdtBuyPrincipalAmount())) < 0) {
                            return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN"));
                        }
                        // 增加保证金
                        memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), needPrinAmount.subtract(memberContractWallet.getUsdtBuyPrincipalAmount()));
                    }
                }
                // 合约倍数降低，不会减少保证金，此处有待商榷，其实无所谓
                // 调整合约倍数
                //memberContractWalletService.modifyUsdtBuyAndSellLeverage(memberContractWallet.getId(), leverage);
            } else { // 调整空仓合约倍数
                if (leverage.compareTo(memberContractWallet.getUsdtSellLeverage()) > 0) { // 如果合约加大
                    // 计算保证金
                    BigDecimal needPrinAmount = memberContractWallet.getUsdtSellPosition().multiply(memberContractWallet.getUsdtShareNumber()).divide(leverage, 8, BigDecimal.ROUND_DOWN);
                    if (needPrinAmount.compareTo(memberContractWallet.getUsdtSellPrincipalAmount()) > 0) {
                        // 调整保证金(如果余额不足以支付保证金，报错)
                        if (memberContractWallet.getUsdtBalance().compareTo(needPrinAmount.subtract(memberContractWallet.getUsdtSellPrincipalAmount())) < 0) {
                            return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN"));
                        }
                        // 增加保证金
                        memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), needPrinAmount.subtract(memberContractWallet.getUsdtSellPrincipalAmount()));
                    }
                }
                // 合约倍数降低，不会减少保证金，此处有待商榷，其实无所谓
                // 调整合约倍数
                //memberContractWalletService.modifyUsdtBuyAndSellLeverage(memberContractWallet.getId(), leverage);
            }
            //通知钱包变更
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("symbol", contractCoin.getSymbol());
            jsonObj.put("walletId", memberContractWallet.getId());
            kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));
        } else {// 如果当前是全仓模式，需要检查保证金够不够(根据最新价格计算)
            BigDecimal totalNeedPrin = BigDecimal.ZERO;
            BigDecimal currentPrice = this.getClose(contractCoin.getSymbol());
            if (direction == ContractOrderDirection.BUY) { // 调整多仓合约倍数
                totalNeedPrin = totalNeedPrin.add(memberContractWallet.getUsdtBuyPosition().multiply(memberContractWallet.getUsdtShareNumber()).divide(leverage, 8, BigDecimal.ROUND_DOWN));
            } else {
                totalNeedPrin = totalNeedPrin.add(memberContractWallet.getUsdtSellPosition().multiply(memberContractWallet.getUsdtShareNumber()).divide(leverage, 8, BigDecimal.ROUND_DOWN));
            }

            // 计算账户总权益
            // 计算金本位权益（多仓 + 空仓）
            BigDecimal usdtTotalProfitAndLoss = BigDecimal.ZERO;
            // 多仓计算方法：（当前价格 / 开仓均价 - 1）* （可用仓位 + 冻结仓位） * 合约面值
            if (memberContractWallet.getUsdtBuyPrice().compareTo(BigDecimal.ZERO) > 0) {
                usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(currentPrice.divide(memberContractWallet.getUsdtBuyPrice(), 8, BigDecimal.ROUND_DOWN).subtract(BigDecimal.ONE).multiply(memberContractWallet.getUsdtBuyPosition()).multiply(memberContractWallet.getUsdtShareNumber()));
            }
            // 空仓计算方法：（1 - 当前价格 / 开仓均价）* （可用仓位 + 冻结仓位） * 合约面值
            if (memberContractWallet.getUsdtSellPrice().compareTo(BigDecimal.ZERO) > 0) {
                usdtTotalProfitAndLoss = usdtTotalProfitAndLoss.add(BigDecimal.ONE.subtract(currentPrice.divide(memberContractWallet.getUsdtSellPrice(), 8, BigDecimal.ROUND_DOWN)).multiply(memberContractWallet.getUsdtSellPosition()).multiply(memberContractWallet.getUsdtShareNumber()));
            }

            // 如果总共需要的保证金 大于 可用余额+多仓仓位保证金+空仓仓位保证金
            if (totalNeedPrin.compareTo(usdtTotalProfitAndLoss.add(memberContractWallet.getUsdtBalance()).add(memberContractWallet.getUsdtBuyPrincipalAmount()).add(memberContractWallet.getUsdtSellPrincipalAmount())) > 0) {
                return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN"));
            }

            //合约调整倍率
            //memberContractWalletService.modifyUsdtBuyAndSellLeverage(memberContractWallet.getId(), leverage);
            //通知钱包变更
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("symbol", contractCoin.getSymbol());
            jsonObj.put("walletId", memberContractWallet.getId());
            kafkaTemplate.send("member-wallet-change", JSON.toJSONString(jsonObj));
        }

        MessageResult result = MessageResult.success("success");
        result.setData(null);
        return result;
    }

    /**
     * 调整保证金
     *
     *
     * @param contractCoinId
     * @param principal
     * @param direction
     * @param type           0:增加  1：减少
     * @return
     */
    @RequestMapping("ajust-principal")
    public MessageResult ajustPrincipal(
                                        Long contractCoinId,
                                        BigDecimal principal,
                                        Integer direction,
                                        Integer type) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();

        ContractCoin contractCoin = contractCoinService.findOne(contractCoinId);
        if (contractCoin == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_NOT_EXIST"));
        }
        MemberContractWallet memberContractWallet = memberContractWalletService.findByMemberIdAndContractCoin(uid, contractCoin.getSymbol());
        if (memberContractWallet == null) {
            return MessageResult.error(500, msService.getMessage("CONTRACT_ACCOUNT_NOT_EXIST"));
        }
        if (memberContractWallet.getUsdtPattern() == ContractOrderPattern.CROSSED) {
            return MessageResult.error(500, msService.getMessage("FULL_WAREHOUSE_MODE"));
        }

        // 获取当前价格

        BigDecimal currentPrice = this.getClose(contractCoin.getSymbol());
        if (direction == ContractOrderDirection.BUY) { // 调整多仓保证金
            if (type == 1) { // 减少保证金
                // 计算盈亏
                BigDecimal pL = currentPrice.divide(memberContractWallet.getUsdtBuyPrice(), 8, BigDecimal.ROUND_DOWN).subtract(BigDecimal.ONE).multiply(memberContractWallet.getUsdtBuyPosition()).multiply(memberContractWallet.getUsdtShareNumber());
                // 如果减少后的保证金 小于 持仓需要保证金
                if (memberContractWallet.getUsdtBuyPrincipalAmount().subtract(principal).compareTo(memberContractWallet.getUsdtBuyPrincipalAmount().add(pL)) < 0) {
                    return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN_UNABLE_ADJUST"));
                } else {
                    memberContractWalletService.decreaseUsdtBalance(memberContractWallet.getId(), principal);
                    return MessageResult.success("success");
                }
            } else { // 直接增加保证金
                if (memberContractWallet.getUsdtBalance().compareTo(principal) < 0) {
                    return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN_UNABLE_ADJUST"));
                }
                memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principal);
                return MessageResult.success("success");
            }
        } else {
            if (type == 1) { // 减少保证金
                // 计算盈亏
                BigDecimal pL = BigDecimal.ONE.subtract(currentPrice.divide(memberContractWallet.getUsdtSellPrice(), 8, BigDecimal.ROUND_DOWN)).multiply(memberContractWallet.getUsdtSellPosition()).multiply(memberContractWallet.getUsdtShareNumber());
                // 如果减少后的保证金 小于 持仓需要保证金
                if (memberContractWallet.getUsdtSellPrincipalAmount().subtract(principal).compareTo(memberContractWallet.getUsdtSellPrincipalAmount().add(pL)) < 0) {
                    return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN_UNABLE_ADJUST"));
                } else {
                    memberContractWalletService.decreaseUsdtBalance(memberContractWallet.getId(), principal);
                    return MessageResult.success("success");
                }
            } else { // 直接增加保证金
                if (memberContractWallet.getUsdtBalance().compareTo(principal) < 0) {
                    return MessageResult.error(500, msService.getMessage("INSUFFICIENT_MARGIN_UNABLE_ADJUST"));
                }
                memberContractWalletService.increaseUsdtBalance(memberContractWallet.getId(), principal);
                return MessageResult.success("success");
            }
        }
    }
}