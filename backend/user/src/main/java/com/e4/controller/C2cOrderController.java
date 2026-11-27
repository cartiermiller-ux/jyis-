package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Bankcard;
import com.e4.entity.C2cMerchant;
import com.e4.entity.C2cOrder;
import com.e4.entity.Member;
import com.e4.service.BankcardService;
import com.e4.service.C2cMerchantService;
import com.e4.service.C2cOrderService;
import com.e4.service.MemberService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
public class C2cOrderController {
    @Resource
    private C2cOrderService c2cOrderService;
    @Resource
    private C2cMerchantService c2cMerchantService;

    @Resource
    private MemberService memberService;

    @Resource
    private BankcardService bankcardService;

    @GetMapping("/c2c/orderDetail")
    public MessageResult orderDetail(@RequestParam("orderId") Long orderId) {
        if (StpUtil.isLogin()) {
            C2cOrder c2cOrder = c2cOrderService.getById(orderId);
            long uid = StpUtil.getLoginIdAsLong();
            long merchantUID= c2cOrder.getMerchantUid();
            long userId=c2cOrder.getUserId();
            log.info("merchantUID==>"+merchantUID+"  userId==>"+userId+" uid==>"+uid);
            if (uid != merchantUID) {
                log.info("当前用户不是商家");
            }
            if (uid != userId) {
                log.info("当前用户不是个人用户");
            }
            if (uid != merchantUID && uid != userId) {
                return MessageResult.error(500, "Prohibit operation");
            }
            //
            Integer direction=c2cOrder.getDirection();// 1:出售   2:购买
            if (direction == 2) {//商家出售
                Bankcard userCashInfo=this.bankcardService.getBankcardByUid(merchantUID);
                c2cOrder.setUserCashInfo(userCashInfo);
            }
            if (direction == 1) {//商家购买
                Bankcard userCashInfo=this.bankcardService.getBankcardByUid(userId);
                c2cOrder.setUserCashInfo(userCashInfo);
            }
            Long merchantId = c2cOrder.getMerchantId();
            C2cMerchant c2cMerchant = this.c2cMerchantService.getById(merchantId);
            if (c2cMerchant != null) {
                String merchantName = c2cMerchant.getName();
                if (StringUtils.isNoneBlank(merchantName)) {
                    c2cOrder.setMerchantName(merchantName);
                }
            }
            //
            Member member = this.memberService.findOne(userId);
            if (member != null) {
                String nickname = member.getNickname();
                if (StringUtils.isNoneBlank(nickname)) {
                    c2cOrder.setNickname(nickname);
                } else {
                    String realName = member.getRealName();
                    if (StringUtils.isNoneBlank(realName)) {
                        c2cOrder.setNickname(realName);
                    } else {
                        c2cOrder.setNickname(member.getEmail());
                    }

                }
            }


            MessageResult messageResult = MessageResult.success();
            Map<String, Object> data = new HashMap<>();
            data.put("order", c2cOrder);
            data.put("currentUID", uid);

            messageResult.setData(data);
            return messageResult;
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }


    @PostMapping("/c2c/orderList")
    public MessageResult orderList(@RequestParam("pageNo") int pageNo,
                                   @RequestParam("pageSize") int pageSize,
                                   HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            String orderStatus = request.getParameter("orderStatus");
            List<C2cOrder> list = c2cOrderService.selectPage(pageNo, pageSize, uid, orderStatus);
            if (list != null && list.size() > 0) {
                for (C2cOrder c2cOrder : list) {
                    Long merchantId = c2cOrder.getMerchantId();
                    C2cMerchant c2cMerchant = this.c2cMerchantService.getById(merchantId);
                    if (c2cMerchant != null) {
                        String merchantName = c2cMerchant.getName();
                        if (StringUtils.isNoneBlank(merchantName)) {
                            c2cOrder.setMerchantName(merchantName);
                        }
                    }
                    Long userId = c2cOrder.getUserId();
                    Member member = this.memberService.findOne(userId);
                    if (member != null) {
                        String nickname = member.getNickname();
                        if (StringUtils.isNoneBlank(nickname)) {
                            c2cOrder.setNickname(nickname);
                        } else {
                            String realName = member.getRealName();
                            if (StringUtils.isNoneBlank(realName)) {
                                c2cOrder.setNickname(realName);
                            } else {
                                c2cOrder.setNickname(member.getEmail());
                            }

                        }
                    }
                }
            }


            int count = this.c2cOrderService.selectCount(uid, orderStatus);

            Page<C2cOrder> page = new Page<>(pageSize, pageNo);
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
        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
