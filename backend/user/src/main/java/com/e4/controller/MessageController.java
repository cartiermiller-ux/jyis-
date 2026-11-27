package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.e4.entity.Message;
import com.e4.service.MessageService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@Slf4j
@RequestMapping("/message")
public class MessageController {

    @Resource
    private MessageService messageService;

    @ResponseBody
    @PostMapping("/list")
    public MessageResult list(HttpServletRequest request)
    {
        String lang=request.getParameter("lang");
        if(StringUtils.isBlank(lang)){
            lang = "en";
        }
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            List<Message> list = messageService.selectMessageByUserId(uid);
            MessageResult result = MessageResult.success();
            result.setData(list);
            return result;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }
    @ResponseBody
    @PostMapping("/detail")
    public MessageResult detail(@RequestParam("id")Long id)
    {
        if (StpUtil.isLogin()) {
            Message data = messageService.getById(id);
            MessageResult result = MessageResult.success();
            result.setData(data);
            return result;
        }else {
            return MessageResult.error(4000, "Not Login");
        }
    }





}
