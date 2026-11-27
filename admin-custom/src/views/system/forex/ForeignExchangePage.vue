<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">

        <div class="system-user-search mb15">


          <el-button size="default" type="success" class="ml10" @click="onOpenAddDlg('add')">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新建
          </el-button>
        </div>


        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>外汇交易对:</span>
          <el-input size="default" placeholder="请输入外汇交易对" style="max-width: 180px;margin-left: 10px;" v-model="code"  class="m-2"> </el-input>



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

        <el-table-column prop="code" label="交易对"></el-table-column>

        <el-table-column prop="close" label="当前数值" show-overflow-tooltip>

        </el-table-column>

        <el-table-column prop="spread" label="点差" show-overflow-tooltip>

        </el-table-column>
        <el-table-column prop="digits" label="保留几位" show-overflow-tooltip>

        </el-table-column>




        <el-table-column prop="status" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.isopen == 1">
              <span style="background: #19BE6B;color: #ffffff;padding: 5px;font-size: 12px;border-radius: 4px;">启用</span>
            </template>
            <template v-else>
              禁用
            </template>
          </template>
        </el-table-column>






        <el-table-column label="操作" width="100"  fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenDetailDiglog('edit',scope.row)">编辑</el-button>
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

    <EditForex ref="editForexDialogRef" @refresh="getPage()" />
  </div>
</template>

<script setup lang="ts" name="StockPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useForexManageApi } from '/@/api/forex';

import {Session} from "/@/utils/storage";


const EditForex = defineAsyncComponent(() => import('/@/views/system/forex/EditForex.vue'));


const editForexDialogRef=ref();

const code= ref("");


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
const resetFn = () => {
  parentId.value="";
  id.value="";
  walletAccount.value="";
  memberType.value="";
}
const getPage = () => {
  state.tableData.loading = true;
  useForexManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "code":code.value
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

const onOpenDetailDiglog = (type:string,row: RowDicType) => {
  editForexDialogRef.value.openDialog(type,row);
};

const onOpenAddDlg = (type:string) => {
  editForexDialogRef.value.openDialog(type,null);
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
  useForexManageApi().delManager({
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
