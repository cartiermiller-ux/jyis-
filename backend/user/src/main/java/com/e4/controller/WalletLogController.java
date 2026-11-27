package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.ContractOrderEntrust;
import com.e4.entity.WalletLog;
import com.e4.service.WalletLogService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/walletLog")
public class WalletLogController {
    @Resource
    private WalletLogService walletLogService;



    @RequestMapping("page")
    public MessageResult page(@RequestParam(value = "pageNo", defaultValue = "1") Integer pageNo,
                              @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
                              HttpServletRequest request) {
        if (StpUtil.isLogin()) {
            Long userId = StpUtil.getLoginIdAsLong();
            String catid=request.getParameter("catid");
            Integer catId=Integer.valueOf(catid);
            if (StringUtils.isNotBlank(catid)) {

            }
            List<WalletLog> list = walletLogService.selectPage(pageNo, pageSize,catId,userId);



            int count = this.walletLogService.selectCount(catId,userId);

            Page<WalletLog> page = new Page<>(pageSize, pageNo);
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
        }else {
            MessageResult messageResult=MessageResult.error(4000,"Not Login");
            return messageResult;
        }

    }


    @GetMapping("/list")
    public MessageResult findAll(HttpServletRequest request){
        if (StpUtil.isLogin()) {
            Long uid = StpUtil.getLoginIdAsLong();
            String businessType= request.getParameter("businessType");
            List<WalletLog> list = this.walletLogService.findAll(uid,businessType);
            MessageResult messageResult=MessageResult.success();
            messageResult.setData(list);
            return messageResult;
        }else {
            MessageResult messageResult=MessageResult.error(4000,"Not Login");
            return messageResult;
        }

    }
}
