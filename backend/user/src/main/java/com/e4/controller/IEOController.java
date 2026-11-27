package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.IEO;
import com.e4.entity.IEOOrder;
import com.e4.entity.Member;
import com.e4.entity.MemberWalletFinancial;
import com.e4.service.IEOService;
import com.e4.service.MemberService;
import com.e4.service.MemberWalletFinancialService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("ieo")
public class IEOController  extends BaseController{
    public MessageResult userOrder(){
        MessageResult messageResult= MessageResult.success();
        return messageResult;
    }

    @Resource
    private MemberService memberService;
    @RequestMapping("submitOrder")
    @Transactional(rollbackFor = Exception.class)
    public MessageResult submitOrder(
                                        @RequestParam("amount") Double amount,
                                        @RequestParam("project_id") Long project_id,
                                        HttpServletRequest request,
                                        @RequestParam("lang") String lang

    ) {
        if (StpUtil.isLogin()) {
            SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            Long uid = StpUtil.getLoginIdAsLong();
            IEO activity = ieoService.getById(project_id);
            Member member = memberService.findOne(uid);
            //是否被禁止交易
//            if (member.getTransactionStatus()==0) {
//                return MessageResult.error("CANNOT TRADE");
//            }

            Double alreadySoldCnt = this.ieoService.getParticipateOrderCount(project_id);
            if (alreadySoldCnt == null) {
                alreadySoldCnt = 0d;
            }
            if (alreadySoldCnt >= activity.getAllCount().doubleValue()) {
                if("zh".equals(lang)) {
                    return MessageResult.error(501, "当前申购已销售完毕,请参与其他申购项目");
                }else {
                    return MessageResult.error(501, "The current subscription has been sold out. Please participate in other subscription projects");
                }
            }
            log.info("传递语言===>>>"+lang);
            if (alreadySoldCnt + amount >= activity.getAllCount().doubleValue()) {
                if("zh".equals(lang)) {
                    return MessageResult.error(502, "当前申购剩余量不足,请重新输入申购数量");
                }else {
                    return MessageResult.error(502, "The current remaining subscription amount is insufficient. Please re-enter the subscription quantity");
                }
            }

            System.out.println("----0----");
            long currentTime = Calendar.getInstance().getTimeInMillis(); // 当前时间戳
            try {
                if (dateTimeFormat.parse(activity.getEndTime()).getTime() < currentTime) {
                    if("zh".equals(lang)) {
                        return MessageResult.error("本活动已经结束,请参与其他活动");
                    }else {
                        return MessageResult.error("This activity has ended, please participate in other activities");
                    }

                }
                if (dateTimeFormat.parse(activity.getStartTime()).getTime() > currentTime) {
                    if("zh".equals(lang)) {
                        return MessageResult.error("本活动尚未开始,请参与其他活动");
                    }else {
                        return MessageResult.error("This activity has not yet started, please participate in other activities");
                    }
                }
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                return MessageResult.error("An unknown error occurred!Code：9901");
            }
            MemberWalletFinancial acceptCoinWallet = memberWalletFinancialService.findByCoinUnitAndMemberId("USDT", member.getId());
            if (acceptCoinWallet == null || acceptCoinWallet == null) {
                return MessageResult.error("NONSUPPORT_COIN");
            }
            if (acceptCoinWallet.getIsLock()==1) {
                return MessageResult.error("Wallet is locked");
            }
            BigDecimal price = activity.getPrice();
            BigDecimal buyCountBig = new BigDecimal(amount);

            BigDecimal lockedAmount = price.multiply(buyCountBig);
            if (lockedAmount == null) {
                lockedAmount = new BigDecimal(0);
            }

            BigDecimal allMoney = lockedAmount;


            BigDecimal frozen = acceptCoinWallet.getFrozenBalance();
            if (frozen == null) {
                frozen = new BigDecimal(0);
            }

            BigDecimal balanceUSDT = acceptCoinWallet.getBalance().subtract(frozen);//可用余额
            if (balanceUSDT.compareTo(allMoney) < 0) {
                return MessageResult.error(505, "Your available USDT is insufficient");
            }


            IEOOrder order = new IEOOrder();
            activity.setAlreadySoldCnt(alreadySoldCnt + amount);

            this.ieoService.updateById(activity);


            order.setShengouId(project_id);
            order.setMemberId(uid);
            order.setCreateTime(new Date());
            order.setLockedAmount(lockedAmount);//冻结金额
            order.setBuyCount(new BigDecimal(amount));
            order.setPrice(activity.getPrice());
            String coin = activity.getCoin();
            order.setCoin(coin);
            MessageResult mr = this.ieoService.saveSGOrder(member.getId(), order, allMoney);

            if (mr.getCode() != 0) {
                return MessageResult.error(500, "Failed to participate in the event:" + mr.getMessage());
            } else {
                return MessageResult.success("Congratulations, the operation was successful!");
            }
        }else {
                return MessageResult.error(4000, "Not Login");
            }


    }




    @Resource
    private MemberWalletFinancialService memberWalletFinancialService;
    @RequestMapping("detail")
    public MessageResult detail(@RequestParam("id") Long id) {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            IEO detail = ieoService.getById(id);
            Assert.notNull(detail, "validate id!");

            Double alreadySoldCnt = this.ieoService.getParticipateOrderCount(id);
            if (alreadySoldCnt == null) {
                alreadySoldCnt = 0d;
            }
            detail.setAlreadySoldCnt(alreadySoldCnt);
            //
            MemberWalletFinancial memberWalletFinancial = memberWalletFinancialService.findByCoinUnitAndMemberId("USDT", uid);
            BigDecimal balance = memberWalletFinancial.getBalance();
            BigDecimal frozen = memberWalletFinancial.getFrozenBalance();
            BigDecimal cha = balance.subtract(frozen);
            if (cha == null) {
                cha = new BigDecimal(0);
            }
            detail.setUserBalance(cha);


            return success(detail);
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @Resource
    private IEOService ieoService;
    @RequestMapping("page-query")
    public MessageResult page(Integer pageNo, Integer pageSize, Integer step) {
        MessageResult mr = new MessageResult();
        List<IEO> list = ieoService.shenGouPage(pageNo, pageSize, step);
        try {
            if (list != null && list.size() > 0) {
                for (IEO ieo : list) {
                    Long activityId = ieo.getId();
                    System.out.println("申购产品ID==>"+activityId);
                    Double alreadySoldCnt = this.ieoService.getParticipateOrderCount(activityId);
                    if (alreadySoldCnt==null){
                        alreadySoldCnt=0d;
                    }
                    ieo.setAlreadySoldCnt(alreadySoldCnt);
                    BigDecimal allCount=ieo.getAllCount();
                    BigDecimal surplus2= allCount.subtract(BigDecimal.valueOf(alreadySoldCnt));
                    ieo.setSurplus2(surplus2.doubleValue());
                    if (alreadySoldCnt==0){
                        ieo.setPercentage2(0D);
                    }else {
                        Double percentage2 = (100 * alreadySoldCnt) / allCount.doubleValue();
                        log.info("alreadySoldCnt==>" + alreadySoldCnt + "  allCount=>" + allCount);
                        ieo.setPercentage2(percentage2);
                    }

                    if (alreadySoldCnt< allCount.doubleValue()){
                        ieo.setTimeStatus(2);//
                    }




                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        mr.setCode(0);
        mr.setData(list);
        return mr;
    }
}
