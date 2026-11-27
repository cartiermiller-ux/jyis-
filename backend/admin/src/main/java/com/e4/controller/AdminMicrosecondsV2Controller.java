package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Admin;
import com.e4.entity.LockMiningOrder;
import com.e4.entity.MicroSeconds;
import com.e4.service.AdminService;
import com.e4.service.SecondContractService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/microseconds")
@Slf4j
public class AdminMicrosecondsV2Controller {
    @Resource
    private SecondContractService secondContractService;

    //查找秒合约配置
    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              HttpServletRequest request
    ) {
        List<MicroSeconds> data = secondContractService.findAllSecondList();
        int count = 0;
        if (data != null && data.size() > 0) {
            count = data.size();
        }

        Page<MicroSeconds> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        if (data != null && data.size() > 0) {
            page.setTotal(data.size());
        } else {
            page.setTotal(0);
        }

        //计算分页总页数
        page.setPages(count % 10 == 0 ? count / 10 : count / 10 + 1);
        page.setRecords(data);

        MessageResult messageResult = MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }

    @Resource
    private AdminService adminService;

    //保存秒合约配置
    @PostMapping("saveMicroSeconds")
    @ResponseBody
    public MessageResult saveOptionConfig(@RequestBody MicroSeconds config, HttpServletRequest request) {

        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }

        Long uid = StpUtil.getLoginIdAsLong();
        Admin admin = adminService.getById(uid);

        if (config.getId() != null && config.getId() > 0) {
            //config.setUpdateBy(uid);
            String username = admin.getUsername();
            //config.setUpdateUsername(username);
            config.setUpdatedAt(new Date());

            secondContractService.saveMicroSeconds(config);
        } else {
            //config.setCreateBy(uid);
            String username = admin.getUsername();
            //config.setCreateUsername(username);
            //log.info("2023.保存期权配置==>" + config.getOdds());
            config.setCreatedAt(new Date());
            //config.setUpdateUsername(admin.getUsername());

            config.setUpdatedAt(new Date());
            //config.setUpdateUsername(username);
            secondContractService.saveMicroSeconds(config);
        }


        MessageResult messageResult = MessageResult.success();
        return messageResult;
    }
}
