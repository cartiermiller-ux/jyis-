package com.e4.controller;

import com.e4.constant.WalletLogEnum;
import com.e4.dto.DepositCoinPageQueryDTO;
import com.e4.entity.DepositCoin;
import com.e4.entity.Member;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WalletLog;
import com.e4.service.AdminDepositCoinService;
import com.e4.service.MemberService;
import com.e4.service.AdminMemberWalletFundService;
import com.e4.service.WalletLogService;
import com.e4.utils.DateUtil;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


@RestController
@RequestMapping("finance/rechargeRecord")
@Slf4j
public class RechargeRecordController extends BaseController{
    @Resource
    private AdminDepositCoinService adminDepositCoinService;

    @Resource
    private MemberService memberService;

    @Resource
    private AdminMemberWalletFundService memberWalletFundService;

    @Resource
    private WalletLogService walletLogService;




    @PostMapping("page-query")
    public MessageResult page(HttpServletRequest request) {
        String pageNo=request.getParameter("pageNo");
        String pageSize=request.getParameter("pageSize");

        DepositCoinPageQueryDTO depositCoinPageQueryDTO = new DepositCoinPageQueryDTO();
        depositCoinPageQueryDTO.setPage(Long.valueOf(pageNo));
        depositCoinPageQueryDTO.setPageSize(Long.valueOf(pageSize));

        String account = request.getParameter("account");

        if (StringUtils.isNotEmpty(account)) {
            depositCoinPageQueryDTO.setAccount(account);
        }
        String orderNo=request.getParameter("orderNo");
        if (StringUtils.isNotEmpty(orderNo)){
            depositCoinPageQueryDTO.setOrderNo(orderNo);
        }

        String status=request.getParameter("status");
        if (StringUtils.isNotEmpty(status)){
            depositCoinPageQueryDTO.setStatus(Integer.parseInt(status));
        }

        String fromDate=request.getParameter("fromDate");
        String endDate=request.getParameter("endDate");
        if (StringUtils.isNotBlank(fromDate)&&StringUtils.isNotBlank(endDate)&&fromDate.length()==10&&endDate.length()==10){
            Date from= DateUtil.strToYYMMDDDate(fromDate);
            Date to=DateUtil.strToYYMMDDDate(endDate);

            Calendar fromCalendar = Calendar.getInstance();
            fromCalendar.setTime(from);
            int day=fromCalendar.get(Calendar.DAY_OF_MONTH);
            fromCalendar.set(Calendar.DAY_OF_MONTH,day);

            fromCalendar.set(Calendar.HOUR_OF_DAY,0);
            fromCalendar.set(Calendar.MINUTE,0);
            fromCalendar.set(Calendar.SECOND,0);


            Calendar toCalendar = Calendar.getInstance();
            toCalendar.setTime(to);
            int day1=toCalendar.get(Calendar.DAY_OF_MONTH);
            toCalendar.set(Calendar.DAY_OF_MONTH,day1);

            toCalendar.set(Calendar.HOUR_OF_DAY,23);
            toCalendar.set(Calendar.MINUTE,59);
            toCalendar.set(Calendar.SECOND,59);



            depositCoinPageQueryDTO.setFromDate(fromDate);
            depositCoinPageQueryDTO.setEndDate(endDate);


        }

        Page page=adminDepositCoinService.page(depositCoinPageQueryDTO);

        MessageResult messageResult = new MessageResult();
        messageResult.setCode(0);
        messageResult.setData(page);

        return messageResult;
    }

    @PostMapping("audit")
    public MessageResult  audit(@RequestParam("status") Integer status, @RequestParam("orderId") Long orderId, HttpServletRequest request){
        String memoStr=request.getParameter("memoStr");
        if (StringUtils.isEmpty(memoStr)){
            memoStr="";
        }
        DateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String updatedAt=sdf.format(new Date());
        if (status==1){
            DepositCoin rechargeRecord=this.adminDepositCoinService.getById(orderId);
            Long memberId=rechargeRecord.getUserId();
            Member member=this.memberService.findOne(memberId);
            String coin=rechargeRecord.getUsdtType();
            MemberWalletFund memberWalletFinancial = memberWalletFundService.getMemberWalletFund(memberId,coin);//可能有BTC  ETH

            {
                //添加账变日志
                BigDecimal before = memberWalletFinancial.getBalance();
                if (before==null){
                    before=new BigDecimal(0);
                }
                BigDecimal after = before.add(rechargeRecord.getMoney());

                WalletLog log = new WalletLog();
                //

                System.out.println("setFromUserId==>"+memberId);

                String account=member.getAddress();
                System.out.println("account==>"+account);
                if (StringUtils.isNotEmpty(account)) {
                    log.setAccount(account);
                }
                if (before!=null) {
                    String str=before.toString();
                    log.setBeforeBalance(str);
                }

                System.out.println("before==>"+before);
                if (after!=null) {
                    String str=after.toString();
                    log.setAfterBalance(str);
                    System.out.println("after==>" + after);
                }
                log.setUserId(memberId);
                System.out.println("memberId==>"+memberId);
                log.setBusinessType(WalletLogEnum.RECHARGE);
                System.out.println("RECHARGE==>"+WalletLogEnum.RECHARGE);
                log.setMemo("充币");
                log.setEnMemo("Deposit coins");

                BigDecimal change = rechargeRecord.getMoney();
                System.out.println("change==>"+change);
                if (change!=null) {
                    String str=change.toString();
                    log.setChangeVal(str);
                }


                Date createTime = new Date();
                log.setCreateTime(createTime);

                String orderNo = GeneratorUtil.getOrderId("R");
                System.out.println("orderNo==>"+orderNo);
                log.setOrderNo(orderNo);

                String usdtType=rechargeRecord.getUsdtType();

                    log.setCoin(usdtType);


                this.walletLogService.save(log);
            }


            memberWalletFundService.increaseBalance(memberWalletFinancial.getId(),rechargeRecord.getMoney());
            Integer result= this.adminDepositCoinService.auditRechargeRecord(orderId,1,updatedAt,memoStr);

            if (result>0){
                return MessageResult.success();
            }else{
                return MessageResult.error("操作失败");
            }

        }else {
            Integer result = this.adminDepositCoinService.auditRechargeRecord(orderId, -1, updatedAt,memoStr);
            if (result > 0) {
                return MessageResult.success();
            } else {
                return MessageResult.error("操作失败");
            }
        }

    }

}
