package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.constant.ExchangeOrderDirection;
import com.e4.constant.ExchangeOrderType;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.ContractOrderEntrustType;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("spot")
public class SpotController extends BaseController {
    @Resource
    private ExchangeCoinService exchangeCoinService;

    @RequestMapping("symbol-thumb-v2")
    public MessageResult findSymbolThumbV2() {
        List<ExchangeCoin> coins = exchangeCoinService.findAll();

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(coins);
        return messageResult;
    }


    @GetMapping("spotHistoryTrustList")
    public MessageResult spotHistoryTrustList(HttpServletRequest request) {
        String symbol = request.getParameter("symbol");
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        List<ExchangeOrder> list = this.orderService.spotHistoryTrustList(uid, symbol);
        MessageResult result = new MessageResult();
        result.setData(list);
        return result;

    }


    @Resource
    private AppConfigService appConfigService;

    //客户自己点击撤销委托
    @RequestMapping("cancelOrder")
    public MessageResult cancelOrder(
            @RequestParam(value = "orderId") String orderId//订单ID

    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        //close_swap_order_fee
        AppConfig dAppConfig = appConfigService.findOne(72L);
        String feeStr = dAppConfig.getValue();
        Double fee = Double.valueOf(feeStr);

        Member member = memberService.findOne(uid);
        if (member == null) return MessageResult.error(500, msService.getMessage("ACCOUNT_NOT_EXIST"));

        if (member.getTransactionStatus() == -1) {
            return MessageResult.error(500, "Prohibited operation, please contact customer service");
        }
        ExchangeOrder order = orderService.getById(orderId);

        if (order.getDirection() == 0) {//买入
            MemberWallet memberWallet = walletService.findOneByCoinNameAndMemberId("USDT", uid);
            if (memberWallet == null) {
                return MessageResult.error(500, msService.getMessage("NONSUPPORT_COIN"));
            }
            order.setStatus(2);//0:TRADING,1:COMPLETED,2:CANCELED,3:OVERTIMED;

            this.orderService.updateById(order);
            walletService.increaseBalanceV3(memberWallet.getId(), order.getAmount());
        } else {
            MemberWallet memberWallet = walletService.findOneByCoinNameAndMemberId(order.getCoinSymbol(), uid);
            if (memberWallet == null) {
                return MessageResult.error(500, msService.getMessage("NONSUPPORT_COIN"));
            }
            order.setStatus(2);//0:TRADING,1:COMPLETED,2:CANCELED,3:OVERTIMED;

            this.orderService.updateById(order);
            walletService.increaseBalanceV3(memberWallet.getId(), order.getAmount2());
        }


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


    @GetMapping("spotTrustList")
    public MessageResult spotTrustList(HttpServletRequest request) {
        String symbol = request.getParameter("symbol");
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        List<ExchangeOrder> list = this.orderService.spotTrustList(uid, symbol);
        MessageResult result = new MessageResult();
        result.setData(list);
        return result;

    }


    @Resource
    private MemberService memberService;

    @Resource
    private LocaleMessageSourceService msService;


    @Resource
    private CoinService coinService;

    @Resource
    private ExchangeOrderService orderService;

    @Resource
    private MemberWalletService walletService;

    @Resource
    private ExchangeOrderServiceV2 exchangeOrderServiceV2;

    /**
     * 添加委托订单
     *
     * @param direction
     * @param symbol
     * @param price
     * @param amount
     * @param type
     * @return
     */
    @RequestMapping("add")
    public MessageResult addOrder(@RequestParam("direction") Integer direction,
                                  @RequestParam("symbol") String symbol,
                                  @RequestParam("price") BigDecimal price,
                                  @RequestParam("amount") BigDecimal amount,
                                  @RequestParam("type") Integer type,
                                  HttpServletRequest request) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long uid = StpUtil.getLoginIdAsLong();
        String lang=request.getLocale().getLanguage();


        if (direction == null || type == null) {
            return MessageResult.error(500, "ILLEGAL ARGUMENT");
        }
        Member member = memberService.findOne(uid);


        //是否被禁止交易
        if (member.getTransactionStatus() == -1) {
            return MessageResult.error(500, "CANNOT TRADE");
        }
        ExchangeOrder order = new ExchangeOrder();
        //判断限价输入值是否小于零
        if (price.compareTo(BigDecimal.ZERO) <= 0 && type == 1) {//0:市价   1:限价
            return MessageResult.error(500, "EXORBITANT PRICES");
        }
        //判断数量小于零
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return MessageResult.error(500, "NUMBER OF ILLEGAL");
        }
        //根据交易对名称（symbol）获取交易对儿信息
//        if ("AGLD/USDT".equals(symbol)){
//            symbol="HC/USDT";
//        }
        ExchangeCoin exchangeCoin = exchangeCoinService.findBySymbol(symbol);
        if (exchangeCoin == null) {
            return MessageResult.error(500, "NONSUPPORT COIN1");
        }
        if (exchangeCoin.getEnable() != 1 || exchangeCoin.getExchangeable() != 1) {
            return MessageResult.error(500, "COIN FORBIDDEN");
        }
        // 不允许卖
        if (exchangeCoin.getEnableSell() == 0 && direction == 1) {
            return MessageResult.error(500, "STOP SELLING");
        }

        // 不允许买
        if (exchangeCoin.getEnableBuy() == 0 && direction == 1) {
            return MessageResult.error(500, "STOP BUYING");
        }

        //获取基准币
        String baseCoin = exchangeCoin.getBaseSymbol();
        //获取交易币
        String exCoin = exchangeCoin.getCoinSymbol();
        Currencys coin;
        //根据交易方向查询币种信息
        if (direction == 1) {//0：买   1：卖
            coin = coinService.findByUnit(exCoin);
        } else {
            coin = coinService.findByUnit(baseCoin);
        }
        if (coin == null) {
            return MessageResult.error(500, "NONSUPPORT COIN2");
        }
        //设置价格精度
        price = price.setScale(exchangeCoin.getBaseCoinScale(), BigDecimal.ROUND_DOWN);
        //委托数量和精度控制
        if (direction == ExchangeOrderDirection.BUY && type == ExchangeOrderType.MARKET_PRICE) {
            amount = amount.setScale(exchangeCoin.getBaseCoinScale(), BigDecimal.ROUND_DOWN);
            //最小成交额控制
            if (amount.compareTo(exchangeCoin.getMinTurnover()) < 0) {
                return MessageResult.error(500, "LOWEST TURNOVER" + exchangeCoin.getMinTurnover());
            }
        } else {
            amount = amount.setScale(exchangeCoin.getCoinScale(), BigDecimal.ROUND_DOWN);
            //成交量范围控制
            if (exchangeCoin.getMaxVolume() != null && exchangeCoin.getMaxVolume().compareTo(BigDecimal.ZERO) != 0
                    && exchangeCoin.getMaxVolume().compareTo(amount) < 0) {
                return MessageResult.error("AMOUNT OVER SIZE" + " " + exchangeCoin.getMaxVolume());
            }
            if (exchangeCoin.getMinVolume() != null && exchangeCoin.getMinVolume().compareTo(BigDecimal.ZERO) != 0
                    && exchangeCoin.getMinVolume().compareTo(amount) > 0) {
                return MessageResult.error("AMOUNT TOO SMALL" + " " + exchangeCoin.getMinVolume());
            }
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0 && type == ExchangeOrderType.LIMIT_PRICE) {
            return MessageResult.error(500, "EXORBITANT PRICES");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return MessageResult.error(500, "NUMBER OF ILLEGAL");
        }
        MemberWallet baseCoinWallet = walletService.findOneByCoinNameAndMemberId(baseCoin, member.getId());
        MemberWallet exCoinWallet = walletService.findOneByCoinNameAndMemberId(exCoin, member.getId());
        if (baseCoinWallet == null || exCoinWallet == null) {
            return MessageResult.error(500, "NONSUPPORT COIN3");
        }

//        if (baseCoinWallet.getIsLock() == 1 || exCoinWallet.getIsLock() == 0) {
//            return MessageResult.error(500, "WALLET_LOCKED");
//        }

        //如果有最低卖价限制，出价不能低于此价,且禁止市场价格卖
        if (direction == ExchangeOrderDirection.SELL && exchangeCoin.getMinSellPrice().compareTo(BigDecimal.ZERO) > 0
                && ((price.compareTo(exchangeCoin.getMinSellPrice()) < 0) || type == ExchangeOrderType.MARKET_PRICE)) {
            //return MessageResult.error(500, "FLOOR PRICE" + exchangeCoin.getMinSellPrice());
        }
        // 如果有最高买价限制，出价不能高于此价，且禁止市场价格买
//        if (direction == ExchangeOrderDirection.BUY && exchangeCoin.getMaxBuyPrice().compareTo(BigDecimal.ZERO) > 0
//                && ((price.compareTo(exchangeCoin.getMaxBuyPrice()) > 0) || type == ExchangeOrderType.MARKET_PRICE)) {
//            return MessageResult.error(500, "PRICE CEILING" + exchangeCoin.getMaxBuyPrice());
//        }
        //查看是否启用市价买卖
        if (type == ExchangeOrderType.MARKET_PRICE) {
            if (exchangeCoin.getEnableMarketBuy() == 0 && direction == ExchangeOrderDirection.BUY) {
                //return MessageResult.error(500, "NO_MARKET PRICE BUY");
            } else if (exchangeCoin.getEnableMarketSell() == 0 && direction == ExchangeOrderDirection.SELL) {
                //return MessageResult.error(500, "NO_MARKET PRICE SELL");
            }
        }
        //限制委托数量
        /**
         if (exchangeCoin.getMaxTradingOrder() > 0 && orderService.findCurrentTradingCount(member.getId(), symbol, direction) >= exchangeCoin.getMaxTradingOrder()) {
         return MessageResult.error(500, msService.getMessage("MAXIMUM_QUANTITY") + exchangeCoin.getMaxTradingOrder());
         }
         **/

        // 抢购模式活动订单限制（用户无法在活动前下买单）
        long currentTime = Calendar.getInstance().getTimeInMillis(); // 当前时间戳

        String openPrice = request.getParameter("openPrice");
        if (StringUtils.isNotBlank(openPrice)) {
            order.setOpenPrice(new BigDecimal(openPrice));
        }
        String amount2 = request.getParameter("amount2");
        if (StringUtils.isNotBlank(amount2)) {
            order.setAmount2(new BigDecimal(amount2));
        }

        order.setMemberId(member.getId());
        order.setSymbol(symbol);
        order.setBaseSymbol(baseCoin);
        order.setCoinSymbol(exCoin);
        order.setType(type);
        order.setDirection(direction);
        if (order.getType() == ExchangeOrderType.MARKET_PRICE) {
            order.setPrice(price);
        } else {
            order.setPrice(price);
        }
        order.setUseDiscount("0");
        //限价买入单时amount为用户设置的总成交额
        order.setAmount(amount);
        order.setAccount(member.getEmail());
        BigDecimal currentPrice = this.getClose(order.getCoinSymbol());


        if (type == ExchangeOrderType.MARKET_PRICE) {
            order.setStatus(1);
            MessageResult mr = orderService.addOrder(member.getId(), order,lang);
            if (mr.getCode() != 0) {
                return MessageResult.error(500, mr.getMessage());
            }
        } else {

            if (direction == ExchangeOrderDirection.BUY && currentPrice.doubleValue() <= order.getPrice().doubleValue()) {
                order.setStatus(1);
                order.setType(0);
                MessageResult mr = exchangeOrderServiceV2.addLimitPriceOrderV2(member.getId(), order);
                if (mr.getCode() != 0) {
                    return MessageResult.error(500, mr.getMessage());
                }
            } else if (direction == ExchangeOrderDirection.SELL && currentPrice.doubleValue() >= order.getPrice().doubleValue()) {
                order.setStatus(1);
                order.setType(0);
                MessageResult mr = exchangeOrderServiceV2.addLimitPriceOrderV2(member.getId(), order);
                if (mr.getCode() != 0) {
                    return MessageResult.error(500, mr.getMessage());
                }
            } else {
                order.setStatus(0);

                BigDecimal uamount = order.getAmount().multiply(price);
                uamount.setScale(2, BigDecimal.ROUND_DOWN);
                order.setAmount(uamount);
                MessageResult mr = orderService.addLimitPriceOrder(member.getId(), order,lang);
                if (mr.getCode() != 0) {
                    return MessageResult.error(500, mr.getMessage());
                }
            }
        }
        log.info(">>>>>>>>>>订单提交完成>>>>>>>>>>");
        // 发送消息至Exchange系统
        //kafkaTemplate.send("exchange-order", JSON.toJSONString(order));
        MessageResult result = MessageResult.success("SUCCESS");
        result.setData(order.getOrderId());
        return result;
    }
}
