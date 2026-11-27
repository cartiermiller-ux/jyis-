package com.e4.controller;


import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.C2cOrderVO;
import com.e4.ws.C2CWebSocket;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/c2c")
public class C2cAdvertisementController {
    @PostMapping("/saveAdvertisement")
    public MessageResult saveAdvertisement(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long currentUid = StpUtil.getLoginIdAsLong();
            C2cMerchant merchant = this.c2cMerchantService.selectByUid(currentUid);
            C2cAdvertisement po = new C2cAdvertisement();
            po.setUid(currentUid);
            Long merchantId = merchant.getId();
            po.setMerchantId(merchantId);
            String merchantName = merchant.getName();
            po.setMerchantName(merchantName);

            String minAmount = request.getParameter("minAmount");
            po.setMinAmount(new BigDecimal(minAmount));

            String maxAmount = request.getParameter("maxAmount");
            po.setMaxAmount(new BigDecimal(maxAmount));

            Date createDate = new Date();
            po.setCreateDate(createDate);


            String payBank = request.getParameter("payBank");//付款方式:  'bank','we_chat','ali_pay'
            if ("1".equals(payBank)) {
                po.setPayBank(1);
            }
            String payAlipay = request.getParameter("payAlipay");
            if (StringUtils.isNotBlank(payAlipay)) {
                if ("1".equals(payAlipay)) {
                    po.setPayAlipay(1);
                }
            }
            String payWechat = request.getParameter("payWechat");
            if (StringUtils.isNotBlank(payWechat)) {
                if ("1".equals(payWechat)) {
                    po.setPayWechat(1);
                }
            }


            String totalAmount = request.getParameter("totalAmount");//出售总量
            if (StringUtils.isNotBlank(totalAmount)) {
                po.setTotalAmount(new BigDecimal(totalAmount));
            }
            BigDecimal surplusAmount = new BigDecimal(totalAmount);//默认剩余和总量相等
            if (StringUtils.isNotBlank(totalAmount)) {
                po.setSurplusAmount(surplusAmount);
            }
            String currencyName = request.getParameter("currencyName");
            if (StringUtils.isNotBlank(currencyName)) {
                po.setCurrencyName(currencyName);
            }
            String currencyId = request.getParameter("currencyId");
            if (StringUtils.isNotBlank(currencyId)) {
                po.setCurrencyId(Long.valueOf(currencyId));
            }
            String direction = request.getParameter("direction");//1:出售   2:购买
            if (StringUtils.isNotBlank(direction)) {
                po.setDirection(Integer.valueOf(direction));
            }
            String lang = request.getParameter("lang");
            if ("1".equals(direction)) {//出售加密资产 --》检查资金账户余额
                MemberWalletFund   memberWalletFund=memberWalletFundService.getMemberWalletFund(currentUid,currencyName);
                BigDecimal walletbalance=memberWalletFund.getBalance();
                log.info(currencyName+"资产余额----->"+walletbalance);
                Double  inputAmount=Double.parseDouble(totalAmount);
                if (inputAmount> walletbalance.doubleValue()) {
                    if ("zh".equals(lang)) {
                        return MessageResult.error(500, currencyName + "可用资金资产余额不足");
                    }else {
                        return MessageResult.error(500,  "Insufficient balance of available funds and assets in "+currencyName);
                    }
                }
                //冻结出售数字币数量
                memberWalletFundService.deductBalance(memberWalletFund,new BigDecimal(totalAmount));


            }
            BigDecimal price = new BigDecimal(request.getParameter("price"));
            po.setPrice(price);

            String paymentCurrency = request.getParameter("paymentCurrency");
            if (StringUtils.isNotBlank(paymentCurrency)) {
                po.setPaymentCurrency(paymentCurrency);
            }
            Integer dealTime = 20;//付款窗口期: 默认值20分钟
            po.setDealTime(dealTime);
            this.c2cAdvertisementService.save(po);
            return MessageResult.success();


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    @Resource
    private C2cAdvertisementService c2cAdvertisementService;

    @Resource
    private RedisTemplate redisTemplate;

    @Resource
    private MemberWalletFundService memberWalletFundService;

    @Resource
    private C2cOrderService c2cOrderService;

    @Resource
    private MemberService memberService;

    //确认收款
    @PostMapping("/confirmReceiveMoney")
    public MessageResult confirmReceiveMoney(
            @RequestParam("orderId") Long orderId,
            HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            String lang = request.getParameter("lang");
            Long currentUid = StpUtil.getLoginIdAsLong();
            C2cOrder c2cOrder = this.c2cOrderService.findOne(orderId);
            Member member = this.memberService.findOne(currentUid);
            String payPwd=member.getJyPassword();
            if (StringUtils.isBlank(payPwd)) {
                if ("zh".equals(lang)) {
                        return MessageResult.error("您尚未设置交易密码,请在我的->安全设置交易密码");
                    } else {
                        return MessageResult.error("You have not set a transaction password yet. Please go to My ->Security Settings to set a transaction password");
                    }

            }
            String inputPwd = request.getParameter("inputPwd");


            Integer result = this.c2cOrderService.confirmReceiveMoney(orderId, currentUid);
            if (result > 0) {

                JSONObject obj = new JSONObject();
                obj.put("status", 8);//已经放行
                c2CWebSocket.sendAllMessage(obj.toJSONString());

                return MessageResult.success();
            } else {
                return MessageResult.error("Pay Failed");
            }
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }

    @Resource
    private C2CWebSocket c2CWebSocket;

    //付款
    @PostMapping("/pay")
    public MessageResult pay(
            @RequestParam("orderId") Long orderId,
            HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long currentUid = StpUtil.getLoginIdAsLong();
            C2cOrder c2cOrder = this.c2cOrderService.findOne(orderId);
            Integer result = this.c2cOrderService.pay(orderId);
            if (result > 0) {

                JSONObject obj = new JSONObject();
                obj.put("status", 1);//已经付款
                c2CWebSocket.sendAllMessage(obj.toJSONString());

                return MessageResult.success();
            } else {
                return MessageResult.error("Pay Failed");
            }
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }

    //出售数字币
    @PostMapping("/submitSellOrder")
    public MessageResult submitSellOrder(@RequestParam("advertisementId") Long advertisementId,//广告Id
                                         @RequestParam("sellAmount") BigDecimal sellAmount,//购买数量
                                         HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            ValueOperations valueOperations = redisTemplate.opsForValue();
            //1.检查剩余数量
            C2cAdvertisement advertisement = c2cAdvertisementService.findOne(advertisementId);

            MemberWalletFund memberWalletFund = memberWalletFundService.getMemberWalletFund(userId, advertisement.getCurrencyName());
            BigDecimal balance = memberWalletFund.getBalance();
            String lang=request.getParameter("lang");
            if (balance == null || balance.doubleValue() < sellAmount.doubleValue()) {
                if ("zh".equals(lang)) {
                    return MessageResult.error(500, "资金账户余额不足");
                }else {
                    return MessageResult.error(500, "Insufficient amount of remaining currency in the account");
                }
            }


            BigDecimal surplusAmount = advertisement.getSurplusAmount();
            if (surplusAmount.doubleValue() < sellAmount.doubleValue()) {
                if ("zh".equals(lang)) {
                    return MessageResult.error(500, "超出商家剩余购买数量");
                }else {
                    return MessageResult.error(500, "Insufficient remaining quantity");
                }
            }
            Long orderId = 0L;
            //2.
            C2cOrder order = new C2cOrder();

            order.setUserId(userId);
            Long merchantId = advertisement.getMerchantId();
            order.setMerchantId(merchantId);
            Date createDate = new Date();
            order.setCreateDate(createDate);
            order.setAmount(sellAmount);

            Integer payMethod = advertisement.getPayBank();
            order.setPayBank(payMethod);
            order.setPrice(advertisement.getPrice());

            String legalCurrency = advertisement.getPaymentCurrency();
            order.setLegalCurrency(legalCurrency);
            order.setOrderNo(GeneratorUtil.getOrderId("C"));
            //
            String moneyAmountTab=request.getParameter("moneyAmountTab");
            if ("0".equals(moneyAmountTab)) {
                String cny=request.getParameter("cny");
                order.setCny(new BigDecimal(cny));
            }else {
                BigDecimal  cny=sellAmount.multiply(advertisement.getPrice());
                order.setCny(cny);
            }
            order.setCurrencyName(advertisement.getCurrencyName());
            order.setAdvertisementId(advertisementId);

            Long merchantUid=advertisement.getUid();
            order.setMerchantUid(merchantUid);
            //
            C2cMerchant c2cMerchant = this.c2cMerchantService.getById(merchantUid);
            if (c2cMerchant != null) {
                String merchantName = c2cMerchant.getName();
                if (StringUtils.isNoneBlank(merchantName)) {
                    order.setMerchant(merchantName);
                    order.setMerchantName(merchantName);
                }
            }

            //3.是否检查买家的基本资料?实名制

            orderId = this.c2cAdvertisementService.saveSellOrder(order, memberWalletFund);


            if (orderId > 0) {
                C2cOrderVO vo = new C2cOrderVO();
                Integer seconds = 1200;//默认是20分钟
                Instant now = Instant.now();
                vo.setCreateTime(now.toEpochMilli());
                Duration duration = Duration.ofSeconds(seconds);
                // 将 Duration 对象添加到当前时间戳
                Instant futureInstant = now.plus(duration);
                // 将 Instant 对象转换为毫秒时间戳
                long endTime = futureInstant.toEpochMilli();
                vo.setEndTime(endTime);

                valueOperations.set(orderId, vo);//订单关键信息放入redis

                redisTemplate.opsForList().rightPush("c2cOrderIds", orderId);
            }

            return MessageResult.success();


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private C2cMerchantService c2cMerchantService;


    //购买数字币
    @PostMapping("/submitBuyOrder")
    public MessageResult submitBuyOrder(@RequestParam("advertisementId") Long advertisementId,//广告Id
                                        @RequestParam("buyAmount") BigDecimal buyAmount,//购买数量
                                        HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            //1.检查剩余数量
            C2cAdvertisement advertisement = c2cAdvertisementService.findOne(advertisementId);
            BigDecimal price = advertisement.getPrice();
            BigDecimal surplusAmount = advertisement.getSurplusAmount();
            if (surplusAmount.doubleValue() < buyAmount.doubleValue()) {
                return MessageResult.error(500, "Insufficient remaining quantity");
            }
            Long orderId = 0L;
            //2.
            C2cOrder order = new C2cOrder();
            Long userId = StpUtil.getLoginIdAsLong();
            order.setUserId(userId);
            Long merchantId = advertisement.getMerchantId();
            C2cMerchant c2cMerchant = this.c2cMerchantService.getById(merchantId);
            if (c2cMerchant != null) {
                String merchantName = c2cMerchant.getName();
                if (StringUtils.isNoneBlank(merchantName)) {
                    order.setMerchant(merchantName);
                    order.setMerchantName(merchantName);
                }
            }
            order.setMerchantId(merchantId);
            Date createDate = new Date();
            order.setCreateDate(createDate);
            order.setAmount(buyAmount);
            Integer payBank = advertisement.getPayBank();
            order.setPayBank(payBank);
            String legalCurrency = advertisement.getPaymentCurrency();
            order.setLegalCurrency(legalCurrency);
            order.setCurrencyName(advertisement.getCurrencyName());
            order.setMerchantUid(advertisement.getUid());
            order.setOrderNo(GeneratorUtil.getOrderId("C"));
            //3.是否检查买家的基本资料?实名制

            order.setPrice(price);
            order.setDirection(advertisement.getDirection());
            String cny = request.getParameter("cny");
            if (StringUtils.isNoneBlank(cny)) {
                order.setCny(new BigDecimal(cny));
            } else {
                BigDecimal cnyBig = price.multiply(buyAmount);
                order.setCny(cnyBig);
            }


            orderId = this.c2cAdvertisementService.saveBuyOrder(order);


            if (orderId > 0) {
                C2cOrderVO vo = new C2cOrderVO();
                Integer seconds = 1200;//默认是20分钟
                Instant now = Instant.now();
                vo.setCreateTime(now.toEpochMilli());
                Duration duration = Duration.ofSeconds(seconds);
                // 将 Duration 对象添加到当前时间戳
                Instant futureInstant = now.plus(duration);
                // 将 Instant 对象转换为毫秒时间戳
                long endTime = futureInstant.toEpochMilli();
                vo.setEndTime(endTime);

                valueOperations.set(orderId, vo);//订单关键信息放入redis

                redisTemplate.opsForList().rightPush("c2cOrderIds", orderId);
            }

            return MessageResult.success();


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private BankcardService bankcardService;

    //广告
    @PostMapping("/advertisementList")
    public MessageResult advertisementList(@RequestParam("pageNo") int pageNo,
                                           @RequestParam("pageSize") int pageSize,
                                           @RequestParam("direction") Integer direction,
                                           HttpServletRequest request) {
        String currencyId = request.getParameter("currency_id");
        List<C2cAdvertisement> list = c2cAdvertisementService.selectPage(pageNo, pageSize, direction, currencyId);
        if (list != null && list.size() > 0) {
            for (C2cAdvertisement advertisement : list) {

                Long uid = advertisement.getUid();

                Bankcard bankcard = bankcardService.getBankcardByUid(uid);
                advertisement.setBankcard(bankcard);

            }
        }


        int count = this.c2cAdvertisementService.selectCount(direction, currencyId);

        Page<C2cAdvertisement> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }
}
