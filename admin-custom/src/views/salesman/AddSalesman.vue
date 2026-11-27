<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="869px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="选择主管">
              <el-select v-model="state.ruleForm.parent_id" placeholder="请选择主管" size="default" style="width: 300px;">
                <el-option
                    v-for="item1 in parentList"
                    :key="item1.id"
                    :label="item1.username"
                    :value="item1.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="选择分组">
              <el-select v-model="state.ruleForm.group_id" placeholder="请选择分组" size="default" style="width: 300px;">
                <el-option
                    v-for="item in groupList"
                    :key="item.id"
                    :label="item.group_name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>






          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="用户名" label-width="100px">

              <el-input v-model="state.ruleForm.username" placeholder="请输入用户名" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="登录密码">
              <el-input v-model="state.ruleForm.password" placeholder="请输入登录密码" clearable  style="width: 300px;"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="确认登录密码" label-width="100px">
              <el-input v-model="state.ruleForm.password2" placeholder="请输入确认登录密码" clearable></el-input>
            </el-form-item>
          </el-col>


          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="限制发送条数" label-width="100px">
              <el-input v-model="state.ruleForm.sms_count" placeholder="请输入限制发送条数" clearable></el-input>
            </el-form-item>
          </el-col>


          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="备注">
              <el-input v-model="state.ruleForm.remarks" type="textarea" placeholder="请输入备注" maxlength="150"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="状态">
              <el-select v-model="state.ruleForm.status_id" placeholder="请选择状态" size="default" style="width: 300px;">
                <el-option
                    v-for="item in statusList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
				<span class="dialog-footer">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">提交</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemRoleDialog">
import {onMounted, reactive, ref,nextTick} from 'vue';
import { ElMessage } from 'element-plus'

import { useManagerManageApi } from '/@/api/manager';
import { useSalesmanManageApi } from '/@/api/salesman';
import { useGroupManageApi } from '/@/api/group';
let  parentList=reactive<ManagerType>({id:0,username:"请选择"});
let  groupList=reactive<ManagerType>({id:0,username:"请选择"});
const parent_id=ref("");
const group_id=ref("");

let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];
let  pk=ref(0);

const roleListFn = () => {
  // useManagerManageApi().getRoleList({}).then(res => {
  //   roleList=res.message;
  //
  //   //console.log(JSON.stringify(newsCatList));
  // }).catch(err => {
  //
  // })
}
const getManagerList = () => {
  useManagerManageApi().getManagerList({}).then(res => {

    parentList=res.message;

    console.log(JSON.stringify(parentList));
  }).catch(err => {

  })
}

const getGroupList = () => {
  useGroupManageApi().page({}).then(res => {

    groupList=res.data;

    console.log(JSON.stringify(groupList));
  }).catch(err => {

  })
}
// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    username: '', // 角色名称
    password: '', // 角色标识
    password2: '',
    sms_count: 0, // 排序
    status_id: 1, // 角色状态
    remarks: '', // 备注
    group_id:'',
    parent_id:''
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
    state.ruleForm = row;
    state.dialog.title = '编辑业务员账号';
    state.dialog.submitTxt = '修 改';

    pk.value=row.id;
    state.ruleForm.password2=row.password;

  } else {
    state.dialog.title = '新增业务员';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.sms_count=0;
    state.ruleForm.username="";
    state.ruleForm.password="";
    state.ruleForm.password2="";
    state.ruleForm.remarks="";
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
  if (state.ruleForm.sms_count==0){
    ElMessage.error('请输入短信限制发送条数');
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
    useSalesmanManageApi().updateSalesman({
      "username": state.ruleForm.username,
      "password": state.ruleForm.password,
      "status_id": state.ruleForm.status_id,
      "sms_count": state.ruleForm.sms_count,
      "remarks":state.ruleForm.remarks,
      "parent_id": state.ruleForm.parent_id,
      "group_id":state.ruleForm.group_id,
      "id":pk.value
    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {
      ElMessage.error(err);
    })
  }else {
    useSalesmanManageApi().saveSalesman({
      "username": state.ruleForm.username,
      "password": state.ruleForm.password,
      "status_id": state.ruleForm.status_id,
      "role_id": state.ruleForm.role_id,
      "remarks":state.ruleForm.remarks,
      "parent_id": state.ruleForm.parent_id,
      "group_id":state.ruleForm.group_id,
      "sms_count": state.ruleForm.sms_count,
    }).then(res => {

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
  roleListFn();
  getManagerList();
  getGroupList();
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
