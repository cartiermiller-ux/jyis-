<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="1000px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="会员ID" label-width="120px" required>

              <el-input v-model="state.ruleForm.id"  :readonly="true" ></el-input>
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
            <el-form-item label="订单号" label-width="120px" required>

              <el-input v-model="state.ruleForm.orderNo"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种" label-width="120px" required>

              <el-input v-model="state.ruleForm.coinName"  :readonly="true"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="提现数量" label-width="120px" required>

              <el-input v-model="state.ruleForm.totalAmount"  :readonly="true" ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="提币手续费" label-width="120px" required style="display: flex;">
              <el-input v-model="state.ruleForm.fee"  :readonly="true" style="flex: 1;"></el-input>
              &nbsp;{{state.ruleForm.unit}}
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="实际到账" label-width="120px" required  style="display: flex;">

              <el-input v-model="state.ruleForm.arrivedAmount"  :readonly="true" style="flex: 1;"></el-input>
              &nbsp;{{state.ruleForm.coinName}}
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="提币收款地址" label-width="120px" required style="display: flex;">
              <el-input v-model="state.ruleForm.address"  :readonly="true" style="flex: 1;"></el-input>

            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="申请时间" label-width="120px" required  style="display: flex;">
              <el-input v-model="state.ruleForm.createTime"  :readonly="true" style="flex: 1;"></el-input>

            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="订单状态" label-width="120px" required  style="display: flex;">
              <el-input v-model="state.ruleForm.statusZH"  :readonly="true" style="flex: 1;"></el-input>

            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="审核时间" label-width="120px" required  style="display: flex;">
              <el-input v-model="state.ruleForm.dealTime"  :readonly="true" style="flex: 1;"></el-input>

            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="审核人" label-width="120px" required style="display: flex;">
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
    arrivedAmount: '', // 角色名称
    address: '', // 角色标识
    password2: '',
    role_id: '', // 排序
    status_id: 1, // 角色状态
    remarks: '', // 备注
    account:'',
    coinName:''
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
        statusZH='审核通过';
    }
    if (status == '2'){
      statusZH='审核不通过';
    }
    if (status == '3'){
      statusZH='提币成功';
    }
    state.ruleForm.statusZH=statusZH;

    codeUrl.value=row.address;

    state.dialog.title = '提现详情';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增主管账户';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.role_id="";
    state.ruleForm.username="";
    state.ruleForm.password="";
    state.ruleForm.password2="";
    state.ruleForm.remarks="";

    state.ruleForm.role_id = "";
    state.ruleForm.remarks = "";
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
// 获取菜单结构数据
const getMenuData = () => {
  state.menuData = [
    {
      id: 1,
      label: '系统管理',
      children: [
        {
          id: 11,
          label: '菜单管理',
          children: [
            {
              id: 111,
              label: '菜单新增',
            },
            {
              id: 112,
              label: '菜单修改',
            },
            {
              id: 113,
              label: '菜单删除',
            },
            {
              id: 114,
              label: '菜单查询',
            },
          ],
        },
        {
          id: 12,
          label: '角色管理',
          children: [
            {
              id: 121,
              label: '角色新增',
            },
            {
              id: 122,
              label: '角色修改',
            },
            {
              id: 123,
              label: '角色删除',
            },
            {
              id: 124,
              label: '角色查询',
            },
          ],
        },
        {
          id: 13,
          label: '用户管理',
          children: [
            {
              id: 131,
              label: '用户新增',
            },
            {
              id: 132,
              label: '用户修改',
            },
            {
              id: 133,
              label: '用户删除',
            },
            {
              id: 134,
              label: '用户查询',
            },
          ],
        },
      ],
    },
    {
      id: 2,
      label: '权限管理',
      children: [
        {
          id: 21,
          label: '前端控制',
          children: [
            {
              id: 211,
              label: '页面权限',
            },
            {
              id: 212,
              label: '页面权限',
            },
          ],
        },
        {
          id: 22,
          label: '后端控制',
          children: [
            {
              id: 221,
              label: '页面权限',
            },
          ],
        },
      ],
    },
  ];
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
