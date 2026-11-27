<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="869px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">

          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="api_key" label-width="100px">

              <el-input v-model="state.ruleForm.api_key" placeholder="请输入api_key" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="api_secret">
              <el-input v-model="state.ruleForm.api_secret" placeholder="请输入api_secret" clearable  style="width: 300px;"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="app_id" label-width="100px">
              <el-input v-model="state.ruleForm.app_id" placeholder="请输入app_id" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20" style="height: 300px;">
            <el-form-item label="应用私钥">
              <el-input v-model="state.ruleForm.private_key" type="textarea" placeholder="请输入private_key"
                        :rows="14"></el-input>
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

import { useApiConfigManageApi } from '/@/api/api_config';
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];


// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    api_key: '', // 角色名称
    api_secret: '', // 角色标识
    app_id: '', // 排序
    status_id: 1, // 角色状态
    private_key: '', // 备注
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

    state.dialog.title = '修改Api';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增Api';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.api_key="";
    state.ruleForm.api_secret="";
    state.ruleForm.app_id="";
    state.ruleForm.private_key="";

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
  if (state.ruleForm.api_key==""){
    ElMessage.error('请输入api_key');
    return false;
  }
  if (state.ruleForm.api_secret==""){
    ElMessage.error('请输入api_secret');
    return false;
  }
  if (state.ruleForm.app_id==""){
    ElMessage.error('请输入app_id');
    return false;
  }
  if (state.ruleForm.private_key==""){
    ElMessage.error('请输入private_key');
  }
  if (pk.value != null&&pk.value>0){
    useApiConfigManageApi().updateApiConfig({
      "api_key": state.ruleForm.api_key,
      "api_secret": state.ruleForm.api_secret,
      "status_id": state.ruleForm.status_id,
      "app_id": state.ruleForm.app_id,
      "private_key":state.ruleForm.private_key,
      "id":pk.value
    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })
  }else {
    useApiConfigManageApi().saveApiConfig({
      "api_key": state.ruleForm.api_key,
      "api_secret": state.ruleForm.api_secret,
      "status_id": state.ruleForm.status_id,
      "app_id": state.ruleForm.app_id,
      "private_key":state.ruleForm.private_key,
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

</style>

