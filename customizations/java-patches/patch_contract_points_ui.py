# -*- coding: utf-8 -*-
"""永续合约单控 UI：add 点数字段（正=拉高N点，负=拉低N点）"""
import io, os, sys

p = r"C:\Users\Admin\Desktop\新任务\deploy76483\build-admin\src\views\swap\orderEntrustPage.vue"
t = io.open(p, encoding="utf-8").read()

# 1) dialog field after 目标价 item
old_item = '''        <el-form-item label="目标价(USDT)">
          <el-input-number v-model="controlDialog.targetPrice" :min="0" :precision="4" />
          <span style="margin-left: 8px; color: #999;">可直接填目标价，例如 1510</span>
        </el-form-item>'''
new_item = old_item + '''
        <el-form-item label="拉高/拉低点数">
          <el-input-number v-model="controlDialog.points" :precision="2" />
          <span style="margin-left: 8px; color: #ff6b00;">正数=拉高N点，负数=拉低N点（与目标价/收益率三选一，推荐）</span>
        </el-form-item>'''
if old_item not in t:
    sys.exit("target price item anchor missing")
t = t.replace(old_item, new_item, 1)

# 2) dialog state points
old_state = '''  targetPrice: null as any,
  targetRate: 30 as any,'''
new_state = '''  targetPrice: null as any,
  points: null as any,
  targetRate: 30 as any,'''
if old_state not in t:
    sys.exit("state anchor missing")
t = t.replace(old_state, new_state, 1)

# 3) openControl reset points
old_reset = '''  controlDialog.targetPrice = null;
  controlDialog.targetRate = 30;'''
new_reset = '''  controlDialog.targetPrice = null;
  controlDialog.points = null;
  controlDialog.targetRate = 30;'''
if old_reset not in t:
    sys.exit("reset anchor missing")
t = t.replace(old_reset, new_reset, 1)

# 4) control-info prefill points
old_info = '''      controlDialog.targetPrice = d.targetPrice;
      controlDialog.targetRate = d.targetRate;'''
new_info = '''      controlDialog.targetPrice = d.targetPrice;
      controlDialog.points = d.points;
      controlDialog.targetRate = d.targetRate;'''
if old_info not in t:
    sys.exit("info anchor missing")
t = t.replace(old_info, new_info, 1)

# 5) validation
old_validate = '''  if ((controlDialog.targetPrice === null || controlDialog.targetPrice === undefined || controlDialog.targetPrice === '')
      && (controlDialog.targetRate === null || controlDialog.targetRate === undefined || controlDialog.targetRate === '')) {
    ElMessage.error('请填写目标价或目标收益率');
    return;
  }'''
new_validate = '''  const hasPoints = controlDialog.points !== null && controlDialog.points !== undefined && controlDialog.points !== '' && Number(controlDialog.points) !== 0;
  const hasPrice = controlDialog.targetPrice !== null && controlDialog.targetPrice !== undefined && controlDialog.targetPrice !== '';
  const hasRate = controlDialog.targetRate !== null && controlDialog.targetRate !== undefined && controlDialog.targetRate !== '';
  if (!hasPoints && !hasPrice && !hasRate) {
    ElMessage.error('请填写目标价、目标收益率或拉高/拉低点数');
    return;
  }'''
if old_validate not in t:
    sys.exit("validate anchor missing")
t = t.replace(old_validate, new_validate, 1)

# 6) save payload points
old_payload = '''    targetPrice: controlDialog.targetPrice,
    targetRate: controlDialog.targetRate,'''
new_payload = '''    targetPrice: hasPoints ? null : controlDialog.targetPrice,
    points: hasPoints ? controlDialog.points : null,
    targetRate: hasPoints ? null : controlDialog.targetRate,'''
if old_payload not in t:
    sys.exit("payload anchor missing")
t = t.replace(old_payload, new_payload, 1)

io.open(p, "w", encoding="utf-8", newline="\n").write(t)
print("frontend view patched")
