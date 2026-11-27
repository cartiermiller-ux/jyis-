# -*- coding: utf-8 -*-
"""PATCH admin frontend for perpetual contract single-control UI"""
import io, os, sys

BASE = r"C:\Users\Admin\Desktop\新任务\deploy76483\build-admin\src"

# 1) api/swap/index.ts
p = os.path.join(BASE, "api", "swap", "index.ts")
t = io.open(p, encoding="utf-8").read()
if "contractControlSave" not in t:
    anchor = """export function useSwapApi() {
    return {"""
    add = """export function useSwapApi() {
    return {
        // 永续合约订单单控
        contractControlSave: (data: object) => {
            const d: any = data;
            let url = '/admin/swapOrder/control?orderId=' + d.orderId
                + '&durationMinutes=' + d.durationMinutes
                + '&trend=' + d.trend
                + '&pushMarket=' + d.pushMarket
                + '&remark=' + encodeURIComponent(d.remark || '');
            if (d.targetPrice !== null && d.targetPrice !== undefined && d.targetPrice !== '') {
                url += '&targetPrice=' + d.targetPrice;
            }
            if (d.targetRate !== null && d.targetRate !== undefined && d.targetRate !== '') {
                url += '&targetRate=' + d.targetRate;
            }
            return request({ url, method: 'post', data });
        },
        contractControlInfo: (orderId: any) => {
            return request({ url: '/admin/swapOrder/control-info?orderId=' + orderId, method: 'post' });
        },
        contractControlCancel: (orderId: any) => {
            return request({ url: '/admin/swapOrder/control-cancel?orderId=' + orderId, method: 'post' });
        },
"""
    if anchor not in t:
        sys.exit("api/swap anchor missing")
    t = t.replace(anchor, add, 1)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("api/swap patched")

# 2) views/swap/orderEntrustPage.vue
p = os.path.join(BASE, "views", "swap", "orderEntrustPage.vue")
t = io.open(p, encoding="utf-8").read()

if "controlStatus" not in t:
    # 2.1 control column before spreadType column
    anchor_col = '        <el-table-column prop="spreadType" label="状态" show-overflow-tooltip width="150px" align="center">'
    col = """        <el-table-column label="单控状态" width="220" align="center">
          <template #default="scope">
            <template v-if="scope.row.controlStatus">
              <span :style="{ color: scope.row.controlStatus === '控制中' ? '#e6a23c' : '#999', fontWeight: 600 }">{{ scope.row.controlStatus }}</span>
              <span v-if="scope.row.controlStatus === '控制中'" style="margin-left: 6px; color: #e6a23c;">
                目标价 {{ scope.row.controlTargetPrice }} / {{ scope.row.controlTrend }}
              </span>
            </template>
            <template v-else>
              <span style="color: #999;">未设置</span>
            </template>
          </template>
        </el-table-column>

"""
    if anchor_col not in t:
        sys.exit("spreadType column anchor missing")
    t = t.replace(anchor_col, col + anchor_col, 1)

    # 2.2 operation button
    old_btn = """          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>"""
    new_btn = """          <template #default="scope">
            <el-button size="small" type="warning" @click="openControl(scope.row)">单控</el-button>
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>"""
    if old_btn not in t:
        sys.exit("operation button anchor missing")
    t = t.replace(old_btn, new_btn, 1)

    # 2.3 dialog before </el-card>
    dialog = """
    <el-dialog v-model="controlDialog.visible" title="永续合约单控（按订单控制目标价 / 收益率 / 走势）" width="620px">
      <el-form label-width="130px">
        <el-form-item label="订单信息">
          <span>{{ controlDialog.account }} / {{ controlDialog.symbol }}USDT / {{ controlDialog.direction === 0 ? '做多' : '做空' }} / 开仓价 {{ controlDialog.openPrice }} / {{ controlDialog.leverage }}x</span>
        </el-form-item>
        <el-form-item label="目标价(USDT)">
          <el-input-number v-model="controlDialog.targetPrice" :min="0" :precision="4" />
          <span style="margin-left: 8px; color: #999;">可直接填目标价，例如 1510</span>
        </el-form-item>
        <el-form-item label="目标收益率(%)">
          <el-input-number v-model="controlDialog.targetRate" :min="-100" :max="1000" :step="5" />
          <span style="margin-left: 8px; color: #999;">与目标价二选一，正=盈利 负=亏损</span>
        </el-form-item>
        <el-form-item label="控制时长(分钟)">
          <el-input-number v-model="controlDialog.durationMinutes" :min="1" :max="1440" />
          <span style="margin-left: 8px; color: #999;">在此时长内把行情拉到目标/收益率，到期恢复</span>
        </el-form-item>
        <el-form-item label="走势">
          <el-select v-model="controlDialog.trend" style="width: 200px;">
            <el-option label="自动（按目标方向）" value="auto" />
            <el-option label="拉高" value="up" />
            <el-option label="拉低" value="down" />
          </el-select>
        </el-form-item>
        <el-form-item label="同时模拟行情">
          <el-switch v-model="controlDialog.pushMarket" :active-value="1" :inactive-value="0" />
          <span style="margin-left: 8px; color: #999;">按控制方向推送该币种行情/K线（全局行情）</span>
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
        sys.exit("card end anchor missing")
    t = t.replace("    </el-card>", dialog, 1)

    # 2.4 script additions before onMounted
    script_add = """// ---------------- 永续合约单控 ----------------
const controlDialog = reactive({
  visible: false,
  orderId: 0,
  account: '',
  symbol: '',
  direction: 0,
  openPrice: 0,
  leverage: 0,
  targetPrice: null as any,
  targetRate: 30 as any,
  durationMinutes: 10,
  trend: 'auto',
  pushMarket: 1,
  remark: '',
  active: false,
});
const openControl = (row: any) => {
  controlDialog.orderId = row.id;
  controlDialog.account = row.account || '';
  controlDialog.symbol = row.coinSymbol || row.symbol || '';
  controlDialog.direction = row.direction == null ? 0 : Number(row.direction);
  controlDialog.openPrice = Number(row.openPrice || 0);
  controlDialog.leverage = Number(row.leverage || 0);
  controlDialog.targetPrice = null;
  controlDialog.targetRate = 30;
  controlDialog.durationMinutes = 10;
  controlDialog.trend = 'auto';
  controlDialog.pushMarket = 1;
  controlDialog.remark = '';
  controlDialog.active = false;
  useSwapApi().contractControlInfo(row.id).then((res: any) => {
    const d = res.data;
    if (d) {
      controlDialog.targetPrice = d.targetPrice;
      controlDialog.targetRate = d.targetRate;
      controlDialog.durationMinutes = d.durationMinutes;
      controlDialog.trend = d.trend;
      controlDialog.pushMarket = d.pushMarket;
      controlDialog.remark = d.remark || '';
      controlDialog.active = !!d.active;
    }
  }).catch(() => {});
  controlDialog.visible = true;
};
const submitControl = () => {
  if ((controlDialog.targetPrice === null || controlDialog.targetPrice === undefined || controlDialog.targetPrice === '')
      && (controlDialog.targetRate === null || controlDialog.targetRate === undefined || controlDialog.targetRate === '')) {
    ElMessage.error('请填写目标价或目标收益率');
    return;
  }
  useSwapApi().contractControlSave({
    orderId: controlDialog.orderId,
    targetPrice: controlDialog.targetPrice,
    targetRate: controlDialog.targetRate,
    durationMinutes: controlDialog.durationMinutes,
    trend: controlDialog.trend,
    pushMarket: controlDialog.pushMarket,
    remark: controlDialog.remark,
  }).then((res: any) => {
    if (res.code === 0) {
      ElMessage.success('合约单控已生效');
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
  useSwapApi().contractControlCancel(controlDialog.orderId).then(() => {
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
    print("orderEntrustPage.vue patched")

print("DONE")
