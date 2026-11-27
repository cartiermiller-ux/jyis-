<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="80%" style="height: 80%;">

      <el-tabs type="border-card"  v-model="activeName"
               @tab-click="tabsFn">
        <el-tab-pane name="first">
          <template #label>
            <span><i class="el-icon-date"></i> 交易员订单详情</span>
          </template>
          <el-form :model="state.form" size="default" class="mb35" style="margin-top:0px;">

            <el-divider border-style="dashed"  style="margin-top: -10px;"/>
            <el-row :gutter="35">
              <el-col :span="10" class="mb10">
                <el-form-item label="会员账户" label-width="100px">
                  <el-input v-model="orderPO.account"
                            :readonly="true"></el-input>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="35">
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="订单ID" label-width="100px">
                  <el-input v-model="orderPO.id" :readonly="true"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="交易对" label-width="100px">
                  <el-input v-model="orderPO.symbol" :readonly="true"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="保证金" label-width="100px">
                  <el-input v-model="orderPO.principalAmount" :readonly="true"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="方向" label-width="100px">
                  <el-input v-model="orderPO.direction" clearable></el-input>
                </el-form-item>
              </el-col>

            </el-row>

            <el-row :gutter="35">
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="开仓价" label-width="100px">
                  <el-input v-model="orderPO.openPrice" clearable></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="平仓价" label-width="100px">
                  <el-input v-model="orderPO.closePrice" clearable></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="订单类型" label-width="100px">
                  <el-input v-model="orderPO.entrustType" clearable></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
                <el-form-item label="状态" label-width="100px">
                  <el-input v-model="orderPO.status"  clearable></el-input>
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


        <el-tab-pane label="跟随订单列表" name="followorders">
          <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

<!--            <el-table-column prop="memberId" label="用户ID" show-overflow-tooltip width="100px"></el-table-column>-->
            <el-table-column prop="account" label="用户账号" show-overflow-tooltip width="170px"></el-table-column>
            <el-table-column prop="symbol" label="交易对" show-overflow-tooltip width="105px">
              <template #default="scope">
                {{scope.row.symbol}}/USDT
              </template>
            </el-table-column>
            <el-table-column prop="volume" label="数量" show-overflow-tooltip>
              <template #default="scope">
                {{scope.row.volume}}
              </template>
            </el-table-column>
            <el-table-column prop="direction" label="方向" show-overflow-tooltip>
              <template #default="scope">
                <template v-if=" scope.row.direction == 0 ">
                  <span style="color:#42b983">买入</span>
                </template>
                <template v-else-if="  scope.row.direction == 1  ">
                  <span style="color:#FF0000">卖出</span>
                </template>

              </template>
            </el-table-column>



            <el-table-column prop="openPrice" label="开仓价" show-overflow-tooltip width="93px">
            </el-table-column>

            <el-table-column prop="closePrice" label="平仓价" show-overflow-tooltip width="93px">
            </el-table-column>



            <el-table-column prop="entrustType" label="类型" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.entrustType == '1' ">
                  <span style="color:#42b983">市价</span>
                </template>
                <template v-else-if="scope.row.entrustType == '2' ">
                  <span style="color:#FF0000">限价</span>
                </template>
                <template v-else>
                  <span style="color:#999">其他</span>
                </template>

              </template>

            </el-table-column>

            <el-table-column prop="status" label="状态" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.status == '1' ">
                  <span style="color:#42b983">持仓中</span>
                </template>
                <template v-else-if="scope.row.status == '7' ">
                  <span style="color:#FF0000">已平仓</span>
                </template>


              </template>

            </el-table-column>

            <el-table-column prop="status" label="盈亏" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.profitAndLoss > 0 ">
                  <span style="color:#42b983">盈利</span>
                </template>
                <template v-else-if="scope.row.profitAndLoss < 0 ">
                  <span style="color:#FF0000">亏损</span>
                </template>
                <template v-else>
                  <span style="color:#999">交易中</span>
                </template>

              </template>

            </el-table-column>

            <el-table-column prop="profitAndLoss" label="盈亏金额" show-overflow-tooltip width="100px">
              <template #default="scope">
                <template v-if="scope.row.profitAndLoss > 0 ">
                  <span style="color:#42b983">{{scope.row.profitAndLoss}}</span>
                </template>

                <template v-if="scope.row.profitAndLoss < 0 ">
                  <span style="color:#FF0000">{{scope.row.profitAndLoss}}</span>
                </template>

                <template v-if="scope.row.profitAndLoss == 0 ">
                  <span style="color:#000">0</span>
                </template>
                <template v-if="!scope.row.profitAndLoss ">
                  <span style="color:#000"></span>
                </template>

              </template>
            </el-table-column>



            <el-table-column prop="createDate" label="时间" show-overflow-tooltip width="120px">
              <template #default="scope">

                  <span style="color:#42b983">{{scope.row.createDate.substring(5,16)}}</span>

              </template>
            </el-table-column>




<!--            <el-table-column label="操作" width="110">-->
<!--              <template #default="scope">-->
<!--                <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">查看跟单</el-button>-->
<!--              </template>-->
<!--            </el-table-column>-->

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
import { useCopyTradeApi } from '/@/api/copytrade';

let allAssets= ref(0);
let ai= ref(0);
let swapProfitLoss = ref(0);
let secondProfitLoss = ref(0);

const memberInfo = ref("");
let orderPO=reactive({});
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




  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
});

// 打开弹窗
const openDialog = (row: RowRoleType) => {

  pk.value=row.id;

  state.dialog.title = '订单详&跟单列表';
  orderPO=row;
  //
  if(orderPO.direction == 0 ){
    orderPO.direction="买入"
  }else{
    orderPO.direction="卖出"
  }
  //
  if(orderPO.entrustType == 1 ){
    orderPO.entrustType="市价"
  }else if(orderPO.entrustType == 2 ){
    orderPO.entrustType="限价"
  }
  else{
    orderPO.entrustType="其他"
  }
  //
  if(orderPO.status == 0 ){
    orderPO.status="委托中"
  }else if(orderPO.status == 3 ){
    orderPO.status="持仓中"
  }else if(orderPO.status == 4 ){
    orderPO.status="已平仓"
  }

  console.log("orderPO==>"+JSON.stringify(orderPO));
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
const getOrderDetail = () => {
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
  getFollowsPage();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getFollowsPage();
};
const tabsFn=(obj:object)=>{
  console.log("资金资产列表20250212=开始....=>"+obj.paneName);
  let paneName=obj.paneName;
  if (paneName==1){
    getMemberDetail();
  }
  if (paneName=="followorders"){
    getFollowsPage();
  }
}


const status_id=ref("");

const getFollowsPage = () => {
  state.tableData.loading = true;
  useCopyTradeApi().followOrderPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "copyId":pk.value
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
