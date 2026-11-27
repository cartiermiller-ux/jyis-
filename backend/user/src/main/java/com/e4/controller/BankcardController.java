package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.Bankcard;
import com.e4.entity.MemberWalletFund;
import com.e4.service.BankcardService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.POST;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("bankcard")
@Slf4j
public class BankcardController {
    @Resource
    private BankcardService bankcardService;

    @PostMapping("saveBankcard")
    public MessageResult saveBankcard(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            Bankcard po = this.bankcardService.getBankcardByUid(uid);
            if (po!=null) {
                String bankName = request.getParameter("bankName");
                if (StringUtils.isNoneBlank(bankName)) {
                    po.setBankName(bankName);
                }
                String bankAccount = request.getParameter("bankAccount");
                if (StringUtils.isNoneBlank(bankAccount)) {
                    po.setBankAccount(bankAccount);
                }
                String realName = request.getParameter("realName");
                if (StringUtils.isNoneBlank(realName)) {
                    po.setRealName(realName);
                }
                String address = request.getParameter("address");
                if (StringUtils.isNoneBlank(address)) {
                    po.setAddress(address);
                }
                String alipayAccount = request.getParameter("alipayAccount");
                if (StringUtils.isNoneBlank(alipayAccount)) {
                    po.setAlipayAccount(alipayAccount);
                }
                String wechatAccount = request.getParameter("wechatAccount");
                if (StringUtils.isNoneBlank(wechatAccount)) {
                    po.setWechatAccount(wechatAccount);
                }
                String wechatNickname = request.getParameter("wechatNickname");
                if (StringUtils.isNoneBlank(wechatNickname)) {
                    po.setWechatNickname(wechatNickname);
                }
                String swift = request.getParameter("swift");
                if (StringUtils.isNoneBlank(swift)) {
                    po.setSwift(swift);
                }


                this.bankcardService.updateById(po);
            }else {
                po=new Bankcard();
                String bankName = request.getParameter("bankName");
                if (StringUtils.isNoneBlank(bankName)) {
                    po.setBankName(bankName);
                }
                String bankAccount = request.getParameter("bankAccount");
                if (StringUtils.isNoneBlank(bankAccount)) {
                    po.setBankAccount(bankAccount);
                }
                String realName = request.getParameter("realName");
                if (StringUtils.isNoneBlank(realName)) {
                    po.setRealName(realName);
                }
                po.setUserId(uid);
                //
                String address = request.getParameter("address");
                if (StringUtils.isNoneBlank(address)) {
                    po.setAddress(address);
                }
                String alipayAccount = request.getParameter("alipayAccount");
                if (StringUtils.isNoneBlank(alipayAccount)) {
                    po.setAlipayAccount(alipayAccount);
                }
                String wechatAccount = request.getParameter("wechatAccount");
                if (StringUtils.isNoneBlank(wechatAccount)) {
                    po.setWechatAccount(wechatAccount);
                }
                String wechatNickname = request.getParameter("wechatNickname");
                if (StringUtils.isNoneBlank(wechatNickname)) {
                    po.setWechatNickname(wechatNickname);
                }
                String swift = request.getParameter("swift");
                if (StringUtils.isNoneBlank(swift)) {
                    po.setSwift(swift);
                }
                this.bankcardService.save(po);
            }
            return MessageResult.success();

        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }
    @GetMapping("getBankcard")
    public MessageResult getBankcard() {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            Bankcard po = this.bankcardService.getBankcardByUid(uid);
            Map<String, Object> data = new HashMap<>();
            if (po != null) {
                data.put("bankcard", po);
                data.put("hasset", "1");
            }else {
                data.put("bankcard",null);
                data.put("hasset","0");
            }
            messageResult.setData(data);
            return messageResult;


        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
