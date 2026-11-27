package com.e4.controller;

import com.e4.entity.SystemConfig;
import com.e4.service.SystemConfigService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/api/systemConfig")
public class SystemConfigController {
    @Resource
    private SystemConfigService systemConfigService;


    @ResponseBody
    @PostMapping("/detail")
    public MessageResult detail(HttpServletRequest request) {
        SystemConfig data = systemConfigService.getById(1L);
        MessageResult result = new MessageResult();
        result.setData(data);
        return result;

    }
}
