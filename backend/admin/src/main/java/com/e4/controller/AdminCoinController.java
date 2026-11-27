package com.e4.controller;

import cn.dev33.satoken.spring.SaTokenContextRegister;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Currencys;
import com.e4.entity.WalletLog;
import com.e4.service.AdminCurrencyService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/coin")
public class AdminCoinController {

    private SaTokenContextRegister saTokenContextRegister;

    @PostMapping("update")
    public MessageResult update(
            HttpServletRequest request
            ) {

        String idStr = request.getParameter("id");
        Long id=0L;
        Currencys coin=null;
        if (StringUtils.isNotBlank(idStr)&&!"0".equals(idStr)) {
            id = Long.parseLong(idStr);
            coin= this.adminCurrencyService.getById(id);
        }else{
            coin=new Currencys();
        }


        String name=request.getParameter("name");
        name=name.toUpperCase();
        coin.setName(name);
        String sort= request.getParameter("sort");
        coin.setSort(Integer.parseInt(sort));

        String status=request.getParameter("status");
        coin.setIsDisplay(Integer.parseInt(status));

        String information=request.getParameter("information");
        if (StringUtils.isNotBlank(information)) {

        }
        String canWithdraw=request.getParameter("canWithdraw");
        coin.setCanWithdraw(Integer.parseInt(canWithdraw));

        String canRecharge=request.getParameter("canRecharge");
        coin.setCanRecharge(Integer.parseInt(canRecharge));




        log.info("id==>"+id);
        if (id>0){
            this.adminCurrencyService.updateById(coin);
        }else {
            Currencys one = adminCurrencyService.findByName(name);
            if (one!=null){
                return MessageResult.error("该币种已经存在");
            }
            this.adminCurrencyService.save(coin);
        }
        return MessageResult.success();
    }


    @Resource
    private AdminCurrencyService adminCurrencyService;
    @PostMapping("/page")
    public MessageResult memberPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize, HttpServletRequest request
    ){
        String _id=request.getParameter("id");
        Long id=0L;
        if (StringUtils.isNotBlank(_id)){
            id=Long.parseLong(_id);
        }
        String name=request.getParameter("name");
        if (StringUtils.isBlank(name)){
            name=null;
        }
        List<Currencys> list = adminCurrencyService.selectPage(pageNo,pageSize,  name,id);
        int count = this.adminCurrencyService.selectCount(name,id);

        Page<Currencys> page = new Page<>(pageSize, pageNo);
        page.setSize(pageSize);
        page.setCurrent(pageNo);
        page.setTotal(count);
        //计算分页总页数
        page.setPages(count %10 == 0 ? count/10 :count/10+1);
        page.setRecords(list);
        //return ResultVoUtil.success(page);

        //List<Member> memberList= adminMemberService.selectPage(pageNo,pageSize,email);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(page);
        return messageResult;
    }
}
