package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.Feedback;
import com.e4.service.FeedbackService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping("/")
@Slf4j
public class FeedbackController {
    @Resource
    private FeedbackService feedbackService;

    @PostMapping("feedback")
    public MessageResult save(HttpServletRequest request) {
        Feedback feedback = new Feedback();
        String title = request.getParameter("title");
        if (StringUtils.isNotEmpty(title)) {
            feedback.setTitle(title);
        }
        String remark = request.getParameter("remark");
        if (StringUtils.isNotEmpty(remark)) {
            feedback.setRemark(remark);
        }
        String contact = request.getParameter("contact");
        if (StringUtils.isNotEmpty(contact)) {
            feedback.setContact(contact);
        }
        String imgUrl = request.getParameter("imgUrl");
        if (StringUtils.isNotEmpty(imgUrl)) {
            feedback.setImgUrl(imgUrl);
        }
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();

            feedback.setMemberId(uid);
            feedback.setCreateTime(new Date());
            this.feedbackService.save(feedback);

            return MessageResult.success();

        } else {
            return MessageResult.error(4000, "Not Login");
        }


    }
}
