<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width:80px;">
<!--          <el-button size="default" type="success" class="ml10" @click="onOpenAddDic('add')">-->
<!--            <el-icon>-->
<!--              <ele-FolderAdd />-->
<!--            </el-icon>-->
<!--            新增-->
<!--          </el-button>-->
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">



          <el-input size="default" placeholder="请输入用户名或姓名搜索" style="max-width: 180px;margin-left: 10px;" v-model="account"  class="m-2"> </el-input>

          <el-input size="default" placeholder="请输入身份证号搜索" style="max-width: 180px;margin-left: 10px;" v-model="cardNo"  class="m-2"> </el-input>

          <span style="margin-left: 25px;">审核状态:</span>
          <el-select v-model="auditStatus" placeholder="请选择用户类型" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
            <el-option
                v-for="item in applyStatusArr"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>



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

        <el-table-column prop="id" label="编号" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="memberId" label="会员ID" show-overflow-tooltip></el-table-column>
        <el-table-column prop="account" label="用户名" show-overflow-tooltip>

        </el-table-column>
        <el-table-column prop="realName" label="真实姓名" show-overflow-tooltip></el-table-column>



        <el-table-column prop="idCard" label="身份证/护照" show-overflow-tooltip width="150px">
        </el-table-column>

        <el-table-column prop="identityCardImgFront" label="正面照片" show-overflow-tooltip width="150px">
          <template #default="scope">
            <img :src="scope.row.identityCardImgFront" height="40"  @click="openURL(scope.row.identityCardImgFront)"/>
          </template>
        </el-table-column>
        <el-table-column prop="identityCardImgReverse" label="反面照片" show-overflow-tooltip width="150px">
          <template #default="scope">
            <img :src="scope.row.identityCardImgReverse" height="40"  @click="openURL(scope.row.identityCardImgReverse)"/>
          </template>
        </el-table-column>

        <el-table-column prop="createTime" label="实名日期" show-overflow-tooltip></el-table-column>


        <el-table-column prop="auditStatus" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.auditStatus== 0 ">
              未认证
            </template>
            <template v-else-if="scope.row.auditStatus== 1 ">
              <span style="color: #000;">待审核</span>
            </template>
            <template v-else-if="scope.row.auditStatus== 2 ">
              <span style="color: #67c23a;">审核成功</span>
            </template>
            <template v-else-if="scope.row.auditStatus== 3 ">
              <span style="color: #f56c6c;">审核失败</span>
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="rejectReason" label="备注" show-overflow-tooltip></el-table-column>

        <el-table-column label="操作" width="160"  fixed="right">
          <template #default="scope">
            <el-button size="small" type="primary" @click="auditSuccesFn(scope.row)"
                       v-if="scope.row.auditStatus==1">通过</el-button>

            <template v-if="scope.row.auditStatus==1">
              <el-button size="small" type="danger" @click="auditFailFn(scope.row)">拒绝</el-button>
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
    </el-card>

    <el-dialog v-model="dialogFormVisible" title="审核失败" width="500">
      <el-form :model="form">
        <el-form-item label="拒绝理由" :label-width="formLabelWidth">
          <el-input v-model="form.rejectReason" autocomplete="off" />
        </el-form-item>

      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogFormVisible = false">Cancel</el-button>
          <el-button type="primary" @click="auditReallyFailFn">
            Confirm
          </el-button>
        </div>
      </template>
    </el-dialog>

    <MemberDetailDialog ref="memberDetailDialogRef" @refresh="getPage()" />
  </div>
</template>

<script setup lang="ts" name="MemberAuditPage">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useManagerManageApi } from '/@/api/manager';

import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/member/AddMemberDialog.vue'));

const MemberDetailDialog = defineAsyncComponent(() => import('/@/views/member/MemberDetailDialog.vue'));
const dialogFormVisible = ref(false)
const formLabelWidth = '140px'
// 定义变量内容
const dicDialogRef = ref();
const memberDetailDialogRef=ref();
const  openURL = (url:string) => {
  window.open(url);
}
const account=ref("");
const cardNo=ref("");
const auditStatus= ref("");
const applyStatusArr=[{id:"",name:"请选择"},{id:0,name:"待审核"},{id:1,name:"审核失败"},{id:2,name:"审核成功"}];

const form = reactive({
  rejectReason: '',
  id:0
})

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
  auditStatus.value="";
  account.value="";
  cardNo.value="";
  getPage()
}

const getPage = () => {
  state.tableData.loading = true;
  useManagerManageApi().auditPage({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "auditStatus":auditStatus.value,
    "account":account.value,
    "cardNo":cardNo.value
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

const auditFailFn = (row: RowDicType) => {
  dialogFormVisible.value= true;
  form.id= row.id;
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
const auditSuccesFn = (row: RowDicType) => {
  ElMessageBox.confirm('您确认审核通过吗?', '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {

    memberCheckPass(row.id);


  })
      .catch(() => {});
};
const auditReallyFailFn = (id:number) =>{
  useManagerManageApi().memberCheckNotPass({
    "id":form.id,
    "rejectReason":form.rejectReason
  }).then(res => {
    console.log("审核结果=>1004=>"+JSON.stringify(res));
    dialogFormVisible.value= false;
    if (res.code== 0){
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
const memberCheckPass = (id:number) => {
  useManagerManageApi().memberCheckPass({
    "id": id,
  }).then(res => {
    console.log("审核结果=>1004=>"+JSON.stringify(res));

    if (res.code== 0){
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
