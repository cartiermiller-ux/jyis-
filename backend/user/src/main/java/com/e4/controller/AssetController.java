package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.MemberWallet;
import com.e4.entity.MemberWalletFund;
import com.e4.service.MemberWalletService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("asset")
@Slf4j
public class AssetController {
    @Resource
    private MemberWalletService memberWalletService;

    @GetMapping("getSpotWalletList")
    public MessageResult getSpotWalletList(HttpServletRequest request) {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            String targetCoin=request.getParameter("targetCoin");

            List<MemberWallet> list = this.memberWalletService.getSpotWalletAssetsList(uid,targetCoin);
            messageResult.setData(list);
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    @RequestMapping("getFundWalletList")
    public MessageResult getFundWalletList(HttpServletRequest request) {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();

            List<MemberWalletFund> list = this.memberWalletService.getFundWalletList(uid);
            messageResult.setData(list);
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
