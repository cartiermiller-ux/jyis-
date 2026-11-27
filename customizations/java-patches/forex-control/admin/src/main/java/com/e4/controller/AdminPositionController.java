package com.e4.controller;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.e4.entity.Position;
import com.e4.service.AdminPositionService;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@RestController
@RequestMapping("/position")
public class AdminPositionController {
    @Resource
    private AdminPositionService adminPositionService;

    @Resource
    private RedisTemplate redisTemplate;

    @PostMapping("/page")
    public MessageResult positionPage(@RequestParam("pageNo") int pageNo,
                                    @RequestParam("pageSize") int pageSize,
                                    @RequestParam("login") String login,
                                      HttpServletRequest request
    ){
        String winLose=request.getParameter("winLose");
        List<Position> list = adminPositionService.selectPage(pageNo,pageSize,  login,winLose);
        // [外汇单控] 把 Redis 中的单控信息附加到订单上，便于后台显示
        try {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            long nowMs = System.currentTimeMillis();
            if (list != null) {
                for (Position position : list) {
                    Object obj = valueOperations.get("forexOrderControl:" + position.getId());
                    if (obj == null) {
                        continue;
                    }
                    JSONObject cfg = JSONObject.parseObject(obj.toString());
                    long endMs = cfg.getLongValue("endMs");
                    boolean active = endMs > nowMs;
                    position.setControlEndMs(endMs);
                    position.setControlTargetRate(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")).setScale(2, RoundingMode.HALF_UP));
                    position.setControlTrend("up".equals(cfg.getString("trend")) ? "拉高" : "拉低");
                    position.setControlStatus(active ? "控制中" : "已到期");
                    if (active && position.getPrincipalAmount() != null) {
                        BigDecimal pnl = position.getPrincipalAmount()
                                .multiply(BigDecimal.valueOf(cfg.getDoubleValue("targetRate")))
                                .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
                        position.setProfitAndLoss(pnl);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int count = this.adminPositionService.selectCount(login,winLose);
        Page<Position> page = new Page<>(pageSize, pageNo);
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
