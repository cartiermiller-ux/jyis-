package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.MemberWalletOption;
import com.e4.service.MemberWalletOptionService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping("/second/wallet")
public class MemberSecondWalletController {
    @Resource
    private MemberWalletOptionService memberWalletOptionService;
    //秒合约钱包-2024-08-08
    @RequestMapping("getUSDTWallet")
    public MessageResult getUSDTWallet() {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long currentUid = StpUtil.getLoginIdAsLong();
        MemberWalletOption data= memberWalletOptionService.findUSDTWalletByMemberId(currentUid);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(data);

        return messageResult;

    }
}
