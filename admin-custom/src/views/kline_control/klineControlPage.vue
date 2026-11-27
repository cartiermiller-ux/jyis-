<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">

        <div class="system-user-search mb15" style="text-align: right;flex: 1;">




          <span style="margin-left: 25px;">平台币:</span>
          <el-select v-model="searchForm.symbol" placeholder="请选择" size="default"
                     style="width: 120px;">
            <el-option
                v-for="item in coinList"
                :key="item.name"
                :label="item.name"
                :value="item.name"
            />
          </el-select>



          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>
          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="symbol" label="symbol" show-overflow-tooltip width="120px">
          <template #default="scope">
            {{scope.row.symbol.toUpperCase()}}
          </template>
        </el-table-column>
        <el-table-column prop="timeStr" label="时间" show-overflow-tooltip></el-table-column>

        <el-table-column prop="close" label="收盘价" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.close}}
          </template>
        </el-table-column>


        <el-table-column prop="lossRatio" label="high" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.high}}
          </template>
        </el-table-column>
        <el-table-column prop="low" label="low" show-overflow-tooltip width="160">
          <template #default="scope">
            <span>{{scope.row.low}}</span>
          </template>
        </el-table-column>
        <el-table-column prop="open" label="open" show-overflow-tooltip width="160">
          <template #default="scope">
            <span>{{scope.row.open}}</span>
          </template>
        </el-table-column>

















        <el-table-column label="操作" width="110">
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
          :page-sizes="[500]"
          v-model:current-page="state.tableData.param.pageNum"
          background
          v-model:page-size="state.tableData.param.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="state.tableData.total"
      >
      </el-pagination>
    </el-card>
    <DicDialog ref="dicDialogRef" @refresh="getPage()" />

    <el-dialog
        v-model="dialogVisible"
        title="设置预设价格"
        width="500"
        :before-close="handleClose"
    >
      <span>
<el-input v-model="presetPriceVal" placeholder="请输入预设价格" clearable></el-input>
      </span>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="setPresetPriceFn">
            确定
          </el-button>
        </div>
      </template>
    </el-dialog>

  </div>
</template>

<script setup lang="ts" name="klineControlPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useKlineControlApi } from '/@/api/kline_control';

import {Session} from "/@/utils/storage";
import {fa} from "element-plus/es/locale";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/option/EditSeconds.vue'));
const dialogVisible=ref(false);
const handleClose = () => {
  dialogVisible.value=false;
}
const currentId=ref(0);
const presetPriceVal=ref("");


const coinList=[{id:"0",name:"RUSK"}];
const dicDialogRef = ref();
const productName=ref("");
const productStatus=ref("");

const searchForm=reactive({
  symbol: "",
  optionNo: "",
  totalBuyCount: "",
  totalSellCount: "",
  totalPl: "",
  pageNo: 1,
  pageSize: 500
});

const state = reactive<SysDicState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 500,
    },
  },
});
const setPresetPriceFn = () =>{
  //useKlineControlApi().setPresetPrice({id:currentId.value,presetPrice:presetPriceVal.value});
  dialogVisible.value=false;
  setTimeout(() => {
    getPage();
  },500);
}
const getPage = () => {
  //state.tableData.loading = true;

  let symbol:any=searchForm.symbol;
  if (symbol==null){
    symbol="";
  }
  let optionNo:any = searchForm.optionNo;
  if (optionNo==null){
    optionNo="";
  }
  let totalPl:any = searchForm.totalPl;
  if (totalPl==null){
    totalPl="";
  }
  let totalSellCount:any=searchForm.totalSellCount;
  if (totalSellCount==null){
    totalSellCount="";
  }
  let totalBuyCount:any = searchForm.totalBuyCount;
  if (totalBuyCount==null){
    totalBuyCount="";
  }
  useKlineControlApi().findKline({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,

    "symbol":symbol,

  }).then(res => {
    console.log(JSON.stringify(res));
    let data=res.data;
    let count=data.length;
    state.tableData.data = data;
    state.tableData.total = count;
    state.tableData.loading = false;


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
  //getCoinList();
  setTimeout(() => {
    //getPage();
  },500);
});
const resetQueryFn = () =>{
  searchForm.optionNo="";
  getPage();

}

const dateFormat = (format:any, date:any) =>{
  if (date == null) {
    return null;
  }
  let ret = "";
  date = new Date(date);
  const val = {
    "Y+": date.getFullYear().toString(), // 年
    "m+": (date.getMonth() + 1).toString(), // 月
    "d+": date.getDate().toString(), // 日
    "H+": date.getHours().toString(), // 时
    "M+": date.getMinutes().toString(), // 分
    "S+": date.getSeconds().toString(), // 秒
  };
  for (let k in val) {
    ret = new RegExp("(" + k + ")").exec(format);
    if (ret) {
      format = format.replace(
          ret[1],
          ret[1].length == 1
              ? val[k]
              : val[k].padStart(ret[1].length, "0")
      );
    }
  }
  return format;
}
</script>
