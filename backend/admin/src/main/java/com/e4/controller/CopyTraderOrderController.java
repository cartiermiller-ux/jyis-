package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.e4.entity.ContractOrderEntrust;
import com.e4.service.CopyContractOrderEntrustService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CopyTraderOrderController {
    @Resource
    private CopyContractOrderEntrustService copyContractOrderEntrustService;
    //查询交易员订单
    @RequestMapping("/trader/getOrderList")
    public MessageResult getOrderList(
            int pageNo,
            int pageSize,
            HttpServletRequest request
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        String uidStr = request.getParameter("uid");
        Long uid=0L;
        if (StringUtils.isNoneBlank(uidStr)) {
            uid=Long.valueOf(uidStr);
        }

        String traderIdStr = request.getParameter("traderId");//交易员uid
        Long traderId=0L;
        if (StringUtils.isNoneBlank(traderIdStr)) {
            traderId=Long.valueOf(traderIdStr);
        }

        String traderOrderType="1";//0:普通订单  1：交易员订单   2：其他跟随的订单
        String statusStr=request.getParameter("status");
        Integer status=-1;
        if (StringUtils.isNoneBlank(statusStr)) {
            status=Integer.valueOf(statusStr);
        }


        IPage<ContractOrderEntrust> iPage = copyContractOrderEntrustService.getPositionList(uid, null, pageNo, pageSize,Integer.parseInt(traderOrderType),traderId,status);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage);
        return messageResult;
    }
    //某交易员的跟随订单
    @RequestMapping("/trader/getFollowOrderList")
    public MessageResult getFollowOrderList(
            int pageNo,
            int pageSize,
            HttpServletRequest request
    ) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }

        String copyIdStr = request.getParameter("copyId");//交易员uid
        Long copyId=0L;
        if (StringUtils.isNoneBlank(copyIdStr)) {
            copyId=Long.valueOf(copyIdStr);
        }

        String traderOrderType="2";//0:普通订单  1：交易员订单   2：其他跟随的订单


        IPage<ContractOrderEntrust> iPage = copyContractOrderEntrustService.getPositionList(0L, null, pageNo, pageSize,Integer.parseInt(traderOrderType),copyId,-1);
        MessageResult messageResult = MessageResult.success();
        messageResult.setData(iPage);
        return messageResult;
    }
}
