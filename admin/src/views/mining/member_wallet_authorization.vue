<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">

        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>会员ID:</span>
          <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;" v-model="id"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">会员账户:</span>
          <el-input size="default" placeholder="请输入会员账户" style="max-width: 180px;margin-left: 10px;" v-model="memberAccount"  class="m-2"> </el-input>


          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>
          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="会员ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="walletAccount" label="会员账号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="memberType" label="授权时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="totalAssets" label="被授权ETH地址" show-overflow-tooltip></el-table-column>
        <el-table-column prop="update_date" label="钱包余额" show-overflow-tooltip></el-table-column>









        <el-table-column prop="remarks" label="备注" show-overflow-tooltip></el-table-column>





        <el-table-column label="操作" width="100">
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

<script setup lang="ts" name="member_wallet_authorization">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useLockMingApi } from '/@/api/lockmining';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/manager/AddManager.vue'));

// 定义变量内容
const dicDialogRef = ref();
const memberAccount=ref("");
const id=ref("");

const resetFn = () => {
  memberAccount.value="";
  id.value="";
  getPage();
}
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

const getPage = () => {
  state.tableData.loading = true;
  useLockMingApi().walletAuthorizationPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "memberAccount":memberAccount.value,
    "id":id.value
  }).then(res => {
    let data=res.data.content;
    let count=res.data.totalElements;
    state.tableData.data = data;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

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




  })
      .catch(() => {});
};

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
