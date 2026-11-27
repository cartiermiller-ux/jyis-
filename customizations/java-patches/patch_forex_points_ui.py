# -*- coding: utf-8 -*-
"""外汇单控 UI：增加 目标价 / 拉高拉低点数 字段"""
import io, os, sys

BASE = r"C:\Users\Admin\Desktop\新任务\deploy76483\build-admin\src"

# api: 支持 targetPrice / points
p = os.path.join(BASE, "api", "position", "index.ts")
t = io.open(p, encoding="utf-8").read()
if "targetPrice" not in t or "points" not in t:
    old = """                url: '/admin/position/control?positionId=' + d.positionId
                    + '&targetRate=' + d.targetRate
                    + '&durationMinutes=' + d.durationMinutes
                    + '&trend=' + d.trend
                    + '&pushMarket=' + d.pushMarket
                    + '&remark=' + encodeURIComponent(d.remark || ''),"""
    new = """                url: '/admin/position/control?positionId=' + d.positionId
                    + '&targetRate=' + (d.targetRate == null ? '' : d.targetRate)
                    + (d.targetPrice === null || d.targetPrice === undefined || d.targetPrice === '' ? '' : '&targetPrice=' + d.targetPrice)
                    + (d.points === null || d.points === undefined || d.points === '' ? '' : '&points=' + d.points)
                    + '&durationMinutes=' + d.durationMinutes
                    + '&trend=' + d.trend
                    + '&pushMarket=' + d.pushMarket
                    + '&remark=' + encodeURIComponent(d.remark || ''),"""
    if old not in t:
        sys.exit("api/position url anchor missing")
    t = t.replace(old, new, 1)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("api/position patched")

# view: add fields
p = os.path.join(BASE, "views", "forex", "position_list.vue")
t = io.open(p, encoding="utf-8").read()

if "拉高/拉低点数" not in t:
    # add fields before 目标收益率 form item
    old_item = """        <el-form-item label="目标收益率(%)">
          <el-input-number v-model="controlDialog.targetRate" :min="-100" :max="1000" :step="5" />
          <span style="margin-left: 8px; color: #999;">正数=盈利，负数=亏损</span>
        </el-form-item>"""
    new_item = """        <el-form-item label="目标价">
          <el-input-number v-model="controlDialog.targetPrice" :min="0" :precision="6" />
          <span style="margin-left: 8px; color: #999;">可直接填目标价，如 AUDUSD 0.66545 / GOLD 3425.48</span>
        </el-form-item>
        <el-form-item label="拉高/拉低点数">
          <el-input-number v-model="controlDialog.points" :precision="6" />
          <span style="margin-left: 8px; color: #ff6b00;">正数=拉高N个价格点，负数=拉低（与目标价/收益率三选一，推荐）</span>
        </el-form-item>
        <el-form-item label="目标收益率(%)">
          <el-input-number v-model="controlDialog.targetRate" :min="-100" :max="1000" :step="5" />
          <span style="margin-left: 8px; color: #999;">正数=盈利，负数=亏损</span>
        </el-form-item>"""
    if old_item not in t:
        sys.exit("forex dialog rate item anchor missing")
    t = t.replace(old_item, new_item, 1)

    # state fields
    old_state = """  targetRate: 30,
  durationMinutes: 1,"""
    new_state = """  targetRate: 30 as any,
  targetPrice: null as any,
  points: null as any,
  durationMinutes: 1,"""
    if old_state not in t:
        sys.exit("forex state anchor missing")
    t = t.replace(old_state, new_state, 1)

    # openControl reset
    old_reset = """  controlDialog.targetRate = 30;
  controlDialog.durationMinutes = 1;"""
    new_reset = """  controlDialog.targetRate = 30;
  controlDialog.targetPrice = null;
  controlDialog.points = null;
  controlDialog.durationMinutes = 1;"""
    if old_reset not in t:
        sys.exit("forex reset anchor missing")
    t = t.replace(old_reset, new_reset, 1)

    # info prefill
    old_info = """      controlDialog.targetRate = Number(d.targetRate);
      controlDialog.durationMinutes = Number(d.durationMinutes);"""
    new_info = """      controlDialog.targetRate = Number(d.targetRate);
      controlDialog.targetPrice = d.targetPrice;
      controlDialog.points = d.points;
      controlDialog.durationMinutes = Number(d.durationMinutes);"""
    if old_info not in t:
        sys.exit("forex info anchor missing")
    t = t.replace(old_info, new_info, 1)

    # submit validation & payload
    old_submit = """const submitControl = () => {
  if (!controlDialog.targetRate && controlDialog.targetRate !== 0) {
    ElMessage.error('请输入目标收益率');
    return;
  }
  usePositionApi().forexControlSave({
    positionId: controlDialog.positionId,
    targetRate: controlDialog.targetRate,
    durationMinutes: controlDialog.durationMinutes,"""
    new_submit = """const submitControl = () => {
  const hasPoints = controlDialog.points !== null && controlDialog.points !== undefined && controlDialog.points !== '' && Number(controlDialog.points) !== 0;
  const hasPrice = controlDialog.targetPrice !== null && controlDialog.targetPrice !== undefined && controlDialog.targetPrice !== '';
  const hasRate = controlDialog.targetRate !== null && controlDialog.targetRate !== undefined && controlDialog.targetRate !== '';
  if (!hasPoints && !hasPrice && !hasRate) {
    ElMessage.error('请填写目标价、拉高/拉低点数或目标收益率');
    return;
  }
  usePositionApi().forexControlSave({
    positionId: controlDialog.positionId,
    targetRate: hasPoints || hasPrice ? null : controlDialog.targetRate,
    targetPrice: hasPoints ? null : controlDialog.targetPrice,
    points: hasPoints ? controlDialog.points : null,
    durationMinutes: controlDialog.durationMinutes,"""
    if old_submit not in t:
        sys.exit("forex submit anchor missing")
    t = t.replace(old_submit, new_submit, 1)

    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("forex position_list patched")

print("DONE")
