package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.AdminAccessLog;

import com.e4.service.AdminAccessLogService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/")
public class AccessLogController {
    @Resource
    private AdminAccessLogService adminAccessLogService;

    @PostMapping("system/op-log/page-query")
    public MessageResult memberPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize,
                                    @RequestParam("param") String param
    ){


        List<AdminAccessLog> list = adminAccessLogService.selectPage(pageNo,pageSize,  param);



        int count = this.adminAccessLogService.selectCount(param);

        Page<AdminAccessLog> page = new Page<>(pageSize, pageNo);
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
