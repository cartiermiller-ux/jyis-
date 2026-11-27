<template>
  <div class="system-user-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="769px">
      <el-form ref="userDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="用户名" required>
              <el-input v-model="state.ruleForm.username" placeholder="请输入用户名" clearable readonly></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="谷歌密码">
              <el-input v-model="state.ruleForm.googleKey" placeholder="请输入谷歌密码" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20"  v-if="false">
            <el-form-item label="绑定角色" required>
              <el-select v-model="state.ruleForm.roleId" placeholder="请选择角色" clearable class="w100">
                <el-option
                    v-for="item2 in roleList"
                    :key="item2.id"
                    :label="item2.role"
                    :value="item2.id"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="手机号">
              <el-input v-model="state.ruleForm.mobilePhone" placeholder="请输入手机号" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="邮箱">
              <el-input v-model="state.ruleForm.email" placeholder="请输入" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="登录密码" required>
              <el-input v-model="state.ruleForm.password" placeholder="请输入登录密码" type="text" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="确认密码" required>
              <el-input v-model="state.ruleForm.password2" placeholder="请再次输入登录密码" type="text" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="用户状态" required>
              <el-select v-model="state.ruleForm.status" placeholder="用户状态" size="default" style="width: 120px;margin-left: 5px;"  class="m-2">
                <el-option
                    v-for="item in statusList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>

          </el-col>
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="备注">
              <el-input v-model="state.ruleForm.remark" type="textarea" placeholder="请输入备注" maxlength="150"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
				<span class="dialog-footer">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">{{ state.dialog.submitTxt }}</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="edit_user_dialog">
import {nextTick, onMounted, reactive, ref} from 'vue';
import {useRoleManageApi} from "/@/api/role";
import {ElMessage} from "element-plus";
import {useAdminApi} from "/@/api/admin";
const roleList=ref("");
const pk=ref(0);
// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);
const statusList=[{id:0,name:"已启用"},{id:1,name:"禁用"}];
// 定义变量内容
const userDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    username: '', // 账户名称
    userNickname: '', // 用户昵称
    roleId: '', // 关联角色
    department: [] as string[], // 部门
    mobilePhone: '', // 手机号
    email: '', // 邮箱
    googleKey: '', // 性别
    password: '', // 账户密码
    password2: '', // 账户过期
    status: '', // 用户状态
    remark: '', // 用户描述
  },
  deptData: [] as DeptTreeType[], // 部门数据
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
});

// 打开弹窗
const openDialog = (type: string, row: RowUserType) => {
  if (type === 'edit') {
    state.ruleForm = row;
    state.dialog.title = '修改用户';
    state.dialog.submitTxt = '修 改';
    pk.value=row.id;
    state.ruleForm.password="";
    state.ruleForm.password2="";

  } else {
    state.dialog.title = '新增用户';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    nextTick(() => {
      userDialogFormRef.value.resetFields();
    });
  }
  state.dialog.isShowDialog = true;
  getMenuData();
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
  if (state.ruleForm.username==""){
    ElMessage.error('请输入用户名');
    return false;
  }
  if (state.ruleForm.roleId==""){
    ElMessage.error('请输入用户名');
    return false;
  }

  if (pk.value != null&&pk.value>0){
    useAdminApi().saveAdmin({
      "email": state.ruleForm.email,
      "username": state.ruleForm.username,
      "password": state.ruleForm.password,
      "status": state.ruleForm.status,
      "roleId": state.ruleForm.roleId,
      "remark": state.ruleForm.remark,
      "googleKey": state.ruleForm.googleKey,
      "mobilePhone":state.ruleForm.mobilePhone,
      "department_id":1,
      "id":pk.value
    }).then(res => {
      console.log("2023.新增小管理员=====》"+res.code);
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })
  }else {
    if (state.ruleForm.password==""){
      ElMessage.error('请输入登录密码');
      return false;
    }
    if (state.ruleForm.password!=state.ruleForm.password2){
      ElMessage.error('两次输入密码不一致');
    }
    useAdminApi().saveAdmin({
      "email": state.ruleForm.email,
      "username": state.ruleForm.username,
      "password": state.ruleForm.password,
      "status": state.ruleForm.status,
      "roleId": state.ruleForm.roleId,
      "remark": state.ruleForm.remark,
      "googleKey": state.ruleForm.googleKey,
      "mobilePhone":state.ruleForm.mobilePhone,
      "department_id":1,//这个暂时用不到
    }).then(res => {
      //alert(JSON.stringify(res));
      if (res.type=="error"){
        ElMessage.error(res.message);
      }else{
        setTimeout(() => {
          closeDialog();
          emit('refresh');
        }, 500);
      }

    }).catch(err => {

    })
  }


  // if (state.dialog.type === 'add') { }
};






// 初始化部门数据
const getMenuData = () => {
  state.deptData.push({
    deptName: 'vueNextAdmin',
    createTime: new Date().toLocaleString(),
    status: true,
    sort: Math.random(),
    describe: '顶级部门',
    id: Math.random(),
    children: [
      {
        deptName: 'IT外包服务',
        createTime: new Date().toLocaleString(),
        status: true,
        sort: Math.random(),
        describe: '总部',
        id: Math.random(),
      },
      {
        deptName: '资本控股',
        createTime: new Date().toLocaleString(),
        status: true,
        sort: Math.random(),
        describe: '分部',
        id: Math.random(),
      },
    ],
  });
};
const getRoleList = () => {

  // useRoleManageApi().page({
  //   "pageNo": 1,
  //   "pageSize": 20,
  // }).then(res => {
  //
  //   roleList.value = res.data.content;
  //
  //
  //
  // }).catch(err => {
  //
  // })
}
// 页面加载时
onMounted(() => {
  getRoleList();
});
// 暴露变量
defineExpose({
  openDialog,
});
</script>
