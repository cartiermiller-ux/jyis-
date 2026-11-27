package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Admin;
import com.e4.entity.AdminLoginLog;
import com.e4.service.AdminLoginLogService;
import com.e4.service.AdminService;
import com.e4.utils.GoogleAuthenticatorUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/")
public class AdminController  extends BaseController{
    @Resource
    private AdminService adminService;

    @Resource
    private AdminLoginLogService adminLoginLogService;
    @Resource
    private RedisTemplate redisTemplate;


    @PostMapping("/doLogin")
    public MessageResult login(HttpServletRequest request) {
        String ADMIN_LOGIN = "ADMIN_LOGIN";
        ValueOperations valueOperations = redisTemplate.opsForValue();
        Object bondvalue =valueOperations.get("CAPTCHA_" + ADMIN_LOGIN );
        String captcha= request(request, "captcha");

        log.info("从redis获取的验证码：" + bondvalue);

        //if (!CaptchaUtil.validate(session, ADMIN_LOGIN, captcha)) {
        if (!bondvalue.equals(captcha)) {
            return error("验证码不正确");
        }

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Admin admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(password);

        JSONObject ret = new JSONObject();
        Admin loginUser = adminService.login(admin);
        if (loginUser == null) {
            return MessageResult.error(3000, "用户名或密码错误");
        }else{
            String googleCode=request.getParameter("googleCode");
            String googleKey=admin.getGoogleKey();
            if (StringUtils.isNotBlank(googleKey)){
                GoogleAuthenticatorUtil ga = new GoogleAuthenticatorUtil();
                long t = System.currentTimeMillis();

                boolean r = ga.check_code(googleKey,Long.valueOf(googleCode), t);
                if (!r){
                    return MessageResult.error(500, "Google验证码错误");
                }
            }
        }

        StpUtil.login(loginUser.getId());
        ret.put(StpUtil.getTokenName(), StpUtil.getTokenValue());

        AdminLoginLog log = new AdminLoginLog();
        log.setCreateDate(new Date());
        log.setUid(loginUser.getId());
        try {
            String ip = request.getHeader("X-Real-IP");
            if (StringUtils.isNotBlank(ip)) {
                log.setIp(ip);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        adminLoginLogService.insert(log);


        MessageResult messageResult = MessageResult.success();
        messageResult.setData(ret);
        return messageResult;
    }

    @PostMapping("/logout")
    public MessageResult logout(HttpServletRequest request) {
        MessageResult messageResult = MessageResult.success();
        if (StpUtil.isLogin()){
            StpUtil.logout();
            messageResult.setData("logoutSuccess");
        }else {
            messageResult.setData("logoutSuccess");
        }
        return messageResult;
    }
    protected String request(HttpServletRequest request, String name) {
        return StringUtils.trimToEmpty(request.getParameter(name));
    }

    @PostMapping("/page")
    public MessageResult page(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize
    ){
        List<Admin> list = adminService.selectPage(pageNo,pageSize);
        int count = this.adminService.selectCount();

        Page<Admin> page = new Page<>(pageSize, pageNo);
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
