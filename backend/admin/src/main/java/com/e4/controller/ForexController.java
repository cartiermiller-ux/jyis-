package com.e4.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Forex;
import com.e4.service.AdminForexService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/forex")
public class ForexController {
    @Resource
    private AdminForexService adminForexService;

    @PostMapping("/update")
    public MessageResult update(@RequestBody Forex forex){

        int result=this.adminForexService.update(forex);
        if (result>0) {
            MessageResult messageResult = MessageResult.success();
            return messageResult;
        }else {
            MessageResult messageResult = MessageResult.error("更新失败");
            return messageResult;
        }
    }

    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize,
                                    @RequestParam("code") String code
    ){
        List<Forex> list = adminForexService.selectPage(pageNo,pageSize,  code);
        int count = this.adminForexService.selectCount(code);

        Page<Forex> page = new Page<>(pageSize, pageNo);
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
