<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="869px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="用户ID" label-width="100px">
              <el-input v-model="state.ruleForm.uid" placeholder="请输入用户ID" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="号码">
              <el-input v-model="state.ruleForm.phone" placeholder="请输入号码" clearable></el-input>
            </el-form-item>
          </el-col>


          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="语音转发号码" label-width="100px">

              <el-input v-model="state.ruleForm.voice_forwarding_phone" placeholder="可留空" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="备注" label-width="100px">
              <el-input v-model="state.ruleForm.remarks" type="textarea" placeholder="请输入备注" maxlength="150"></el-input>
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
import {usePhoneManageApi} from "/@/api/phone_manage";
let  parentList=reactive<ManagerType>({id:0,username:"请选择"});
let  groupList=reactive<ManagerType>({id:0,username:"请选择"});
const parent_id=ref("");
const group_id=ref("");

let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];
let  pk=ref(0);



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
    uid: '', // 角色名称
    phone: '', // 角色标识
    voice_forwarding_phone: '',
    status_id: 1, // 角色状态
    remarks: '', // 备注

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
    state.dialog.title = '编辑号码';
    state.dialog.submitTxt = '修 改';
    pk.value=row.id;


  } else {
    state.dialog.title = '新增号码';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.uid="";
    state.ruleForm.phone="";
    state.ruleForm.voice_forwarding_phone="";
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
  if (state.ruleForm.uid==""){
    ElMessage.error('请输入用户id');
    return false;
  }
  if (state.ruleForm.phone==""){
    ElMessage.error('请输入号码');
    return false;
  }
  if (pk.value != null&&pk.value>0){
    usePhoneManageApi().updatePhoneManage({
      "uid": state.ruleForm.uid,
      "phone": state.ruleForm.phone,
      "status_id": state.ruleForm.status_id,
      "voice_forwarding_phone": state.ruleForm.voice_forwarding_phone,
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
    usePhoneManageApi().savePhoneManage({
      "uid": state.ruleForm.uid,
      "phone": state.ruleForm.phone,
      "status_id": state.ruleForm.status_id,
      "voice_forwarding_phone": state.ruleForm.voice_forwarding_phone,
      "remarks":state.ruleForm.remarks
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
