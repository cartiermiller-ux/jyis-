# -*- coding: utf-8 -*-
"""PATCH admin frontend for forex order single-control UI"""
import io, os, sys

BASE = r"C:\Users\Admin\Desktop\新任务\deploy76483\build-admin\src"

# 1) api/position/index.ts
p = os.path.join(BASE, "api", "position", "index.ts")
t = io.open(p, encoding="utf-8").read()
if "forexControlSave" not in t:
    anchor = """export function usePositionApi() {
    return {"""
    add = """export function usePositionApi() {
    return {
        // 外汇订单单控
        forexControlSave: (data: object) => {
            const d: any = data;
            return request({
                url: '/admin/position/control?positionId=' + d.positionId
                    + '&targetRate=' + d.targetRate
                    + '&durationMinutes=' + d.durationMinutes
                    + '&trend=' + d.trend
                    + '&pushMarket=' + d.pushMarket
                    + '&remark=' + encodeURIComponent(d.remark || ''),
                method: 'post',
                data,
            });
        },
        forexControlInfo: (positionId: any) => {
            return request({
                url: '/admin/position/control-info?positionId=' + positionId,
                method: 'post',
            });
        },
        forexControlCancel: (positionId: any) => {
            return request({
                url: '/admin/position/control-cancel?positionId=' + positionId,
                method: 'post',
            });
        },
"""
    if anchor not in t:
        sys.exit("api/position anchor missing")
    t = t.replace(anchor, add, 1)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("api/position patched")

# 2) views/forex/position_list.vue
p = os.path.join(BASE, "views", "forex", "position_list.vue")
t = io.open(p, encoding="utf-8").read()

# 2.1 add control columns + operation column before </el-table>
if "controlStatus" not in t:
    table_cols = """        <el-table-column label="单控状态" width="200">
          <template #default="scope">
            <template v-if="scope.row.controlStatus">
              <span :style="{ color: scope.row.controlStatus === '控制中' ? '#e6a23c' : '#999', fontWeight: 600 }">{{ scope.row.controlStatus }}</span>
              <span v-if="scope.row.controlStatus === '控制中'" style="margin-left: 6px; color: #e6a23c;">
                目标 {{ scope.row.controlTargetRate }}% / {{ scope.row.controlTrend }}
              </span>
            </template>
            <template v-else>
              <span style="color: #999;">未设置</span>
            </template>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="110" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="openControl(scope.row)">单控</el-button>
          </template>
        </el-table-column>

      </el-table>"""
    if "      </el-table>" not in t:
        sys.exit("table end missing")
    t = t.replace("      </el-table>", table_cols, 1)

    # 2.2 add dialog before closing </el-card> (after pagination, before </el-card>)
    dialog = """
    <el-dialog v-model="controlDialog.visible" title="外汇订单单控（按订单控制收益率/走势）" width="560px">
      <el-form label-width="130px">
        <el-form-item label="订单信息">
          <span>{{ controlDialog.login }} / {{ controlDialog.symbol }} / {{ controlDialog.direction === 0 ? '买入' : '卖出' }}</span>
        </el-form-item>
        <el-form-item label="目标收益率(%)">
          <el-input-number v-model="controlDialog.targetRate" :min="-100" :max="1000" :step="5" />
          <span style="margin-left: 8px; color: #999;">正数=盈利，负数=亏损</span>
        </el-form-item>
        <el-form-item label="控制时长(分钟)">
          <el-input-number v-model="controlDialog.durationMinutes" :min="1" :max="1440" />
          <span style="margin-left: 8px; color: #999;">到期自动失效</span>
        </el-form-item>
        <el-form-item label="走势">
          <el-select v-model="controlDialog.trend" style="width: 200px;">
            <el-option label="自动（按盈亏方向）" value="auto" />
            <el-option label="拉高" value="up" />
            <el-option label="拉低" value="down" />
          </el-select>
        </el-form-item>
        <el-form-item label="同时模拟行情">
          <el-switch v-model="controlDialog.pushMarket" :active-value="1" :inactive-value="0" />
          <span style="margin-left: 8px; color: #999;">按控制方向推送该货币对K线走势</span>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="controlDialog.remark" placeholder="选填" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="controlDialog.visible = false">取消</el-button>
        <el-button v-if="controlDialog.active" type="warning" @click="cancelControl">取消单控</el-button>
        <el-button type="primary" @click="submitControl">保存单控</el-button>
      </template>
    </el-dialog>

    </el-card>"""
    if "    </el-card>" not in t:
        sys.exit("card end missing")
    t = t.replace("    </el-card>", dialog, 1)

    # 2.3 script additions before onMounted
    script_add = """// ---------------- 外汇订单单控 ----------------
const controlDialog = reactive({
  visible: false,
  positionId: 0,
  login: '',
  symbol: '',
  direction: 0,
  targetRate: 30,
  durationMinutes: 1,
  trend: 'auto',
  pushMarket: 1,
  remark: '',
  active: false,
});
const openControl = (row: any) => {
  controlDialog.positionId = row.id;
  controlDialog.login = row.login;
  controlDialog.symbol = row.symbol;
  controlDialog.direction = row.direction;
  controlDialog.targetRate = 30;
  controlDialog.durationMinutes = 1;
  controlDialog.trend = 'auto';
  controlDialog.pushMarket = 1;
  controlDialog.remark = '';
  controlDialog.active = false;
  usePositionApi().forexControlInfo(row.id).then((res: any) => {
    const d = res.data;
    if (d) {
      controlDialog.targetRate = Number(d.targetRate);
      controlDialog.durationMinutes = Number(d.durationMinutes);
      controlDialog.trend = d.trend;
      controlDialog.pushMarket = d.pushMarket;
      controlDialog.remark = d.remark || '';
      controlDialog.active = !!d.active;
    }
  }).catch(() => {});
  controlDialog.visible = true;
};
const submitControl = () => {
  if (!controlDialog.targetRate && controlDialog.targetRate !== 0) {
    ElMessage.error('请输入目标收益率');
    return;
  }
  usePositionApi().forexControlSave({
    positionId: controlDialog.positionId,
    targetRate: controlDialog.targetRate,
    durationMinutes: controlDialog.durationMinutes,
    trend: controlDialog.trend,
    pushMarket: controlDialog.pushMarket,
    remark: controlDialog.remark,
  }).then((res: any) => {
    if (res.code === 0) {
      ElMessage.success('单控已生效');
      controlDialog.visible = false;
      getPage();
    } else {
      ElMessage.error(res.message || '设置失败');
    }
  }).catch(() => {
    ElMessage.error('设置失败');
  });
};
const cancelControl = () => {
  usePositionApi().forexControlCancel(controlDialog.positionId).then(() => {
    ElMessage.success('已取消单控');
    controlDialog.visible = false;
    getPage();
  }).catch(() => {
    ElMessage.error('取消失败');
  });
};

// 页面加载时
onMounted(() => {"""
    if "// 页面加载时\nonMounted(() => {" not in t:
        sys.exit("onMounted anchor missing")
    t = t.replace("// 页面加载时\nonMounted(() => {", script_add, 1)

    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("position_list.vue patched")

print("DONE")
