<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="769px">
      <el-form ref="roleDialogFormRef"

               :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="角色名称">
              <el-input v-model="state.ruleForm.roleName" placeholder="请输入角色名称" clearable></el-input>
            </el-form-item>
          </el-col>

        </el-row>
      </el-form>
      <template #footer>
				<span class="dialog-footer">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">确 定</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemRoleDialog">
import {nextTick, reactive, ref} from 'vue';
import {useRoleManageApi} from "/@/api/role";

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);
let  pk=ref(0);
// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    roleName: '', // 角色名称
    roleSign: '', // 角色标识
    sort: 0, // 排序
    status: true, // 角色状态
    describe: '', // 角色描述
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
    state.dialog.title = '编辑角色';
    state.dialog.submitTxt = '修 改';
    state.ruleForm.roleName=row.role;
    pk.value=row.id;
  } else {
    pk.value=0;
    state.ruleForm.roleName="";
    state.dialog.title = '新增角色';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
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
const loading = ref(true);
// 提交
const onSubmit = () => {
  closeDialog();
  let id=state.ruleForm.id;
  if (id!=null&&id>0){

  }else{
    id=0;
  }
  useRoleManageApi().updateName({
    "id": id,
    "roleName": state.ruleForm.roleName,
  }).then(res => {
    console.log(JSON.stringify(res.data));
    setTimeout(() => {
      nextTick(() => {
        loading.value=false;
        emit('refresh');
      });
    }, 500);


  }).catch(err => {
    loading.value=false;
  })



};


// 暴露变量
defineExpose({
  openDialog,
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
