package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.C2cAppeal;
import com.e4.entity.Member;
import com.e4.service.C2cAppealService;
import com.e4.service.MemberService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@Slf4j
@RestController
public class C2cAppealController {
    @Resource
    private MemberService memberService;
    @Resource
    private C2cAppealService c2cAppealService;
    @PostMapping("/c2c/saveAppeal")
    public MessageResult saveAppeal(HttpServletRequest request) {
        MessageResult result = new MessageResult();
        if (StpUtil.isLogin()) {
            Long currentUid = StpUtil.getLoginIdAsLong();
            C2cAppeal c2cAppeal = new C2cAppeal();
            c2cAppeal.setUid(currentUid);

            String img = request.getParameter("img");
            if (StringUtils.isNotBlank(img)){
                c2cAppeal.setImg(img);
            }
            String content = request.getParameter("content");
            if (StringUtils.isNotBlank(content)){
                c2cAppeal.setContent(content);
            }
            Member member=this.memberService.findOne(currentUid);
            String account =member.getEmail();//申诉人账号
            if (StringUtils.isNotBlank(account)){
                c2cAppeal.setAccount(account);
            }
            Date createDate=new Date();
            c2cAppeal.setCreateDate(createDate);
            String orderId=request.getParameter("orderId");//申诉关联的订单id
            if (StringUtils.isNotBlank(orderId)){
                c2cAppeal.setOrderId(Long.valueOf(orderId));
            }
            boolean i=this.c2cAppealService.save(c2cAppeal);
            if (i){
                return MessageResult.success();
            }else {
                return MessageResult.error("fail appeal");
            }



        } else {
            return MessageResult.error(4000, "Not Login");
        }
    }
}
