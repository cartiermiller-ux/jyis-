<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="80%" style="height: 80%;">




          <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

                        <el-table-column prop="uid" label="用户ID" show-overflow-tooltip width="100px"></el-table-column>
            <el-table-column prop="account" label="用户账号" show-overflow-tooltip width="170px"></el-table-column>
            <el-table-column prop="allInvestAmount" label="跟单本金" show-overflow-tooltip width="105px">
              <template #default="scope">
                {{scope.row.allInvestAmount}}
              </template>
            </el-table-column>

            <el-table-column prop="balance" label="跟单可用本金" show-overflow-tooltip width="125px">
              <template #default="scope">
                {{scope.row.balance}}
              </template>
            </el-table-column>

            <el-table-column prop="volume" label="每单金额" show-overflow-tooltip>
              <template #default="scope">
                {{scope.row.amountPerOrder}}
              </template>
            </el-table-column>
            <el-table-column prop="tp" label="止盈" show-overflow-tooltip>
            </el-table-column>



            <el-table-column prop="sl" label="止损" show-overflow-tooltip width="93px">
            </el-table-column>





            <el-table-column prop="status" label="状态" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.status == 1 ">
                  <span style="color:#42b983">正常</span>
                </template>
                <template v-else>
                  <span style="color:#FF0000">已取消</span>
                </template>


              </template>

            </el-table-column>




            <el-table-column prop="createDate" label="跟单时间" show-overflow-tooltip width="120px">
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


let traderPO=reactive({});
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
let activeName = ref('followUserTab');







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

  state.dialog.title = '跟单用户列表';


  getFollowUserList();

  // //
  // if(traderPO.status == 0 ){
  //   traderPO.status="待审核"
  // }else if(traderPO.status == 1 ){
  //   traderPO.status="审核通过"
  // }else if(traderPO.status == 7 ){
  //   traderPO.status="已拉黑"
  // }

  console.log("orderPO==>"+JSON.stringify(traderPO));
  state.dialog.isShowDialog = true;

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
  getFollowUserList();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getFollowUserList();
};
const tabsFn=(obj:object)=>{

    getFollowUserList();

}


const status_id=ref("");

const getFollowUserList = () => {
  state.tableData.loading = true;
  useCopyTradeApi().getFollowUserList({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "traderId":pk.value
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
