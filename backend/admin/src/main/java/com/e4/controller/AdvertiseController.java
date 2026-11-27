package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Bankcard;
import com.e4.entity.C2cAdvertisement;
import com.e4.entity.SysAdvertise;
import com.e4.service.SysAdvertiseService;
import com.e4.utils.MessageResult;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cms")
public class AdvertiseController {
    @Autowired
    private SysAdvertiseService sysAdvertiseService;

    @PostMapping("/system-advertise/saveOrUpdate")
    public MessageResult saveOrUpdate(@RequestBody SysAdvertise po) {
        MessageResult result = new MessageResult();

        if (po.getId() != null&&po.getId() > 0) {
            this.sysAdvertiseService.update(po);
        }else {
            this.sysAdvertiseService.save(po);
        }

        return result.success();
    }



    @PostMapping("/system-advertise/page-query")
    public MessageResult advertisementList(@RequestParam("pageNo") int pageNo,
                                           @RequestParam("pageSize") int pageSize,
                                           @RequestParam(value = "lang",required = false) Integer lang,
                                           @RequestParam(value = "location",required = false) Integer location,
                                           HttpServletRequest request) {


        List<SysAdvertise> list = sysAdvertiseService.selectPage(pageNo, pageSize, lang, location);


        int count = this.sysAdvertiseService.selectCount(lang, location);

        Page<SysAdvertise> page = new Page<>(pageSize, pageNo);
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
    }
}
