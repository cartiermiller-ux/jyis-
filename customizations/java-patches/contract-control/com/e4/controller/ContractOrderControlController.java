package com.e4.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSONObject;
import com.e4.dao.ContractOrderEntrustMapper;
import com.e4.entity.ContractOrderEntrust;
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
 * 永续合约（U本位）订单「单控」：对会员已下的某一笔合约订单，
 * 设置目标价/目标收益率、持续时长与走势，可选择同时驱动该币种行情走势。
 *
 * 控制配置写入 Redis（key: contractOrderControl:{orderId}），
 * admin 合约订单列表读取显示；行情驱动通过 market 的教学模拟接口完成。
 */
@Slf4j
@RestController
@RequestMapping("/swapOrder")
public class ContractOrderControlController {

    @Resource
    private ContractOrderEntrustMapper contractOrderEntrustMapper;
    @Resource
    private RedisTemplate redisTemplate;

    private static final String KEY_PREFIX = "contractOrderControl:";
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    @PostMapping("/control")
    public MessageResult control(@RequestParam("orderId") Long orderId,
                                 @RequestParam(value = "targetPrice", required = false) Double targetPrice,
                                 @RequestParam(value = "points", required = false) Double points,
                                 @RequestParam(value = "targetRate", required = false) Double targetRate,
                                 @RequestParam(value = "durationMinutes", defaultValue = "10") Integer durationMinutes,
                                 @RequestParam(value = "trend", defaultValue = "auto") String trend,
                                 @RequestParam(value = "pushMarket", defaultValue = "1") Integer pushMarket,
                                 @RequestParam(value = "remark", required = false) String remark) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        try {
            ContractOrderEntrust order = contractOrderEntrustMapper.selectById(orderId);
            if (order == null) {
                return MessageResult.error(500, "合约订单不存在");
            }
            if (order.getStatus() == null || order.getStatus() != 3) {
                return MessageResult.error(500, "该订单不是持仓状态（仅持仓中订单可单控）");
            }
            if (targetPrice == null && targetRate == null && (points == null || points == 0)) {
                return MessageResult.error(500, "请填写目标价、目标收益率或点数");
            }
            if (durationMinutes == null || durationMinutes < 1 || durationMinutes > 1440) {
                return MessageResult.error(500, "控制时长需在 1~1440 分钟");
            }
            double open = order.getOpenPrice() == null ? 0 : order.getOpenPrice().doubleValue();
            if (open <= 0) {
                return MessageResult.error(500, "订单开仓价异常");
            }
            int direction = order.getDirection() == null ? 0 : order.getDirection();
            double leverage = order.getLeverage() == null || order.getLeverage() <= 0 ? 100 : order.getLeverage();
            double tp;
            String pointsTrend = null;
            if (points != null && points != 0) {
                // 点数：正数=拉高N点，负数=拉低N点
                tp = open + points;
                pointsTrend = points > 0 ? "up" : "down";
            } else if (targetPrice != null) {
                tp = targetPrice;
            } else {
                double pct = targetRate / 100.0 / leverage;
                tp = direction == 0 ? open * (1 + pct) : open * (1 - pct);
            }
            if (tp <= 0) {
                return MessageResult.error(500, "目标价不正确");
            }
            double tr = targetRate != null ? targetRate
                    : (direction == 0 ? (tp / open - 1) * leverage * 100 : (open - tp) / open * leverage * 100);

            String coinSymbol = order.getCoinSymbol() == null ? order.getSymbol() : order.getCoinSymbol();
            String coin = coinSymbol == null ? "" : coinSymbol.toLowerCase();
            double currentPrice = getMarketPrice(coin, open);
            String trd = (trend == null || trend.isEmpty()) ? "auto" : trend;
            if (!"auto".equals(trd)) {
                // 手动走势优先：但如果填了点数，则点数方向优先（避免配置矛盾）
                if (pointsTrend != null) {
                    trd = pointsTrend;
                }
            } else {
                if (pointsTrend != null) {
                    trd = pointsTrend;
                } else {
                    trd = tp >= currentPrice ? "up" : "down";
                }
            }
            long now = System.currentTimeMillis();
            long endMs = now + durationMinutes.longValue() * 60_000L;

            JSONObject cfg = new JSONObject();
            cfg.put("orderId", orderId);
            cfg.put("memberId", order.getMemberId());
            cfg.put("account", order.getAccount());
            cfg.put("symbol", coinSymbol);
            cfg.put("direction", direction);
            cfg.put("leverage", leverage);
            cfg.put("volume", order.getVolume());
            cfg.put("principalAmount", order.getPrincipalAmount());
            cfg.put("openPrice", open);
            cfg.put("targetPrice", tp);
            cfg.put("points", points);
            cfg.put("targetRate", tr);
            cfg.put("durationMinutes", durationMinutes);
            cfg.put("trend", trd);
            cfg.put("startMs", now);
            cfg.put("endMs", endMs);
            cfg.put("startPrice", currentPrice);
            cfg.put("pushMarket", pushMarket != null && pushMarket == 1 ? 1 : 0);
            cfg.put("remark", remark == null ? "" : remark);
            cfg.put("createTime", new java.util.Date(now).toString());
            redisTemplate.opsForValue().set(KEY_PREFIX + orderId, cfg.toJSONString());

            int marketResult = 0;
            if (pushMarket != null && pushMarket == 1) {
                marketResult = pushMarketScenario(coinSymbol, currentPrice, tp, durationMinutes, trd);
            }
            JSONObject ret = JSONObject.parseObject(cfg.toJSONString());
            ret.put("marketScenario", marketResult);
            log.info("[contract-control] order={} member={} open={} targetPrice={} points={} targetRate={} duration={}min trend={} push={}",
                    orderId, order.getMemberId(), open, tp, points, tr, durationMinutes, trd, marketResult);
            MessageResult mr = MessageResult.success();
            mr.setData(ret);
            return mr;
        } catch (Exception e) {
            log.warn("[contract-control] control failed: {}", e.getMessage());
            return MessageResult.error(500, "设置失败:" + e.getMessage());
        }
    }

    @PostMapping("/control-info")
    public MessageResult info(@RequestParam("orderId") Long orderId) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        Object o = redisTemplate.opsForValue().get(KEY_PREFIX + orderId);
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
    public MessageResult cancel(@RequestParam("orderId") Long orderId) {
        if (!StpUtil.isLogin()) {
            return MessageResult.error(4000, "Not Login");
        }
        redisTemplate.delete(KEY_PREFIX + orderId);
        MessageResult mr = MessageResult.success();
        mr.setData("cancelled");
        return mr;
    }

    private double getMarketPrice(String coin, double fallback) {
        try {
            String url = "http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=" + coin;
            String resp = HttpClientUtil.get(url);
            JSONObject jo = JSONObject.parseObject(resp);
            JSONObject data = jo == null ? null : jo.getJSONObject("data");
            if (data != null && data.get("close") != null) {
                return data.getBigDecimal("close").doubleValue();
            }
        } catch (Exception e) {
            log.warn("[contract-control] get price failed: {}", e.getMessage());
        }
        return fallback;
    }

    private int pushMarketScenario(String coinSymbol, double startPrice, double targetPrice, int durationMinutes, String trend) {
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
                    + "&symbol=" + coinSymbol;
            HttpClientUtil.get(url);
            log.info("[contract-control] market scenario {} {} -> {} ({} ~ {} min)", coinSymbol, startPrice, targetPrice, fromTime, toTime);
            return 1;
        } catch (Exception e) {
            log.warn("[contract-control] pushMarket failed: {}", e.getMessage());
            return -1;
        }
    }
}
