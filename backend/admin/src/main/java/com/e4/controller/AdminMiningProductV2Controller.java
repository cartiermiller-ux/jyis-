package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.LockMining;
import com.e4.service.LockMiningService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
//挖矿产品
@RestController
@RequestMapping("/dAdminMiningProductV2")
@Slf4j
public class AdminMiningProductV2Controller {
    @Resource
    private LockMiningService lockMiningService;

    //保存质押挖矿产品
    @PostMapping("savePledgeMiningProduct")
    @ResponseBody
    public MessageResult savePledgeMiningProduct(@RequestBody LockMining config, HttpServletRequest request)
    {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }

        Long uid=StpUtil.getLoginIdAsLong();
        if (config.getId()!=null&&config.getId()>0){
            config.setUpdateBy(uid.intValue());
            config.setUpdateDate(new Date());
        }else {
            config.setCreateBy(uid.intValue());
            log.info("20250303.保存期权配置==>" + config.getDay());
            config.setCreateDate(new Date());
        }
        lockMiningService.updateProduct(config);
        MessageResult messageResult=MessageResult.success();
        return messageResult;
    }


    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                              @RequestParam("pageSize") int pageSize,
                              HttpServletRequest request
    ){
        String title=request.getParameter("title");
        if(StringUtils.isBlank(title)){
            title=null;
        }
        List<LockMining> list = lockMiningService.selectProductPage(pageNo,pageSize,  title);
        int count = this.lockMiningService.selectProductCount(title);

        Page<LockMining> page = new Page<>(pageSize, pageNo);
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
