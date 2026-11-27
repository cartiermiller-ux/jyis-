# -*- coding: utf-8 -*-
"""给永续合约单控补充「点数」参数：正=拉高N点，负=拉低N点"""
import io, os, sys

p = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\contract-control\com\e4\controller\ContractOrderControlController.java"
t = io.open(p, encoding="utf-8").read()

# 1) add points parameter
old_sig = '''                                 @RequestParam(value = "targetPrice", required = false) Double targetPrice,
                                 @RequestParam(value = "targetRate", required = false) Double targetRate,'''
new_sig = '''                                 @RequestParam(value = "targetPrice", required = false) Double targetPrice,
                                 @RequestParam(value = "points", required = false) Double points,
                                 @RequestParam(value = "targetRate", required = false) Double targetRate,'''
if old_sig not in t:
    sys.exit("signature anchor missing")
t = t.replace(old_sig, new_sig, 1)

# 2) validation
old_val = '''            if (targetPrice == null && targetRate == null) {
                return MessageResult.error(500, "请填写目标价或目标收益率");
            }'''
new_val = '''            if (targetPrice == null && targetRate == null && (points == null || points == 0)) {
                return MessageResult.error(500, "请填写目标价、目标收益率或点数");
            }'''
if old_val not in t:
    sys.exit("validation anchor missing")
t = t.replace(old_val, new_val, 1)

# 3) target price computation
old_calc = '''            double tp;
            if (targetPrice != null) {
                tp = targetPrice;
            } else {
                double pct = targetRate / 100.0 / leverage;
                tp = direction == 0 ? open * (1 + pct) : open * (1 - pct);
            }'''
new_calc = '''            double tp;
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
            }'''
if old_calc not in t:
    sys.exit("calc anchor missing")
t = t.replace(old_calc, new_calc, 1)

# 4) trend selection respects points
old_trd = '''            String trd = (trend == null || trend.isEmpty()) ? "auto" : trend;
            if ("auto".equals(trd)) {
                trd = tp >= currentPrice ? "up" : "down";
            }'''
new_trd = '''            String trd = (trend == null || trend.isEmpty()) ? "auto" : trend;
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
            }'''
if old_trd not in t:
    sys.exit("trend anchor missing")
t = t.replace(old_trd, new_trd, 1)

# 5) add points to cfg
old_cfg = '''            cfg.put("targetPrice", tp);'''
new_cfg = '''            cfg.put("targetPrice", tp);
            cfg.put("points", points);'''
if old_cfg not in t:
    sys.exit("cfg anchor missing")
t = t.replace(old_cfg, new_cfg, 1)

# 6) log include points
t = t.replace('log.info("[contract-control] order={} member={} open={} targetPrice={} targetRate={} duration={}min trend={} push={}",\n                    orderId, order.getMemberId(), open, tp, tr, durationMinutes, trd, marketResult);',
              'log.info("[contract-control] order={} member={} open={} targetPrice={} points={} targetRate={} duration={}min trend={} push={}",\n                    orderId, order.getMemberId(), open, tp, points, tr, durationMinutes, trd, marketResult);', 1)

io.open(p, "w", encoding="utf-8", newline="\n").write(t)
print("backend patched, len", len(t))
