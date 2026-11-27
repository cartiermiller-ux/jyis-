package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.MemberWalletFinancial;
import com.e4.service.MemberWalletFinancialService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class WalletFinancialController {
    @Resource
    private MemberWalletFinancialService service;

    @PostMapping("financialWalletPage")
    public MessageResult financialWalletPage(@RequestParam("pageNo") int pageNo,
                                        @RequestParam("pageSize") int pageSize, HttpServletRequest request) {
        String uidStr=request.getParameter("uid");
        Long uid=0L;
        if(StringUtils.isNotBlank(uidStr)){
            uid=Long.valueOf(uidStr);
        }
        String coinname=request.getParameter("coinname");
        if (StringUtils.isEmpty(coinname)) {
            coinname=null;
        }else {
            coinname=coinname.toUpperCase();
        }
        List<MemberWalletFinancial> list = service.selectPage(pageNo,pageSize,coinname,uid);



        int count = this.service.selectCount(coinname,Long.valueOf(uid) );

        Page<MemberWalletFinancial> page = new Page<>(pageSize, pageNo);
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
}
