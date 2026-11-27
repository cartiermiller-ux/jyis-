<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="1000px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="会员ID" label-width="120px" required>

              <el-input v-model="state.ruleForm.uid"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="会员账号" label-width="120px" required>

              <el-input v-model="state.ruleForm.account"  :readonly="true"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="押金" label-width="120px" required>

              <el-input v-model="state.ruleForm.bond"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="商家名称" label-width="120px" required>

              <el-input v-model="state.ruleForm.name"  :readonly="true"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="申请日期" label-width="120px" required>

              <el-input v-model="state.ruleForm.createDate"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="广告数量" label-width="120px" required style="display: flex;">
              <el-input v-model="state.ruleForm.publishCount"  :readonly="true" style="flex: 1;"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="手机号" label-width="120px" required>

              <el-input v-model="state.ruleForm.mobile"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="银行账户" label-width="120px" required style="display: flex;">
              <el-input v-model="state.ruleForm.bankAccount"  :readonly="true" style="flex: 1;"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="支付宝账号" label-width="120px" required>

              <el-input v-model="state.ruleForm.aliAccount"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="微信账号" label-width="120px" required style="display: flex;">
              <el-input v-model="state.ruleForm.wechatAccount"  :readonly="true" style="flex: 1;"></el-input>
            </el-form-item>
          </el-col>
        </el-row>




        <el-row :gutter="35"  v-if="false">
          <el-col :xs="12" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="个人简介" label-width="120px" required  style="display: flex;">
              <el-input
                  v-model="state.ruleForm.introduction"
                  style="width: 240px"
                  :rows="2"
                  type="textarea"
              />

            </el-form-item>
          </el-col>
        </el-row>


        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="审核时间" label-width="120px" required  style="display: flex;">
              <el-input v-model="state.ruleForm.joinDate"  :readonly="true" style="flex: 1;"></el-input>

            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="审核人" label-width="120px" required style="display: flex;">
              后台管理员
            </el-form-item>
          </el-col>
        </el-row>


      </el-form>
      <template #footer>
				<span class="dialog-footer">

					<el-button type="primary" @click="onCancel" size="default">返回</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemRoleDialog">
import {onMounted, reactive, ref,nextTick} from 'vue';
import { ElMessage } from 'element-plus'
import QrcodeVue from 'qrcode.vue'
import { useManagerManageApi } from '/@/api/manager';
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const img=ref("");
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];
const codeUrl = ref("");
const size = ref<string>("140");


// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    account: '', // 角色名称
    bond: '', // 角色标识
    nickname: '',
    name:'',
    uid: '', // 排序
    avatar: '', // 角色状态
    remarks: '', // 备注
    createDate:'',
    introduction:"",
    joinDate:"",
    publishCount:"",
    bankAccount:"",
    aliAccount:"",
    wechatAccount:""


  },
  menuData: [] as TreeType[],
  menuProps: {
    children: 'children',
    label: 'label',
  },
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
});

// 打开弹窗
const openDialog = (type: string, row: RowRoleType) => {
  if (type === 'edit') {
    console.log("主键===="+row.id);
    pk.value=row.id;
    state.ruleForm = row;
    let status=row.status;
    let statusZH="待审核";
    if (status == '1'){
        statusZH='等待放币';
    }
    if (status == '2'){
      statusZH='审核失败';
    }
    if (status == '3'){
      statusZH='提币成功';
    }
    if (row.traderCategory==0){
      row.traderCategoryZH="合约交易员"
    }else {
      row.traderCategoryZH="衍生品交易员"
    }

    codeUrl.value=row.address;

    state.dialog.title = 'C2C商家详情';
    state.dialog.submitTxt = '修 改';
  }
  state.dialog.isShowDialog = true;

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
const onSubmit = () => {
  if (state.ruleForm.role_id==""){
    ElMessage.error('请选择角色');
    return false;
  }
  if (state.ruleForm.username==""){
    ElMessage.error('请输入用户名');
    return false;
  }
  if (state.ruleForm.password==""){
    ElMessage.error('请输入登录密码');
    return false;
  }
  if (state.ruleForm.password!=state.ruleForm.password2){
    ElMessage.error('两次输入密码不一致');
  }
  if (pk.value != null&&pk.value>0){
    useManagerManageApi().updateManager({
      "username": state.ruleForm.username,
      "password": state.ruleForm.password,
      "status_id": state.ruleForm.status_id,
      "role_id": state.ruleForm.role_id,
      "remarks":state.ruleForm.remarks,
      "id":pk.value
    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })
  }else {
    useManagerManageApi().saveManager({
      "username": state.ruleForm.username,
      "password": state.ruleForm.password,
      "status_id": state.ruleForm.status_id,
      "role_id": state.ruleForm.role_id,
      "remarks":state.ruleForm.remarks
    }).then(res => {
      //alert(JSON.stringify(res));
      if (res.type=="error"){
        ElMessage.error(res.message);
      }else{
        setTimeout(() => {
          closeDialog();
          emit('refresh');
        }, 0);
      }

    }).catch(err => {

    })
  }


  // if (state.dialog.type === 'add') { }
};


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
#noborder :deep(.el-input__wrapper) {
  border: none !important;

  box-shadow: none !important;

  padding: 0px; //前边边距去掉
}
//:deep(#noborder .el-input__wrapper) {
//  border: none !important;
//
//  box-shadow: none !important;
//
//  padding: 0px; //前边边距去掉
//
//}
</style>
