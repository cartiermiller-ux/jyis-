package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.MemberLoginLog;
import com.e4.service.AdminMemberLoginLogService;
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
@RequestMapping("/memberLoginLog")
public class MemberLoginLogController {
    @Resource
    private AdminMemberLoginLogService adminMemberLoginLogService;

    @PostMapping("/page")
    public MessageResult memberPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize,
                                    @RequestParam("email") String email,
                                    HttpServletRequest request
    ) {
        Long useId=0L;
        String useIdStr=request.getParameter("useId");
        if(StringUtils.isNotBlank(useIdStr)){
            useId=Long.valueOf(useIdStr);
        }


        List<MemberLoginLog> list = adminMemberLoginLogService.selectPage(pageNo, pageSize, email,useId);


        int count = this.adminMemberLoginLogService.selectCount(email,useId);

        Page<MemberLoginLog> page = new Page<>(pageSize, pageNo);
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
