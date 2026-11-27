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

          <el-select v-model="searchForm.symbol" placeholder="选择交易对" size="default" style="width: 150px;margin-left: 5px;"  class="m-2">
            <el-option
                key=""
                label="请选择交易对"
                value=""
            />
            <el-option
                v-for="item in coinList"
                :key="item.symbol"
                :label="item.symbol"
                :value="item.symbol"
            />
          </el-select>
          <span>合约期数:</span>
          <el-input size="default" placeholder="请输入合约期数" style="max-width: 180px" v-model="searchForm.optionNo"  class="m-2"> </el-input>

          <span>最低看涨人数:</span>
          <el-input size="default" placeholder="请输入最低看涨人数" style="max-width: 180px" v-model="searchForm.totalBuyCount"  class="m-2"> </el-input>

          <span>最低看跌人数:</span>
          <el-input size="default" placeholder="请输入最低看涨人数" style="max-width: 180px" v-model="searchForm.totalSellCount"  class="m-2"> </el-input>

          <span>最低合约收益:</span>
          <el-input size="default" placeholder="请输入最低看涨人数" style="max-width: 180px" v-model="searchForm.totalPl"  class="m-2"> </el-input>

          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10" @click="resetQueryFn();"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="symbol" label="交易对" show-overflow-tooltip></el-table-column>

        <el-table-column prop="optionNo" label="期数" show-overflow-tooltip>
          <template #default="scope">
           第{{scope.row.optionNo}}期
          </template>
        </el-table-column>


        <el-table-column prop="currencyMedium" label="买涨奖池/人数" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.totalBuy}}/{{scope.row.totalBuyCount}}
          </template>
        </el-table-column>
        <el-table-column prop="coinName" label="买跌奖池/人数" show-overflow-tooltip>
          <template #default="scope">
            {{scope.row.totalSell}}/{{scope.row.totalSellCount}}
          </template>
        </el-table-column>
        <el-table-column prop="openTime" label="开盘时间" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.openTime">
              {{scope.row.openTime}}
            </template>
            <template v-else>
              -
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="openPrice" label="开盘价格" show-overflow-tooltip width="150px">

        </el-table-column>

        <el-table-column prop="closeTime" label="收盘时间" show-overflow-tooltip>
          <template #default="scope">
              <span>{{dateFormat("YYYY-mm-dd HH:MM",scope.row.closeTime) }}</span>
            </template>

        </el-table-column>

        <el-table-column prop="closePrice" label="收盘价格" show-overflow-tooltip>

        </el-table-column>

        <el-table-column prop="presetPrice" label="预设价格" show-overflow-tooltip>

        </el-table-column>


        <el-table-column prop="totalPl" label="盈利" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="!scope.row.issuesNum">
              0
            </template>
            <template v-else>
              {{scope.row.issuesNum}}
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="status" label="状态" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="scope.row.status=='OPENING' ">
              开奖中
            </template>
            <template v-else-if="scope.row.status=='CLOSED' ">
              已开奖
            </template>
            <template v-else>
              投注中
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="result" label="开奖结果" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="scope.row.result=='WAIT' ">
              <span style="color: #999;">-</span>
            </template>
            <template v-else-if="scope.row.result=='WIN' ">
              <span style="color: #42b983;">涨</span>
            </template>
            <template v-else-if="scope.row.result=='LOSE' ">
              <span style="color: #FF0000;">跌</span>
            </template>
            <template v-else-if="scope.row.result=='TIED' ">
              <span style="color: #999;">平</span>
            </template>

          </template>
        </el-table-column>


        <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>





        <el-table-column label="操作" width="110">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">预设价格</el-button>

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
const DicDialog = defineAsyncComponent(() => import('/@/views/option/addOptionProduct.vue'));
const dialogVisible=ref(false);
const handleClose = () => {
  dialogVisible.value=false;
}
const currentId=ref(0);
const presetPriceVal=ref("");
let coinList=reactive([]);
// 打开修改字典弹窗
const onOpenEditDic = (type: string, row: RowDicType) => {
  currentId.value=row.id;
  dialogVisible.value=true;
  presetPriceVal.value=row.presetPrice;
};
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
  useOptionApi().productPage({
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

    let data=res.data.content;
    let count=res.data.totalElements;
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
// 打开新增字典弹窗
const onOpenAddDic = (type: string) => {
  dicDialogRef.value.openDialog(type);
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

  getCoinList();
  setTimeout(() => {
    getPage();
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
