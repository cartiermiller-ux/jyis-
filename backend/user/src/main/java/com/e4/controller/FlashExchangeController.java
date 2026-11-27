package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.WalletLog;
import com.e4.service.WalletLogService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/convert")
public class FlashExchangeController {
    @Resource
    private WalletLogService walletLogService;

    @RequestMapping("orders")
    public MessageResult orders(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                              @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                              HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            
            List<WalletLog> list = walletLogService.selectOrderPage(pageNo, pageSize,userId);



            int count = this.walletLogService.selectOrderCount(userId);

            Page<WalletLog> page = new Page<>(pageSize, pageNo);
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
        }else {
            MessageResult messageResult=MessageResult.error(4000,"Not Login");
            return messageResult;
        }

    }
}
