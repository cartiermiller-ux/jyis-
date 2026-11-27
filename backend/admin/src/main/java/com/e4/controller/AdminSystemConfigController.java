package com.e4.controller;

import com.e4.entity.SystemConfig;
import com.e4.service.SystemConfigService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("systemConfig")
public class AdminSystemConfigController {
    @Resource
    private SystemConfigService systemConfigService;

    @GetMapping("detail")
    public MessageResult detail() {


        SystemConfig app = this.systemConfigService.getById(1L);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(app);
        return messageResult;


    }

    @PostMapping("update")
    public MessageResult updateSystemConfig(@RequestBody SystemConfig vo) {
        String logo = vo.getLogo();
        String title = vo.getTitle();

        SystemConfig app = this.systemConfigService.getById(1L);
        if (StringUtils.isNotBlank(logo)) {
            app.setLogo(logo);
        }
        if (StringUtils.isNotBlank(title)) {
            app.setTitle(title);
        }
        this.systemConfigService.updateById(app);
        return MessageResult.success();

    }
}
