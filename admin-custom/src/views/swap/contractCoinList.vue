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
          <span>时间:</span>
          <el-input size="default" placeholder="请输入秒数" style="max-width: 180px;margin-left: 10px;" v-model="seconds"  class="m-2"> </el-input>
          <span style="margin-left: 25px;">状态:</span>
          <el-select v-model="statusId" placeholder="状态" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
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

          <el-button size="default" type="info" class="ml10"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column label="序号" prop="index" ></el-table-column>

        <el-table-column prop="symbol" label="合约交易对" show-overflow-tooltip align="center" width="120">
          <template #default="scope">
            {{scope.row.symbol}}

          </template>
        </el-table-column>
        <el-table-column prop="shareNumber" label="合约面值" show-overflow-tooltip  align="center">
          <template #default="scope">
            {{scope.row.shareNumber}}&nbsp;{{scope.row.coinSymbol}}/张

          </template>
        </el-table-column>
        <el-table-column prop="enable" label="启用" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="scope.row.enable == '1' ">
              <span style="color:#42b983 ">是</span>
            </template>
            <template v-else>
              <span style="color:#FF0000 ">否</span>
            </template>
          </template>
        </el-table-column>
<!--        <el-table-column prop="visible" label="显示" show-overflow-tooltip align="center">-->
<!--          <template #default="scope">-->
<!--            <template v-if="scope.row.visible == '1' ">-->
<!--              <span style="color:#42b983 ">是</span>-->
<!--            </template>-->
<!--            <template v-else>-->
<!--              <span style="color:#FF0000 ">否</span>-->
<!--            </template>-->
<!--          </template>-->
<!--        </el-table-column>-->

        <!--
        <el-table-column prop="enableOpenBuy" label="开多" show-overflow-tooltip width="150px"  align="center">
          <template #default="scope">
            <template v-if="scope.row.enableOpenBuy == '1' ">
              <span style="color:#42b983 ">是</span>
            </template>
            <template v-else>
              <span style="color:#FF0000 ">否</span>
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="enableOpenSell" label="开空" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.enableOpenSell == '1' ">
              <span style="color:#42b983 ">是</span>
            </template>
            <template v-else>
              <span style="color:#FF0000 ">否</span>
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="enableMarketBuy" label="市价开多" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.enableMarketBuy == '1' ">
              <span style="color:#42b983 ">是</span>
            </template>
            <template v-else>
              <span style="color:#FF0000 ">否</span>
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="enableMarketSell" label="市价开空" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.enableMarketSell == '1' ">
              <span style="color:#42b983 ">是</span>
            </template>
            <template v-else>
              <span style="color:#FF0000 ">否</span>
            </template>
          </template>
        </el-table-column>
        -->

        <el-table-column prop="exchangeable" label="允许交易" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.exchangeable == '1' ">
              <span style="color:#42b983 ">是</span>
            </template>
            <template v-else>
              <span style="color:#FF0000 ">否</span>
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="exchangeable" label="倍数类型" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.leverageType == '1' ">
              离散
            </template>
            <template v-else>
              连续
            </template>
          </template>
        </el-table-column>





        <el-table-column prop="leverage" label="杠杆倍数" show-overflow-tooltip align="center"></el-table-column>

        <el-table-column prop="spreadType" label="滑点类型" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.spreadType == '1' ">
              百分比
            </template>
            <template v-else>
              固定值
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="spreadType" label="滑点值" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            <template v-if="scope.row.spreadType ==1 ">
              {{scope.row.spread * 100 + " %"}}
            </template>
            <template v-else>
              {{scope.row.spread}}
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="intervalHour" label="资金费率周期" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            {{scope.row.intervalHour +" H"}}
          </template>
        </el-table-column>
        <el-table-column prop="feePercent" label="资金费率" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            {{scope.row.feePercent*100 +"%"}}
          </template>
        </el-table-column>
        <el-table-column prop="maintenanceMarginRate" label="最低保证金率" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            {{scope.row.maintenanceMarginRate*100 +"%"}}
          </template>
        </el-table-column>




        <el-table-column label="操作" width="160" align="center" fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>
            <el-button size="small" type="danger" @click="onRowDel(scope.row)">删除</el-button>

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

<script setup lang="ts" name="option_config">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useSwapApi } from '/@/api/swap';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/swap/addSwapCoin.vue'));

// 定义变量内容
const dicDialogRef = ref();
const seconds=ref("");
const statusId=ref("");
const statusList=[{id:"",name:"请选择状态"},{id:1,name:"启用"},{id:0,name:"禁用"}];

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
const indexMethod=(index)=> {

  const currentPage = this.queryParams.pageNum;

  const pageSize = this.queryParams.pageSize;


  return (index + 1) + (currentPage - 1) * pageSize;

}

const getPage = () => {
  state.tableData.loading = true;
  useSwapApi().swapCoinPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "seconds":seconds.value,
    "status":statusId.value,
    "test":123
  }).then(res => {
    let data=res.data.records;
    let count=res.data.total;

    for(let i=0;i<data.length;i++){
      data[i].index=i+1;
    }
    state.tableData.data = data;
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

const onRowDel = (row: RowDicType) => {
  ElMessageBox.confirm(`此操作将永久删除这条记录吗，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    deleteFn(row.id);


  })
      .catch(() => {});
};
const deleteFn = (id:number) => {
  useOptionApi().delOptionConfig({
    "id": id,
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0){
      ElMessage.success("删除成功");
      setTimeout(() => {
        getPage();
      }, 500);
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
