<template>
  <div class="form-adapt-container layout-pd"><!--只能使用这个class-->

      <div style="display: flex;">

        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
<!--          <span style="margin-left: 25px;">账户类型:</span>-->
<!--          <el-select v-model="status_id" placeholder="账户类型" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">-->
<!--            <el-option-->
<!--                v-for="item in accountTypeList"-->
<!--                :key="item.id"-->
<!--                :label="item.name"-->
<!--                :value="item.id"-->
<!--            />-->
<!--          </el-select>-->
          <span style="margin-left: 25px;">充扣类型:</span>
          <el-select v-model="rechargeType" placeholder="请选择充扣类型" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in rechargeTypeList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>

          <span style="margin-left: 25px;">币种:</span>
          <el-select v-model="coin" placeholder="请选择充扣类型" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in coinList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>

          <span style="margin-left: 25px;">充值金额:</span>
          <el-input size="default"  style="max-width: 100px;margin-left: 10px;" v-model="rechargeAmount"  class="m-2"> </el-input>

          <el-button size="default" type="primary" class="ml10" @click="okFn()"> 确认操作 </el-button>




          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
        <el-table-column prop="amount" label="数量" align="center"></el-table-column>
        <el-table-column prop="totalAssets" label="业务类型" show-overflow-tooltip>
          <template #default="scope">
           充值
          </template>
        </el-table-column>
        <el-table-column prop="memberType" label="帐变前" show-overflow-tooltip></el-table-column>
        <el-table-column prop="lastIp" label="帐变后" show-overflow-tooltip></el-table-column>
        <el-table-column prop="lastIp" label="帐变类型" show-overflow-tooltip></el-table-column>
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

  </div>
</template>

<script setup lang="ts" name="MemberCKRecord">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import {Session} from "/@/utils/storage";
import {useWithdrawManageApi} from "/@/api/withdraw";
// 引入组件

const props = defineProps(["memberInfo"]);//
const ChildMemberInfo = props.memberInfo;
// 定义变量内容
const dicDialogRef = ref();
const status_id=ref("");
const coin=ref("");
const accountTypeList=[{id:"",name:"请选择账户类型"},{id:1,name:"资金账户"},{id:2,name:"现货账户"},{id:3,name:"合约账户"},{id:4,name:"理财账户"}    ];

const coinList=[{id:"",name:"请选择币种"},{id:23,name:"USDT"},{id:32,name:"BTC"},{id:35,name:"ETH"},{id:57,name:"USDC"}    ];

const rechargeTypeList=[{id:"",name:"请选择充扣类型"},{id:1,name:"充值"},{id:2,name:"扣款"},{id:3,name:"赠送"}];
const rechargeType=ref("");
const walletAccount=ref("");
const rechargeAmount=ref("");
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

const getPage = () => {
  state.tableData.loading = true;
  useWithdrawManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "account":walletAccount.value,
    "status_id":status_id.value,
    "fromDate":"",
    "endDate":"",
    "transactionNumber":""
  }).then(res => {
    let data=res.data.content;
    let count=res.data.totalElements;
    state.tableData.data = data;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

// 打开新增字典弹窗
const onOpenAddDic = (type: string) => {
  dicDialogRef.value.openDialog(type);
};
// 打开修改字典弹窗
const onOpenEditDic = (type: string, row: RowDicType) => {
  dicDialogRef.value.openDialog(type, row);
};

const okFn = () => {
  let coinUnit="";
  coinList.find((item)=>{
    if(item.id === coin.value){
      coinUnit=item.name;
    }
  });



  useWithdrawManageApi().recharge({
    "uid": ChildMemberInfo,
    "unit":coinUnit,
    "amount":rechargeAmount.value
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));

    if (res.code==0){
      ElMessage.success(res.message);
      setTimeout(() => {
        getPage();
      }, 500);
    }else {
      ElMessage.error(res.msg);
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
  let memberId=ChildMemberInfo.id;
  walletAccount.value=ChildMemberInfo.walletAccount;

  console.log("父组件传来的ID==>2023"+memberId);
  console.log("父组件传来的==>2023"+JSON.stringify(ChildMemberInfo));
  getPage();
});
</script>
