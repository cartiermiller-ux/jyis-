<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenEditDic('add')">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新增
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">


        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="seconds" label="秒数" show-overflow-tooltip></el-table-column>

        <el-table-column prop="profitRatio" label="收益率" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.profitRatio}}%
          </template>
        </el-table-column>


        <el-table-column prop="lossRatio" label="亏损率" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.lossRatio}}%
          </template>
        </el-table-column>
        <el-table-column prop="minAmount" label="最低起投数量" show-overflow-tooltip width="160">
          <template #default="scope">
            <span style="font-weight: 700;color: #000000;">{{scope.row.minAmount}}</span>&nbsp;USDT
          </template>
        </el-table-column>
        <el-table-column prop="maxAmount" label="最高起投数量" show-overflow-tooltip width="160">
          <template #default="scope">
            <span style="font-weight: 700;color: #000000;">{{scope.row.maxAmount}}</span>&nbsp;USDT
          </template>
        </el-table-column>

        <el-table-column prop="openPrice" label="状态" show-overflow-tooltip width="150px">
          <template #default="scope">
            <template v-if="scope.row.status == 1 ">
              <span style="color: #25A750">启用</span>
            </template>
            <template v-else>
              <span style="color: #ca3f64">禁用</span>
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="closeTime" label="更新时间" show-overflow-tooltip>
          <template #default="scope">
            <span>{{dateFormat("YYYY-mm-dd HH:MM",scope.row.updatedAt) }}</span>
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

<script setup lang="ts" name="option_product">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useOptionApi } from '/@/api/option';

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
let coinList=reactive([]);

const getCoinList = () => {
  useOptionApi().queryOptionCoinList({ pageNo: 1, pageSize: 50}).then( res => {
    coinList = res.data.content;
    console.log("coinList==>"+JSON.stringify(coinList));

  });
}
// 定义变量内容
const dicDialogRef = ref();
const productName=ref("");
const productStatus=ref("");
const statusList=[{id:"",name:"所有状态"},{id:1,name:"启用"},{id:0,name:"禁用"}];
const searchForm=reactive({
  symbol: "",
  optionNo: "",
  totalBuyCount: "",
  totalSellCount: "",
  totalPl: "",
  pageNo: 1,
  pageSize: 10
});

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
const setPresetPriceFn = () =>{
  useOptionApi().setPresetPrice({id:currentId.value,presetPrice:presetPriceVal.value});
  dialogVisible.value=false;
  setTimeout(() => {
    getPage();
  },500);
}
const getPage = () => {
  state.tableData.loading = true;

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
  useOptionApi().secondsPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "productName":productName.value,
    "productStatus":productStatus.value,
    "symbol":symbol,
    "optionNo":optionNo,
    "totalPl":totalPl,
    "totalSellCount":totalSellCount,
    "totalBuyCount":totalBuyCount
  }).then(res => {

    let data=res.data.records;
    let count=res.data.total
    state.tableData.data = data;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    },0);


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
  getPage();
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
