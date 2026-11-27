<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">

        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>会员ID:</span>
          <el-input size="default" placeholder="请输入会员ID" style="max-width: 120px;margin-left: 10px;" v-model="id"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">会员账号:</span>
          <el-input size="default" placeholder="请输入会员账号" style="max-width: 180px;margin-left: 10px;" v-model="walletAccount"  class="m-2"> </el-input>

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

        <el-table-column prop="id" label="会员id" show-overflow-tooltip width="100px"></el-table-column>
        <el-table-column prop="username" label="会员地址" width="180px" show-overflow-tooltip></el-table-column>
        <el-table-column prop="allAssets" label="账户余额(U)" show-overflow-tooltip></el-table-column>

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



        <el-table-column prop="ai" label="AI理财(U)" show-overflow-tooltip width="150px">
        </el-table-column>

        <el-table-column prop="secondProfitLoss" label="秒合约盈亏(U)" show-overflow-tooltip width="150"></el-table-column>


                <el-table-column prop="quantitativeAssets" label="理财账户" show-overflow-tooltip>
                  <template #default="scope">
                    <template v-if="!scope.row.quantitativeAssets">
                      0
                    </template>
                    <template v-else>
                      {{scope.row.quantitativeAssets}}
                    </template>
                  </template>
                </el-table-column>
        <el-table-column prop="leverAssets" label="合约订单(U)" show-overflow-tooltip>
          <template #default="scope">

            {{scope.row.swapProfitLoss}}

          </template>
        </el-table-column>

                <el-table-column prop="optionAssets" label="期权账户" show-overflow-tooltip align="center">
                  <template #default="scope">
                    <template v-if="!scope.row.optionAssets">
                         0
                    </template>
                    <template v-else>
                      {{scope.row.optionAssets}}
                    </template>
                  </template>
                </el-table-column>

        <el-table-column prop="parentId" label="上级代理" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="!scope.row.parentId">
              无
            </template>
            <template v-else>
              {{scope.row.parentId}}
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="promotionCode" label="邀请码" show-overflow-tooltip  align="center">

        </el-table-column>

        <el-table-column prop="totalAssets" label="总资产" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="!scope.row.totalAssets">
              0
            </template>
            <template v-else>
              {{scope.row.totalAssets}}
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="status" label="控制输赢" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.controlVa == 1 ">
              <span style="color: #67c23a;font-weight: 700;">包赢</span>
            </template>
            <template v-else-if="scope.row.controlVa == -1 ">
              <span style="color:red;font-weight: 700;">包输</span>
            </template>
            <template v-else>
              <span style="color:#000000;">不控制</span>
            </template>

          </template>
        </el-table-column>

        <el-table-column prop="registrationTime" label="注册时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="lastLoginTime" label="最后登录时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="ip" label="登录IP" show-overflow-tooltip></el-table-column>

        <el-table-column prop="memo" label="备注" show-overflow-tooltip></el-table-column>





        <el-table-column label="操作" width="100"  fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenDetailDiglog(scope.row)">控制</el-button>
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
  </div>
</template>

<script setup lang="ts" name="MemberPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/member/AddMemberDialog.vue'));

const MemberDetailDialog = defineAsyncComponent(() => import('/@/views/option/ControlMemberDetailDialog.vue'));

// 定义变量内容
const dicDialogRef = ref();
const memberDetailDialogRef=ref();
const walletAccount=ref("");
const memberType=ref("");
const id=ref("");
const parentId= ref("");
const memberTypeList=[{id:"",name:"请选择"},{id:1,name:"普通账户"},{id:1,name:"代理账户"},{id:2,name:"打枪账户"},{id:3,name:"员工账户"}];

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
  walletAccount.value="";
  memberType.value="";
}
const getPage = () => {
  state.tableData.loading = true;
  useManagerManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "walletAccount":walletAccount.value,
    "id":id.value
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
