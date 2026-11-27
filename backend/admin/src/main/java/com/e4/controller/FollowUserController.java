package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.CopyTraderMember;
import com.e4.service.FollowUserService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FollowUserController {
    @Resource
    private FollowUserService followUserService;
    @RequestMapping("/copytrade/getFollowUserList")
    public MessageResult getFollowUserList(
            @RequestParam("pageNo") Integer pageNo,
            @RequestParam("pageSize") Integer pageSize,
            @RequestParam("traderId")Long traderId
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        IPage<CopyTraderMember> iPage = followUserService.getFollowUserList(pageNo, pageSize,traderId);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage);
        return messageResult;
    }
}
