<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenAddDic('add')" style="display: none;">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新增
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span style="flex: 1;margin-top: 6px;">日期:</span>
          <el-date-picker
              style="height: 32px;width: 280px;margin-left: 10px;padding-top: 2px;"
              v-model="dateModel"
              type="daterange"
              format="YYYY-MM-DD"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期">
          </el-date-picker>
          <span style="margin-top: 10px;margin-left: 25px;">订单号:</span>
          <el-input size="default" placeholder="请输入订单号" style="max-width: 180px;height: 32px;margin-left: 10px;" v-model="filterSearch.orderNo"  class="m-2"> </el-input>
          <span style="margin-top: 10px;margin-left: 25px;">会员账号:</span>
          <el-input size="default" placeholder="请输入会员账号" style="max-width: 180px;height: 32px;margin-left: 10px;" v-model="filterSearch.memberAddress"  class="m-2"> </el-input>
          <el-button size="default" type="primary" class="ml10"  style="margin-left: 10px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>
          <el-button size="default" type="info" class="ml10"  @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="会员id" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="truename" label="用户账号" show-overflow-tooltip></el-table-column>
<!--        <el-table-column prop="memberType" label="用户类型" show-overflow-tooltip></el-table-column>-->
<!--        <el-table-column prop="agent" label="上级代理" show-overflow-tooltip  align="center">-->
<!--          <template #default="scope">-->
<!--            <template v-if="!scope.row.agent">-->
<!--              无-->
<!--            </template>-->
<!--            <template v-else>-->
<!--              {{scope.row.agent}}-->
<!--            </template>-->
<!--          </template>-->
<!--        </el-table-column>-->

        <el-table-column prop="orderNo" label="订单号" show-overflow-tooltip></el-table-column>
        <el-table-column prop="coin" label="币种" show-overflow-tooltip>
          <template #default="scope">


            {{scope.row.usdtType}}({{scope.row.cashtype}})


          </template>
        </el-table-column>




        <el-table-column prop="money" label="充值金额" show-overflow-tooltip>

        </el-table-column>
        <el-table-column prop="createdAt" label="充值时间" show-overflow-tooltip></el-table-column>



        <el-table-column prop="address" label="充值收款地址" show-overflow-tooltip align="center">

        </el-table-column>



        <el-table-column prop="invitationCode" label="订单状态" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="scope.row.status == '1' ">
              <span style="color: #67c23a">充值成功</span>
            </template>
            <template v-else-if="scope.row.status == '-1' ">
              <span style="color: #ff5c51">充值失败</span>
            </template>
            <template v-else>
              待审核
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="voucher" label="凭证" show-overflow-tooltip>
          <template #default="scope">
          <img :src="scope.row.voucher" height="40"/>
          </template>
        </el-table-column>



        <el-table-column prop="updatedAt" label="审核时间" show-overflow-tooltip></el-table-column>



        <el-table-column prop="remarks" label="备注" show-overflow-tooltip></el-table-column>





        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenDetailDiglog(scope.row)">查看</el-button>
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
        title="充值审核"
        width="500"
        :before-close="handleClose"
    >
      <span>
        <span style="color: #000000;font-weight: 700;"><span style="color: #666;font-weight: normal;">用户名:</span>&nbsp;{{currentDialogVO.currentUsername}}</span>
        <br><br>
        <span style="margin-top: 15px;color: #000000;font-weight: 700;"><span style="color: #666;font-weight: normal;">充值币种:</span>&nbsp;{{currentDialogVO.currentCoinUnit}}</span>
        <br><br>
        <span style="margin-top: 15px;color: #000000;font-weight: 700;"><span style="color: #666;font-weight: normal;">充值金额:</span>&nbsp;{{currentDialogVO.currentMoney}}{{currentDialogVO.currentCoinUnit}}</span>
        <br><br>
        <span style="margin-top: 15px;color: #000000;font-weight: 700;"><span style="color: #666;font-weight: normal;">充值时间:</span>&nbsp;{{currentDialogVO.createdAt}}</span>
        <br><br>
        <span style="margin-top: 15px;">凭证:</span>
        <br><br>
        <span style="margin-top: 15px;">
          <img :src="currentDialogVO.voucher"  style="height: 100px;"/>
        </span>

         <el-button type="success" @click="audit(currentDialogVO.id,1)"  style="width: 100px;"  v-if="currentDialogVO.status==0">通过</el-button>

         <el-button type="danger" @click="audit(currentDialogVO.id,-1)" style="width: 100px;"  v-if="currentDialogVO.status==0">拒绝</el-button>

      </span>
      <template #footer  v-if="currentDialogVO.status!=0">
        <div class="dialog-footer">

          <el-button type="primary" @click="dialogVisible=false">
            返回
          </el-button>
        </div>
      </template>
    </el-dialog>

  </div>
</template>

<script setup lang="ts" name="recharge">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useRechargeManageApi } from '/@/api/recharge';

import {Session} from "/@/utils/storage";
import {formatDate} from "/@/utils/formatTime";
import {fa} from "element-plus/es/locale";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/manager/AddManager.vue'));

const dialogVisible=ref(false);

const handleClose = () => {
  dialogVisible.value=false;
}

// 定义变量内容
const dicDialogRef = ref();
const memberAddress=ref("");
const orderNo=ref("");
const statusList=[{id:-1,name:"所有状态"},{id:1,name:"启用"},{id:0,name:"停用"}];
const dateModel=ref("");
const state = reactive<SysDicState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10
    },
  },
});
const filterSearch=reactive({
      memberAddress:"",
      fromDate:"",
      endDate:"",
  orderNo:"",
      pageNo: 1,
      pageSize: 10,
      account: '',
      address: '',
      unit: '',
      property: [],
      direction: []
});

const  resetFn = () => {
  dateModel.value="";
  filterSearch.memberAddress="";
  filterSearch.orderNo="";

  getPage();

}

const currentDialogVO=reactive({
  currentMoney: 0,
  voucher: "",
  currentUsername: '',
  address: '',
  currentCoinUnit:'',
  createdAt:'',
  id:0,
  status:0,

});
declare interface RechargeRecord {
  voucher: string;
  money: number;
  truename: string;
  currentCoinUnit: boolean;
  createdAt: string;
  id:number;
  currency:number;
  usdtType:string;
  status:number;

}
const onOpenDetailDiglog = (row: RechargeRecord) => {
  currentDialogVO.status= row.status;
  currentDialogVO.id=row.id;
  currentDialogVO.voucher=row.voucher;
  currentDialogVO.currentMoney=row.money;
  currentDialogVO.currentUsername=row.truename;
  currentDialogVO.createdAt=row.createdAt;
  if(row.currency == 23){
    currentDialogVO.currentCoinUnit="USDT("+row.usdtType+")";
  }
 if(row.currency == 32) {
   currentDialogVO.currentCoinUnit = "BTC";
 }

     if(row.currency == 35) {
       currentDialogVO.currentCoinUnit = "ETH";
     }


  dialogVisible.value=true;

};

const getPage = () => {
  let arr = dateModel.value;
  console.log(arr.length);
  let fromDate = "";
  let endDate = "";
  if (arr != null) {
    if (arr.length == 2) {
      fromDate = formatDate(new Date(arr[0]), 'YYYY-mm-dd');
      console.log(fromDate);
      endDate = formatDate(new Date(arr[1]), 'YYYY-mm-dd');
    }
  }
  if(fromDate!=null&&fromDate.length==10) {
    filterSearch.fromDate = fromDate;
  }else{
    filterSearch.fromDate = "";
  }
  if(endDate!=null&&endDate.length==10) {
    filterSearch.endDate = endDate;
  }else{
    filterSearch.endDate = "";
  }
  if (orderNo.value!=null&&orderNo.value.length>0){
    filterSearch.orderNo= orderNo.value;
  }
  filterSearch.status=0;
  state.tableData.loading = true;
  useRechargeManageApi().page(filterSearch,{
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "status":0

  }).then(res => {
    let count=res.data.total;
    state.tableData.data = res.data.records;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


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
// 打开修改字典弹窗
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

    delManagerFn(row.id);


  })
      .catch(() => {});
};

const audit = (id:number,status:number) => {
  let statusZH="";
  if (status==1){
    statusZH="您确认通过充值审核吗?"
  }else{
    statusZH="您确认拒绝充值审核吗?"
  }
  ElMessageBox.confirm(`“${statusZH}”，是否确定?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {

    useRechargeManageApi().audit({
      "id": id,
      "status": status
    }).then(res => {
      console.log("审核返回==>"+JSON.stringify(res));

      if (res.code == 0) {
        ElMessage.success(res.message);
        dialogVisible.value=false;

        setTimeout(() => {
          getPage();
        }, 0);
      } else {
        ElMessage.error(res.msg);
      }


    }).catch(err => {

    })
  });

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
  getPage();
});
</script>
