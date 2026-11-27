package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.LoanOrder;
import com.e4.entity.LoanProduct;
import com.e4.entity.Member;
import com.e4.service.LoanService;
import com.e4.service.MemberService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;


@Slf4j
@RestController
@RequestMapping("loan")
public class LoanController {
    @Resource
    private LoanService loanService;

    @Resource
    private MemberService memberService;

    @GetMapping("getLoadProductList")
    public MessageResult getLoadProductList() {
        List<LoanProduct> list = loanService.getLoadList();
        MessageResult messageResult = new MessageResult();
        messageResult.setData(list);
        return messageResult;
    }

    @GetMapping("getLoadOrderList")
    public MessageResult getLoadOrderList() {
        if (StpUtil.isLogin()) {
            Long memberId = StpUtil.getLoginIdAsLong();

            List<LoanOrder> list = loanService.getLoadOrderList(memberId);
            MessageResult messageResult = new MessageResult();
            messageResult.setData(list);
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

    @PostMapping("saveOrder")
    public MessageResult saveOrder(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            LoanOrder loanOrder = new LoanOrder();
            Long memberId = StpUtil.getLoginIdAsLong();
            loanOrder.setUid(memberId);

            Integer day = Integer.parseInt(request.getParameter("day"));
            loanOrder.setDay(day);

            Double amount = Double.parseDouble(request.getParameter("amount"));
            loanOrder.setAmount(amount);
            Date createdate = new Date();
            loanOrder.setCreatedate(createdate);


            Member member = this.memberService.findOne(memberId);
            loanOrder.setAccount(member.getEmail());

            this.loanService.saveOrder(loanOrder);


            MessageResult messageResult = new MessageResult();

            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }

}
