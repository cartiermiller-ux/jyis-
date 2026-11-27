package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.WalletAddress;
import com.e4.service.WalletAddressService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
@Slf4j
public class PaymentMethodController {
    @Resource
    private WalletAddressService paymentMethodService;

    @ResponseBody
    @RequestMapping("/v2/withdrawWalletList")
    public MessageResult findAll(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            String coin = request.getParameter("coin");
            List<WalletAddress> list = this.paymentMethodService.findAll(userId, coin);
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(list);
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }

    @ResponseBody
    @RequestMapping("/v2/getWithdrawWallet")
    public MessageResult getWithdrawWallet(HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            String id = request.getParameter("id");
            WalletAddress data = this.paymentMethodService.findOne(Long.valueOf(id));
            MessageResult messageResult = MessageResult.success();
            messageResult.setData(data);
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }

    }


    @ResponseBody
    @RequestMapping("/v2/saveWithdrawWallet")
    @Transactional(rollbackFor = Exception.class)
    public MessageResult savePayment(HttpServletRequest request
    ) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            WalletAddress paymentMethod = new WalletAddress();
            paymentMethod.setUid(userId);
            String address = request.getParameter("address");
            paymentMethod.setAddress(address);

            String coin = request.getParameter("coin");
            paymentMethod.setCoin(coin);
            String uploadPic = request.getParameter("uploadPic");
            if (StringUtils.isNotEmpty(uploadPic)) {
                paymentMethod.setUploadPic(uploadPic);
            }
            paymentMethod.setCreatedAt(new Date());
            paymentMethod.setCreateTime(new Date());

            String id = request.getParameter("id");
            if (StringUtils.isNotBlank(id)) {
                paymentMethod.setId(Long.valueOf(id));
            }
            if (paymentMethod.getId()!=null&&paymentMethod.getId()>0) {
                this.paymentMethodService.updateById(paymentMethod);
            }else {
                this.paymentMethodService.save(paymentMethod);
            }


            return MessageResult.success();
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
