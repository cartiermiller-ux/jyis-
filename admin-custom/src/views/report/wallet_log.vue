<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">

        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;display: flex;justify-content:flex-end;">
          <div>
            <span style="flex: 1;margin-top: 6px;">日期:</span>
            <el-date-picker
                style="height: 32px;width: 280px;margin-left: 10px;"
                v-model="dateModel"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期">
            </el-date-picker>
          </div>

          <span style="margin-top: 6px;margin-left: 25px;">会员账户:</span>
          <el-input size="default" placeholder="请输入会员账户" style="max-width: 180px;margin-left: 10px;" v-model="account"  class="m-2"> </el-input>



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

        <el-table-column prop="id" label="会员id" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="account" label="会员账号" show-overflow-tooltip width="380"></el-table-column>
<!--        <el-table-column prop="memberType" label="用户类型" show-overflow-tooltip></el-table-column>-->
        <el-table-column prop="beforeBalance" label="帐变前余额" show-overflow-tooltip></el-table-column>
        <el-table-column prop="afterBalance" label="帐变后余额" show-overflow-tooltip></el-table-column>

        <el-table-column prop="businessType" label="业务类型" show-overflow-tooltip width="150px">

          <template #default="scope">
            <template v-if="scope.row.businessType == 'deposit' ">
              充值
            </template>
            <template v-else-if="scope.row.businessType == 'withdraw' ">
              提现
            </template>
            <template v-else>
              交易
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="orderNo" label="订单号" show-overflow-tooltip></el-table-column>




        <el-table-column prop="createTime" label="帐变时间" show-overflow-tooltip></el-table-column>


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

<script setup lang="ts" name="wallet_log">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import {Session} from "/@/utils/storage";
import {useWithdrawManageApi} from "/@/api/withdraw";
import {formatDate} from "/@/utils/formatTime";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/manager/AddManager.vue'));

// 定义变量内容
const dicDialogRef = ref();
const account=ref("");
const status_id=ref("");
const statusList=[{id:-1,name:"所有状态"},{id:1,name:"启用"},{id:0,name:"停用"}];
const dateModel=ref("");
const memberId=ref("");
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
const resetFn=()=>{
  account.value="";
  getPage();
}
const getPage = () => {
  state.tableData.loading = true;
  //
  let arr = dateModel.value;
  console.log(arr.length);
  let fromDate = "";
  let endDate = "";
  if (arr != null) {
    if (arr.length == 2) {
      fromDate = formatDate(new Date(arr[0]), 'YYYY-mm-dd');
      console.log(fromDate);
      endDate = formatDate(new Date(arr[1]), 'YYYY-mm-dd');
    }
  }
  //
  useWithdrawManageApi().walletLogPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "status_id":status_id.value,
    "memberId":memberId.value,
    "fromDate":fromDate,
    "endDate":endDate,
    "account":account.value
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
      }, 500);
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
