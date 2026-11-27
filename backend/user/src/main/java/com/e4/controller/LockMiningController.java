package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.LockMining;
import com.e4.entity.LockMiningOrder;
import com.e4.service.LockMiningService;
import com.e4.service.MemberWalletFinancialService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("v2024/lockMining")
public class LockMiningController extends BaseController {
    @RequestMapping("bigData")
    public MessageResult bigData() {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            Map<String, Object> map = new HashMap<>();
            Double lockAllMoney = this.lockMiningService.getAllAiMoney(uid);
            if (lockAllMoney == null) {
                lockAllMoney = 0D;
            }
            map.put("lockAllMoney", lockAllMoney);
            Integer orderCnt = this.lockMiningService.getOrderCount(uid);
            if (orderCnt == null) {
                orderCnt = 0;
            }
            map.put("orderCnt", orderCnt);

            Double allInterest = this.lockMiningService.getAllInterest(uid);
            if (allInterest == null) {
                allInterest = 0D;
            }
            map.put("allInterest", allInterest);
            //
            List<LockMiningOrder> orderList = lockMiningService.finaAllByMemberId(uid, 1, 999);
            BigDecimal todayShouyi = new BigDecimal(0);


            if (orderList != null && orderList.size() > 0) {
                for (LockMiningOrder order : orderList) {
                    BigDecimal rate = order.getRate();
                    BigDecimal money = order.getMoney();
                    if (rate != null && money != null) {
                        BigDecimal tmp = rate.multiply(money).divide(new BigDecimal(100));
                        todayShouyi = todayShouyi.add(tmp);
                    }
                }
            }

            map.put("todyShouyi", todayShouyi);


            MessageResult result = MessageResult.success();
            result.setData(map);
            return result;
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }

    @Resource
    private LockMiningService lockMiningService;

    @Resource
    private MemberWalletFinancialService currencyProjectService;

    @RequestMapping("walletDetail")
    public MessageResult walletDetail() {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            BigDecimal earn_balance = this.currencyProjectService.getFinancialWalletBalance(uid);
            if (earn_balance == null) {
                earn_balance = new BigDecimal(0);
            }
            return success(earn_balance);
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @RequestMapping("detail")
    public MessageResult detail(Long id) {
        LockMining detail = lockMiningService.findOne(id);
        Assert.notNull(detail, "validate id!");
        //
//        int orderCount=this.LockMining.getOrderCount(id);
//        detail.setOrderCount(orderCount);
        return success(detail);
    }

    //  http://192.168.1.4/uc/v2024/lockMining/page-query?pageNo=1&pageSize=20&tranType=1
    @RequestMapping("page-query")
    public MessageResult page(Integer pageNo, Integer pageSize, Integer tranType) {
        MessageResult mr = new MessageResult();
        List<LockMining> all = lockMiningService.queryByParams(pageNo, pageSize, tranType);
        try {
//            if (all != null && all.getSize() > 0) {
//                List<LockMining> list = all.getContent();
//                for (LockMining newFinancialProduct : list) {
//                    Long productId = newFinancialProduct.getId();
//                    Integer orderCount = this.newFinancialOrderService.getOrderCount(productId);
//                    newFinancialProduct.setOrderCount(orderCount);
//                }
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mr.setCode(0);
        mr.setData(all);
        return mr;
    }
}
