package com.e4.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.AppConfig;
import com.e4.service.AdminAppConfigService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/appConfig")
public class AppConfigController {
    @Resource
    private AdminAppConfigService adminAppConfigService;

    @PostMapping("/updateAppConfig")
    public MessageResult updateAppConfig(@RequestParam("id") Long id,

                                         @RequestParam("value") String value
    ) {
        int result = this.adminAppConfigService.updateAppConfig(id, value);
        if (result > 0) {
            MessageResult messageResult = MessageResult.success();
            return messageResult;
        } else {
            MessageResult messageResult = MessageResult.error("更新失败");
            return messageResult;

        }
    }

    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              @RequestParam("remark") String remark
    ) {
        List<AppConfig> list = adminAppConfigService.selectPage(pageNo, pageSize, remark);


        int count = this.adminAppConfigService.selectCount(remark);

        Page<AppConfig> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(list);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;


    }
}
