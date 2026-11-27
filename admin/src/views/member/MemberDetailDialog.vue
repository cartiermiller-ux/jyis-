<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="80%" style="height: 80%;">

      <el-tabs type="border-card"  v-model="activeName"
               @tab-click="tabsFn">
        <el-tab-pane name="first">
          <template #label>
            <span><i class="el-icon-date"></i> 账户信息</span>
          </template>
          <el-form :model="state.form" size="default" class="mb35" style="margin-top:0px;">
            <el-row :gutter="35" style="display: flex;justify-content: center;">
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
                总资产：{{ allAssets }}USDT
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
                理财：{{ai}} USDT
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
                合约盈亏：{{swapProfitLoss}} USDT
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
                期权盈亏：{{secondProfitLoss}} USDT
              </el-col>
            </el-row>
            <el-divider border-style="dashed"  style="margin-top: -10px;"/>
            <el-row :gutter="35">
              <el-col :span="10" class="mb10">
                <el-form-item label="会员账户" label-width="100px">
                  <el-input v-model="state.form.email"
                            :readonly="true"></el-input>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="35">
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="会员ID" label-width="100px">
                  <el-input v-model="state.form.id" :readonly="true"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="邀请码" label-width="100px">
                  <el-input v-model="state.form.promotionCode" :readonly="true"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="邀请人" label-width="100px">
                  <el-input v-model="state.form.inviterId" :readonly="true"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="用户类型" label-width="100px">
                  <el-input v-model="state.form.autograph" clearable></el-input>
                </el-form-item>
              </el-col>

            </el-row>

            <el-row :gutter="35">
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="秒合约输赢" label-width="100px">
                  <el-select v-model="state.form.controlVal" placeholder="请选择" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
                    <el-option
                        v-for="item in controlTypeList"
                        :key="item.id"
                        :label="item.name"
                        :value="item.id"
                    />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="注册时间" label-width="100px">
                  <el-input v-model="state.form.registrationTime" clearable></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="登陆IP" label-width="100px">
                  <el-input v-model="state.form.ip" clearable></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="备注" label-width="100px">
                  <el-input v-model="state.form.memo" placeholder="请输入备注" clearable></el-input>
                </el-form-item>
              </el-col>

            </el-row>

            <el-row class="flex mt15">
              <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20" align="right">
                <el-button size="default" type="primary" @click="updateMemberInfo">
                  <SvgIcon name="ele-Check" />
                  立即提交
                </el-button>
              </el-col>
            </el-row>



          </el-form>
        </el-tab-pane>
        <el-tab-pane label="账变记录">
          <!--
          <MemberCKRecord :memberInfo="memberInfo"/>
          -->

          <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
            <el-table-column prop="changeVal" label="数量" align="center">
              <template #default="scope">
                {{Number(scope.row.changeVal).toFixed(2)}}
              </template>
            </el-table-column>
            <el-table-column prop="totalAssets" label="业务类型" show-overflow-tooltip>
              <template #default="scope">
                充值
              </template>
            </el-table-column>
            <el-table-column prop="beforeBalance" label="帐变前" show-overflow-tooltip>
              <template #default="scope">
                {{Number(scope.row.beforeBalance).toFixed(2)}}
              </template>
            </el-table-column>
            <el-table-column prop="afterBalance" label="帐变后" show-overflow-tooltip>
              <template #default="scope">
                {{Number(scope.row.afterBalance).toFixed(2)}}
              </template>
            </el-table-column>
            <el-table-column prop="memo" label="帐变类型" show-overflow-tooltip></el-table-column>
            <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>
            <el-table-column prop="createTime" label="操作日期" show-overflow-tooltip></el-table-column>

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



        </el-tab-pane>
        <!--
        <el-tab-pane label="盈亏记录">
          <MemberWinLoseRecord :memberInfo="memberInfo"/>
        </el-tab-pane>
        -->
        <el-tab-pane label="资金资产">
          <el-table :data="state.buyTableData.data" v-loading="state.buyTableData.loading" style="width: 100%">
            <el-table-column prop="id" label="ID" align="center"></el-table-column>
            <el-table-column prop="coinname" label="币种" align="center"></el-table-column>
            <el-table-column prop="balance" label="可用" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="!scope.row.balance">
                  0
                </template>
                <template v-else>
                  {{scope.row.balance}}
                </template>
              </template>
            </el-table-column>
            <!--            <el-table-column prop="frozenBalance" label="冻结" show-overflow-tooltip></el-table-column>-->
            <!--            <el-table-column prop="toReleased" label="待释放" show-overflow-tooltip></el-table-column>-->
            <el-table-column prop="isLock" label="状态" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.isLock==1">
                  冻结
                </template>
                <template v-else>
                  正常
                </template>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="100"  fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenFundDiglog(scope.row)">操作</el-button>
              </template>
            </el-table-column>


          </el-table>
          <el-pagination
              @size-change="onHandleSizeChange"
              @current-change="onHandleCurrentChange"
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
              v-model="dialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleClose"
          >
      <span>
        <span>用户名:{{state.form.address}}</span>
        <br><br>
        <span style="margin-top: 15px;">调节币种:{{currentCoinUnit}}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large" >充值</el-radio>
                <el-radio :label="2" size="large" >扣款</el-radio>
              </el-radio-group>
        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>
            <template #footer>
              <div class="dialog-footer">
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeFundFn">
                  确定
                </el-button>
              </div>
            </template>
          </el-dialog>



        </el-tab-pane>
        <el-tab-pane label="现货资产">
          <el-table :data="state.assetsTableData.data" v-loading="state.assetsTableData.loading" style="width: 100%">
            <el-table-column prop="id" label="ID" align="center"></el-table-column>
            <el-table-column prop="coinname" label="币种" align="center"></el-table-column>
            <el-table-column prop="balance" label="可用" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="!scope.row.balance">
                  0
                </template>
                <template v-else>
                  {{scope.row.balance}}
                </template>
              </template>
            </el-table-column>
            <!--            <el-table-column prop="frozenBalance" label="冻结" show-overflow-tooltip></el-table-column>-->
            <!--            <el-table-column prop="toReleased" label="待释放" show-overflow-tooltip></el-table-column>-->
            <el-table-column prop="isLock" label="状态" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.isLock==1">
                  冻结
                </template>
                <template v-else>
                  正常
                </template>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="100"  fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenDetailDiglog(scope.row)">操作</el-button>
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

          <el-dialog
              v-model="dialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleClose"
          >
      <span>
        <span>用户名:{{state.form.address}}</span>
        <br><br>
        <span style="margin-top: 15px;">调节币种:{{currentCoinUnit}}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large" >充值</el-radio>
                <el-radio :label="2" size="large" >扣款</el-radio>
              </el-radio-group>
        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>

            <template #footer>

              <div class="dialog-footer">
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeSpotFn">
                  确定
                </el-button>
              </div>

              </template>

          </el-dialog>



        </el-tab-pane>
        <el-tab-pane label="合约资产">
          <el-table :data="state.swapTableData.data" v-loading="state.swapTableData.loading" style="width: 100%">
            <el-table-column prop="id" label="ID" align="center"></el-table-column>
            <el-table-column prop="coinname" label="币种" align="center"></el-table-column>
            <el-table-column prop="coinBalance" label="可用" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="!scope.row.coinBalance">
                  0
                </template>
                <template v-else>
                  {{scope.row.coinBalance}}
                </template>
              </template>
            </el-table-column>
            <!--            <el-table-column prop="frozenBalance" label="冻结" show-overflow-tooltip></el-table-column>-->
            <!--            <el-table-column prop="toReleased" label="待释放" show-overflow-tooltip></el-table-column>-->
            <el-table-column prop="isLock" label="状态" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.isLock==1">
                  冻结
                </template>
                <template v-else>
                  正常
                </template>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="100"  fixed="right">
              <template #default="scope">
                <el-button size="small" type="primary" @click="onOpenSwapDiglog(scope.row)">操作</el-button>
              </template>
            </el-table-column>


          </el-table>
          <el-pagination
              @size-change="onHandleSizeChange"
              @current-change="onHandleCurrentChange"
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
              v-model="dialogVisible"
              title="余额调节"
              width="500"
              :before-close="handleClose"
          >
      <span>
        <span>用户名:{{state.form.address}}</span>
        <br><br>
        <span style="margin-top: 15px;">调节币种:{{currentCoinUnit}}</span>
        <br>
        <span>
          <el-radio-group class="ml-4" v-model="radio">
                <el-radio :label="1" size="large" >充值</el-radio>
                <el-radio :label="2" size="large" >扣款</el-radio>
              </el-radio-group>
        </span>

      <el-input v-model="amount" placeholder="请输入充值数量" clearable style="margin-top: 15px;"></el-input>
      </span>

            <template #footer>

              <div class="dialog-footer">
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" @click="rechargeSwapFn">
                  确定
                </el-button>
              </div>

            </template>

          </el-dialog>



        </el-tab-pane>

      </el-tabs>



    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="MemberDetailDialog">
import {onMounted, reactive, ref, nextTick, defineAsyncComponent} from 'vue';
import { ElMessage } from 'element-plus'

import { useManagerManageApi } from '/@/api/manager';
import {useMemberApi} from "/@/api/member";
import {useWithdrawManageApi} from "/@/api/withdraw";
import {active} from "sortablejs";

let allAssets= ref(0);
let ai= ref(0);
let swapProfitLoss = ref(0);
let secondProfitLoss = ref(0);

const memberInfo = ref("");
let memberPO=reactive({});
const radio=ref(1);
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];
const memberTypeList=[{id:"",name:"请选择"},{id:1,name:"普通账户"},{id:1,name:"代理账户"},{id:2,name:"打枪账户"},{id:3,name:"员工账户"}];

const currentMemberId = ref("");
const amount=ref("");
const currentCoinUnit= ref("");
const currentUsername=ref("");
const dialogVisible=ref(false);

let walletId=ref(0);
let activeName = ref('first');

const onOpenDetailDiglog = (row: RowDicType) => {
  currentMemberId.value=row.memberId;
  dialogVisible.value=true;
  // currentCoinUnit.value=row.coin.unit;
  // currentUsername.value=row.coin.username;
  walletId.value=row.id;
  console.log("Spot弹出层===>walletId===>0212"+walletId.value);
};
//调节资金账户
const onOpenFundDiglog = (row: RowDicType) => {
  currentMemberId.value=row.memberId;
  dialogVisible.value=true;
  // currentCoinUnit.value=row.coin.unit;
  // currentUsername.value=row.coin.username;
  walletId.value=row.id;
  console.log("Fund弹出层===>walletId===>0212"+walletId.value);
};
const onOpenSwapDiglog = (row: RowDicType) => {
  currentMemberId.value=row.memberId;
  dialogVisible.value=true;
  // currentCoinUnit.value=row.coin.unit;
  // currentUsername.value=row.coin.username;
  walletId.value=row.id;
  console.log("Spot弹出层===>walletId===>0212"+walletId.value);
};




const updateMemberInfo = () =>{
  useManagerManageApi().updateMemberInfo({
    "id": pk.value,
    "memo": state.form.memo,
    "controlVal":state.form.controlVal
  }).then(res => {
    console.log("更新会员信息==>"+JSON.stringify(res));
    ElMessage.success(res.message);

    setTimeout(() => {
      closeDialog();
      emit('refresh');
    }, 500);

  });
}

const handleClose = () => {
  dialogVisible.value=false;
}

const rechargeFundFn = () =>{
  let amountVal= Number(amount.value);
  if (radio.value==2){
    amountVal=0-Number(amount.value);
  }
  useWithdrawManageApi().rechargeFund({
    "uid": currentMemberId.value,
    "walletId":walletId.value,
    "amount":amountVal
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));

    if (res.code==0){
      ElMessage.success(res.message);

      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);

    }else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}

const rechargeSpotFn = () =>{
  let amountVal= Number(amount.value);
  if (radio.value==2){
    amountVal=0-Number(amount.value);
  }
  useWithdrawManageApi().rechargeSpot({
    "uid": currentMemberId.value,
    "walletId":walletId.value,
    "amount":amountVal
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));

    if (res.code==0){
      ElMessage.success(res.message);

      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);

    }else {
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

    if (res.code==0){
      ElMessage.success(res.message);

      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);

    }else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);
const controlTypeList=[{id:"",name:"请选择"},{id:0,name:"不控制"},{id:1,name:"盈利"},{id:-1,name:"亏损"}];
// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  form: {
    controlVal:0,
    id:"",
    address: '',
    email: '',
    promotionCode: '',
    inviterId: '',
    phone: '',
    sex: '',
    registrationTime: '',
    ip: '',
    memo: '',
    phone4: '',
    phone5: '',
    phone6: '',
  },
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
  assetsTableData: {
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



  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
});

// 打开弹窗
const openDialog = (row: RowRoleType) => {
  memberInfo.value=""+row.id;
  pk.value=row.id;
  console.log("弹出层主页面==>"+JSON.stringify(row.id));
  state.dialog.title = '账户详情';
  getMemberDetail();
  state.dialog.isShowDialog = true;

  activeName.value="first"
  dialogVisible.value=false;


};
// 关闭弹窗
const closeDialog = () => {
  state.dialog.isShowDialog = false;
};
// 取消
const onCancel = () => {
  closeDialog();
};
// 提交
const getMemberDetail = () => {
  console.log("弹出层主页面PK.id==>"+JSON.stringify(pk.value));
  if (pk.value != null&&pk.value>0) {

    useManagerManageApi().getMemberDetail({
      "id": memberInfo.value
    }).then(res => {
      console.log("res.code==>"+res.code);
      if (res.code == 0) {
        memberPO=res.data.member;
        console.log("memberPO==>"+JSON.stringify(memberPO));
        //
        memberPO=res.data.member;
        allAssets.value = memberPO.allAssets;
        ai.value =memberPO.ai;
        swapProfitLoss.value = memberPO.swapProfitLoss;
        secondProfitLoss.value = memberPO.secondProfitLoss;

        console.log("allAssets==>"+allAssets.value);
        state.form.email=memberPO.email;
        state.form.id=memberPO.id;
        state.form.promotionCode=memberPO.promotionCode;
        let inviterIdStr=memberPO.inviterId;
        if (inviterIdStr==null){
          inviterIdStr="";
        }
        state.form.controlVal=memberPO.controlVal;
        state.form.inviterId=inviterIdStr;
        state.form.registrationTime=memberPO.registrationTime;



        let ipStr=memberPO.ip;
        if (ipStr==null){
          ipStr="";
        }
        state.form.ip=ipStr;
        let memo=memberPO.memo;
        if (memo==null){
          memo="";
        }
        state.form.memo=memo;

        //
      } else {

        // setTimeout(() => {
        //   closeDialog();
        //   emit('refresh');
        // }, 500);
        ElMessage.error(res.message);
      }

    }).catch(err => {

    })
  }



  // if (state.dialog.type === 'add') { }
};

const onHandleSizeChange = (val: number) => {
  state.tableData.param.pageSize = val;
  getWalletLogPage();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getWalletLogPage();
};
const tabsFn=(obj:object)=>{
  console.log("资金资产列表20250212=开始....=>"+obj.paneName);
  let paneName=obj.paneName;
  if (paneName==1){
    getWalletLogPage();
  }
  if (paneName==2){
    getFunWalletListFn();
  }
  if (paneName==3){
    getAssertsPage();
  }
  if (paneName==4){
    getSwapWalletListFn();
  }
}
const getSwapWalletListFn=()=>{

  state.tableData.loading = true;
  useMemberApi().swapWalletPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    //"coinname":coinname.value,
    "uid":pk.value

  }).then(res => {

    let data=res.data.records;
    let count=res.data.total;
    state.swapTableData.data = data;

    console.log("合约资产列表20250212==>"+JSON.stringify(data));


    state.buyTableData.total = count;
    setTimeout(() => {
      state.swapTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

const getFunWalletListFn=()=>{

  state.tableData.loading = true;
  useMemberApi().fundWalletPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "coinname":"",
    "uid":pk.value

  }).then(res => {

    let data=res.data.records;
    let count=res.data.total;
    state.buyTableData.data = data;

    console.log("资金资产列表20250212==>"+JSON.stringify(data));


    state.buyTableData.total = count;
    setTimeout(() => {
      state.buyTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}
const getAssertsPage = () => {
  state.tableData.loading = true;
  useMemberApi().memberWalletPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    //"coinname":coinname.value,
    "uid":pk.value

  }).then(res => {

    let data=res.data.records;
    let count=res.data.total;
    state.assetsTableData.data = data;

    console.log("资产列表20240910==>"+JSON.stringify(data));


    state.assetsTableData.total = count;
    setTimeout(() => {
      state.assetsTableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}
const walletAccount=ref("");
const status_id=ref("");

const getWalletLogPage = () => {
  state.tableData.loading = true;
  useWithdrawManageApi().walletLogPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "memberId":pk.value,
    "status_id":status_id.value,
    "fromDate":"",
    "endDate":"",
    "account":""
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


// 暴露变量
defineExpose({
  openDialog,
});

// 页面加载时
onMounted(() => {

});

</script>

<style scoped lang="scss">
.system-role-dialog-container {
  .menu-data-tree {
    width: 100%;
    border: 1px solid var(--el-border-color);
    border-radius: var(--el-input-border-radius, var(--el-border-radius-base));
    padding: 5px;
  }
}
</style>
