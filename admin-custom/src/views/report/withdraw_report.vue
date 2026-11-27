<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">

        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span style="flex: 1;margin-top: 6px;">日期:</span>
          <el-date-picker
              style="height: 32px;width: 280px;margin-left: 10px;padding-top: 2px;"
              v-model="dateModel"
              type="daterange"
              format="YYYY-MM-DD"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期">
          </el-date-picker>
          <span style="margin-top: 10px;margin-left: 25px;">订单号:</span>
          <el-input size="default" placeholder="请输入订单号" style="max-width: 180px;height: 32px;margin-left: 10px;"
                    v-model="transactionNumber" class="m-2"></el-input>
          <span style="margin-top: 10px;margin-left: 25px;">会员账号:</span>
          <el-input size="default" placeholder="请输入会员账号" style="max-width: 180px;height: 32px;margin-left: 10px;"
                    v-model="memberWallet" class="m-2"></el-input>
          <el-button size="default" type="primary" class="ml10" style="margin-left: 10px;" @click="getPage()">
            <el-icon>
              <ele-Search/>
            </el-icon>
            查询
          </el-button>
          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="会员ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="account" label="用户账号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="userId" label="会员ID" show-overflow-tooltip></el-table-column>

        <el-table-column prop="orderNo" label="订单号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="coin" label="币种" show-overflow-tooltip></el-table-column>




        <el-table-column prop="changeVal" label="提现数量" show-overflow-tooltip></el-table-column>

        <el-table-column prop="fee" label="提币手续费" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.fee}}&nbsp;{{scope.row.unit}}
          </template>
        </el-table-column>
        <el-table-column prop="arriveAmount" label="实际到账" show-overflow-tooltip></el-table-column>



        <el-table-column prop="receiveAddress" label="提现方式" show-overflow-tooltip align="center">
          <template #default="scope">

              后台管理员提现

          </template>

        </el-table-column>









        <el-table-column prop="createTime" label="提现时间" show-overflow-tooltip></el-table-column>


        <el-table-column prop="remarks" label="备注" show-overflow-tooltip></el-table-column>


        <el-table-column label="操作" width="200" fixed="right">
          <template #default="scope">
            <el-button size="small" type="success" @click="onOpenEditDic('edit', scope.row)">查看</el-button>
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

<script setup lang="ts" name="withdraw_report">
import {defineAsyncComponent, reactive, onMounted, ref} from 'vue';
import {ElMessageBox, ElMessage} from 'element-plus';
import {useWithdrawManageApi} from '/@/api/withdraw';

import {Session} from "/@/utils/storage";
import {formatDate} from "/@/utils/formatTime";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/withdraw/WithdrawDialog.vue'));

// 定义变量内容
const dicDialogRef = ref();
const memberWallet = ref("");
const status_id = ref("");
const statusList = [{id: -1, name: "所有状态"}, {id: 1, name: "启用"}, {id: 0, name: "停用"}];
const dateModel = ref('');
const transactionNumber = ref("");

const filterSearch=reactive({
  pageNo: 1,
      pageSize: 10,
      account: "",
      memberId: "",
      address: "",
      unit: "",
      isAuto: null,
      status: null,
      orderSn: "",
      fromDate:"",
      endDate:""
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
const  resetFn = () => {
  dateModel.value="";
  transactionNumber.value="";
  memberWallet.value="";

}
const getPage = () => {
  let arr = dateModel.value;
  console.log(arr.length);
  let fromDate = "";
  let endDate = "";
  if (arr != null) {
    if (arr.length == 2) {
      fromDate = formatDate(new Date(arr[0]), 'YYYY-mm-dd HH:MM:SS');
      filterSearch.fromDate=fromDate;

      console.log("fromDate==>"+fromDate);
      endDate = formatDate(new Date(arr[1]), 'YYYY-mm-dd HH:MM:SS');
      console.log("endDate==>"+endDate);
      filterSearch.endDate=endDate;
    }
  }
  state.tableData.loading = true;
  useWithdrawManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "orderNo":transactionNumber.value,
    "fromDate":fromDate,
    "endDate":endDate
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
const onSuccess = (row: RowDicType) => {
  ElMessageBox.confirm(`请确认通过提币申请吗?，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    auditFn(row.id, 1);
  }).catch(() => {
  });
};
const onFail = (row: RowDicType) => {
  ElMessageBox.confirm(`请确认拒绝提币申请吗?，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    auditFn(row.id, -1);
  }).catch(() => {
  });
};

const auditFn = (id: number, status: number) => {
  useWithdrawManageApi().audit({
    "id": id,
    "status": status
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0) {
      ElMessage.success(res.msg);
      setTimeout(() => {
        getPage();
      }, 0);
    } else {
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
