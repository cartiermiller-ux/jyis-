package com.e4.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.WalletLog;
import com.e4.service.AdminWalletLogService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/memberWalletLog")
public class WalletLogController {
    @Resource
    private AdminWalletLogService adminWalletLogService;

    @PostMapping("/page")
    public MessageResult memberPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize, HttpServletRequest request
                                    ){
        String _memberId=request.getParameter("memberId");
        Long memberId=0L;
        if (StringUtils.isNotBlank(_memberId)){
            memberId=Long.parseLong(_memberId);
        }
        String account=request.getParameter("account");
        if (StringUtils.isBlank(account)){
            account=null;
        }
        String fromDate=request.getParameter("fromDate");
        if (StringUtils.isBlank(fromDate)){
            fromDate=null;
        }
        String endDate=request.getParameter("endDate");
        if (StringUtils.isBlank(endDate)){
            endDate=null;
        }
        List<WalletLog> list = adminWalletLogService.selectPage(pageNo,pageSize,  account,memberId,fromDate,endDate);



        int count = this.adminWalletLogService.selectCount(account,memberId,fromDate,endDate);

        Page<WalletLog> page = new Page<>(pageSize, pageNo);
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
