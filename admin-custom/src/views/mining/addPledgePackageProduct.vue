<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="869px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="交易类型">
              <el-select v-model="state.ruleForm.tranType" placeholder="请选择交易类型" size="default" style="width: 300px;">
                <el-option
                    v-for="item in tranTypeList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="链类型" label-width="100px">

              <el-input v-model="state.ruleForm.chainType" placeholder="请输入链类型" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="质押天数">
              <el-input v-model="state.ruleForm.day" placeholder="请输入质押天数" clearable  style="width: 300px;"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最小金额" label-width="100px">
              <el-input v-model="state.ruleForm.minMoney" placeholder="请输入最小金额" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最大金额" label-width="100px">
              <el-input v-model="state.ruleForm.maxMoney" placeholder="请输入最大金额" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="每日收益比例" label-width="100px">
              <el-input v-model="state.ruleForm.rate" placeholder="请输入每日收益比例" clearable></el-input>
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
					<el-button type="primary" @click="onSubmit" size="default">提交</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemRoleDialog">
import {onMounted, reactive, ref,nextTick} from 'vue';
import { ElMessage } from 'element-plus'

import { useLockMingApi } from '/@/api/lockmining';
const  tranTypeList=reactive([{id:0,name:"请选择"},{id:1,name:"日结套餐"},{id:1,name:"到期套餐"}]);
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const statusList=[{id:1,name:"启用"},{id:0,name:"禁用"}];
const roleListFn = () => {
  // useManagerManageApi().getRoleList({}).then(res => {
  //   roleList=res.message;
  //
  //   //console.log(JSON.stringify(newsCatList));
  // }).catch(err => {
  //
  // })
}

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    chainType: '', // 角色名称
    tranType: '', // 角色标识
    rate: '',
    day: '', // 排序
    minMoney: '', // 角色状态
    maxMoney: '', // 备注
    remark: '',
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


    state.dialog.title = '修改质押挖矿套餐配置';
    state.dialog.submitTxt = '确定';
  } else {
    state.dialog.title = '新增质押挖矿套餐配置';
    state.dialog.submitTxt = '确定';
    // 清空表单，此项需加表单验证才能使用


    state.ruleForm.day="";
    state.ruleForm.tranType="";
    state.ruleForm.chainType="";
    state.ruleForm.rate="";
    state.ruleForm.minMoney="";

    state.ruleForm.maxMoney = "";
    state.ruleForm.remark = "";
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
  if (state.ruleForm.tranType==""){
    ElMessage.error('请选择交易类型');
    return false;
  }
  if (state.ruleForm.chainType==""){
    ElMessage.error('请输入链类型');
    return false;
  }
  if (state.ruleForm.day==""){
    ElMessage.error('请输入质押天数');
    return false;
  }
  if (state.ruleForm.rate==""){
    ElMessage.error('请输入每日收益比例');
    return false;
  }
  if (state.ruleForm.minMoney==""){
    ElMessage.error('请输入最小金额');
    return false;
  }
  if (state.ruleForm.maxMoney==""){
    ElMessage.error('请输入最大金额');
    return false;
  }

  if (pk.value != null&&pk.value>0){
    useLockMingApi().saveProduct({
      "chainType": state.ruleForm.chainType,
      "day": state.ruleForm.day,
      "rate": state.ruleForm.rate,
      "minMoney": state.ruleForm.minMoney,
      "maxMoney":state.ruleForm.maxMoney,
      "tranType":state.ruleForm.tranType,
      "remark":state.ruleForm.remark,
      "id":pk.value
    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })
  }else {
    useLockMingApi().saveProduct({
      "chainType": state.ruleForm.chainType,
      "day": state.ruleForm.day,
      "rate": state.ruleForm.rate,
      "minMoney": state.ruleForm.minMoney,
      "maxMoney":state.ruleForm.maxMoney,
      "tranType":state.ruleForm.tranType,
      "remark":state.ruleForm.remark,
    }).then(res => {
      //alert(JSON.stringify(res));
      if (res.code == 500 || res.code == 401){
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
  roleListFn();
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
