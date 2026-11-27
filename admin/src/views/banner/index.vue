<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div class="system-user-search mb15">


        <el-button size="default" type="primary" class="ml10" @click="onOpenAddDic('add')">
          <el-icon>
            <ele-FolderAdd />
          </el-icon>
          新增
        </el-button>
      </div>
      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
        <el-table-column type="index" label="序号" width="80" />

        <el-table-column prop="url" label="图片" show-overflow-tooltip>
          <template #default="scope">
               <img :src="scope.row.url" style="width: 40px;height: 20px;"/>
          </template>
        </el-table-column>
        <el-table-column prop="linkUrl" label="内容" show-overflow-tooltip></el-table-column>
        <el-table-column prop="lang" label="语言" show-overflow-tooltip></el-table-column>
        <el-table-column prop="author" label="创建人" show-overflow-tooltip></el-table-column>

        <el-table-column prop="createTime" label="创建时间" show-overflow-tooltip></el-table-column>

        <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>


        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button size="small" text type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>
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
    <BannerDialog ref="dicDialogRef" @refresh="getTableData()" />
  </div>
</template>

<script setup lang="ts" name="banner">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useNewsManageApi } from '/@/api/news';

import {Session} from "/@/utils/storage";
// 引入组件
const BannerDialog = defineAsyncComponent(() => import('/@/views/banner/AddBanner.vue'));
const  cId=ref();
const  lang=ref();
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
let  newsCatList=reactive<NewsCateType>({"id":0,"name":"请选择"});
let lang_list=reactive({});


const getPage = () => {
  state.tableData.loading = true;
  useNewsManageApi().bannerPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "cId":cId.value
  }).then(res => {

    //console.log(JSON.stringify(res));

    let count=res.data.total;
    state.tableData.data = res.data.records;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 500);


  }).catch(err => {

  })
}


const newsCateList = () => {
  // useNewsManageApi().newsCateList({}).then(res => {
  //   newsCatList=res.cate;
  //   lang_list=res.lang_list;
  //   //console.log(JSON.stringify(newsCatList));
  // }).catch(err => {
  //
  // })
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
const onRowDel = (row: RowDicType) => {
  ElMessageBox.confirm(`此操作将永久删除字典名称：“${row.dicName}”，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  })
      .then(() => {
        getTableData();
        ElMessage.success('删除成功');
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
  newsCateList();
  getPage();
});
</script>
