<template>
  <div class="form-adapt-container layout-pd"><!--只能使用这个class-->

    <div style="display: flex;">

    </div>

    <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
      <el-table-column prop="coinname" label="币种" align="center"></el-table-column>
      <el-table-column prop="balance" label="可用" show-overflow-tooltip>
        <template #default="scope">
          <template v-if="!scope.row.coinBalance">
            0
          </template>
          <template v-else>
            {{scope.row.coinBalance}}
          </template>
        </template>
      </el-table-column>
      <el-table-column prop="coinFrozenBalance" label="冻结" show-overflow-tooltip></el-table-column>
      <el-table-column prop="toReleased" label="待释放" show-overflow-tooltip></el-table-column>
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

    <DicDialog ref="dicDialogRef" @refresh="getPage()" />
  </div>
</template>

<script setup lang="ts" name="MemberSwapAssets">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useMemberApi } from '/@/api/member';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/manager/AddManager.vue'));
const props = defineProps(["memberInfo"]);//
const ChildMemberInfo = props.memberInfo;
// 定义变量内容
const dicDialogRef = ref();

const coinname=ref("");
const accountTypeList=[{id:"",name:"请选择账户类型"},{id:1,name:"资金账户"},{id:2,name:"量化账户"},{id:3,name:"杠杆账户"},{id:4,name:"期权账户"}    ];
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
  useMemberApi().swapWalletPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "coinname":coinname.value,
    "memberId":ChildMemberInfo

  }).then(res => {
    console.log("资产列表20240226==>"+JSON.stringify(res));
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
// 删除字典
const onRowDel = (row: RowDicType) => {
  ElMessageBox.confirm(`此操作将永久删除主管账号名称：“11”，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    saveRechargeFn(row.id);
  })
      .catch(() => {});
};
const saveRechargeFn = (id:number) => {
  useMemberApi().saveRecharge({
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
  let memberId=ChildMemberInfo.id;
  walletAccount.value=ChildMemberInfo.walletAccount;

  console.log("父组件传来的ID==>2023"+memberId);
  console.log("父组件传来的==>2023"+JSON.stringify(ChildMemberInfo));
  getPage();
});
</script>
