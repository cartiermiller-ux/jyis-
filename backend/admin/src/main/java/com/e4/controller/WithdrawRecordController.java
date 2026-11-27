package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.constant.WalletLogEnum;
import com.e4.entity.*;
import com.e4.service.AdminAppConfigService;
import com.e4.service.MemberService;
import com.e4.service.WalletLogService;
import com.e4.service.WithdrawRecordService;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/finance/withdraw-record")
public class WithdrawRecordController {
    @Resource
    private AdminAppConfigService adminAppConfigService;
    //提现参数设置
    @PostMapping("/withdrawSetPage")
    public MessageResult withdrawSetPage() {
        List<AppConfig> list = adminAppConfigService.withdrawSetPage();
        int count = list.size();
        Page<AppConfig> page = new Page<>(1, 10);
        page.setSize(1);
        page.setCurrent(10);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;


    }
    @Resource
    private WithdrawRecordService withdrawRecordService;
    @Resource
    private MemberService memberService;

    @Resource
    private WalletLogService walletLogService;

    //分页查询提现记录WithdrawRecord
    @RequestMapping("/page-query")
    public MessageResult pageQuery(@RequestParam("pageNo") int pageNo,
                                   @RequestParam("pageSize") int pageSize, HttpServletRequest request) {



//        if ( !StringUtils.isEmpty(screen.getOrderSn())){
//            predicates.add(QWithdrawRecord.withdrawRecord.transactionNumber.eq(screen.getOrderSn()));
//        }
//
//        if (screen.getStatus() != null) {
//            predicates.add(QWithdrawRecord.withdrawRecord.status.eq(screen.getStatus()));
//        }
//
//        if (screen.getIsAuto() != null) {
//            //predicates.add(QWithdrawRecord.withdrawRecord.isAuto.eq(screen.getIsAuto()));
//        }
//
//        if (!StringUtils.isEmpty(screen.getAddress())) {
//            predicates.add(QWithdrawRecord.withdrawRecord.address.eq(screen.getAddress()));
//        }
//
//        if (!StringUtils.isEmpty(screen.getUnit())) {
//            predicates.add(QWithdrawRecord.withdrawRecord.coin.unit.equalsIgnoreCase(screen.getUnit()));
//        }
//
//        if (!StringUtils.isEmpty(screen.getAccount())) {
//            predicates.add(QMember.member.username.like("%" + screen.getAccount() + "%")
//                    .or(QMember.member.realName.like("%" + screen.getAccount() + "%")));
//        }

        String uid=request.getParameter("uid");
        Long memberId=0L;
        if (StringUtils.isNotBlank(uid)) {
            memberId=Long.parseLong(uid);
        }

        String account=request.getParameter("account");
        if (StringUtils.isBlank(account)) {
            account=null;
        }
        String orderNo=request.getParameter("orderNo");
        if (StringUtils.isBlank(orderNo)) {
            orderNo=null;
        }

        List<WithdrawRecord> list = withdrawRecordService.selectPage(pageNo,pageSize,account,memberId,orderNo);



        int count = this.withdrawRecordService.selectCount(account,memberId,orderNo);

        Page<WithdrawRecord> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count %10 == 0 ? count/10 :count/10+1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }

    //提现记录WithdrawRecord一键审核通过
    @PostMapping("/auditSuccess")
    public MessageResult auditSuccess(@RequestParam("id") Long id) {
        withdrawRecordService.audit(id, 1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = df.format(new Date());

            WithdrawRecord record = withdrawRecordService.getById(id);
            Member member = memberService.findOne(record.getMemberId());
            Long memberId=member.getId();
            if(member != null) {
                try {
                    //MemberWalletFund  memberWalletFinancial = memberWalletFundService.findByCoinUnitAndMemberId("USDT",memberId);//可能有BTC  ETH
                    {
                        //添加账变日志
                        BigDecimal before = record.getBeforeBalance();
                        if (before==null){
                            before=new BigDecimal(0);
                        }
                        BigDecimal after=record.getAfterBalance();

                        WalletLog log = new WalletLog();

                        String account=member.getEmail();
                        System.out.println("account==>"+account);
                        if (org.apache.commons.lang3.StringUtils.isNotEmpty(account)) {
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
                        log.setBusinessType(WalletLogEnum.WITHDRAW);
                        System.out.println("RECHARGE==>"+WalletLogEnum.WITHDRAW);
                        log.setMemo("提币");
                        log.setEnMemo("Deposit coins");

                        BigDecimal change = record.getTotalAmount();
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

                        this.walletLogService.save(log);
                    }


                } catch (Exception e) {
                    log.error("auditPass "+e.getMessage(),e);
//					e.printStackTrace();
                }
            }

        return MessageResult.success();
    }

    //提现记录WithdrawRecord一键审核不通过

    @PostMapping("/auditFail")
    public MessageResult auditFail(@RequestParam("id") Long id) {
        withdrawRecordService.audit(id, 2);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = df.format(new Date());

            WithdrawRecord record = withdrawRecordService.getById(id);
            Member member = memberService.findOne(record.getMemberId());
            if(member != null) {
                try {
                    //smsProvider.sendCustomMessage(member.getMobilePhone(), "尊敬的用户，万分抱歉，您于" + date + "提取 " + record.getCurrency() + "失败，数量为" + record.getArrivedAmount() + "，请联系客服处理。");
                } catch (Exception e) {
                    log.error("auditNoPass "+e.getMessage(),e);
//					e.printStackTrace();
                }
            }

        return MessageResult.success("提现不通过");
    }
}
