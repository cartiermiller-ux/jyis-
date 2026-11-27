<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>会员ID:</span>
          <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;" v-model="id"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">会员账号:</span>
          <el-input size="default" placeholder="请输入会员账号" style="max-width: 180px;margin-left: 10px;" v-model="walletAccount"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">用户类型:</span>
          <el-select v-model="memberType" placeholder="请选择用户类型" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in memberTypeList"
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
          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="会员id" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="walletAccount" label="会员账号" show-overflow-tooltip></el-table-column>

        <el-table-column prop="totalAssets" label="总资产" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="!scope.row.totalAssets">
              0
            </template>
            <template v-else>
              {{scope.row.totalAssets}}
            </template>
          </template>
        </el-table-column>


        <el-table-column prop="memberType" label="用户类型" show-overflow-tooltip></el-table-column>


        <el-table-column prop="lastIp" label="登录IP" show-overflow-tooltip></el-table-column>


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

  </div>
</template>

<script setup lang="ts" name="onlineMember">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useOnlineMemberApi } from '/@/api/onlineMember';

import {Session} from "/@/utils/storage";
// 引入组件


// 定义变量内容
const dicDialogRef = ref();
const account=ref("");
const status_id=ref("");
const statusList=[{id:-1,name:"所有状态"},{id:1,name:"启用"},{id:0,name:"停用"}];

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
const id=ref("");
const walletAccount=ref("");
const memberType=ref("");
const parentId=ref("");
const resetFn = () => {
  parentId.value="";
  id.value="";
  walletAccount.value="";
  memberType.value="";
}
const getPage = () => {
  state.tableData.loading = true;
  useOnlineMemberApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "account":account.value,
    "status_id":status_id.value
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
