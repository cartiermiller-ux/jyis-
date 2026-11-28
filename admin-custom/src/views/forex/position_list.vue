<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenAddDic('add')" style="display: none;">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新增
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>用户账号</span>
          <el-input size="default" placeholder="请输入会员账号" style="max-width: 180px;margin-left: 10px;" v-model="login"  class="m-2"> </el-input>


          <span style="margin-left: 25px;">输赢</span>
          <el-select v-model="winLose" placeholder="选择输赢结果" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in statusList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
          <span style="margin-left: 25px;">订单类别:</span>
          <el-select v-model="category" placeholder="请选择订单类别" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in categoryList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>


          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10" @click="resetFn"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="memberId" label="用户ID" show-overflow-tooltip width="100px"></el-table-column>
        <el-table-column prop="login" label="用户账号" show-overflow-tooltip width="180px"></el-table-column>
        <el-table-column prop="symbol" label="交易对" show-overflow-tooltip></el-table-column>
        <el-table-column prop="volume" label="数量" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.volume}}
          </template>
        </el-table-column>
        <el-table-column prop="direction" label="方向" show-overflow-tooltip>
          <template #default="scope">
            <template v-if=" scope.row.direction == 0 ">
              <span style="color:#42b983">买入</span>
            </template>
            <template v-else-if="  scope.row.direction == 1  ">
              <span style="color:#FF0000">卖出</span>
            </template>

          </template>
        </el-table-column>



        <el-table-column prop="openPrice" label="开仓价" show-overflow-tooltip>

        </el-table-column>

        <el-table-column prop="closePrice" label="平仓价" show-overflow-tooltip width="150px">
        </el-table-column>



        <el-table-column prop="entrustType" label="订单类型" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.entrustType == '1' ">
              <span style="color:#42b983">市价</span>
            </template>
            <template v-else-if="scope.row.entrustType == '2' ">
              <span style="color:#FF0000">限价</span>
            </template>
            <template v-else>
              <span style="color:#999">其他</span>
            </template>

          </template>

        </el-table-column>

        <el-table-column prop="status" label="订单状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.status == '1' ">
              <span style="color:#42b983">持仓中</span>
            </template>
            <template v-else-if="scope.row.status == '7' ">
              <span style="color:#FF0000">已平仓</span>
            </template>


          </template>

        </el-table-column>

        <el-table-column prop="status" label="盈亏结果" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.profitAndLoss > 0 ">
              <span style="color:#42b983">盈利</span>
            </template>
            <template v-if="scope.row.profitAndLoss < 0 ">
              <span style="color:#FF0000">亏损</span>
            </template>
            <template v-else>
              <span style="color:#999">交易中</span>
            </template>

          </template>

        </el-table-column>

        <el-table-column prop="profitAndLoss" label="盈亏金额" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.profitAndLoss > 0 ">
              <span style="color:#42b983">{{scope.row.profitAndLoss}}</span>
            </template>

            <template v-if="scope.row.profitAndLoss < 0 ">
              <span style="color:#FF0000">{{scope.row.profitAndLoss}}</span>
            </template>

            <template v-if="scope.row.profitAndLoss == 0 ">
              <span style="color:#000">0</span>
            </template>
            <template v-if="!scope.row.profitAndLoss ">
              <span style="color:#000"></span>
            </template>

          </template>
        </el-table-column>



        <el-table-column prop="completeAt" label="下单时间" show-overflow-tooltip>

        </el-table-column>




<!--        <el-table-column label="操作" width="100">-->
<!--          <template #default="scope">-->
<!--            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">查看</el-button>-->
<!--          </template>-->
<!--        </el-table-column>-->

        <el-table-column label="单控状态" width="200">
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

      </el-table>
      <el-pagination
          @size-change="onHandleSizeChange"
          @current-change="onHandleCurrentChange"
          class="mt15"
          :pager-count="5"
          :page-sizes="[10, 20, 30]"
          v-model:current-page="state.tableData.param.pageNum"
          background
          v-model:page-size="state.tableData.param.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="state.tableData.total"
      >
      </el-pagination>

    <el-dialog v-model="controlDialog.visible" title="外汇订单单控（按订单控制收益率/走势）" width="900px">
      <el-form label-width="130px">
        <el-form-item label="订单信息">
          <span>{{ controlDialog.login }} / {{ controlDialog.symbol }} / {{ controlDialog.direction === 0 ? '买入' : '卖出' }}</span>
        </el-form-item>
        <el-form-item label="目标价">
          <el-input-number v-model="controlDialog.targetPrice" :min="0" :precision="6" />
          <span style="margin-left: 8px; color: #999;">可直接填目标价，如 AUDUSD 0.66545 / GOLD 3425.48</span>
        </el-form-item>
        <el-form-item label="点数类型">
          <el-select v-model="controlDialog.pointMode" style="width: 200px;">
            <el-option label="标准点(pip，自动换算)" value="pip" />
            <el-option label="价格点(价格差)" value="price" />
          </el-select>
          <span style="margin-left: 8px; color: #999;">标准点按品种小数位自动换算（AUDUSD 1点=0.0001，USDJPY 1点=0.01，GOLD 1点=0.1）</span>
        </el-form-item>
        <el-form-item label="拉高/拉低点数">
          <el-input-number v-model="controlDialog.points" :precision="2" />
          <span style="margin-left: 8px; color: #ff6b00;">正数=拉高N点，负数=拉低N点（与目标价/收益率三选一，推荐）</span>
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
      <div class="forex-kline-preview-panel">
        <div class="forex-kline-preview-title">拉盘/砸盘 K线时长演变（{{ controlDialog.durationMinutes }} 分钟）</div>
        <KlinePreview v-if="forexPreview" v-bind="forexPreview" :height="330" />
        <div class="forex-kline-preview-empty" v-else>
          填写「目标价 / 拉高拉低点数 / 目标收益率」后，这里会显示该订单的模拟K线走势
        </div>
      </div>
      <template #footer>
        <el-button @click="controlDialog.visible = false">取消</el-button>
        <el-button v-if="controlDialog.active" type="warning" @click="cancelControl">取消单控</el-button>
        <el-button type="primary" @click="submitControl">保存单控</el-button>
      </template>
    </el-dialog>

    </el-card>
    <DicDialog ref="dicDialogRef" @refresh="getPage()" />
  </div>
</template>

<script setup lang="ts" name="position_list">
import { computed, defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import KlinePreview from '/@/components/klinePreview/KlinePreview.vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { usePositionApi } from '/@/api/position';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/manager/AddManager.vue'));

// 定义变量内容
const dicDialogRef = ref();
const login=ref("");
const order_status=ref("");
const winLose=ref("");
const category=ref("");
const statusList=[{id:"",name:"所有"},{id:1,name:"盈利"},{id:-1,name:"亏损"}];
const categoryList =[{id:"",name:"所有"},{id:0,name:"加密货币"},{id:1,name:"股票"},{id:2,name:"外汇"}];
const state = reactive<SysDicState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
});
const resetFn = () =>{
  login.value="";
  category.value="";
  winLose.value="";
  getPage();
}
const getPage = () => {
  state.tableData.loading = true;
  usePositionApi().orderPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "login":login.value,
    "category":category.value,
    "winLose":winLose.value
  }).then(res => {
    let data=res.data.records;
    let count=res.data.total;
    state.tableData.data = data;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}
// 初始化表格数据
const getTableData = () => {
  state.tableData.loading = true;
  const data = [];
  for (let i = 0; i < 2; i++) {
    data.push({
      dicName: i === 0 ? '角色标识' : '用户性别',
      fieldName: i === 0 ? 'SYS_ROLE' : 'SYS_UERINFO',
      describe: i === 0 ? '这是角色字典' : '这是用户性别字典',
      status: true,
      createTime: new Date().toLocaleString(),
      list: [],
    });
  }
  state.tableData.data = data;
  state.tableData.total = state.tableData.data.length;
  // setTimeout(() => {
  //   state.tableData.loading = false;
  // }, 0);
  state.tableData.loading = false;
};
// 打开新增字典弹窗
const onOpenAddDic = (type: string) => {
  dicDialogRef.value.openDialog(type);
};
// 打开修改字典弹窗
const onOpenEditDic = (type: string, row: RowDicType) => {
  dicDialogRef.value.openDialog(type, row);
};
// 删除字典
const onRowDel = (row: RowDicType) => {
  ElMessageBox.confirm(`此操作将永久删除主管账号名称：“${row.username}”，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {

    delManagerFn(row.id);


  })
      .catch(() => {});
};
const delManagerFn = (id:number) => {
  useManagerManageApi().delManager({
    "id": id,
  }).then(res => {
    console.log(JSON.stringify(res));

    if (res.type=="ok"){
      ElMessage.success(res.msg);
      setTimeout(() => {
        getPage();
      }, 0);
    }else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}
// 分页改变
const onHandleSizeChange = (val: number) => {
  state.tableData.param.pageSize = val;
  getPage();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getPage();
};
// ---------------- 外汇订单单控 ----------------
const controlDialog = reactive({
  visible: false,
  positionId: 0,
  login: '',
  symbol: '',
  direction: 0,
  targetRate: 30 as any,
  targetPrice: null as any,
  points: null as any,
  pointMode: 'pip' as any,
  openPrice: 0 as any,
  leverage: 100 as any,
  digits: 5 as any,
  durationMinutes: 1,
  trend: 'auto',
  pushMarket: 1,
  remark: '',
  active: false,
});
const forexPreview = computed(() => {
  const open = Number(controlDialog.openPrice);
  if (!Number.isFinite(open) || open <= 0) return null;
  const tp = Number(controlDialog.targetPrice);
  const pts = Number(controlDialog.points);
  const rate = Number(controlDialog.targetRate);
  let target: number | null = null;
  if (Number.isFinite(tp) && tp > 0) {
    target = tp;
  } else if (Number.isFinite(pts) && pts !== 0) {
    const digits = Number(controlDialog.digits) || 5;
    const pip = controlDialog.pointMode === 'pip' ? Math.pow(10, -(digits - 1)) : 1;
    target = open + pts * pip;
  } else if (Number.isFinite(rate) && rate !== 0) {
    const dir = controlDialog.direction === 0 ? 1 : -1;
    const lev = Number(controlDialog.leverage) || 100;
    target = open * (1 + (rate / 100 / lev) * dir);
  }
  if (target === null || !Number.isFinite(target) || target <= 0) return null;
  return {
    symbol: controlDialog.symbol,
    openPrice: open,
    targetPrice: target,
    durationMinutes: controlDialog.durationMinutes || 10,
    direction: target >= open ? 'up' : 'down',
    height: 430,
  };
});

const openControl = (row: any) => {
  controlDialog.positionId = row.id;
  controlDialog.login = row.login;
  controlDialog.symbol = row.symbol;
  controlDialog.direction = row.direction;
  controlDialog.openPrice = Number(row.openPrice || 0);
  controlDialog.leverage = Number(row.leverage || 100);
  controlDialog.digits = Number(row.digits || (String(row.symbol || '').toUpperCase().endsWith('JPY') ? 3 : 5));
  controlDialog.targetRate = 30;
  controlDialog.targetPrice = null;
  controlDialog.points = null;
  controlDialog.pointMode = 'pip';
  controlDialog.durationMinutes = 1;
  controlDialog.trend = 'auto';
  controlDialog.pushMarket = 1;
  controlDialog.remark = '';
  controlDialog.active = false;
  usePositionApi().forexControlInfo(row.id).then((res: any) => {
    const d = res.data;
    if (d) {
      controlDialog.targetRate = Number(d.targetRate);
      controlDialog.targetPrice = d.targetPrice;
      controlDialog.points = d.points;
      controlDialog.pointMode = (d.pipMode === 1) ? 'pip' : 'price';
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
    pointMode: controlDialog.pointMode,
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
onMounted(() => {
  getPage();
});
</script>

<style scoped>
.forex-kline-preview-panel {
  margin-top: 14px;
  padding: 10px;
  background: #fafafa;
  border: 1px solid #ebeef5;
  border-radius: 6px;
}
.forex-kline-preview-title {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 8px;
}
.forex-kline-preview-empty {
  height: 200px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #909399;
  background: #fff;
  border: 1px dashed #dcdfe6;
  border-radius: 6px;
  font-size: 13px;
  padding: 0 20px;
  text-align: center;
}
</style>
