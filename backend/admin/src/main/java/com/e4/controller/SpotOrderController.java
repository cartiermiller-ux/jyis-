package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.ExchangeOrder;
import com.e4.service.SpotOrderService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("spot")
public class SpotOrderController {
    @Resource
    private SpotOrderService spotOrderService;

    public static boolean isNumeric(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @PostMapping("getOrderPage")
    public MessageResult getOrderPage(
            HttpServletRequest request,
            @RequestParam("pageNo") int pageNo,
            @RequestParam("pageSize")int pageSize
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Long memberId =0L;

        String account=request.getParameter("account");
        if (StringUtils.isBlank(account)) {
            account=null;
        }else {
            if (isNumeric(account)) {
                memberId=Long.parseLong(account);
                account=null;
            }else {
                memberId=0L;
            }
        }

        String symbol=request.getParameter("symbol");
        if (StringUtils.isBlank(symbol)) {
            symbol=null;
        }else {
            symbol=symbol.toUpperCase();
        }
        Integer status=-1;
        String statusStr=request.getParameter("status");
        if (StringUtils.isNotBlank(statusStr)) {
            status=Integer.valueOf(statusStr);
        }



        Integer  direction=-1;
        String directionStr=request.getParameter("direction");
        if (StringUtils.isNotBlank(directionStr)) {
            direction=Integer.valueOf(directionStr);
        }
        Integer type=-1;
        String typeStr =request.getParameter("type");//0：市价 1：限价 2：计划委托
        if (StringUtils.isNotBlank(typeStr)) {
            type=Integer.valueOf(typeStr);
        }


        IPage<ContractOrderEntrust> page = new Page<>(pageNo, pageSize);
        IPage<ExchangeOrder>  iPage=spotOrderService.selectSpotOrderPage(page,memberId,symbol,direction,type,status,account);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage);
        return messageResult;
    }

    //取消委托
    @PostMapping("cancel")
    public MessageResult cancelOrder(String orderId) {
        ExchangeOrder order = spotOrderService.findOne(orderId);
        if (order.getStatus() != 0) {
            return MessageResult.error(500, "order not in trading");
        }
        this.spotOrderService.cancelOrder(order);
        return MessageResult.success();
    }
}
