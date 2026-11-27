<template>
  <div class="system-dic-container layout-padding">
    <el-tabs type="border-card" v-model="activeName"
             @tab-click="tabsFn">
      <el-tab-pane label="购买加密货币" name="first">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入广告ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="buySearch.id" class="m-2"></el-input>


              <el-input size="default" placeholder="商家名称" style="max-width: 180px;margin-left: 10px;"
                        v-model="buySearch.merchantName" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="buySearch.currencyName" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getBuyListFn()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetBuyFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.buyTableData.data" v-loading="state.buyTableData.loading" style="width: 100%">

            <el-table-column prop="id" label="广告ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="merchantName" label="商家名称" show-overflow-tooltip></el-table-column>

            <el-table-column prop="price" label="购买价格" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="totalAmount" label="购买数量" show-overflow-tooltip></el-table-column>

            <el-table-column prop="surplusAmount" label="未完成数量" show-overflow-tooltip>

            </el-table-column>


            <el-table-column prop="paymentCurrency" label="付款法币" show-overflow-tooltip width="150px">
            </el-table-column>


            <el-table-column prop="currencyName" label="币种名称" show-overflow-tooltip></el-table-column>

            <!--            <el-table-column prop="address" label="钱包地址" show-overflow-tooltip></el-table-column>-->

            <!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

            <!--            </el-table-column>-->

            <!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
            <!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenBuyDetailDiglog(scope.row)">查看订单</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-pagination
              @size-change="onHandleBuySizeChange"
              @current-change="onHandleBuyCurrentChange"
              class="mt15"
              :pager-count="5"
              :page-sizes="[10, 20, 30]"
              v-model:current-page="state.buyTableData.param.pageNum"
              background
              v-model:page-size="state.buyTableData.param.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="state.buyTableData.total"
          >
          </el-pagination>


        </el-card>
        <BuyOrderDlg ref="buyDialogRef" @refresh="getBuyListFn()"/>
      </el-tab-pane>
      <el-tab-pane label="出售加密货币" name="second">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="sellSearch.memberId" class="m-2"></el-input>


              <el-input size="default" placeholder="钱包地址" style="max-width: 180px;margin-left: 10px;"
                        v-model="sellSearch.account" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="sellSearch.coinname" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getSellPage()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetSpotFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.sellTableData.data" v-loading="state.sellTableData.loading" style="width: 100%">

            <el-table-column prop="id" label="广告ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="merchantName" label="商家名称" show-overflow-tooltip></el-table-column>

            <el-table-column prop="price" label="出售价格" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="totalAmount" label="出售数量" show-overflow-tooltip></el-table-column>

            <el-table-column prop="surplusAmount" label="未完成数量" show-overflow-tooltip>

            </el-table-column>


            <el-table-column prop="paymentCurrency" label="收款法币" show-overflow-tooltip width="150px">
            </el-table-column>


            <el-table-column prop="currencyName" label="币种名称" show-overflow-tooltip></el-table-column>

            <!--            <el-table-column prop="address" label="钱包地址" show-overflow-tooltip></el-table-column>-->

            <!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

            <!--            </el-table-column>-->

            <!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
            <!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenSellDetailDiglog(scope.row)">查看订单</el-button>
              </template>
            </el-table-column>
          </el-table>


          <el-pagination
              @size-change="onHandleSellSizeChange"
              @current-change="onHandleSpotCurrentChange"
              class="mt15"
              :pager-count="5"
              :page-sizes="[10, 20, 30]"
              v-model:current-page="state.sellTableData.param.pageNum"
              background
              v-model:page-size="state.sellTableData.param.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="state.sellTableData.total"
          >
          </el-pagination>


        </el-card>
        <SellOrderDlg ref="sellDialogRef" @refresh="getSellPage()"/>
      </el-tab-pane>


    </el-tabs>
  </div>
</template>

<script setup lang="ts" name="memberAsset">
import {defineAsyncComponent, reactive, onMounted, ref} from 'vue';
import {ElMessageBox, ElMessage} from 'element-plus';
import {useManagerManageApi} from '/@/api/manager';

import {Session} from "/@/utils/storage";
import {fa} from "element-plus/es/locale";
import {useC2CApi} from '/@/api/c2c';
// 引入组件
const BuyOrderDlg = defineAsyncComponent(() => import('/@/views/c2c/BuyOrderDlg.vue'));
const SellOrderDlg = defineAsyncComponent(() => import('/@/views/c2c/SellOrderDlg.vue'));

const buyDialogVisible = ref(false);
const spotDialogVisible=ref(false);
const swapDialogVisible=ref(false);

const financeDialogVisible=ref(false);
const optionDialogVisible=ref(false);

let activeName = ref('first');
const radio = ref(1);
let walletId=ref(0);
// 定义变量内容
const buyDialogRef = ref();
const sellDialogRef = ref();
const memberDetailDialogRef = ref();
const walletAccount = ref("");
const memberType = ref("");
const id = ref("");
const currentMemberId = ref("");
const amount = ref("");
const currentCoinUnit = ref("");
const currentUsername = ref("");
const state = reactive({
  sellTableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
  buyTableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
  swapTableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
  financeTableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
  optionTableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },


});
const sellSearch = reactive({
  id: '',
  currencyName: '',
  merchantName: ''
});
const buySearch = reactive({
  id: '',
  currencyName: '',
  merchantName: ''
});


const resetBuyFn = () => {
  buySearch.id = "";
  buySearch.merchantName = "";
  buySearch.currencyName = "";
  getBuyListFn();
}
const resetSpotFn = () => {
  sellSearch.memberId = "";
  sellSearch.account = "";
  sellSearch.coinname = "";
  getSellPage();
}


const handleFundClose = () => {
  buyDialogVisible.value = false;
}
const handleSpotClose = () => {
  spotDialogVisible.value = false;
}
const handleSwapClose = () => {
  swapDialogVisible.value = false;
}
const handleFinaceClose = () => {
  financeDialogVisible.value = false;
}
const handleOptionClose = () => {
  optionDialogVisible.value = false;
}







const getSellPage = () => {
  state.sellTableData.loading = true;
  useC2CApi().advertisementPage({
    "pageNo": state.buyTableData.param.pageNum,
    "pageSize": state.buyTableData.param.pageSize,
    "currencyName":buySearch.currencyName,
    "id": buySearch.id,
    "merchantName": buySearch.merchantName,
    "direction":1 //针对商家而言 1:出售   2:购买

  }).then(res => {

    let data = res.data.records;
    let count = res.data.total;
    state.sellTableData.data = data;

    console.log("出售列表20250214==>" + JSON.stringify(data));


    state.sellTableData.total = count;
    setTimeout(() => {
      state.sellTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}



const onOpenBuyDetailDiglog = (row: RowDicType) => {
  console.log("===>打开买单");
  buyDialogRef.value.openDialog(row);
};
const onOpenSellDetailDiglog = (row: RowDicType) => {
  sellDialogRef.value.openDialog(row);
};



// 分页改变
const onHandleBuySizeChange = (val: number) => {
  state.buyTableData.param.pageSize = val;
  getBuyListFn();
};
// 分页改变
const onHandleSellSizeChange = (val: number) => {
  state.sellTableData.param.pageSize = val;
  getSellPage();
};
//

const tabsFn = (obj: object) => {
  let paneName = obj.paneName;
  console.log("调节资产列表20250212=开始....=>" + obj.paneName);
  if (paneName == "first") {
    activeName.value="first"
    getBuyListFn();
  }
  if (paneName == "second") {
    activeName.value="second"
    getSellPage();
  }

}
const getBuyListFn = () => {
  state.buyTableData.loading = true;
  useC2CApi().advertisementPage({
    "pageNo": state.buyTableData.param.pageNum,
    "pageSize": state.buyTableData.param.pageSize,
    "currencyName":buySearch.currencyName,
    "id": buySearch.id,
    "merchantName": buySearch.merchantName,
    "direction":2 //针对商家而言 1:出售   2:购买

  }).then(res => {

    let data = res.data.records;
    let count = res.data.total;
    state.buyTableData.data = data;

    console.log("资金资产列表20250212==>" + JSON.stringify(data));


    state.buyTableData.total = count;
    setTimeout(() => {
      state.buyTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}
// 分页改变
const onHandleBuyCurrentChange = (val: number) => {
  state.buyTableData.param.pageNum = val;
  getBuyListFn();
};
const onHandleSpotCurrentChange = (val: number) => {
  state.sellTableData.param.pageNum = val;
  getSellPage();
};

// 页面加载时
onMounted(() => {
  getBuyListFn();
});
</script>
