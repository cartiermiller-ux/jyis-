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
                    v-model="orderNo" class="m-2"></el-input>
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
        <el-table-column prop="account" label="会员账号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
<!--        <el-table-column prop="agent" label="所属代理" show-overflow-tooltip align="center">-->
<!--          <template #default="scope">-->
<!--            <template v-if="!scope.row.agent">-->
<!--              无-->
<!--            </template>-->
<!--            <template v-else>-->
<!--              {{ scope.row.agent }}-->
<!--            </template>-->
<!--          </template>-->
<!--        </el-table-column>-->

        <el-table-column prop="orderNo" label="订单号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="coinName" label="币种" show-overflow-tooltip></el-table-column>

<!--        <el-table-column prop="statusZH" label="链名称" show-overflow-tooltip width="150px">-->

<!--        </el-table-column>-->


        <el-table-column prop="totalAmount" label="提现数量" show-overflow-tooltip>

        </el-table-column>
        <el-table-column prop="fee" label="提币手续费" show-overflow-tooltip>
          <template #default="scope">
             {{scope.row.fee}}&nbsp;{{scope.row.unit}}
          </template>
        </el-table-column>

        <el-table-column prop="arrivedAmount" label="实际到账" show-overflow-tooltip>

        </el-table-column>


<!--        <el-table-column prop="receiveAddress" label="提现方式" show-overflow-tooltip align="center">-->
<!--          <template #default="scope">-->
<!--            <template v-if="scope.row.isAuto == '0' ">-->
<!--              人工审核提现-->
<!--            </template>-->
<!--            <template v-else>-->
<!--              自动提现-->
<!--            </template>-->
<!--          </template>-->

<!--        </el-table-column>-->

        <el-table-column prop="address" label="提币收款地址" show-overflow-tooltip align="center">

        </el-table-column>


        <el-table-column prop="invitationCode" label="订单状态" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="scope.row.status == '0' ">
              待审核
            </template>
            <template v-else-if="scope.row.status == '1' ">
              <span style="color: #25A750">审核通过</span>
            </template>
            <template v-else-if="scope.row.status == '2' ">
              <span style="color: #ca3f64">审核不通过</span>
            </template>
            <template v-else-if="scope.row.status == '3' ">
              成功
            </template>

          </template>
        </el-table-column>

<!--        <el-table-column prop="totalAssets" label="审核人" show-overflow-tooltip>-->

<!--        </el-table-column>-->


        <el-table-column prop="createTime" label="申请时间" show-overflow-tooltip></el-table-column>


        <el-table-column prop="remarks" label="备注" show-overflow-tooltip></el-table-column>


        <el-table-column label="操作" width="200" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onSuccess(scope.row)"  v-if="scope.row.status == '0' ">通过</el-button>
            <el-button size="small" type="danger" @click="onFail(scope.row)"  v-if="scope.row.status == '0' ">拒绝</el-button>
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

<script setup lang="ts" name="withdraw">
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
const orderNo = ref("");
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
  orderNo.value="";
   memberWallet.value="";
   getPage();

}
const getPage = () => {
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
  state.tableData.loading = true;
  useWithdrawManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "memberWallet": memberWallet.value,
    "orderNo": orderNo.value,
    "fromDate": fromDate,
    "endDate": endDate
  }).then(res => {
    let count = res.data.total;
    state.tableData.data = res.data.records;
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
    auditSuccessn(row.id, 1);
  }).catch(() => {
  });
};
const onFail = (row: RowDicType) => {
  ElMessageBox.confirm(`请确认拒绝提币申请吗?，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    auditFailFn(row.id, -1);
  }).catch(() => {
  });
};

const auditSuccessn = (id: number, status: number) => {
  useWithdrawManageApi().auditSuccess({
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
const auditFailFn = (id: number, status: number) => {
  useWithdrawManageApi().auditFail({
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
