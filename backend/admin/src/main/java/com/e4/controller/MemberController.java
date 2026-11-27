package com.e4.controller;


import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.dto.MemberDTO;
import com.e4.entity.Member;
import com.e4.entity.MemberWallet;
import com.e4.service.*;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController extends BaseController {
    //管理员调节资金账户
    @PostMapping("/updateOptionWallet")
    public MessageResult updateOptionWallet(HttpServletRequest request,
                                            @RequestParam("uid")Long uid,
                                            @RequestParam("walletId")Long walletId,
                                            @RequestParam("amount")BigDecimal amount){
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            boolean result = this.adminMemberService.updateOptionBalance(walletId, amount);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }

    //管理员调节资金账户
    @PostMapping("/updateFinaceWallet")
    public MessageResult updateFinaceWallet(HttpServletRequest request,
                                          @RequestParam("uid")Long uid,
                                          @RequestParam("walletId")Long walletId,
                                          @RequestParam("amount")BigDecimal amount){
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            boolean result = this.adminMemberService.updateFinanceBalance(walletId, amount);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }

    //管理员调节资金账户
    @PostMapping("/updateSwapWallet")
    public MessageResult updateSwapWallet(HttpServletRequest request,
                                          @RequestParam("uid")Long uid,
                                          @RequestParam("walletId")Long walletId,
                                          @RequestParam("amount")BigDecimal amount){
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            boolean result = this.adminMemberService.updateSwapBalance(walletId, amount);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }
    }



    //管理员调节资金账户
    @PostMapping("/updateFundWallet")
    public MessageResult updateFundWallet(HttpServletRequest request,
                                          @RequestParam("uid")Long uid,
                                          @RequestParam("walletId")Long walletId,
                                          @RequestParam("amount")BigDecimal amount){
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            boolean result = this.adminMemberService.updateFundBalance(walletId, amount);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }

    }
    //管理员调节现货账户
    @PostMapping("/updateSpotWallet")
    public MessageResult updateSpotWallet(HttpServletRequest request,
                                          @RequestParam("uid")Long uid,
                                          @RequestParam("walletId")Long walletId,
                                          @RequestParam("amount")BigDecimal amount){
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();
            boolean result = this.adminMemberService.updateSpotBalance(walletId, amount);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }

    }
    @PostMapping("/update")
    public MessageResult update(HttpServletRequest request, @RequestParam("uid")Long uid){

            MessageResult messageResult = MessageResult.success();
            Member member=this.adminMemberService.getById(uid);
            String controlVal=request.getParameter("controlVal");
            if ("1".equals(controlVal)){
                member.setControlVal(1);
            }
            if ("-1".equals(controlVal)){
                member.setControlVal(-1);
            }
            if ("0".equals(controlVal)){
                member.setControlVal(0);
            }
            String memo=request.getParameter("memo");
            if (StringUtils.isNotBlank(memo)){
                member.setMemo(memo);
            }
            boolean result=this.adminMemberService.updateById(member);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;


    }

    @Resource
    private AdminMemberService adminMemberService;
    @Resource
    private MemberWalletService memberWalletService;

    //现货资产分页
    @PostMapping("memberWalletPage")
    @ResponseBody
    public MessageResult memberWalletPage(@RequestParam("pageNo") int pageNo,
                                          @RequestParam("pageSize") int pageSize,HttpServletRequest request) {
        Long uid=0L;
        String uidStr=request.getParameter("uid");
        if (StringUtils.isNotBlank(uidStr)){
            uid=Long.valueOf(uidStr);
        }
        String coinname=request.getParameter("coinname");
        if (StringUtils.isBlank(coinname)){
            coinname=null;
        }else {
            coinname=coinname.toUpperCase();
        }

        List<MemberWallet> list = memberWalletService.selectPage(pageNo,pageSize,coinname,uid);



        int count = this.memberWalletService.selectCount(coinname,uid);

        Page<MemberWallet> page = new Page<>(pageSize, pageNo);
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

    @PostMapping("detail")
    public MessageResult detail(@RequestParam("id") Long id) {
        Member member = adminMemberService.findOne(id);
//        notNull(member, "validate id!");
        List<MemberWallet> list = memberWalletService.findAllByMemberId(member);
        MemberDTO memberDTO = new MemberDTO();
        memberDTO.setMember(member);
        memberDTO.setList(list);
        return success(memberDTO);
    }

    @Resource
    private AdminMemberWalletFundService adminMemberWalletFundService;

    @Resource
    private MemberContractWalletService memberContractWalletService;

    @Resource
    MemberWalletFinancialService memberWalletFinancialService;

    @Resource
    private MemberWalletOptionService memberWalletOptionService;

    @PostMapping("/memberPage")
    public MessageResult  memberPage(@RequestParam("pageNo") int pageNo,
                                     @RequestParam("pageSize") int pageSize,
                                     @RequestParam("email") String email,
                                     HttpServletRequest request
                                     ){
        String memberType=request.getParameter("memberType");
        if(StringUtils.isBlank(memberType)){
            memberType=null;
        }
        List<Member> list = adminMemberService.selectPage(pageNo,pageSize,  email,memberType);
        if (list!=null&&list.size()>0){

            for (Member member : list) {
                BigDecimal  balance=BigDecimal.ZERO;

                Long uid = member.getId();
                //
                Double fundBalance = adminMemberWalletFundService.getFundWalletBalance(uid);

                balance=balance.add(new BigDecimal(fundBalance));


                BigDecimal spotBalance = memberWalletService.getSpotWalletBalance(uid);
                if (spotBalance != null) {
                    spotBalance = spotBalance.setScale(2, BigDecimal.ROUND_HALF_UP);
                    balance=balance.add(spotBalance);
                }
                BigDecimal swapBalance = memberContractWalletService.getSwapWalletBalance(uid);
                if (swapBalance != null) {
                    swapBalance = swapBalance.setScale(2, BigDecimal.ROUND_HALF_UP);

                    balance=balance.add(swapBalance);
                }
                BigDecimal financialBalance = memberWalletFinancialService.getFinancialWalletBalance(uid);
                if (financialBalance != null) {
                    financialBalance = financialBalance.setScale(2, BigDecimal.ROUND_HALF_UP);

                    balance=balance.add(financialBalance);
                }

                //
                BigDecimal optionsBalance = memberWalletOptionService.getOptionsWalletBalance(uid);
                if (optionsBalance != null) {
                    optionsBalance = optionsBalance.setScale(2, BigDecimal.ROUND_HALF_UP);

                    balance=balance.add(optionsBalance);
                } else {
                    optionsBalance = new BigDecimal(0);
                }
                //
                member.setBalance(balance);





            }
        }




        int count = this.adminMemberService.selectCount(email,memberType);

        Page<Member> page = new Page<>(pageSize, pageNo);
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

    @PostMapping("/addUSD")
    public MessageResult addUSD(HttpServletRequest request, @RequestParam("uid")Long uid, @RequestParam("amount")BigDecimal amount){
        if (StpUtil.isLogin()) {
            MessageResult messageResult = MessageResult.success();

            boolean result = this.adminMemberService.updateBalance(uid, amount);
            if (result) {
                messageResult.setData("1");
            } else {
                messageResult.setData("-1");
            }
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error(4000, "Not Login");
            return messageResult;
        }

    }







}
