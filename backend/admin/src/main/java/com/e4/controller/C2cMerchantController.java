package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.constant.WalletLogEnum;
import com.e4.entity.C2cMerchant;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WalletLog;
import com.e4.service.*;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class C2cMerchantController {

    @PostMapping("/c2c/block")
    public MessageResult  block(@RequestParam("id") Long id, HttpServletRequest request){
        C2cMerchant merchant = this.c2cMerchantService.getById(id);
        merchant.setStatus(7);
        merchant.setBlockDate(new Date());//加入时间
        c2cMerchantService.updateById(merchant);
        return MessageResult.success();

    }

    @Resource
    private C2cMerchantService c2cMerchantService;
    @Resource
    private AdminMemberService adminMemberService;
    @Resource
    private AdminMemberWalletFundService adminMemberWalletFundService;
    @Resource
    private WalletLogService walletLogService;
    @Resource
    private C2cAdvertisementService c2cAdvertisementService;

    @PostMapping("/c2c/audit")
    public MessageResult  audit(@RequestParam("status") Integer status, @RequestParam("id") Long id, HttpServletRequest request){
        C2cMerchant merchant = this.c2cMerchantService.getById(id);
        Long userId= merchant.getUid();
        if (status==1){//通过
            merchant.setStatus(1);
            merchant.setJoinDate(new Date());//加入时间
            c2cMerchantService.updateById(merchant);
            //2.更新用户表的状态

            adminMemberService.setC2CMerchant(userId);


        }
        if (status==-1){//拒绝
            merchant.setStatus(-1);
            merchant.setJoinDate(new Date());//拒绝时间
            c2cMerchantService.updateById(merchant);
            BigDecimal bond=merchant.getBond();
            //2.500押金退回
            MemberWalletFund memberWalletFund= this.adminMemberWalletFundService.getMemberWalletFund(userId,"USDT");
            BigDecimal beforeVal=memberWalletFund.getBalance();
            adminMemberWalletFundService.increaseBalance(memberWalletFund.getId(),bond);//退回押金

            BigDecimal afterVal=beforeVal.add(bond);
            //3.日志
            WalletLog log=new WalletLog();
            log.setCreateTime(new Date());
            log.setUserId(userId);
            log.setBusinessType(WalletLogEnum.Return_Deposit);
            log.setChangeVal(bond+"");

            log.setBeforeBalance(beforeVal+"");
            log.setAfterBalance(afterVal+"");


            walletLogService.save(log);


        }
        return MessageResult.success();

    }

    @GetMapping("/c2c/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              HttpServletRequest request){
        Map<String,Object> params = new HashMap<>();
        String status=request.getParameter("status");
        int iStatus=0;
        if (status.equals("1")){
            iStatus=1;
        }
        params.put("pageNo",pageNo);
        params.put("pageSize",pageSize);
        String trader_category= request.getParameter("traderCategory");
        if (StringUtils.isBlank(trader_category)) {
            trader_category=null;//0：合约跟单   1：外汇股票等衍生品跟单
        }
        String account= request.getParameter("account");
        if (StringUtils.isBlank(account)) {
            account=null;
        }

        List<C2cMerchant> list = c2cMerchantService.selectPageFn(trader_category,iStatus,pageNo,pageSize,account);
        if (list!=null && list.size()>0) {
            for (C2cMerchant c2cMerchant : list) {
                Long uid=c2cMerchant.getUid();
                Integer count=c2cAdvertisementService.selectCountByMerchantUid(uid);
                if (count!=null && count>0) {
                    c2cMerchant.setPublishCount(count);
                }else {
                    c2cMerchant.setPublishCount(0);
                }

            }
        }


        int count = this.c2cMerchantService.selectCountFn(trader_category,iStatus,account);

        Page<C2cMerchant> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);


        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;


    }
}
