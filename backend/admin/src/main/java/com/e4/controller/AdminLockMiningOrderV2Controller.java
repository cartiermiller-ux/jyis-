package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Forex;
import com.e4.entity.LockMiningOrder;
import com.e4.service.LockMiningService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//锁仓挖矿订单@RestController
@RequestMapping("/dAdminLockMiningOrderV2")
@Slf4j
@RestController
public class AdminLockMiningOrderV2Controller {
    @Resource
    private LockMiningService lockMiningService;
    //
    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              HttpServletRequest request
    ){
        String account=request.getParameter("account");
        if(StringUtils.isBlank(account)){
            account=null;
        }
        List<LockMiningOrder> list = lockMiningService.selectOrderPage(pageNo,pageSize,  account);
        int count = this.lockMiningService.selectOrderCount(account);

        Page<LockMiningOrder> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count %10 == 0 ? count/10 :count/10+1);
        page.setRecords(list);

        MessageResult messageResult=MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }
}
