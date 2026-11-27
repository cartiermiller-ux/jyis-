<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="70%">
      <el-form ref="roleDialogFormRef" :model="state.form" size="default" label-width="90px">

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种名称" label-width="140px" required>
              <el-input v-model="state.form.name" placeholder="请输入币种名称" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种简介" label-width="140px" required>
              <el-input v-model="state.form.information" placeholder="请输入币种简介" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="排序" label-width="140px"  required>
              <el-input v-model="state.form.sort" placeholder="请输入排序" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="状态" label-width="140px" required>
              <el-radio-group v-model="state.form.isDisplay" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>


        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="充币" label-width="140px" required>
              <el-radio-group v-model="state.form.canRecharge" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="提币" label-width="140px" required>
              <el-radio-group v-model="state.form.canWithdraw" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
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

<script setup lang="ts" name="AddCoin">
import {onMounted, reactive, ref,nextTick} from 'vue';
import {ElMessage, ElMessageBox, UploadProps} from 'element-plus'

import { useCoinManageApi } from '/@/api/coin';
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const uploadURL=ref(import.meta.env.VITE_API_URL+"admin/common/upload/local/image");
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const statusList=[{id:1,name:"启用"},{id:0,name:"停用"}];
const productTypeList=[{id:"0",name:"USDT"},{id:"1",name:"WEB3"},{id:"3",name:"NFT"}];
const publishTypeList=[{id:"0",name:"三方币"},{id:"1",name:"自开代币"}];
const productRecommendList=[{id:0,name:"启用"},{id:1,name:"热门"}];
const tranStatusList=[{id:1,name:"启用"},{id:0,name:"禁用"}];//id 值"0" 必须使用引号 不然会出错
const strategicPlanList=[{id:"1",name:"策略玩法1"}];
const roleListFn = () => {
  // useManagerManageApi().getRoleList({}).then(res => {
  //   roleList=res.message;
  //
  //   //console.log(JSON.stringify(newsCatList));
  // }).catch(err => {
  //
  // })
}
const radio1 = ref(0)
// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  form: {
    id:0,
    isDisplay: 0,
    code: '',
    name: '',
    nameCn: '',
    unit: '',

    canWithdraw: 0,
    canRecharge: 0,
    sort: "",
    minTxFee: 0,
    cnyRate: 0,
    usdRate: 0,
    maxTxFee: 0,
    enableRpc: 0,
    canAutoWithdraw: 0,
    withdrawThreshold: '',
    maxWithdrawAmount: '',
    minWithdrawAmount: '',
    infolink: "",
    information: "",
    minRechargeAmount: '',
    accountType: 0,
    depositAddress: ''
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
  console.log("type===="+JSON.stringify(type));
  if (type == 'edit') {
    console.log("主键===="+row.id);
    pk.value=row.id;
    state.form = row;

    //state.form.isDisplay = row.isDisplay;
    console.log("state.form.isDisplay====>>"+state.form.isDisplay);


    state.dialog.title = '修改币种';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增币种';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.form.name="";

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
  if (state.form.sort==""){
    ElMessage.error('请输入产品排序');
    return false;
  }
  if (state.form.name==""){
    ElMessage.error('请输入币种名称');
    return false;
  }
  state.form.cnyRate=0;
  if (pk.value != null&&pk.value>0){
    state.form.unit=state.form.name;
    state.form.nameCn=state.form.name;

    useCoinManageApi().saveCoin(state.form).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {
       console.log(err);
    });
  }else {
    state.form.unit=state.form.name;
    state.form.nameCn=state.form.name;
    state.form.id=0;
    useCoinManageApi().saveCoin(state.form).then(res => {
      console.log(res);
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {
      console.log(err);
    });
  }


  // if (state.dialog.type === 'add') { }
};
const handleRemove: UploadProps['onRemove'] = (file, uploadFiles) => {
  console.log("文件handleRemove==1111=="+JSON.stringify(file));
}

const handlePreview: UploadProps['onPreview'] = (uploadFile) => {
  console.log("文件handlePreview=222==="+JSON.stringify(uploadFile));

}
const beforeRemove: UploadProps['beforeRemove'] = (uploadFile, uploadFiles) => {
  console.log("文件beforeRemove==333=="+JSON.stringify(uploadFile));
  return ElMessageBox.confirm(
      `Cancel the transfert of ${uploadFile.name} ?`
  ).then(
      () => true,
      () => false
  )
}
const handleExceed: UploadProps['onExceed'] = (files, uploadFiles) => {

}
const successFn:UploadProps['onSuccess'] =(files, uploadFiles)=>{
  //文件上传成功=======>>>>>>>{"type":"ok","message":"http://test2023.code2028.xyz/upload/20230105/8d141f7c91cb3e5564843f87a19f327f.jpeg","data":[]}
  console.log("文件上传成功=======>>>>>>>"+files.data);
  state.ruleForm.logo="http://39.98.54.68/"+files.data;
}




let myFiles = ref([])

//选择文件
let onchange = (file) => {
  //myFiles.value.push(file.raw)
  console.log('-------------' + myFiles.value)
}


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
