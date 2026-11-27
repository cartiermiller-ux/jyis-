<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="80%" style="height: 80%;">

      <el-tabs type="border-card"  v-model="activeName"
               @tab-click="tabsFn">
        <el-tab-pane name="first" label="订单列表">

          <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
            <el-table-column prop="changeVal" label="购买数量" align="center">
              <template #default="scope">
                {{Number(scope.row.amount).toFixed(2)}}
              </template>
            </el-table-column>
            <el-table-column prop="price" label="价格" show-overflow-tooltip>
              <template #default="scope">
                {{Number(scope.row.price).toFixed(2)}}
              </template>
            </el-table-column>
            <el-table-column prop="beforeBalance" label="付款金额" show-overflow-tooltip>
              <template #default="scope">
                {{Number(scope.row.cny).toFixed(2)}}
              </template>
            </el-table-column>
            <el-table-column prop="createDate" label="下单时间" show-overflow-tooltip>
              <template #default="scope">
                {{scope.row.createDate}}
              </template>
            </el-table-column>
            <el-table-column prop="account" label="卖家" show-overflow-tooltip></el-table-column>
            <el-table-column prop="status" label="状态" show-overflow-tooltip>
              <template #default="scope">
                <template v-if="scope.row.status == 0 ">
                  待付款
                </template>
                <template v-else-if="scope.row.status == 1 ">
                  待放币
                </template>
                <template v-else-if="scope.row.status == 7 ">
                  已取消
                </template>
                <template v-else-if="scope.row.status == 8 ">
                  已完成
                </template>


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
import {useC2CApi} from "/@/api/c2c";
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
  state.dialog.title = '广告关联订单';
  getBuyOrderPage();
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


const onHandleSizeChange = (val: number) => {
  state.tableData.param.pageSize = val;
  getBuyOrderPage();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getBuyOrderPage();
};
const tabsFn=(obj:object)=>{
  console.log("资金资产列表20250212=开始....=>"+obj.paneName);
  let paneName=obj.paneName;

    getBuyOrderPage();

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
const walletAccount=ref("");
const status_id=ref("");

const getBuyOrderPage = () => {
  state.tableData.loading = true;
  useC2CApi().orderByAdvPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "advId":pk.value,
    "status_id":status_id.value,
    "fromDate":"",
    "endDate":"",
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
