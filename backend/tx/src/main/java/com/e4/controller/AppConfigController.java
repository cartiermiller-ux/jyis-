package com.e4.controller;

import com.e4.entity.AppConfig;
import com.e4.service.AppConfigService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/appConfig")
public class AppConfigController {
    @Resource
    private AppConfigService appConfigService;
    @PostMapping("/value")
    public MessageResult getAppConfig(@Param("id")Long id) {
        AppConfig dAppConfig = appConfigService.findOne(id);
        String data = dAppConfig.getValue();
        MessageResult messageResult = new MessageResult();
        messageResult.setData(data);
        return messageResult;
    }
}
