<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenAddDic('add')">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新增
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>币种名称</span>
          <el-input size="default" placeholder="请输入币种名称" style="max-width: 180px;margin-left: 10px;" v-model="filterSearch.symbol"  class="m-2"> </el-input>


          <span style="margin-left: 25px;">输赢</span>
          <el-select v-model="winLose" placeholder="管理员状态" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in statusList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
          <span style="margin-left: 25px;">订单状态:</span>
          <el-select v-model="order_status" placeholder="请选择订单状态" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in statusList"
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

          <el-button size="default" type="info" class="ml10"  @click="resetFn"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="symbol" label="交易对" show-overflow-tooltip>
          <template #default="scope">
            <span style="font-weight: 700;">{{scope.row.symbol}}</span>
          </template>
        </el-table-column>
        <el-table-column prop="marketBuySellText" label="市价买卖" show-overflow-tooltip>
        </el-table-column>

        <el-table-column prop="enableBuySellStr" label="可买卖" show-overflow-tooltip>

        </el-table-column>
        <el-table-column prop="amount" label="显示" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.visible == '1' ">
              <span style="color: #42b983">是</span>
            </template>
            <template v-else>
              <span style="color: #FF0000">否</span>
            </template>
          </template>
        </el-table-column>


        <el-table-column prop="amount" label="可交易" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.exchangeable == '1' ">
              <span style="color: #42b983">是</span>
            </template>
            <template v-else>
              <span style="color: #FF0000">否</span>
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="amount" label="机器人" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.robotType == '1' ">
              <span style="color: #42b983">控盘</span>
            </template>

          </template>
        </el-table-column>




        <el-table-column prop="exEngineStatus" label="挂单类型" show-overflow-tooltip width="150px">
          <template #default="scope">
            <template v-if="scope.row.exEngineStatus == '1' ">
              设置
            </template>
            <template v-else>
              新建
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="engineStatus" label="交易引擎" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.engineStatus == '1' ">
              运行中
            </template>
            <template v-else-if="scope.row.engineStatus == '2' ">
              暂停中
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="price" label="挂单价格" show-overflow-tooltip>

        </el-table-column>



        <el-table-column prop="rewardAmount" label="挂单时间" show-overflow-tooltip>
          <template #default="scope">
            {{dtime(scope.row.time).format('YYYY-MM-DD HH:mm:ss')}}
          </template>
        </el-table-column>


        <el-table-column prop="status" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.status == 'TRADING' ">
              交易中
            </template>
            <template v-else-if="scope.row.status == 'COMPLETED' ">
              已完成
            </template>
            <template v-else-if="scope.row.status == 'CANCELED' ">
              已取消
            </template>



          </template>

        </el-table-column>

        <el-table-column label="操作" width="180">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>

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
    </el-card>
    <DicDialog ref="dicDialogRef" @refresh="getPage()" />
  </div>
</template>

<script setup lang="ts" name="bbSetting">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useExchangeCoinApi } from '/@/api/exchange/coin';
import dtime from 'time-formater'
import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/exchange/addSpotCoin.vue'));

// 定义变量内容
const dicDialogRef = ref();
const account=ref("");
const order_status=ref("");
const winLose=ref("");
const statusList=[{id:"",name:"所有状态"},{id:1,name:"已结算"},{id:0,name:"待结算"}];
const filterSearch=reactive({
  robotOrder:'',//是否包含机器人
  symbol: '',
  orderDirection: '',
  type: '',
  orderId: '',
  memberId: '',
  baseSymbol: '',
  minPrice: '',
  maxPrice: '',
  status: '',
  pageNo: 1,
  pageSize: 10,
  completed: 0 //0是委托订单1是历史订单
});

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
const resetFn= ()=>{
  filterSearch.symbol="";
  getPage();
}
const getPage = () => {
  state.tableData.loading = true;
  useExchangeCoinApi().page(
      filterSearch,
      {
        "pageNo": state.tableData.param.pageNum,
        "pageSize": state.tableData.param.pageSize,
      }).then(res => {
    let data=res.data.records;
    for (let i=0;i<data.length;i++){
       let po=data[i];
       let marketBuyText="✖";
       let marketSellText="✖"
       if (po.enableMarketBuy==1){
         marketBuyText="☑";
       }
       if (po.enableMarketSell==1){
         marketSellText="☑";
       }
      let marketBuySellText=marketBuyText + " / " + marketSellText
      data[i].marketBuySellText=marketBuySellText;
       //
      let enableBuySellStr="";
      let enableBuyStr="✖";
      let enableSellStr="✖";
      let enableBuy=po.enableBuy;
      let enableSell=po.enableSell;
      if (enableBuy==1){
        enableBuyStr="☑";
      }
      if (enableSell==1){
        enableSellStr="☑";
      }
      enableBuySellStr=enableBuyStr+"/"+enableSellStr;
      data[i].enableBuySellStr=enableBuySellStr;
    }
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
const cancelOrder = (row:any) => {
  let orderId=row.orderId;
  useExchangeOrderApi().cancelOrder({
    "orderId": orderId,
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code==0){
      ElMessage.success("撤销成功");
      setTimeout(() => {
        getPage();
      }, 500);
    }else {
      ElMessage.error("撤销失败");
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
// 页面加载时
onMounted(() => {
  getPage();
});
</script>
