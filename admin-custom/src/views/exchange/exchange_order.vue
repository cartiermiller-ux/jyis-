<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">

        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>会员</span>
          <el-input size="default" placeholder="请会员账号或者会员ID" style="max-width: 180px;margin-left: 10px;"
                    v-model="filterSearch.account" class="m-2"></el-input>


          <span style="margin-left: 25px;">交易对</span>
          <el-input size="default" placeholder="请输入交易对" style="max-width: 180px;margin-left: 10px;"
                    v-model="filterSearch.symbol" class="m-2"></el-input>

          <span style="margin-left: 25px;">订单状态:</span>
          <el-select v-model="filterSearch.status" placeholder="请选择订单状态" size="default"
                     style="width: 150px;margin-left: 10px;" class="m-2">
            <el-option
                v-for="item in statusList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>


          <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search/>
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10" @click="resetFn"> 重置</el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="orderId" label="订单号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="memberId" label="用户ID" show-overflow-tooltip></el-table-column>
        <el-table-column prop="symbol" label="交易对" show-overflow-tooltip>

        </el-table-column>
        <el-table-column prop="amount" label="委托量" show-overflow-tooltip>
        </el-table-column>
        <el-table-column prop="tradedAmount" label="成交量" show-overflow-tooltip>

        </el-table-column>

        <el-table-column prop="betAmount" label="挂单类型" show-overflow-tooltip width="150px">
          <template #default="scope">
            <template v-if="scope.row.type == 'MARKET_PRICE' ">
              市价
            </template>
            <template v-else>
              限价
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="fee" label="订单方向" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.type == 'BUY' ">
              买入
            </template>
            <template v-else>
              卖出
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="price" label="挂单价格" show-overflow-tooltip>

        </el-table-column>


        <el-table-column prop="rewardAmount" label="挂单时间" show-overflow-tooltip>
          <template #default="scope">
            {{ dtime(scope.row.time).format('YYYY-MM-DD HH:mm:ss') }}
          </template>
        </el-table-column>


        <el-table-column prop="status" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.status == 0 ">
              交易中
            </template>
            <template v-else-if="scope.row.status == 1 ">
              <span style="color: #25A750;">已完成</span>
            </template>
            <template v-else-if="scope.row.status == 2 ">
              <span style="color: #ca3f64">已撤销</span>
            </template>


          </template>

        </el-table-column>

        <el-table-column label="操作" width="180">
          <template #default="scope">
<!--            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">明细</el-button>-->
            <template v-if="scope.row.status == 0 ">
              <el-button size="small" type="primary" @click="cancelOrder(scope.row)"
                         style="background: red;border: none">撤销
              </el-button>
            </template>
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
    <DicDialog ref="dicDialogRef" @refresh="getPage()"/>
  </div>
</template>

<script setup lang="ts" name="spotOrder">
import {defineAsyncComponent, reactive, onMounted, ref} from 'vue';
import {ElMessageBox, ElMessage} from 'element-plus';
import {useExchangeOrderApi} from '/@/api/exchange/order';
import dtime from 'time-formater'
import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/manager/AddManager.vue'));

// 定义变量内容
const dicDialogRef = ref();
const account = ref("");
const status = ref("");
const symbol = ref("");
const statusList = [{id: "", name: "所有状态"}, {id: 0, name: "委托中"}, {id: 1, name: "已成交"}, {
  id: 2,
  name: "已撤销"
}];
const filterSearch = reactive({
  robotOrder: '',//是否包含机器人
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
  completed: 0, //0是委托订单1是历史订单
  account: ''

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
const resetFn = () => {
  filterSearch.symbol = "";
  filterSearch.status = "";
  filterSearch.account="";
  getPage();
}
const getPage = () => {
  state.tableData.loading = true;
  useExchangeOrderApi().page(
      filterSearch,
      {
        "pageNo": state.tableData.param.pageNum,
        "pageSize": state.tableData.param.pageSize,
      }).then(res => {
    let data = res.data.records;
    let count = res.data.total;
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
      .catch(() => {
      });
};
const cancelOrder = (row: any) => {
  let orderId = row.orderId;
  useExchangeOrderApi().cancelOrder({
    "orderId": orderId,
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0) {
      ElMessage.success("撤销成功");
      setTimeout(() => {
        getPage();
      }, 500);
    } else {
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
