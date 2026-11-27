package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.C2cOrder;
import com.e4.service.C2cOrderService;
import com.e4.service.MemberService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class C2cByAdvOrderController {
    @Resource
    private C2cOrderService c2cOrderService;

    @Resource
    private MemberService memberService;

    //广告
    @PostMapping("/c2c/orderByAdvPage")
    public MessageResult orderPage(@RequestParam("pageNo") int pageNo,
                                           @RequestParam("pageSize") int pageSize,
                                           HttpServletRequest request) {
        String merchantName = request.getParameter("merchantName");
        if (StringUtils.isBlank(merchantName)) {
            merchantName=null;
        }
        String currencyName = request.getParameter("currencyName");
        if (StringUtils.isBlank(currencyName)) {
            currencyName=null;
        }else {
            currencyName=currencyName.toUpperCase();
        }

        String  idStr=request.getParameter("id");
        Long id=0L;
        if (StringUtils.isNotBlank(idStr)) {
            id=Long.valueOf(idStr);
        }
        String orderStatus=request.getParameter("orderStatus");
        String uidStr=request.getParameter("uid");
        Long uid=0L;
        if (StringUtils.isNotBlank(uidStr)) {
            uid=Long.valueOf(uidStr);
        }
        Long advId=0L;
        String advIdStr=request.getParameter("advId");
        if (StringUtils.isNotBlank(advIdStr)) {
            advId=Long.valueOf(advIdStr);
        }

        List<C2cOrder> list = c2cOrderService.selectByAdvPage(pageNo,pageSize,uid,orderStatus,advId);

        if (list != null && list.size() > 0) {
            for (C2cOrder order : list) {

                BigDecimal cny=order.getCny();
                BigDecimal price=order.getPrice();
                BigDecimal amount=order.getAmount();
                if (cny == null||cny==BigDecimal.ZERO) {
                    cny=price.multiply(amount);
                    order.setCny(cny);
                }
                Long userId=order.getUserId();
                String account= this.memberService.getAccount(userId);
                order.setAccount(account);



            }
        }



        int count = this.c2cOrderService.selectByAdvCount(uid, orderStatus,advId);

        Page<C2cOrder> page = new Page<>(pageSize, pageNo);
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
