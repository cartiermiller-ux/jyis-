# -*- coding: utf-8 -*-
"""外汇单控 UI：点数类型（价格点 / 标准点pip）"""
import io, os, sys

BASE = r"C:\Users\Admin\Desktop\新任务\deploy76483\build-admin\src"

# api: send pipMode
p = os.path.join(BASE, "api", "position", "index.ts")
t = io.open(p, encoding="utf-8").read()
if 'pipMode' not in t:
    old = """                    + (d.points === null || d.points === undefined || d.points === '' ? '' : '&points=' + d.points)"""
    new = """                    + (d.points === null || d.points === undefined || d.points === '' ? '' : '&points=' + d.points)
                    + '&pipMode=' + (d.pointMode === 'pip' ? 1 : 0)"""
    if old not in t:
        sys.exit("api points anchor missing")
    t = t.replace(old, new, 1)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("api/position pipMode patched")

# view: add 点数类型 select before 点数 field
p = os.path.join(BASE, "views", "forex", "position_list.vue")
t = io.open(p, encoding="utf-8").read()
if "点数类型" not in t:
    old = """        <el-form-item label="拉高/拉低点数">
          <el-input-number v-model="controlDialog.points" :precision="6" />
          <span style="margin-left: 8px; color: #ff6b00;">正数=拉高N个价格点，负数=拉低（与目标价/收益率三选一，推荐）</span>
        </el-form-item>"""
    new = """        <el-form-item label="点数类型">
          <el-select v-model="controlDialog.pointMode" style="width: 200px;">
            <el-option label="标准点(pip，自动换算)" value="pip" />
            <el-option label="价格点(价格差)" value="price" />
          </el-select>
          <span style="margin-left: 8px; color: #999;">标准点按品种小数位自动换算（AUDUSD 1点=0.0001，USDJPY 1点=0.01，GOLD 1点=0.1）</span>
        </el-form-item>
        <el-form-item label="拉高/拉低点数">
          <el-input-number v-model="controlDialog.points" :precision="2" />
          <span style="margin-left: 8px; color: #ff6b00;">正数=拉高N点，负数=拉低N点（与目标价/收益率三选一，推荐）</span>
        </el-form-item>"""
    if old not in t:
        sys.exit("view points item anchor missing")
    t = t.replace(old, new, 1)

    # state pointMode
    old_state = """  targetPrice: null as any,
  points: null as any,"""
    new_state = """  targetPrice: null as any,
  points: null as any,
  pointMode: 'pip' as any,"""
    if old_state not in t:
        sys.exit("state anchor missing")
    t = t.replace(old_state, new_state, 1)

    # reset
    old_reset = """  controlDialog.targetPrice = null;
  controlDialog.points = null;"""
    new_reset = """  controlDialog.targetPrice = null;
  controlDialog.points = null;
  controlDialog.pointMode = 'pip';"""
    if old_reset not in t:
        sys.exit("reset anchor missing")
    t = t.replace(old_reset, new_reset, 1)

    # info prefill
    old_info = """      controlDialog.points = d.points;"""
    new_info = """      controlDialog.points = d.points;
      controlDialog.pointMode = (d.pipMode === 1) ? 'pip' : 'price';"""
    if old_info not in t:
        sys.exit("info anchor missing")
    t = t.replace(old_info, new_info, 1)

    # payload
    old_payload = """    points: hasPoints ? controlDialog.points : null,"""
    new_payload = """    points: hasPoints ? controlDialog.points : null,
    pointMode: controlDialog.pointMode,"""
    if old_payload not in t:
        sys.exit("payload anchor missing")
    t = t.replace(old_payload, new_payload, 1)

    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("forex view pointMode patched")

print("DONE")
