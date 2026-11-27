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

          <span style="margin-top: 6px;margin-left: 25px;">代理账号:</span>
          <el-input size="default" placeholder="请输入会员账户" style="max-width: 180px;margin-left: 10px;" v-model="account"  class="m-2"> </el-input>



          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
        <el-table-column prop="id" label="ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="walletAccount" label="代理账号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="parentId" label="所属上级" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="!scope.row.parentId">
              无
            </template>
            <template v-else>
              {{scope.row.parentId}}
            </template>
          </template>
        </el-table-column>



        <el-table-column prop="invitationCode" label="代理类型" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="invitationCode" label="邀请码" show-overflow-tooltip  align="center">

        </el-table-column>


        <el-table-column prop="invitationCode" label="下级代理" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="invitationCode" label="下级员工" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="invitationCode" label="下级会员" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="invitationCode" label="代理佣金USDT" show-overflow-tooltip  align="center">

        </el-table-column>
        <el-table-column prop="invitationCode" label="代理总余额USDT" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="invitationCode" label="代理总充值USDT" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="invitationCode" label="代理总提现USDT" show-overflow-tooltip  align="center">

        </el-table-column>


        <el-table-column prop="status" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.status == '1' ">
              启用
            </template>
            <template v-else>
              禁用
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="createTime" label="下级代理数量" show-overflow-tooltip></el-table-column>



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

  </div>
</template>

<script setup lang="ts" name="agent_report">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import {Session} from "/@/utils/storage";
// 引入组件


// 定义变量内容
const dicDialogRef = ref();
const account=ref("");
const status_id=ref("");
const statusList=[{id:-1,name:"所有状态"},{id:1,name:"启用"},{id:0,name:"停用"}];
const dateModel=ref("");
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
  useManagerManageApi().page({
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
// 删除字典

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
