package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.LockMining;
import com.e4.entity.LockMiningOrder;
import com.e4.entity.Member;
import com.e4.entity.MemberWalletFinancial;
import com.e4.service.LockMiningService;
import com.e4.service.MemberService;
import com.e4.service.MemberWalletFinancialService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("v2024/lockMiningOrder")
public class LockMiningOrderController extends BaseController {
    @Resource
    private MemberWalletFinancialService memberWalletFinancialService;

    @Resource
    private LockMiningService lockMiningService;

    @Resource
    private MemberService memberService;

    @PostMapping("submitOrder")
    public MessageResult submitOrder(@RequestParam("money") BigDecimal money,
                                     @RequestParam("productId") Long productId, HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            String lang = request.getParameter("lang");
            Long uid = StpUtil.getLoginIdAsLong();
            MemberWalletFinancial walletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId("USDT", uid);
            BigDecimal dbBalance = walletFinancial.getBalance();
            if (dbBalance.doubleValue() < money.doubleValue()) {
                if ("zh".equals(lang)) {
                    return MessageResult.error(505, "理财账户可用USDT余额不足");
                } else {
                    return MessageResult.error(505, "Your available USDT is insufficient");
                }
            }

            LockMiningOrder order = new LockMiningOrder();

            order.setMemberId(uid);
            order.setMoney(money);
            order.setCreateDate(LocalDateTime.now());
            order.setProductId(productId);
            //
            LockMining product = this.lockMiningService.findOne(productId);
            Member member = this.memberService.findOne(uid);
            String title=product.getTitle();
            if (StringUtils.isNotBlank(title)) {
                order.setTitle(title);
            }

            Integer day = product.getDay();
            order.setDay(day);
            order.setRate(product.getRate());
            order.setStatus(0);
            order.setMemberAccount(member.getEmail());
            order.setCreatedAt(System.currentTimeMillis());

            BigDecimal minMoney = product.getMinMoney();
            BigDecimal maxMoney = product.getMaxMoney();

            Double minMoneyDouble = minMoney.doubleValue();
            Double maxMoneyDouble = maxMoney.doubleValue();


            //查询已经参与活动的人数

//            if (money.doubleValue() > maxMoneyDouble) {
//                return MessageResult.error(501, "您输入的购买金额超过最大购买金额");
//            }
            if (money.doubleValue() < minMoneyDouble) {
                if ("zh".equals(lang)) {
                    return MessageResult.error(502, "您输入的购买金额低于最小购买金额");
                } else {
                    return MessageResult.error(502, "The purchase amount you entered is lower than the minimum purchase amount");
                }
            }
            if (product.getStatus() != 1) {
                if ("zh".equals(lang)) {
                    return MessageResult.error(503, "当前理财产品不在销售期内");
                } else {
                    return MessageResult.error(503, "The current wealth management product is not within the sales period");
                }
            }
            //
            Instant now = Instant.now();
            long createAt = now.toEpochMilli();
            order.setCreatedAt(createAt);
            // 创建一个 Duration 对象，代表 30 秒
            Duration duration = Duration.ofSeconds(product.getDay() * 3600 * 24);
            // 将 Duration 对象添加到当前时间戳
            Instant futureInstant = now.plus(duration);
            // 将 Instant 对象转换为毫秒时间戳
            long endTime = futureInstant.toEpochMilli();
            order.setCompleteAt(endTime);
            //
            Double adanceRedeemFalsify = product.getAdanceRedeemFalsify();
            if (adanceRedeemFalsify == null) {
                adanceRedeemFalsify = 0D;
            }
            order.setAdanceRedeemFalsify(adanceRedeemFalsify);


            return this.lockMiningService.submitOrder(member, order);


        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }

    @RequestMapping("getOrderList")
    public MessageResult getOrderList(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                                      @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                                      HttpServletRequest request
    ) {
        if (StpUtil.isLogin()) {
            String lang = request.getParameter("lang");
            Long uid = StpUtil.getLoginIdAsLong();

            List<LockMiningOrder> list = this.lockMiningService.finaAllByMemberId(uid, pageNo, pageSize);

            MessageResult messageResult = new MessageResult();
            messageResult.setData(list);
            return messageResult;


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
