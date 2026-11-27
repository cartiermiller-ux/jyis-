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

<script setup lang="ts" name="position_list">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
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
// 页面加载时
onMounted(() => {
  getPage();
});
</script>
