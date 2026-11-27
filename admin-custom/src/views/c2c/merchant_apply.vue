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
          <span style="margin-top: 10px;margin-left: 25px;">商家账号:</span>
          <el-input size="default" placeholder="请输入商家账号" style="max-width: 180px;height: 32px;margin-left: 10px;"
                    v-model="account" class="m-2"></el-input>
          <!--
          <span style="margin-left: 25px;">申请类别:</span>
          <el-select v-model="traderCategory" placeholder="请选择交易员类别" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in memberTypeList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
          -->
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

        <el-table-column prop="uid" label="商家ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="account" label="商家账号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="mobile" label="电话" show-overflow-tooltip width="150px">
        </el-table-column>
        <el-table-column prop="bond" label="押金(USDT)" show-overflow-tooltip></el-table-column>
        <el-table-column prop="name" label="商家名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="logo" label="头像" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="scope.row.logo">
              <img :src="scope.row.logo" style="width: 24px;height: 24px;cursor: pointer;border-radius: 11px;" @click="windowOpen(scope.row.logo)">
            </template>

          </template>
        </el-table-column>

        <el-table-column prop="createDate" label="申请日期" show-overflow-tooltip></el-table-column>
        <el-table-column prop="joinDate" label="通过日期" show-overflow-tooltip width="150px">
        </el-table-column>






        <el-table-column prop="invitationCode" label="状态" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="scope.row.status == 0 ">
              待审核
            </template>
            <template v-else-if="scope.row.status == 1 ">
              审核通过
            </template>
            <template v-else-if="scope.row.status == 7 ">
              已拉黑
            </template>


          </template>
        </el-table-column>



        <el-table-column prop="remarks" label="备注" show-overflow-tooltip></el-table-column>


        <el-table-column label="操作" width="200" fixed="right">
          <template #default="scope">
            <el-button size="small" type="success" @click="onOpenEditDic('edit', scope.row)">查看</el-button>
            <el-button size="small" type="primary" @click="onSuccess(scope.row)">通过</el-button>
            <el-button size="small" type="danger" @click="onFail(scope.row)">拒绝</el-button>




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

<script setup lang="ts" name="trader_apply">
import {defineAsyncComponent, reactive, onMounted, ref} from 'vue';
import {ElMessageBox, ElMessage} from 'element-plus';
import {useC2CApi} from '/@/api/c2c';

import {Session} from "/@/utils/storage";
import {formatDate} from "/@/utils/formatTime";
import {useCopyTradeApi} from "/@/api/copytrade";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/c2c/C2CMerchantDialog.vue'));

// 定义变量内容
const dicDialogRef = ref();
const memberWallet = ref("");
const account = ref("");
const memberTypeList=[{id:"",name:"请选择"},{id:0,name:"合约交易员"},{id:1,name:"衍生品交易员"}];
const dateModel = ref('');
const traderCategory = ref("");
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
  traderCategory.value="";
  account.value="";
  getPage();

}
const windowOpen = (url) =>{
  window.open(url);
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
  useC2CApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "status": 0,
    "account":account.value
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
  ElMessageBox.confirm(`请确认拉黑该商家吗?，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    auditFn(row.id,1);
  }).catch(() => {
  });
};

const auditFn = (id: number, status: number) => {
  useC2CApi().audit({
    "id": id,
    "status": status
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0) {
      ElMessage.success(res.message);
      setTimeout(() => {
        getPage();
      }, 0);
    } else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}
const onFail = (row: RowDicType) => {
  ElMessageBox.confirm(`请确认拒绝交易员申请吗?，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    auditFn(row.id, -1);
  }).catch(() => {
  });
};

const blockFn = (id: number) => {
  useC2CApi().block({
    "id": id,
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0) {
      ElMessage.success(res.message);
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
