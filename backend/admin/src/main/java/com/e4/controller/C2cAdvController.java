package com.e4.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.*;
import com.e4.service.*;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class C2cAdvController {
    @Resource
    private C2cAdvertisementService c2cAdvertisementService;
    @Resource
    private BankcardService bankcardService;

    //广告
    @PostMapping("/c2c/advertisementList")
    public MessageResult advertisementList(@RequestParam("pageNo") int pageNo,
                                           @RequestParam("pageSize") int pageSize,
                                           @RequestParam(value = "direction",required = false) Integer direction,
                                           HttpServletRequest request) {
        String merchantName = request.getParameter("merchantName");
        if (StringUtils.isBlank(merchantName)) {
            merchantName=null;
        }
        String currencyName = request.getParameter("currencyName");
        if (StringUtils.isBlank(currencyName)) {
            currencyName=null;
        }else {
            currencyName=currencyName.toUpperCase();
        }

        String  idStr=request.getParameter("id");
        Long id=0L;
        if (StringUtils.isNotBlank(idStr)) {
            id=Long.valueOf(idStr);
        }

        List<C2cAdvertisement> list = c2cAdvertisementService.selectPage(pageNo, pageSize, direction, merchantName,id,currencyName);
        if (list != null && list.size() > 0) {
            for (C2cAdvertisement advertisement : list) {

                Long uid = advertisement.getUid();

                Bankcard bankcard = bankcardService.getBankcardByUid(uid);
                advertisement.setBankcard(bankcard);

            }
        }


        int count = this.c2cAdvertisementService.selectCount(direction, merchantName,id,currencyName);

        Page<C2cAdvertisement> page = new Page<>(pageSize, pageNo);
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
