package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.constant.WalletLogEnum;
import com.e4.entity.CopyTrader;
import com.e4.entity.MemberWalletFund;
import com.e4.entity.WalletLog;
import com.e4.service.AdminCopyTraderService;
import com.e4.service.AdminMemberService;
import com.e4.service.AdminMemberWalletFundService;
import com.e4.service.WalletLogService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class CopyTraderController {
    @Resource
    private AdminMemberService adminMemberService;

    @PostMapping("/copyTrader/update")
    public MessageResult update(@RequestBody Map<String,Object> map) {
        Long id = Long.parseLong(map.get("id").toString());
        CopyTrader copyTrader = this.copyTraderService.getById(id);
        Object nickname = map.get("nickname");
        if (nickname!=null) {
            copyTrader.setNickname(nickname.toString());
        }

        Object avatar = map.get("avatar");
        if (avatar!=null) {
            copyTrader.setAvatar(avatar.toString());
        }

        this.copyTraderService.updateById(copyTrader);
        return MessageResult.success();


    }


    @PostMapping("/copyTrader/audit")
    public MessageResult audit(@RequestParam("status") Integer status, @RequestParam("id") Long id, HttpServletRequest request) {
        CopyTrader copyTrader = this.copyTraderService.getById(id);
        Long userId = copyTrader.getUid();
        Integer traderCategory = copyTrader.getTraderCategory();//0：合约跟单   1：外汇股票等衍生品跟单
        if (status == 1) {//通过
            copyTrader.setStatus(1);
            copyTrader.setJoinTime(new Date().getTime());//加入时间
            copyTrader.setJoinDate(new Date());
            copyTraderService.updateById(copyTrader);
            //2.更新用户表的状态
            if (traderCategory == 0) {
                adminMemberService.setFututeTrader(userId);
            } else if (traderCategory == 1) {
                adminMemberService.setForexTrader(userId);
            }

        }
        if (status == -1) {//拒绝
            copyTrader.setStatus(-1);
            copyTrader.setJoinTime(new Date().getTime());//拒绝时间
            copyTraderService.updateById(copyTrader);
            BigDecimal pledge = copyTrader.getPledge();
            //2.500押金退回
            MemberWalletFund memberWalletFund = this.adminMemberWalletFundService.getMemberWalletFund(userId, "USDT");
            BigDecimal beforeVal = memberWalletFund.getBalance();
            adminMemberWalletFundService.increaseBalance(memberWalletFund.getId(), pledge);//退回押金

            BigDecimal afterVal = beforeVal.add(pledge);
            //3.日志
            WalletLog log = new WalletLog();
            log.setCreateTime(new Date());
            log.setUserId(userId);
            log.setBusinessType(WalletLogEnum.Return_Deposit);
            log.setChangeVal(pledge + "");

            log.setBeforeBalance(beforeVal + "");
            log.setAfterBalance(afterVal + "");


            walletLogService.save(log);


        }
        return MessageResult.success();

    }

    @Resource
    private AdminCopyTraderService copyTraderService;

    @Resource
    private AdminMemberWalletFundService adminMemberWalletFundService;

    @Resource
    private WalletLogService walletLogService;

    @PostMapping("/copyTrader/block")
    public MessageResult block(@RequestParam("id") Long id, HttpServletRequest request) {
        CopyTrader copyTrader = this.copyTraderService.getById(id);


        copyTrader.setStatus(7);
        copyTrader.setBlockDate(new Date());//加入时间
        copyTraderService.updateById(copyTrader);


        return MessageResult.success();

    }

    @GetMapping("/copyTrader/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              HttpServletRequest request) {
        Map<String, Object> params = new HashMap<>();
        String status = request.getParameter("status");
        int iStatus = 0;
        if (status.equals("1")) {
            iStatus = 1;
        }
        params.put("pageNo", pageNo);
        params.put("pageSize", pageSize);
        String trader_category = request.getParameter("traderCategory");
        if (StringUtils.isBlank(trader_category)) {
            trader_category = null;//0：合约跟单   1：外汇股票等衍生品跟单
        }
        String account = request.getParameter("account");
        if (StringUtils.isBlank(account)) {
            account = null;
        }

        List<CopyTrader> list = copyTraderService.selectPageFn(trader_category, iStatus, pageNo, pageSize, account);
        if (list != null && list.size() > 0) {
            for (CopyTrader copyTrader : list) {
                Long id = copyTrader.getId();
                Long count = this.copyTraderService.getFollowersCount(id);
                copyTrader.setFollowerCount(count);

            }
        }


        int count = this.copyTraderService.selectCountFn(trader_category, iStatus, account);

        Page<CopyTrader> page = new Page<>(pageSize, pageNo);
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
