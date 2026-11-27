<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width:80px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenAddDic('add')">

            新增币种
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>币种名称:</span>
          <el-input size="default" placeholder="请输入币种名称" style="max-width: 180px;margin-left: 10px;" v-model="name"  class="m-2"> </el-input>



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
        <el-table-column prop="id" label="币种ID" show-overflow-tooltip></el-table-column>
        <el-table-column prop="name" label="名称" show-overflow-tooltip width="80px"></el-table-column>

        <el-table-column prop="sort" label="排序" show-overflow-tooltip>

        </el-table-column>


        <el-table-column prop="canWithdraw" label="提币" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.canWithdraw == 1">
              是
            </template>
            <template v-else>
              否
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="canWithdraw" label="充币" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.canRecharge == 1">
              是
            </template>
            <template v-else>
              否
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="status" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.isDisplay == 1">
              <span style="background: #19BE6B;color: #ffffff;padding: 5px;font-size: 12px;border-radius: 4px;">启用</span>
            </template>
            <template v-else>
              禁用
            </template>
          </template>
        </el-table-column>






<!--        <el-table-column prop="blockHeight" label="区块高度" show-overflow-tooltip></el-table-column>-->

<!--        <el-table-column prop="allBalance" label="会员总余额" show-overflow-tooltip></el-table-column>-->
<!--        <el-table-column prop="hotAllBalance" label="钱包余额" show-overflow-tooltip>-->

<!--        </el-table-column>-->
<!--        <el-table-column prop="coldWalletAddress" label="冷钱包地址" show-overflow-tooltip>-->
<!--        </el-table-column>-->

<!--        <el-table-column prop="depositAddress" label="充值地址" show-overflow-tooltip align="center">-->
<!--          <template #default="scope">-->
<!--            <template v-if="scope.row.accountType=== 1">-->
<!--              {{scope.row.depositAddress}}-->
<!--            </template>-->
<!--            <template v-else>-->

<!--            </template>-->
<!--          </template>-->
<!--        </el-table-column>-->



        <el-table-column label="操作" width="100"  fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenDetailDiglog('edit',scope.row)">操作</el-button>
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

    <CoinDialog ref="coinDialogRef" @refresh="getPage()" />
  </div>
</template>

<script setup lang="ts" name="CoinPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useCoinManageApi } from '/@/api/coin';

import {Session} from "/@/utils/storage";
// 引入组件
const CoinDialog = defineAsyncComponent(() => import('/@/views/system/coin/AddCoin.vue'));


// 定义变量内容
const dicDialogRef = ref();
const coinDialogRef=ref();

const name= ref("");
const id= ref("");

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
  name.value="";
  getPage();
}
const getPage = () => {
  state.tableData.loading = true;
  useCoinManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "name":name.value,
    "id":id.value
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
  coinDialogRef.value.openDialog(type,row);
};

// 打开新增字典弹窗
const onOpenAddDic = (type: string) => {
  coinDialogRef.value.openDialog(type,null);
};
// 打开修改字典弹窗
const onOpenEditDic = (type: string, row: RowDicType) => {
  dicDialogRef.value.openDialog(row,type);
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
