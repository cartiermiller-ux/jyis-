<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="569px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">

        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="手续费" label-width="100px" required style="display: flex;">
              <el-input v-model="state.ruleForm.fee" placeholder="请输入手续费" clearable style="flex: 1;"></el-input>
              <span style="width:20px;margin-left: 5px;">%</span>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20" required>
            <el-form-item label="最小值" label-width="100px" required>

              <el-input v-model="state.ruleForm.minFee" placeholder="请输入最小值" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="最大值" label-width="100px" required>

              <el-input v-model="state.ruleForm.maxFee" placeholder="请输入最大值" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="备注" label-width="100px">

              <el-input v-model="state.ruleForm.remark" placeholder="请输入备注" clearable></el-input>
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

<script setup lang="ts" name="addOptionFee">
import {onMounted, reactive, ref,nextTick} from 'vue';
import { ElMessage } from 'element-plus'

import { useOptionApi } from '/@/api/option';
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const statusList=[{id:1,name:"启用"},{id:0,name:"禁用"}];


// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    fee: '', // 角色名称
    minFee: '', // 角色标识
    maxFee: '',
    remark: '', // 排序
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
    console.log("主键===="+row.id);
    pk.value=row.id;
    state.ruleForm = row;

    state.dialog.title = '修改交易手续费配置';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增交易手续费配置';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.fee="";
    state.ruleForm.minFee="";
    state.ruleForm.maxFee="";
    state.ruleForm.remark="";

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
  if (state.ruleForm.fee==""){
    ElMessage.error('请输入手续费');
    return false;
  }
  if (state.ruleForm.maxFee==""){
    ElMessage.error('请输入最小手续费');
    return false;
  }
  if (state.ruleForm.maxFee==""){
    ElMessage.error('请输入最大手续费');
    return false;
  }

  if (pk.value != null&&pk.value>0){
    useOptionApi().saveOptionFee({
      "fee": state.ruleForm.fee,
      "minFee": state.ruleForm.minFee,
      "maxFee": state.ruleForm.maxFee,
      "remark": state.ruleForm.remark,
      "id":pk.value
    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })
  }else {
    useOptionApi().saveOptionFee({
      "fee": state.ruleForm.fee,
      "minFee": state.ruleForm.minFee,
      "maxFee": state.ruleForm.maxFee,
      "remark": state.ruleForm.remark,
    }).then(res => {
      console.log("saveOptionFee====>"+JSON.stringify(res));
      if (res.code == 500){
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
