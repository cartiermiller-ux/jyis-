<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">

        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>会员ID:</span>
          <el-input size="default" placeholder="请输入会员ID" style="max-width: 120px;margin-left: 10px;" v-model="id"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">会员账号:</span>
          <el-input size="default" placeholder="请输入会员账号" style="max-width: 180px;margin-left: 10px;" v-model="email"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">用户类型:</span>
          <el-select v-model="memberType" placeholder="请选择用户类型" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in memberTypeList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>

          <span style="margin-left: 25px;">上级ID:</span>
          <el-input size="default" placeholder="请输入上级ID" style="max-width: 120px;margin-left: 10px;" v-model="parentId"  class="m-2"> </el-input>


          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>
          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="会员ID" show-overflow-tooltip width="100px"></el-table-column>
        <el-table-column prop="email" label="账号" width="180px" show-overflow-tooltip></el-table-column>
        <el-table-column prop="balance" label="余额(USD)" show-overflow-tooltip  width="150"></el-table-column>

        <!--        <el-table-column prop="memberType" label="用户类型" show-overflow-tooltip>-->
        <!--          <template #default="scope">-->
        <!--            <template v-if="scope.row.memberType == 1">-->
        <!--              普通账户-->
        <!--            </template>-->
        <!--            <template v-if="scope.row.memberType == 2">-->
        <!--              代理账户-->
        <!--            </template>-->
        <!--            <template v-if="scope.row.memberType == 3">-->
        <!--              打枪账户-->
        <!--            </template>-->
        <!--            <template v-if="scope.row.memberType == 4">-->
        <!--              员工账户-->
        <!--            </template>-->
        <!--            <template v-else>-->
        <!--              普通账户-->
        <!--            </template>-->
        <!--          </template>-->
        <!--        </el-table-column>-->

        <!--        <el-table-column prop="loan" label="贷款金额" show-overflow-tooltip></el-table-column>-->





        <el-table-column prop="secondProfitLoss" label="累计盈亏(USD)" show-overflow-tooltip width="140"></el-table-column>


        <!--        <el-table-column prop="quantitativeAssets" label="理财账户" show-overflow-tooltip>-->
        <!--          <template #default="scope">-->
        <!--            <template v-if="!scope.row.quantitativeAssets">-->
        <!--              0-->
        <!--            </template>-->
        <!--            <template v-else>-->
        <!--              {{scope.row.quantitativeAssets}}-->
        <!--            </template>-->
        <!--          </template>-->
        <!--        </el-table-column>-->


        <!--        <el-table-column prop="optionAssets" label="期权账户" show-overflow-tooltip align="center">-->
        <!--          <template #default="scope">-->
        <!--            <template v-if="!scope.row.optionAssets">-->
        <!--                 0-->
        <!--            </template>-->
        <!--            <template v-else>-->
        <!--              {{scope.row.optionAssets}}-->
        <!--            </template>-->
        <!--          </template>-->
        <!--        </el-table-column>-->

        <!--        <el-table-column prop="parentId" label="上级代理" show-overflow-tooltip  align="center">-->
        <!--          <template #default="scope">-->
        <!--            <template v-if="!scope.row.parentId">-->
        <!--              无-->
        <!--            </template>-->
        <!--            <template v-else>-->
        <!--              {{scope.row.parentId}}-->
        <!--            </template>-->
        <!--          </template>-->
        <!--        </el-table-column>-->

        <!--        <el-table-column prop="promotionCode" label="邀请码" show-overflow-tooltip  align="center">-->

        <!--        </el-table-column>-->

        <!--        <el-table-column prop="totalAssets" label="总资产" show-overflow-tooltip>-->
        <!--          <template #default="scope">-->
        <!--            <template v-if="!scope.row.totalAssets">-->
        <!--              0-->
        <!--            </template>-->
        <!--            <template v-else>-->
        <!--              {{scope.row.totalAssets}}-->
        <!--            </template>-->
        <!--          </template>-->
        <!--        </el-table-column>-->

        <el-table-column prop="status" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.status == '-1' ">
              禁用
            </template>
            <template v-else>
              正常
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="registrationTime" label="注册时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="lastLoginTime" label="最后登录时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="ip" label="登录IP" show-overflow-tooltip></el-table-column>

        <el-table-column prop="memo" label="备注" show-overflow-tooltip></el-table-column>





        <el-table-column label="操作" width="200"  fixed="right">
          <template #default="scope">
<!--            <el-button size="small" type="primary" @click="onOpenCKDiglog(scope.row)">上下分</el-button>-->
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
    <MemberDetailDialog ref="memberDetailDialogRef" @refresh="getPage()" />

    <el-dialog
        v-model="dialogVisible"
        title="余额调节"
        width="500"
        :before-close="handleClose"
    >
      <span>
        <span>用户名:{{currentUsername}}</span>
        <br><br>
        <span style="margin-top: 15px;">调节币种:USD</span>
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
          <el-button type="primary" @click="rechargeFn">
            确定
          </el-button>
        </div>
      </template>
    </el-dialog>

  </div>
</template>

<script setup lang="ts" name="MemberPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import {Session} from "/@/utils/storage";
import {useWithdrawManageApi} from "/@/api/withdraw";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/member/AddMemberDialog.vue'));

const MemberDetailDialog = defineAsyncComponent(() => import('/@/views/member/MemberDetailDialog.vue'));

const dialogVisible=ref(false);
// 定义变量内容
const dicDialogRef = ref();
const memberDetailDialogRef=ref();
const email=ref("");
const memberType=ref("");
const id=ref("");
const parentId= ref("");
const memberTypeList=[{id:"",name:"请选择"},{id:1,name:"普通用户"},{id:2,name:"C2C商家"},{id:3,name:"交易员"},];
const handleClose = () => {
  dialogVisible.value=false;
}
const onOpenCKDiglog = (row: RowDicType) => {
  //memberDetailDialogRef.value.openDialog(row);
  currentMemberId.value=row.id;
  dialogVisible.value=true;

  currentUsername.value=row.email;
};
const amount=ref("");
const radio=ref(1);
const currentUsername=ref("");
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
const resetFn = () => {
  parentId.value="";
  id.value="";
  email.value="";
  memberType.value="";
}


const getPage = () => {
  state.tableData.loading = true;
  useManagerManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "email":email.value,
    "id":id.value,
    "memberType":memberType.value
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

const onOpenDetailDiglog = (row: RowDicType) => {
  memberDetailDialogRef.value.openDialog(row);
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
const currentMemberId = ref("");
const rechargeFn = () =>{
  let amountVal= Number(amount.value);
  if (radio.value==2){
    amountVal=0-Number(amount.value);
  }
  useWithdrawManageApi().recharge({
    "uid": currentMemberId.value,
    "unit":"USD",
    "amount":amountVal
  }).then(res => {
    console.log("充值返回==>"+JSON.stringify(res));
    if (res.code == 4000){
      window.location.href="/login"
    }

    if (res.code==0){
      ElMessage.success(res.message);
      setTimeout(() => {
        getPage();
      }, 500);
      dialogVisible.value=false;
    }else {
      ElMessage.error(res.msg);
    }


  }).catch(err => {

  })
}

const delManagerFn = (id:number) => {
  useManagerManageApi().delManager({
    "id": id,
  }).then(res => {
    console.log(JSON.stringify(res));

    if (res.type=="ok"){
      ElMessage.success(res.msg);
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
  getPage();
});
</script>
