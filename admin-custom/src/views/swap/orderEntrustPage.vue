<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
        <div>


        <el-row :gutter="35">

          <span style="margin-left: 0px;">合约交易对:</span>
          <el-select v-model="searchForm.contractId" placeholder="请选择交易对" size="default" style="width: 150px;margin-left: 10px;"
                     class="m-2">
            <el-option
                key=""
                label="请选择交易对"
                value=""
            />
            <el-option
                v-for="item in coinList"
                :key="item.id"
                :label="item.symbol"
                :value="item.id"
            />
          </el-select>

          <span style="margin-left: 15px;"  v-if="false">委托分类:</span>
          <el-select v-model="searchForm.entrustType" placeholder="请选择交易对" size="default" style="width: 150px;margin-left: 10px;"  v-if="false"
                     class="m-2">
            <el-option
                v-for="item in entrustTypeList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
          <span style="margin-left: 15px;">委托方向:</span>
          <el-select v-model="searchForm.direction" placeholder="请选择委托方向" size="default" style="width: 150px;margin-left: 10px;"
                     class="m-2">
            <el-option
                key=""
                label="请选择委托方向"
                value=""
            />
            <el-option
                key="0"
                label="做多"
                value="0"/>
            <el-option
                key="1"
                label="做空"
                value="1"/>
          </el-select>

          <span style="margin-left: 15px;">委托类型:</span>
          <el-select v-model="searchForm.type" placeholder="请选择委托类型" size="default" style="width: 150px;margin-left: 10px;"
                     class="m-2">
            <el-option
                key=""
                label="请选择委托类型"
                value=""
            />
            <el-option
                key="0"
                label="市价委托"
                value="0"/>
            <el-option
                key="1"
                label="限价委托"
                value="1"/>
            <el-option
                key="2"
                label="计划委托"
                value="2"/>
          </el-select>


          <!--
          <span style="margin-left: 15px;">是否计划委托:</span>
          <el-select v-model="searchForm.isBlast" placeholder="请选择是否计划委托" size="default" style="width: 150px;margin-left: 10px;"
                     class="m-2">
            <el-option
                key=""
                label="请选择是否计划委托"
                value=""
            />
            <el-option
                key="0"
                label="否"
                value="0"/>
            <el-option
                key="1"
                label="是"
                value="1"/>
          </el-select>
          -->


          <span style="margin-left: 15px;"  v-if="false">是否爆仓单:</span>
          <el-select v-model="searchForm.isBlast" placeholder="请选择是否爆仓单" size="default" style="width: 150px;margin-left: 10px;"
                     v-if="false"
                     class="m-2">
            <el-option
                key=""
                label="请选择是否爆仓单"
                value=""
            />
            <el-option
                key="0"
                label="否"
                value="0"/>
            <el-option
                key="1"
                label="是"
                value="1"/>
          </el-select>


        </el-row>

        <el-row :gutter="35" style="margin-top: 5px;">

          <span style="margin-left: 15px;">订单状态:</span>
          <el-select v-model="searchForm.status" placeholder="请选择委托状态" size="default" style="width: 150px;margin-left: 10px;"
                     class="m-2">
            <el-option
                key=""
                label="请选择订单状态"
                value=""
            />
            <el-option
                key="0"
                label="委托中"
                value="0"/>
            <el-option
                key="1"
                label="已撤销"
                value="1"/>
            <el-option
                key="2"
                label="委托失败"
                value="2"/>
            <el-option
                key="3"
                label="持仓中"
                value="3"/>
            <el-option
                key="4"
                label="已平仓"
                value="4"/>
          </el-select>
          <el-input size="default" placeholder="用户ID" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.memberId"  class="m-2"> </el-input>

<!--          <el-input size="default" placeholder="用户手机号" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.phone"  class="m-2"> </el-input>-->
          <el-input size="default" placeholder="用户邮箱" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.email"  class="m-2"> </el-input>

          <el-input size="default" placeholder="合约收益大于" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.profitAndLoss"  class="m-2"> </el-input>
          <el-input size="default" placeholder="委托量大于" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.volume"  class="m-2"> </el-input>

          <!--            <el-date-picker-->
          <!--                v-model="searchForm.startTime"-->
          <!--                type="daterange"-->
          <!--                style="width: 240px;padding-bottom: -10px;"-->
          <!--                range-separator="-"-->

          <!--                start-placeholder="起始日期"-->
          <!--                end-placeholder="结束日期"-->
          <!--                size="default"-->
          <!--            />-->



          <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search/>
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10"  @click="resetFn"> 重置</el-button>

        </el-row>

        </div>





      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">


        <el-table-column prop="memberId" label="用户ID" show-overflow-tooltip align="center">
          <template #default="scope">
            {{ scope.row.memberId }}

          </template>
        </el-table-column>
        <el-table-column prop="shareNumber" label="合约" show-overflow-tooltip align="center">
          <template #default="scope">
            {{ scope.row.symbol }}/USDT

          </template>
        </el-table-column>
        <el-table-column prop="direction" label="类型" show-overflow-tooltip align="center" width="100px">
          <template #default="scope">
            <template v-if="scope.row.direction == 'BUY'&&scope.row.entrustType == 'OPEN' ">
              <span style="background:#42b983;color:#FFF;font-size: 13px;padding: 4px;border-radius: 4px;">买入开多</span>
            </template>
            <template v-else-if="scope.row.direction == 'SELL'&&scope.row.entrustType == 'OPEN' ">
              <span style="background:#FF0000;color:#FFF;font-size: 13px;padding: 4px;border-radius: 4px;">卖出开空</span>
            </template>
            <template v-else-if="scope.row.direction == 'BUY'&&scope.row.entrustType == 'CLOSE' ">
              <span style="background:#42b983;color:#FFF;font-size: 13px;padding: 4px;border-radius: 4px;">买入平空</span>
            </template>
            <template v-else-if="scope.row.direction == 'SELL'&&scope.row.entrustType == 'CLOSE' ">
              <span style="background:#FF0000;color:#FFF;font-size: 13px;padding: 4px;border-radius: 4px;">卖出平多</span>
            </template>


          </template>
        </el-table-column>
        <el-table-column prop="type" label="委托类型" show-overflow-tooltip align="center" width="100px">
          <template #default="scope">
            <template v-if="scope.row.isFromSpot == '1' ">
              计划委托
            </template>
            <template v-else-if="scope.row.type == 'LIMIT_PRICE' ">
              限价委托
            </template>

            <template v-else-if="scope.row.type == 'MARKET_PRICE' ">
              市价委托
            </template>
            <template v-else>
              计划委托
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="volume" label="委托张数" show-overflow-tooltip width="150px" align="center">

        </el-table-column>
        <el-table-column prop="triggerPrice" label="触发价" show-overflow-tooltip width="150px" align="center">

        </el-table-column>
        <el-table-column prop="entrustPrice" label="委托价" show-overflow-tooltip width="150px" align="center">

        </el-table-column>
        <el-table-column prop="tradedPrice" label="成交价" show-overflow-tooltip width="150px" align="center">

        </el-table-column>

        <el-table-column prop="tradedVolume" label="成交张数" show-overflow-tooltip width="150px" align="center">

        </el-table-column>
        <el-table-column prop="openFee" label="开仓手续费" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.status == 'ENTRUST_CANCEL' ">
              -
            </template>
            <template v-else-if="scope.row.status == 'ENTRUST_FAILURE' ">
              连续
            </template>
            <template v-else-if="scope.row.status == 'ENTRUST_SUCCESS' &&scope.row.entrustType == 'OPEN' ">
              {{ scope.row.openFee }}
            </template>
            <template v-else>
              -
            </template>

          </template>
        </el-table-column>

        <el-table-column prop="closeFee" label="平仓手续费" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.status == 'ENTRUST_CANCEL' ">
              -
            </template>
            <template v-else-if="scope.row.status == 'ENTRUST_FAILURE' ">
              -
            </template>
            <template v-else-if="scope.row.status == 'ENTRUST_SUCCESS' &&scope.row.entrustType == 'CLOSE' ">
              {{ scope.row.closeFee }}
            </template>
            <template v-else>
              -
            </template>

          </template>
        </el-table-column>


        <el-table-column prop="leverage" label="平仓盈亏" show-overflow-tooltip align="center" width="100px">
          <template #default="scope">
            <template v-if="scope.row.status == 'ENTRUST_CANCEL' ">
              -
            </template>
            <template v-else-if="scope.row.status == 'ENTRUST_FAILURE' ">
              -
            </template>
            <template v-else-if="scope.row.status == 'ENTRUST_SUCCESS' &&scope.row.entrustType == 'CLOSE' ">
              <template v-if="scope.row.profitAndLoss >0 ">
                <span style="color: #42b983">{{ scope.row.profitAndLoss }}</span>
              </template>
              <template v-else-if="scope.row.profitAndLoss < 0 ">
                <span style="color: #FF0000">{{ scope.row.profitAndLoss }}</span>
              </template>
              <template v-else>
                <span style="color: #AFAFAF">{{ scope.row.profitAndLoss }}</span>
              </template>


            </template>


            <template v-else>
              -
            </template>

          </template>


        </el-table-column>

        <el-table-column label="单控状态" width="220" align="center">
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

        <el-table-column prop="spreadType" label="状态" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.isBlast == '1' ">
              爆仓
            </template>
            <template v-else>
              <template v-if="scope.row.status == 'ENTRUST_CANCEL' ">
                撤销
              </template>
              <template v-else-if="scope.row.status == 'ENTRUST_FAILURE' ">
                委托失败
              </template>
              <template v-else-if="scope.row.status == '3' ">
                委托成功
              </template>
              <template v-else-if="scope.row.status == '0' ">
                委托中
              </template>
              <template v-else-if="scope.row.status == '4' ">
                已平仓
              </template>
            </template>


          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="挂单时间" show-overflow-tooltip width="180px" align="center">
          <template #default="scope">

              {{dtime(scope.row.createTime).format('YYYY-MM-DD HH:mm:ss')}}


          </template>
        </el-table-column>



        <el-table-column label="操作" width="160" align="center" fixed="right">
          <template #default="scope">
            <el-button size="small" type="warning" @click="openControl(scope.row)">单控</el-button>
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>
            <el-button size="small" type="danger" @click="onRowDel(scope.row)">删除</el-button>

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

    <el-dialog v-model="controlDialog.visible" title="永续合约单控（按订单控制目标价 / 收益率 / 走势）" width="900px">
      <el-form label-width="130px">
        <el-form-item label="订单信息">
          <span>{{ controlDialog.account }} / {{ controlDialog.symbol }}USDT / {{ controlDialog.direction === 0 ? '做多' : '做空' }} / 开仓价 {{ controlDialog.openPrice }} / {{ controlDialog.leverage }}x</span>
        </el-form-item>
        <el-form-item label="目标价(USDT)">
          <el-input-number v-model="controlDialog.targetPrice" :min="0" :precision="4" />
          <span style="margin-left: 8px; color: #999;">可直接填目标价，例如 1510</span>
        </el-form-item>
        <el-form-item label="拉高/拉低点数">
          <el-input-number v-model="controlDialog.points" :precision="2" />
          <span style="margin-left: 8px; color: #ff6b00;">正数=拉高N点，负数=拉低N点（与目标价/收益率三选一，推荐）</span>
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
      <div class="contract-kline-preview-panel">
        <div class="contract-kline-preview-title">拉盘/砸盘 K线时长演变（{{ controlDialog.durationMinutes }} 分钟）</div>
        <KlinePreview v-if="contractPreview" v-bind="contractPreview" :height="330" />
        <div class="contract-kline-preview-empty" v-else>
          填写「目标价 / 拉高拉低点数 / 目标收益率」后，这里会显示该合约订单的模拟K线走势
        </div>
      </div>
      <template #footer>
        <el-button @click="controlDialog.visible = false">取消</el-button>
        <el-button v-if="controlDialog.active" type="warning" @click="cancelControl">取消单控</el-button>
        <el-button type="primary" @click="submitControl">保存单控</el-button>
      </template>
    </el-dialog>

    </el-card>
    <DicDialog ref="dicDialogRef" @refresh="getPage()"/>
  </div>
</template>

<script setup lang="ts" name="orderEntrustPage">
import {computed, defineAsyncComponent, reactive, onMounted, ref} from 'vue';
import KlinePreview from '/@/components/klinePreview/KlinePreview.vue';
import {ElMessageBox, ElMessage} from 'element-plus';
import {useSwapApi} from '/@/api/swap';
import dtime from 'time-formater'
import { formatDate } from '/@/utils/formatTime';
import {Session} from "/@/utils/storage";
import {fa} from "element-plus/es/locale";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/swap/addSwapCoin.vue'));

// 定义变量内容
const dicDialogRef = ref();
const seconds = ref("");
const statusId = ref("");
const entrustTypeList = [{id: "", name: "请选择委托分类"}, {id: 0, name: "开仓"}, {id: 1, name: "平仓"}];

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
let coinList=reactive([]);
let searchForm= reactive({
      status: "",
      type: null,
      direction:"",
      entrustType:null,
      memberId: null,
      contractId: "",
      volume: null,
      startTime: null,
      endTime: null,
      isFromSpot: null,
      isBlast: null,
      profitAndLoss: null,
      phone: null,
      email: "",
      pageNo: 1,
      pageSize: 10
});

const getCoinList=(pageIndex:any)=> {
      useSwapApi().queryContractCoinList({ pageNo: pageIndex, pageSize: 50}).then( res => {
    coinList = res.data;
    console.log("合约交易对==>"+JSON.stringify(coinList));
      });
}
const resetFn=()=>{
  searchForm.email=""
  getPage()
}
const getPage = () => {
  state.tableData.loading = true;
  useSwapApi().swapOrderPage({
    pageNo: state.tableData.param.pageNum,
    pageSize: state.tableData.param.pageSize,
    status: searchForm.status,
    type: searchForm.type,
    direction: searchForm.direction,
    entrustType: searchForm.entrustType,
    memberId: searchForm.memberId,
    contractId: searchForm.contractId,
    volume: searchForm.volume,
    startTime: searchForm.startTime,
    endTime: searchForm.endTime,
    isFromSpot: searchForm.isFromSpot,
    isBlast: searchForm.isBlast,
    profitAndLoss: searchForm.profitAndLoss,
    phone: searchForm.phone,
    email: searchForm.email,
  }).then(res => {
    let data = res.data.records;
    let count = res.data.total;
    state.tableData.data = data;
    for (let i = 0; i < data.length; i++) {
      data[i].index = i + 1;
    }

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

const onRowDel = (row: RowDicType) => {
  ElMessageBox.confirm(`此操作将永久删除这条记录吗，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    deleteFn(row.id);


  })
      .catch(() => {
      });
};
const deleteFn = (id: number) => {
  useOptionApi().delOptionConfig({
    "id": id,
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0) {
      ElMessage.success("删除成功");
      setTimeout(() => {
        getPage();
      }, 500);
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
// ---------------- 永续合约单控 ----------------
const controlDialog = reactive({
  visible: false,
  orderId: 0,
  account: '',
  symbol: '',
  direction: 0,
  openPrice: 0,
  leverage: 0,
  targetPrice: null as any,
  points: null as any,
  targetRate: 30 as any,
  durationMinutes: 10,
  trend: 'auto',
  pushMarket: 1,
  remark: '',
  active: false,
});
const contractPreview = computed(() => {
  const open = Number(controlDialog.openPrice);
  if (!Number.isFinite(open) || open <= 0) return null;
  const tp = Number(controlDialog.targetPrice);
  const pts = Number(controlDialog.points);
  const rate = Number(controlDialog.targetRate);
  let target: number | null = null;
  if (Number.isFinite(tp) && tp > 0) {
    target = tp;
  } else if (Number.isFinite(pts) && pts !== 0) {
    target = open + pts;
  } else if (Number.isFinite(rate) && rate !== 0) {
    const dir = controlDialog.direction === 0 ? 1 : -1;
    const lev = Number(controlDialog.leverage) || 20;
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
  controlDialog.orderId = row.id;
  controlDialog.account = row.account || '';
  controlDialog.symbol = row.coinSymbol || row.symbol || '';
  controlDialog.direction = row.direction == null ? 0 : Number(row.direction);
  controlDialog.openPrice = Number(row.openPrice || 0);
  controlDialog.leverage = Number(row.leverage || 0);
  controlDialog.targetPrice = null;
  controlDialog.points = null;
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
      controlDialog.points = d.points;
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
  const hasPoints = controlDialog.points !== null && controlDialog.points !== undefined && controlDialog.points !== '' && Number(controlDialog.points) !== 0;
  const hasPrice = controlDialog.targetPrice !== null && controlDialog.targetPrice !== undefined && controlDialog.targetPrice !== '';
  const hasRate = controlDialog.targetRate !== null && controlDialog.targetRate !== undefined && controlDialog.targetRate !== '';
  if (!hasPoints && !hasPrice && !hasRate) {
    ElMessage.error('请填写目标价、目标收益率或拉高/拉低点数');
    return;
  }
  useSwapApi().contractControlSave({
    orderId: controlDialog.orderId,
    targetPrice: hasPoints ? null : controlDialog.targetPrice,
    points: hasPoints ? controlDialog.points : null,
    targetRate: hasPoints ? null : controlDialog.targetRate,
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
onMounted(() => {

  getCoinList(1);
  setTimeout(() => {
    getPage();
  }, 500);
});
</script>
<style scoped>
.demo-date-picker {
  display: flex;
  flex-direction: row-reverse;
  width: 100%;
  padding: 0;
  flex-wrap: wrap;
}

.demo-date-picker .block {
  padding: 30px 0;
  text-align: center;
  border-right: solid 1px var(--el-border-color);
  flex: 1;
}

.demo-date-picker .block:last-child {
  border-right: none;
}

.demo-date-picker .demonstration {
  display: block;
  color: var(--el-text-color-secondary);
  font-size: 14px;
  margin-bottom: 20px;
}
</style>

<style scoped>
.contract-kline-preview-panel {
  margin-top: 14px;
  padding: 10px;
  background: #fafafa;
  border: 1px solid #ebeef5;
  border-radius: 6px;
}
.contract-kline-preview-title {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 8px;
}
.contract-kline-preview-empty {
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
