package com.e4.config;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.filter.SaServletFilter;
import cn.dev33.satoken.router.SaHttpMethod;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import com.e4.entity.Admin;
import com.e4.entity.AdminAccessLog;
import com.e4.service.AdminAccessLogService;
import com.e4.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDateTime;

@Configuration
public class SaTokenConfigure implements WebMvcConfigurer {
    @Resource
    private AdminService adminService;

    @Resource
    private AdminAccessLogService adminAccessLogService;

    public String  getCN(String path){
         if ("/system/op-log/page-query".equals(path)){
             return "分页查找操作日志";
         }
        if ("/member/memberPage".equals(path)){
            return "分页查找会员列表";
        }
        if ("/member/addUSD".equals(path)){
            return "给客户上下分";
        }

         return "";
    }

    /**
     * 注册 [Sa-Token 全局过滤器]
     */
    @Bean
    public SaServletFilter getSaServletFilter() {
        return new SaServletFilter()

                // 指定 [拦截路由] 与 [放行路由]
                .addInclude("/**")
                .addExclude("/doLogin")

                // 认证函数: 每次请求执行
                .setAuth(obj -> {
                    SaManager.getLog().debug("----- 后台请求path={}  提交token={}", SaHolder.getRequest().getRequestPath(), StpUtil.getTokenValue());
                    String ip= SaHolder.getRequest().getHeader("X-Real-IP");
                    String path= SaHolder.getRequest().getRequestPath();
                    String cn= getCN(path);

                    if(StpUtil.isLogin()) {
                        Long uid = StpUtil.getLoginIdAsLong();
                        Admin admin= adminService.getById(uid);
                        String method = SaHolder.getRequest().getMethod();

                        AdminAccessLog log = new AdminAccessLog();
                        log.setAccessIp(ip);
                        log.setOperation(cn);
                        log.setAccessTime(LocalDateTime.now());
                        log.setUri(path);
                        log.setAccessMethod(method);

                        adminAccessLogService.save(log);
                    }

                })

                // 异常处理函数：每次认证函数发生异常时执行此函数
                .setError(e -> {
                    return SaResult.error(e.getMessage());
                })

                // 前置函数：在每次认证函数之前执行
                .setBeforeAuth(obj -> {
                    SaHolder.getResponse()

                            // ---------- 设置跨域响应头 ----------
                            // 允许指定域访问跨域资源
                            .setHeader("Access-Control-Allow-Origin", "*")
                            // 允许所有请求方式
                            .setHeader("Access-Control-Allow-Methods", "*")
                            // 允许的header参数
                            .setHeader("Access-Control-Allow-Headers", "*")
                            // 有效时间
                            .setHeader("Access-Control-Max-Age", "3600")
                    ;

                    // 如果是预检请求，则立即返回到前端
                    SaRouter.match(SaHttpMethod.OPTIONS)
                            .free(r -> System.out.println("--------OPTIONS预检请求，不做处理"))
                            .back();
                })
                ;
    }

}
