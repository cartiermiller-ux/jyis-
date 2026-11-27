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


          <el-select v-model="parent_id" placeholder="请选择主管" size="default" style="width: 160px;margin-left: 5px;">
            <el-option value="">请选择主管</el-option>
            <el-option
                v-for="item2 in parentList"
                :key="item2.id"
                :label="item2.username"
                :value="item2.id"
            />
          </el-select>


            <el-date-picker
                v-model="opdate"
                type="date"
                placeholder="选择日期"
                :size="size"
                style="width: 160px;margin-left: 5px;"
            />


          <el-input size="default" placeholder="搜索客服" style="max-width: 160px;margin-left: 5px;" v-model="account"  class="m-2"> </el-input>

          <el-select v-model="status_id" placeholder="用户状态" size="default" style="width: 120px;margin-left: 5px;"  class="m-2">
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

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
        <!--
        <el-table-column type="index" label="编号" width="80" />
        -->
        <el-table-column prop="id" label="编号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="group_name" label="分组" show-overflow-tooltip></el-table-column>
        <el-table-column prop="username" label="客服" show-overflow-tooltip></el-table-column>


        <el-table-column label="今日" width="100">
          <template #default="scope">
            <p>发送:0</p>
            <p>接收:0</p>
          </template>
        </el-table-column>

        <el-table-column label="昨日" width="100">
          <template #default="scope">
            <p>发送:0</p>
            <p>接收:0</p>
          </template>
        </el-table-column>


        <el-table-column prop="create_date" label="未读消息" show-overflow-tooltip  width="90"></el-table-column>

        <el-table-column prop="create_date" label="注册时间" show-overflow-tooltip width="180" align="center"></el-table-column>


        <el-table-column prop="statusZH" label="状态" show-overflow-tooltip></el-table-column>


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

<script setup lang="ts" name="SalesmanPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import { useSendLogManageApi } from '/@/api/sendlog';
import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/salesman/AddSalesman.vue'));
const size = ref<'default' | 'large' | 'small'>('default')

// 定义变量内容
const dicDialogRef = ref();
const account=ref("");
const status_id=ref("");
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];
const parent_id=ref("");
const group_id=ref("");
const  opdate=ref('');

let  parentList=reactive<ManagerType>({id:0,username:"请选择"});
let  groupList=reactive<ManagerType>({id:0,username:"请选择"});
const getManagerList = () => {
  useManagerManageApi().getManagerList({}).then(res => {

    parentList=res.message;

    console.log(JSON.stringify(parentList));
  }).catch(err => {

  })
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
  useSendLogManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "limit": state.tableData.param.pageSize,
    "parent_id":parent_id.value,

  }).then(res => {
    let data=res.data;
    let count=res.count;
    state.tableData.data = data;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 500);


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
  setTimeout(() => {
    state.tableData.loading = false;
  }, 500);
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
  getManagerList();
  getPage();
});
</script>
