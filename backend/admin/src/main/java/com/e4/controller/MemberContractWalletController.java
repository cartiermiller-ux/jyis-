package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.MemberContractWallet;
import com.e4.entity.MemberWallet;
import com.e4.service.MemberContractWalletService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/swap/position")
@Slf4j
public class MemberContractWalletController {
    @Resource
    private MemberContractWalletService memberContractWalletService;

    @PostMapping("swapWalletPage")
    public MessageResult swapWalletPage(@RequestParam("pageNo") int pageNo,
                                        @RequestParam("pageSize") int pageSize, HttpServletRequest request) {
        String uidStr=request.getParameter("uid");
        Long uid=0L;
        if (StringUtils.isNotBlank(uidStr)){
            uid=Long.valueOf(uidStr);
        }
        String coinname=request.getParameter("coinname");
        if (StringUtils.isBlank(coinname)){
            coinname=null;
        }else {
            coinname=coinname.toUpperCase();
        }

        List<MemberContractWallet> list = memberContractWalletService.selectPage(pageNo,pageSize,coinname,uid);



        int count = this.memberContractWalletService.selectCount(coinname,uid);

        Page<MemberContractWallet> page = new Page<>(pageSize, pageNo);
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
