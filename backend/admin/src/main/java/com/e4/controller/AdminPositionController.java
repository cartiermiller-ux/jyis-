package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Position;
import com.e4.service.AdminPositionService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/position")
public class AdminPositionController {
    @Resource
    private AdminPositionService adminPositionService;

    @PostMapping("/page")
    public MessageResult positionPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize,
                                    @RequestParam("login") String login,
                                      HttpServletRequest request
    ){
        String winLose=request.getParameter("winLose");
        List<Position> list = adminPositionService.selectPage(pageNo,pageSize,  login,winLose);
        int count = this.adminPositionService.selectCount(login,winLose);
        Page<Position> page = new Page<>(pageSize, pageNo);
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
