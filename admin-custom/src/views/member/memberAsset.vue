<template>
  <div class="system-dic-container layout-padding">
    <el-tabs type="border-card" v-model="activeName"
             @tab-click="tabsFn">
      <el-tab-pane label="资金资产" name="first">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="fundSearch.memberId" class="m-2"></el-input>


              <el-input size="default" placeholder="钱包地址" style="max-width: 180px;margin-left: 10px;"
                        v-model="fundSearch.account" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="fundSearch.coinname" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getFunWalletListFn()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetFundFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.buyTableData.data" v-loading="state.buyTableData.loading" style="width: 100%">

            <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="username" label="用户名" show-overflow-tooltip></el-table-column>
            <!--
            <el-table-column prop="email" label="邮箱" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="mobilePhone" label="手机号" show-overflow-tooltip></el-table-column>
            <el-table-column prop="realName" label="真实姓名" show-overflow-tooltip width="150px">
            </el-table-column>
            -->

            <el-table-column prop="coinname" label="币种名称" show-overflow-tooltip></el-table-column>

<!--            <el-table-column prop="address" label="钱包地址" show-overflow-tooltip></el-table-column>-->
            <el-table-column prop="balance" label="可用数量" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.coinname== 'USDT' ">
                  {{Number(scope.row.balance).toFixed(2)}}
                </template>
                <template v-else>
                  {{Number(scope.row.balance).toFixed(6)}}
                </template>

              </template>
            </el-table-column>
<!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

<!--            </el-table-column>-->

<!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
<!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenFundDetailDiglog(scope.row)">余额调节</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-pagination
              @size-change="onHandleFundSizeChange"
              @current-change="onHandleFundCurrentChange"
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

          <el-dialog
              v-model="fundDialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleFundClose"
          >
      <span>
        <span>用户名:{{ currentUsername }}</span>
        <br><br>
        <span style="margin-top: 15px;">调节币种:{{ currentCoinUnit }}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large">充值</el-radio>
                <el-radio :label="2" size="large">扣款</el-radio>
              </el-radio-group>




        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="fundDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeFund">
                  确定
                </el-button>
              </div>
            </template>
          </el-dialog>

        </el-card>
        <DicDialog ref="dicDialogRef" @refresh="getFunWalletListFn()"/>
      </el-tab-pane>
      <el-tab-pane label="现货资产" name="second">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="spotSearch.memberId" class="m-2"></el-input>


              <el-input size="default" placeholder="钱包地址" style="max-width: 180px;margin-left: 10px;"
                        v-model="spotSearch.account" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="spotSearch.coinname" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getSpotPage()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetSpotFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.sellTableData.data" v-loading="state.sellTableData.loading" style="width: 100%">

            <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="username" label="用户名" show-overflow-tooltip></el-table-column>
            <!--
            <el-table-column prop="email" label="邮箱" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="mobilePhone" label="手机号" show-overflow-tooltip></el-table-column>
            <el-table-column prop="realName" label="真实姓名" show-overflow-tooltip width="150px">
            </el-table-column>
            -->

            <el-table-column prop="coinname" label="币种名称" show-overflow-tooltip></el-table-column>

            <el-table-column prop="balance" label="可用数量" show-overflow-tooltip>

            </el-table-column>
<!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

<!--            </el-table-column>-->

<!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
<!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenSpotDetailDiglog(scope.row)">余额调节</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-pagination
              @size-change="onHandleSpotSizeChange"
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

          <el-dialog
              v-model="spotDialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleSpotClose"
          >
      <span>
        <span>用户名:{{ currentUsername }}</span>
        <br><br>
        <span style="margin-top: 15px;">调节币种:{{ currentCoinUnit }}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large">充值</el-radio>
                <el-radio :label="2" size="large">扣款</el-radio>
              </el-radio-group>




        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="spotDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeSpot">
                  确定
                </el-button>
              </div>
            </template>
          </el-dialog>

        </el-card>
        <DicDialog ref="dicDialogRef" @refresh="getSpotPage()"/>
      </el-tab-pane>
      <el-tab-pane label="合约资产" name="third">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="swapSearch.memberId" class="m-2"></el-input>


              <el-input size="default" placeholder="用户账号" style="max-width: 180px;margin-left: 10px;"
                        v-model="swapSearch.account" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="swapSearch.coinname" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getSwapPage()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetSwapFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.swapTableData.data" v-loading="state.swapTableData.loading" style="width: 100%">

            <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="username" label="用户名" show-overflow-tooltip></el-table-column>
            <!--
            <el-table-column prop="email" label="邮箱" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="mobilePhone" label="手机号" show-overflow-tooltip></el-table-column>
            <el-table-column prop="realName" label="真实姓名" show-overflow-tooltip width="150px">
            </el-table-column>
            -->

            <el-table-column prop="coinname" label="币种名称" show-overflow-tooltip></el-table-column>

            <el-table-column prop="coinBalance" label="可用数量" show-overflow-tooltip>

            </el-table-column>
            <!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

            <!--            </el-table-column>-->

<!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
<!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenSwapDetailDiglog(scope.row)">余额调节</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-pagination
              @size-change="onHandleSwapSizeChange"
              @current-change="onHandleSwapCurrentChange"
              class="mt15"
              :pager-count="5"
              :page-sizes="[10, 20, 30]"
              v-model:current-page="state.swapTableData.param.pageNum"
              background
              v-model:page-size="state.swapTableData.param.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="state.swapTableData.total"
          >
          </el-pagination>

          <el-dialog
              v-model="swapDialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleSwapClose"
          >
      <span>
        <span>用户名:{{ currentUsername }}</span>
        <br><br>
        <span style="margin-top: 15px;">调节合约币种:{{ currentCoinUnit }}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large">充值</el-radio>
                <el-radio :label="2" size="large">扣款</el-radio>
              </el-radio-group>




        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="swapDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeSwapFn">
                  确定
                </el-button>
              </div>
            </template>
          </el-dialog>

        </el-card>
        <DicDialog ref="dicDialogRef" @refresh="getSwapPage()"/>
      </el-tab-pane>
      <el-tab-pane label="理财资产" name="four">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="finaceSearch.memberId" class="m-2"></el-input>


              <el-input size="default" placeholder="用户账号" style="max-width: 180px;margin-left: 10px;"
                        v-model="finaceSearch.account" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="finaceSearch.coinname" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getFinacePage()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetFinaceFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.financeTableData.data" v-loading="state.financeTableData.loading" style="width: 100%">

            <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="username" label="用户名" show-overflow-tooltip></el-table-column>
            <!--
            <el-table-column prop="email" label="邮箱" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="mobilePhone" label="手机号" show-overflow-tooltip></el-table-column>
            <el-table-column prop="realName" label="真实姓名" show-overflow-tooltip width="150px">
            </el-table-column>
            -->

            <el-table-column prop="coinname" label="币种名称" show-overflow-tooltip></el-table-column>

            <el-table-column prop="balance" label="可用数量" show-overflow-tooltip>

            </el-table-column>
            <!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

            <!--            </el-table-column>-->

            <!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
            <!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenFinaceDetailDiglog(scope.row)">余额调节</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-pagination
              @size-change="onHandleFinaceSizeChange"
              @current-change="onHandleFinaceCurrentChange"
              class="mt15"
              :pager-count="5"
              :page-sizes="[10, 20, 30]"
              v-model:current-page="state.financeTableData.param.pageNum"
              background
              v-model:page-size="state.financeTableData.param.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="state.financeTableData.total"
          >
          </el-pagination>

          <el-dialog
              v-model="financeDialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleFinaceClose"
          >
      <span>
        <span>用户名:{{ currentUsername }}</span>
        <br><br>
        <span style="margin-top: 15px;">调节理财币种:{{ currentCoinUnit }}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large">充值</el-radio>
                <el-radio :label="2" size="large">扣款</el-radio>
              </el-radio-group>




        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="financeDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeFinaceFn">
                  确定
                </el-button>
              </div>
            </template>
          </el-dialog>

        </el-card>
        <DicDialog ref="dicDialogRef" @refresh="getFinacePage()"/>
      </el-tab-pane>

      <el-tab-pane label="秒合约资产" name="five">
        <el-card shadow="hover" class="layout-padding-auto">
          <div style="display: flex;">

            <div class="system-user-search mb15" style="text-align: right;flex: 1;">

              <el-input size="default" placeholder="请输入会员ID" style="max-width: 180px;margin-left: 10px;"
                        v-model="optionSearch.memberId" class="m-2"></el-input>


              <el-input size="default" placeholder="用户账号" style="max-width: 180px;margin-left: 10px;"
                        v-model="optionSearch.account" class="m-2"></el-input>


              <el-input size="default" placeholder="请输入币种搜索" style="max-width: 180px;margin-left: 10px;"
                        v-model="optionSearch.coinname" class="m-2"></el-input>


              <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getOptionPage()">
                <el-icon>
                  <ele-Search/>
                </el-icon>
                查询
              </el-button>
              <el-button size="default" type="info" class="ml10" @click="resetOptionFn()"> 重置</el-button>

            </div>
          </div>

          <el-table :data="state.optionTableData.data" v-loading="state.optionTableData.loading" style="width: 100%">

            <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
            <el-table-column prop="username" label="用户名" show-overflow-tooltip></el-table-column>
            <!--
            <el-table-column prop="email" label="邮箱" show-overflow-tooltip>
            </el-table-column>
            <el-table-column prop="mobilePhone" label="手机号" show-overflow-tooltip></el-table-column>
            <el-table-column prop="realName" label="真实姓名" show-overflow-tooltip width="150px">
            </el-table-column>
            -->

            <el-table-column prop="coinname" label="币种名称" show-overflow-tooltip></el-table-column>

            <el-table-column prop="balance" label="可用数量" show-overflow-tooltip>

            </el-table-column>
            <!--            <el-table-column prop="frozenBalance" label="冻结数量" show-overflow-tooltip>-->

            <!--            </el-table-column>-->

            <!--            <el-table-column prop="allBalance" label="总币数量" show-overflow-tooltip align="center">-->
            <!--            </el-table-column>-->
            <el-table-column label="操作" width="110" fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenOptionDetailDiglog(scope.row)">余额调节</el-button>
              </template>
            </el-table-column>
          </el-table>
          <el-pagination
              @size-change="onHandleOptionSizeChange"
              @current-change="onHandleOptionCurrentChange"
              class="mt15"
              :pager-count="5"
              :page-sizes="[10, 20, 30]"
              v-model:current-page="state.optionTableData.param.pageNum"
              background
              v-model:page-size="state.optionTableData.param.pageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="state.optionTableData.total"
          >
          </el-pagination>

          <el-dialog
              v-model="optionDialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleOptionClose"
          >
      <span>
        <span>用户名:{{ currentUsername }}</span>
        <br><br>
        <span style="margin-top: 15px;">调节理财币种:{{ currentCoinUnit }}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large">充值</el-radio>
                <el-radio :label="2" size="large">扣款</el-radio>
              </el-radio-group>




        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="financeDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeOptionFn">
                  确定
                </el-button>
              </div>
            </template>
          </el-dialog>

        </el-card>
        <DicDialog ref="dicDialogRef" @refresh="getFinacePage()"/>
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
import {useOptionApi} from "/@/api/option";
import {useWithdrawManageApi} from "/@/api/withdraw";
import {useMemberApi} from "/@/api/member";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/member/AddMemberDialog.vue'));

const MemberDetailDialog = defineAsyncComponent(() => import('/@/views/member/MemberDetailDialog.vue'));
const fundDialogVisible = ref(false);
const spotDialogVisible=ref(false);
const swapDialogVisible=ref(false);

const financeDialogVisible=ref(false);
const optionDialogVisible=ref(false);

let activeName = ref('first');
const radio = ref(1);
let walletId=ref(0);
// 定义变量内容
const dicDialogRef = ref();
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
const spotSearch = reactive({
  memberId: '',
  coinname: '',
  account: ''
});
const fundSearch = reactive({
  memberId: '',
  coinname: '',
  account: ''
});
const swapSearch = reactive({
  memberId: '',
  coinname: '',
  account: ''
});
const finaceSearch = reactive({
  memberId: '',
  coinname: '',
  account: ''
});
const optionSearch = reactive({
  memberId: '',
  coinname: '',
  account: ''
});
const resetFundFn = () => {
  fundSearch.memberId = "";
  fundSearch.account = "";
  fundSearch.coinname = "";
  getFunWalletListFn();
}
const resetSpotFn = () => {
  spotSearch.memberId = "";
  spotSearch.account = "";
  spotSearch.coinname = "";
  getSpotPage();
}
const resetSwapFn = () => {
  swapSearch.memberId = "";
  swapSearch.account = "";
  swapSearch.coinname = "";
  getSwapPage();
}
const resetFinaceFn = () => {
  finaceSearch.memberId = "";
  finaceSearch.account = "";
  finaceSearch.coinname = "";
  getFinacePage();
}
const resetOptionFn = () => {
  optionSearch.memberId = "";
  optionSearch.account = "";
  optionSearch.coinname = "";
  getOptionPage();
}
const handleFundClose = () => {
  fundDialogVisible.value = false;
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
const rechargeFund = () => {
  let amountVal = Number(amount.value);
  if (radio.value == 2) {
    amountVal = 0 - Number(amount.value);
  }
  useWithdrawManageApi().rechargeFund({
    "uid": currentMemberId.value,
    "walletId":walletId.value,
    "unit": currentCoinUnit.value,
    "amount": amountVal
  }).then(res => {
    console.log("充值返回==>" + JSON.stringify(res));

    if (res.code == 0) {
      ElMessage.success(res.message);
      setTimeout(() => {
        getFunWalletListFn();
      }, 500);
      fundDialogVisible.value = false;
    } else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}
const rechargeSpot = () => {
  let amountVal = Number(amount.value);
  if (radio.value == 2) {
    amountVal = 0 - Number(amount.value);
  }
  useWithdrawManageApi().rechargeSpot({
    "uid": currentMemberId.value,
    "unit": currentCoinUnit.value,
    "walletId":walletId.value,
    "amount": amountVal
  }).then(res => {
    console.log("充值返回==>" + JSON.stringify(res));

    if (res.code == 0) {
      ElMessage.success(res.message);
      setTimeout(() => {
        getSpotPage();
      }, 500);
      spotDialogVisible.value = false;
    } else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}
const rechargeSwapFn = () =>{
  let amountVal= Number(amount.value);
  if (radio.value==2){
    amountVal=0-Number(amount.value);
  }
  useWithdrawManageApi().rechargeSwap({
    "uid": currentMemberId.value,
    "walletId":walletId.value,
    "amount":amountVal
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));

    if (res.code == 0) {
      ElMessage.success(res.message);
      setTimeout(() => {
        getSwapPage();
      }, 500);
      swapDialogVisible.value = false;
    } else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}
const rechargeFinaceFn = () =>{
  let amountVal= Number(amount.value);
  if (radio.value==2){
    amountVal=0-Number(amount.value);
  }
  useWithdrawManageApi().rechargeFinace({
    "uid": currentMemberId.value,
    "walletId":walletId.value,
    "amount":amountVal
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));

    if (res.code == 0) {
      ElMessage.success(res.message);
      setTimeout(() => {
        getFinacePage();
      }, 500);
      financeDialogVisible.value = false;
    } else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}

const rechargeOptionFn = () =>{
  let amountVal= Number(amount.value);
  if (radio.value==2){
    amountVal=0-Number(amount.value);
  }
  useWithdrawManageApi().rechargeOption({
    "uid": currentMemberId.value,
    "walletId":walletId.value,
    "amount":amountVal
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));

    if (res.code == 0) {
      ElMessage.success(res.message);
      setTimeout(() => {
        getOptionPage();
      }, 500);
      optionDialogVisible.value = false;
    } else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}




const getSpotPage = () => {
  state.sellTableData.loading = true;
  useManagerManageApi().memberAssetsPage(spotSearch,
      {
        pageNo: state.sellTableData.param.pageNum,
        pageSize: state.sellTableData.param.pageSize,
      }).then(res => {
    let data = res.data.records;
    let count = res.data.total;
    state.sellTableData.data = data;
    state.sellTableData.total = count;
    setTimeout(() => {
      state.sellTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

const getSwapPage = () => {
  state.sellTableData.loading = true;
  useManagerManageApi().swapWalletPage(swapSearch,
      {
        pageNo: state.swapTableData.param.pageNum,
        pageSize: state.swapTableData.param.pageSize,
      }).then(res => {
    let data = res.data.records;
    let count = res.data.total;
    state.swapTableData.data = data;
    state.swapTableData.total = count;
    setTimeout(() => {
      state.swapTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

const getFinacePage = () => {
  state.financeTableData.loading = true;
  useManagerManageApi().financialWalletPage(finaceSearch,
      {
        pageNo: state.financeTableData.param.pageNum,
        pageSize: state.financeTableData.param.pageSize,
      }).then(res => {
    let data = res.data.records;
    let count = res.data.total;
    state.financeTableData.data = data;
    state.financeTableData.total = count;
    setTimeout(() => {
      state.financeTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}
const getOptionPage = () => {
  state.optionTableData.loading = true;
  useManagerManageApi().optionWalletPage(optionSearch,
      {
        pageNo: state.optionTableData.param.pageNum,
        pageSize: state.optionTableData.param.pageSize,
      }).then(res => {
    let data = res.data.records;
    let count = res.data.total;
    state.optionTableData.data = data;
    state.optionTableData.total = count;
    setTimeout(() => {
      state.optionTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

const onOpenFundDetailDiglog = (row: RowDicType) => {
  walletId.value=row.id;
  currentMemberId.value = row.memberId;
  fundDialogVisible.value = true;
  currentCoinUnit.value = row.coinname;
  currentUsername.value = row.account;
};
const onOpenSpotDetailDiglog = (row: RowDicType) => {
  walletId.value=row.id;
  currentMemberId.value = row.memberId;
  spotDialogVisible.value = true;
  currentCoinUnit.value = row.coinname;
  currentUsername.value = row.account;
};
const onOpenSwapDetailDiglog = (row: RowDicType) => {
  walletId.value=row.id;
  currentMemberId.value = row.memberId;
  swapDialogVisible.value = true;
  currentCoinUnit.value = row.coinname;
  currentUsername.value = row.account;
};
const onOpenOptionDetailDiglog = (row: RowDicType) => {
  walletId.value=row.id;
  currentMemberId.value = row.memberId;
  optionDialogVisible.value = true;
  currentCoinUnit.value = row.coinname;
  currentUsername.value = row.account;
};
const onOpenFinaceDetailDiglog = (row: RowDicType) => {
  walletId.value=row.id;
  currentMemberId.value = row.memberId;
  financeDialogVisible.value = true;
  currentCoinUnit.value = row.unit;
  currentUsername.value = row.username;
};


// 打开新增字典弹窗
const onOpenAddDic = (type: string) => {
  dicDialogRef.value.openDialog(type);
};
// 打开修改字典弹窗
const onOpenEditDic = (type: string, row: RowDicType) => {
  dicDialogRef.value.openDialog(type, row);
};


// 分页改变
const onHandleFundSizeChange = (val: number) => {
  state.buyTableData.param.pageSize = val;
  getFunWalletListFn();
};
// 分页改变
const onHandleSpotSizeChange = (val: number) => {
  state.sellTableData.param.pageSize = val;
  getSwapPage();
};
//
const onHandleSwapSizeChange = (val: number) => {
  state.swapTableData.param.pageSize = val;
  getSwapPage();
};
const onHandleFinaceSizeChange = (val: number) => {
  state.financeTableData.param.pageSize = val;
  getFinacePage();
};
const onHandleOptionSizeChange = (val: number) => {
  state.optionTableData.param.pageSize = val;
  getOptionPage();
};
const tabsFn = (obj: object) => {
  let paneName = obj.paneName;
  console.log("调节资产列表20250212=开始....=>" + obj.paneName);
  if (paneName == "first") {
    activeName.value="first"
    getFunWalletListFn();
  }
  if (paneName == "second") {
    activeName.value="second"
    getSpotPage();
  }
  if (paneName == "third") {
    activeName.value="third"
    getSwapPage();
  }
  if (paneName == "four") {
    activeName.value="four"
    getFinacePage();
  }
  if (paneName == "five") {
    activeName.value="five"
    getOptionPage();
  }
}
const getFunWalletListFn = () => {
  state.buyTableData.loading = true;
  useMemberApi().fundWalletPage({
    "pageNo": state.buyTableData.param.pageNum,
    "pageSize": state.buyTableData.param.pageSize,
    "coinname":fundSearch.coinname,
    "uid": fundSearch.memberId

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
const onHandleFundCurrentChange = (val: number) => {
  state.buyTableData.param.pageNum = val;
  getFunWalletListFn();
};
const onHandleSpotCurrentChange = (val: number) => {
  state.sellTableData.param.pageNum = val;
  getSpotPage();
};
//
const onHandleSwapCurrentChange = (val: number) => {
  state.swapTableData.param.pageNum = val;
  getSwapPage();
};
const onHandleFinaceCurrentChange = (val: number) => {
  state.financeTableData.param.pageNum = val;
  getFinacePage();
};
const onHandleOptionCurrentChange = (val: number) => {
  state.optionTableData.param.pageNum = val;
  getOptionPage();
};
// 页面加载时
onMounted(() => {
  getFunWalletListFn();
});
</script>
