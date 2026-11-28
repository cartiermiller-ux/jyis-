package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.Position;
import com.e4.service.AdminPositionService;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 外汇订单「单控」：按会员下单的某一笔外汇订单，在指定时长内控制目标价/点数/收益率，
 * 并可选把该货币对的行情走势按控制方向推送（拉高/拉低）。
 *
 * 控制配置写入 Redis（key: forexOrderControl:{positionId}），
 * user 服务在订单列表/平仓时读取生效。
 */
@Slf4j
@RestController
@RequestMapping("/position")
public class ForexOrderControlController {

    @Resource
    private AdminPositionService adminPositionService;
    @Resource
    private RedisTemplate redisTemplate;

    private static final String KEY_PREFIX = "forexOrderControl:";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    @PostMapping("/control")
    public MessageResult control(@RequestParam("positionId") Long positionId,
                                 @RequestParam(value = "targetPrice", required = false) Double targetPrice,
                                 @RequestParam(value = "points", required = false) Double points,
                                 @RequestParam(value = "pipMode", defaultValue = "0") Integer pipMode,
                                 @RequestParam(value = "targetRate", required = false) Double targetRate,
                                 @RequestParam(value = "durationMinutes", defaultValue = "10") Integer durationMinutes,
                                 @RequestParam(value = "trend", defaultValue = "auto") String trend,
                                 @RequestParam(value = "pushMarket", defaultValue = "1") Integer pushMarket,
                                 @RequestParam(value = "remark", required = false) String remark) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        try {
            Position pos = adminPositionService.getById(positionId);
            if (pos == null) {
                return MessageResult.error(500, "订单不存在");
            }
            if (pos.getStatus() == null || pos.getStatus() != 1) {
                return MessageResult.error(500, "该订单不是持仓状态");
            }
            if (durationMinutes == null || durationMinutes < 1 || durationMinutes > 1440) {
                return MessageResult.error(500, "控制时长需在 1~1440 分钟");
            }
            if (targetPrice == null && targetRate == null && (points == null || points == 0)) {
                return MessageResult.error(500, "请填写目标价、点数或目标收益率");
            }
            double open = pos.getOpenPrice() == null ? 0 : pos.getOpenPrice().doubleValue();
            if (open <= 0) {
                return MessageResult.error(500, "订单开仓价异常");
            }
            double leverage = pos.getLeverage() == null || pos.getLeverage() <= 0 ? 100 : pos.getLeverage();
            // 外汇订单方向：0=买入(多)，其他=卖出(空)
            double dirFactor = (pos.getDirection() != null && pos.getDirection() == 0) ? 1 : -1;

            double targetP;
            double tr;
            Double pipValue = null;
            if (points != null && points != 0) {
                if (pipMode != null && pipMode == 1) {
                    // 标准点(pip)：按品种报价小数位自动换算，1 pip = 10^-(digits-1)
                    int digits = pos.getDigits() == null ? 5 : pos.getDigits();
                    pipValue = Math.pow(10, -(digits - 1));
                    targetP = open + points * pipValue;
                } else {
                    // 价格点：正数=拉高N个价格点，负数=拉低N个价格点
                    targetP = open + points;
                }
                tr = (targetP - open) / open * dirFactor * leverage * 100;
            } else if (targetPrice != null) {
                targetP = targetPrice;
                tr = (targetP - open) / open * dirFactor * leverage * 100;
            } else {
                if (Math.abs(targetRate) > 1000) {
                    return MessageResult.error(500, "收益率需在 -1000 ~ 1000 之间");
                }
                tr = targetRate;
                targetP = open * (1 + (targetRate / 100.0 / leverage) * dirFactor);
            }
            if (targetP <= 0) {
                return MessageResult.error(500, "目标价/点数不正确");
            }
            String trd = (trend == null || trend.isEmpty()) ? "auto" : trend;
            String symbol = pos.getSymbol();
            double currentPrice = getMarketPrice(symbol, open);
            if ("auto".equals(trd)) {
                trd = targetP >= currentPrice ? "up" : "down";
            }
            long now = System.currentTimeMillis();
            long endMs = now + durationMinutes.longValue() * 60_000L;

            JSONObject cfg = new JSONObject();
            cfg.put("positionId", positionId);
            cfg.put("memberId", pos.getMemberId());
            cfg.put("login", pos.getLogin());
            cfg.put("symbol", symbol);
            cfg.put("direction", pos.getDirection());
            cfg.put("openPrice", pos.getOpenPrice());
            cfg.put("leverage", pos.getLeverage());
            cfg.put("volume", pos.getVolume());
            cfg.put("principalAmount", pos.getPrincipalAmount());
            cfg.put("targetPrice", targetP);
            cfg.put("points", points);
            cfg.put("pipMode", pipMode);
            cfg.put("pipValue", pipValue);
            cfg.put("targetRate", tr);
            cfg.put("durationMinutes", durationMinutes);
            cfg.put("trend", trd);
            cfg.put("startMs", now);
            cfg.put("endMs", endMs);
            cfg.put("startPrice", currentPrice);
            cfg.put("remark", remark == null ? "" : remark);
            cfg.put("pushMarket", pushMarket != null && pushMarket == 1 ? 1 : 0);
            cfg.put("createTime", new java.util.Date(now).toString());
            redisTemplate.opsForValue().set(KEY_PREFIX + positionId, cfg.toJSONString());

            int marketResult = 0;
            if (pushMarket != null && pushMarket == 1) {
                marketResult = pushMarketScenario(symbol, currentPrice, targetP, durationMinutes, trd);
            }
            JSONObject ret = JSONObject.parseObject(cfg.toJSONString());
            ret.put("marketScenario", marketResult);
            log.info("[forex-control] position={} member={} open={} targetPrice={} points={} pipMode={} pipValue={} targetRate={} duration={}min trend={} push={}",
                    positionId, pos.getMemberId(), open, targetP, points, pipMode, pipValue, tr, durationMinutes, trd, marketResult);
            MessageResult mr = MessageResult.success();
            mr.setData(ret);
            return mr;
        } catch (Exception e) {
            log.warn("[forex-control] control failed: {}", e.getMessage());
            return MessageResult.error(500, "设置失败:" + e.getMessage());
        }
    }

    @PostMapping("/control-info")
    public MessageResult info(@RequestParam("positionId") Long positionId) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Object o = redisTemplate.opsForValue().get(KEY_PREFIX + positionId);
        MessageResult mr = MessageResult.success();
        if (o == null) {
            mr.setData(null);
            return mr;
        }
        JSONObject cfg = JSONObject.parseObject(o.toString());
        long end = cfg.getLongValue("endMs");
        cfg.put("active", end > System.currentTimeMillis());
        cfg.put("remainSeconds", Math.max(0, (end - System.currentTimeMillis()) / 1000));
        mr.setData(cfg);
        return mr;
    }

    @PostMapping("/control-cancel")
    public MessageResult cancel(@RequestParam("positionId") Long positionId) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        redisTemplate.delete(KEY_PREFIX + positionId);
        MessageResult mr = MessageResult.success();
        mr.setData("cancelled");
        return mr;
    }

    private double getMarketPrice(String symbol, double fallback) {
        try {
            String url = "http://127.0.0.1:6004/market/market/forex/getPrice2?code=" + symbol;
            String resp = HttpClientUtil.get(url);
            JSONObject jo = JSONObject.parseObject(resp);
            JSONObject data = jo == null ? null : jo.getJSONObject("data");
            if (data != null && data.getString("close") != null) {
                return Double.parseDouble(data.getString("close"));
            }
        } catch (Exception e) {
            log.warn("[forex-control] get price failed: {}", e.getMessage());
        }
        return fallback;
    }

    /** 把该货币对的行情按控制方向推送：拉高/拉低，持续 durationMinutes 分钟 */
    private int pushMarketScenario(String symbol, double startPrice, double targetPrice, int durationMinutes, String trend) {
        try {
            LocalDateTime nowLdt = LocalDateTime.now();
            LocalDateTime endLdt = nowLdt.plusMinutes(durationMinutes);
            String fromDate = nowLdt.format(DATE_FMT);
            String fromTime = nowLdt.format(TIME_FMT);
            String toDate = endLdt.format(DATE_FMT);
            String toTime = endLdt.format(TIME_FMT);
            double minPrice = Math.min(startPrice, targetPrice);
            double maxPrice = Math.max(startPrice, targetPrice);
            String interfaceName = "up".equals(trend) ? "saveKline" : "saveDownKline";
            String url = "http://127.0.0.1:6004/market/binance/kline/" + interfaceName
                    + "?fromDate=" + fromDate + "&fromTime=" + fromTime
                    + "&toDate=" + toDate + "&toTime=" + toTime
                    + "&minPrice=" + minPrice + "&maxPrice=" + maxPrice
                    + "&symbol=" + symbol;
            HttpClientUtil.get(url);
            log.info("[forex-control] market scenario {} {} -> {} ({} ~ {} min)", symbol, startPrice, targetPrice, fromTime, toTime);
            return 1;
        } catch (Exception e) {
            log.warn("[forex-control] pushMarket failed: {}", e.getMessage());
            return -1;
        }
    }
}
