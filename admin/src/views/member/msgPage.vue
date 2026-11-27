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

          <span style="margin-left: 25px;">用户id</span>
          <el-input size="default" placeholder="请输入用户id" style="max-width: 180px;margin-left: 10px;"  v-model="uid"> </el-input>
          <span style="margin-left: 25px;">用户账号</span>
          <el-input size="default" placeholder="请输入用户账号" style="max-width: 180px;margin-left: 10px;"  v-model="email"> </el-input>

          <el-button size="default" type="primary" class="ml10" @click="getPage">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>
          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
        <el-table-column type="index" label="序号" width="80" />
        <el-table-column prop="title" label="标题" show-overflow-tooltip></el-table-column>

        <el-table-column prop="receiverId" label="用户id" show-overflow-tooltip></el-table-column>
        <el-table-column prop="email" label="用户email" show-overflow-tooltip></el-table-column>
        <el-table-column prop="createTime" label="创建时间" show-overflow-tooltip></el-table-column>

        <el-table-column prop="updateTime" label="最后修改时间" show-overflow-tooltip></el-table-column>


        <el-table-column label="操作" width="100">
          <template #default="scope">
<!--            <el-button size="small" text type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>-->
            <el-button size="small" text type="primary" @click="onRowDel(scope.row)">删除</el-button>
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

<script setup lang="ts" name="msgPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useMsgApi } from '/@/api/msg';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/member/AddMsg.vue'));
const  cId=ref("");
const  lang=ref("");
const keyword=ref("");
// 定义变量内容
const dicDialogRef = ref();
const state = reactive<SysDicState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
      cId: cId.value,
    },
  },
});
const uid=ref("");
const email=ref("");

const resetFn = () => {
  uid.value="";
  email.value="";
  getPage();
}

const getPage = () => {
  state.tableData.loading = true;
  useMsgApi().msgPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "uid":uid.value,
    "email":email.value
  }).then(res => {

    let data = res.data.records;
    let count = res.data.total;
    state.tableData.data = data;
    for (let i = 0; i < data.length; i++) {
      data[i].index = i + 1;
    }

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
  setTimeout(() => {
    state.tableData.loading = false;
  }, 0);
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
  ElMessageBox.confirm(`此操作将永久删除公告：“${row.title}”，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  })
      .then(() => {
        useMsgApi().delMessage({
          "id":row.id
        }).then(res => {
          getPage();
          ElMessage.success('删除成功');
        });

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
