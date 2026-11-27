package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.AppConfig;
import com.e4.entity.C2cMerchant;
import com.e4.entity.Member;
import com.e4.entity.MemberWalletFund;
import com.e4.service.AppConfigService;
import com.e4.service.C2cMerchantService;
import com.e4.service.MemberService;
import com.e4.service.MemberWalletFundService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
public class C2cMerchantController {
    @Resource
    private C2cMerchantService c2cMerchantService;

    @Resource
    private MemberWalletFundService memberWalletFundService;

    @Resource
    private AppConfigService appConfigService;

    @Resource
    private MemberService memberService;

    @PostMapping("/c2c/saveMerchant")
    public MessageResult saveMerchant(HttpServletRequest request) {
        MessageResult result = new MessageResult();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            Member member = this.memberService.findOne(uid);
            C2cMerchant c2cMerchant = new C2cMerchant();
            c2cMerchant.setUid(uid);
            String account=member.getEmail();
            c2cMerchant.setAccount(account);
            String name=request.getParameter("name");//商家名称
            if (StringUtils.isNotBlank(name)) {
                c2cMerchant.setName(name);
            }

            String  mobile=request.getParameter("mobile");
            if (StringUtils.isNotBlank(mobile)) {
                c2cMerchant.setMobile(mobile);
            }
            String  bankName=request.getParameter("bankName");
            if (StringUtils.isNotBlank(bankName)) {
                c2cMerchant.setBankName(bankName);
            }
            String  bankAccount=request.getParameter("bankAccount");
            if (StringUtils.isNotBlank(bankAccount)) {
                c2cMerchant.setBankAccount(bankAccount);
            }


            String  trueName=request.getParameter("trueName");//商家姓名
            if (StringUtils.isNotBlank(trueName)) {
                c2cMerchant.setTrueName(trueName);
            }
            String logo=request.getParameter("logo");
            if (StringUtils.isNotBlank(logo)) {
                logo=logo.replace("<script","");
                logo=logo.replace("<SCRIPT","");
                c2cMerchant.setLogo(logo);
            }
            c2cMerchant.setCreateDate(new Date());
            //
            String aliAccount=request.getParameter("aliAccount");
            if (StringUtils.isNotBlank(aliAccount)) {
                c2cMerchant.setAliAccount(aliAccount);
            }
            String wechatAccount=request.getParameter("wechatAccount");
            if (StringUtils.isNotBlank(wechatAccount)) {
                c2cMerchant.setWechatAccount(wechatAccount);
            }

            //2.扣除保证金
            AppConfig appConfig=appConfigService.findOne(9L);
            String value=appConfig.getValue();
            if (StringUtils.isBlank(value)) {
                value="0";
            }
            BigDecimal c2cMerchantMargin=new BigDecimal(value);

            MemberWalletFund memberWalletFund=this.memberWalletFundService.getMemberWalletFund(uid,"USDT");
            BigDecimal balance=memberWalletFund.getBalance();
            if (balance==null){
                balance=BigDecimal.ZERO;
            }
            String lang=request.getParameter("lang");
            if (balance.doubleValue() < c2cMerchantMargin.doubleValue()){
                if ("zh".equals(lang)) {
                    return MessageResult.error(500, "资金账户余额不足以缴纳保证金");
                }else {
                    return MessageResult.error(500, "Insufficient amount of remaining currency in the account");
                }
            }
            c2cMerchant.setBond(c2cMerchantMargin);//保证金
            this.c2cMerchantService.save(c2cMerchant);
            this.memberWalletFundService.deductBalance(memberWalletFund,c2cMerchantMargin);
            if ("zh".equals(lang)) {
                result.setData("系统已收到您的申请，我们将尽快为您审核商家资格");
            }else {
                result.setData("The system has received your application and we will review your merchant qualification as soon as possible");
            }


            return result;


        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @GetMapping("/c2c/getMarginBalance")
    public MessageResult  getBalance(){
        MessageResult result = new MessageResult();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            MemberWalletFund memberWalletFund=this.memberWalletFundService.getMemberWalletFund(uid,"USDT");
            BigDecimal balance=memberWalletFund.getBalance();
            if (balance==null){
                balance=BigDecimal.ZERO;
            }
            AppConfig appConfig=appConfigService.findOne(9L);
            String value=appConfig.getValue();
            if (StringUtils.isBlank(value)) {
                value="0";
            }
            BigDecimal c2cMerchantMargin=new BigDecimal(value);
            //
            C2cMerchant merchant= this.c2cMerchantService.selectByUid(uid);
            Integer auditing=0;
            if (merchant!=null&&merchant.getStatus()==0){
                auditing=1;
            }

            Map<String,Object> data = new HashMap<>();

            if (balance.doubleValue()>=c2cMerchantMargin.doubleValue()){
                data.put("isEnough","1");
                data.put("auditing",auditing);
                data.put("c2cMerchantMargin",value);
                if (auditing==1){
                    data.put("merchant",merchant);
                }
                result.setData(data);
            }else {
                data.put("isEnough","0");
                data.put("auditing",auditing);
                data.put("c2cMerchantMargin",value);
                if (auditing==1){
                    data.put("merchant",merchant);
                }
                result.setData(data);
            }
            return result;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @RequestMapping("/c2c/getMerchantInfo")
    public MessageResult  getMerchantInfo(HttpServletRequest request){
        MessageResult result = new MessageResult();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            C2cMerchant c2cMerchant= this.c2cMerchantService.selectByUid(uid);
            Map<String,Object> data = new HashMap<>();
            if (c2cMerchant!=null&&c2cMerchant.getStatus()==1){
                data.put("isMerchant","1");
                result.setData(data);
            }else {
                data.put("isMerchant","0");
                result.setData(data);
            }
            return result;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
