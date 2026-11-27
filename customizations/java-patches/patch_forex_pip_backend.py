# -*- coding: utf-8 -*-
"""外汇单控：新增标准点(pip)自动换算模式（pipMode）"""
import io, os, sys

# ---------- 1) admin Position entity: map digits ----------
p = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\forex-control\admin\src\main\java\com\e4\entity\Position.java"
t = io.open(p, encoding="utf-8").read()
if "private Integer digits" not in t:
    t = t.replace("    private String orignalSymbol;", "    private String orignalSymbol;\n\n    /** 报价小数位（pips 换算用） */\n    private Integer digits;", 1)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("admin Position digits field added")

# ---------- 2) ForexOrderControlController pipMode ----------
p = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\forex-control\com\e4\controller\ForexOrderControlController.java"
t = io.open(p, encoding="utf-8").read()
if "pipMode" not in t:
    # signature
    old_sig = '''                                 @RequestParam(value = "points", required = false) Double points,'''
    new_sig = '''                                 @RequestParam(value = "points", required = false) Double points,
                                 @RequestParam(value = "pipMode", defaultValue = "0") Integer pipMode,'''
    if old_sig not in t:
        sys.exit("signature anchor missing")
    t = t.replace(old_sig, new_sig, 1)

    # calculation block
    old_calc = '''            double targetP;
            double tr;
            if (points != null && points != 0) {
                // 点数：正数=拉高N个价格点，负数=拉低N个价格点
                targetP = open + points;
                tr = (targetP - open) / open * dirFactor * leverage * 100;
            } else if (targetPrice != null) {'''
    new_calc = '''            double targetP;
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
            } else if (targetPrice != null) {'''
    if old_calc not in t:
        sys.exit("calc anchor missing")
    t = t.replace(old_calc, new_calc, 1)

    # cfg fields
    old_cfg = '''            cfg.put("points", points);'''
    new_cfg = '''            cfg.put("points", points);
            cfg.put("pipMode", pipMode);
            cfg.put("pipValue", pipValue);'''
    if old_cfg not in t:
        sys.exit("cfg anchor missing")
    t = t.replace(old_cfg, new_cfg, 1)

    # log
    t = t.replace('log.info("[forex-control] position={} member={} open={} targetPrice={} points={} targetRate={} duration={}min trend={} push={}",\n                    positionId, pos.getMemberId(), open, targetP, points, tr, durationMinutes, trd, marketResult);',
                  'log.info("[forex-control] position={} member={} open={} targetPrice={} points={} pipMode={} pipValue={} targetRate={} duration={}min trend={} push={}",\n                    positionId, pos.getMemberId(), open, targetP, points, pipMode, pipValue, tr, durationMinutes, trd, marketResult);', 1)

    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("forex controller pipMode added")

print("DONE")
