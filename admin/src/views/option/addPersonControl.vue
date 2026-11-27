<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="569px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20" label-width="100px"  required>
            <el-form-item label="类型" label-width="100px"  required>
              <el-select v-model="state.ruleForm.controlType" placeholder="请选择类型" size="default" style="width: 300px;"  required>
                <el-option
                    v-for="item in controlTypeList"
                    :key="item.id"
                    :label="item.name"

                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="会员" label-width="100px"  required>

              <el-input v-model="state.ruleForm.memberAccount" placeholder="请输入会员账号或者会员id" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="备注" label-width="100px"  required>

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

<script setup lang="ts" name="addPersonControl">
import {onMounted, reactive, ref,nextTick} from 'vue';
import { ElMessage } from 'element-plus'

import { useOptionApi } from '/@/api/option';
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const controlTypeList=reactive([{id:1,name:"盈利"},{id:2,name:"亏损"},{id:3,name:"买涨盈利"},{id:4,name:"买跌盈利"}]);


// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    controlType: '', // 角色名称
    remark: '', // 角色标识
    memberAccount: '',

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


    state.dialog.title = '修改个人空场';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增个人空场';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.memberAccount="";
    state.ruleForm.controlType="";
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
  if (state.ruleForm.memberAccount==""){
    ElMessage.error('请输入会员账号或者会员id');
    return false;
  }
  if (state.ruleForm.controlType==""){
    ElMessage.error('请选择类型');
    return false;
  }
  if (state.ruleForm.remark==""){
    ElMessage.error('请输入备注');
    return false;
  }

  if (pk.value != null&&pk.value>0){
    useOptionApi().savePersonControl({
      "controlType": state.ruleForm.controlType,
      "member": state.ruleForm.memberAccount,
      "remark": state.ruleForm.remark,
      "id":pk.value
    }).then(res => {
      if (res.code == 500){
        ElMessage.error(res.message);
        return false;
      }
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })
  }else {
    useOptionApi().savePersonControl({
      "controlType": state.ruleForm.controlType,
      "member": state.ruleForm.memberAccount,
      "remark": state.ruleForm.remark,
      "id":""
    }).then(res => {

      if (res.code == 500){
        ElMessage.error(res.message);
        return false;
      }
        setTimeout(() => {
          closeDialog();
          emit('refresh');
        }, 500);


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
