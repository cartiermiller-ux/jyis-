package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.SecondOrders;
import com.e4.service.SecondContractService;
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

/**
 *
 * @description 后台秒合约订单
 *
 */
@RestController
@RequestMapping("/system/secondorder")
@Slf4j
public class SecondOrderController {
    @Resource
    private SecondContractService secondContractService;


    @PostMapping("page-query")
    public MessageResult pageQuery(@RequestParam("pageNo") int pageNo,
                                   @RequestParam("pageSize") int pageSize,HttpServletRequest request) {
        String category=request.getParameter("category");//0:虚拟币 1：股票 2：外汇 3：其他待定
        String symbol=request.getParameter("symbol");

            if ("0".equals(category)||"1".equals(category)||"2".equals(category)) {

            }else {
                category=null;
            }




        if (StringUtils.isNotBlank(symbol)) {
            symbol=symbol.toUpperCase();
        }else {
            symbol=null;
        }

        String winLose=request.getParameter("winLose");
        Integer profitResult=null;
        if ("1".equals(winLose)){
            profitResult=1;//查询盈利订单
        }
        if ("-1".equals(winLose)){
            profitResult=-1;//查询盈利订单
        }

        String  uid=request.getParameter("uid");
        Long memberId=null;
        if (StringUtils.isNotBlank(uid)){
            memberId= Long.valueOf(uid);
        }

        String account=request.getParameter("account");
        if (StringUtils.isBlank(account)){
            account=null;
        }

        List<SecondOrders> list = secondContractService.selectPage(pageNo, pageSize, category, symbol, profitResult, memberId, account);
        int count = this.secondContractService.selectCount(pageNo, pageSize, category, symbol, profitResult, memberId, account);

        Page<SecondOrders> page = new Page<>(pageSize, pageNo);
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
