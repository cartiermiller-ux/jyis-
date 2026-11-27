<template>
  <div class="system-role-dialog-container">

      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px"  style="margin: 30px;">
        <el-row :gutter="35"  style="margin-top: 30px;">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="app名称" label-width="120px" required>

              <el-input v-model="state.ruleForm.title"  ></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="其他" label-width="120px" required>

              <el-input v-model="state.ruleForm.account" ></el-input>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row :gutter="35" style="margin-top: 30px;">
          <el-col :xs="12" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="Logo" label-width="120px" required  style="display: flex;">
              <el-upload
                  v-model:file-list="file"
                  class="upload-demo"
                  :action="uploadURL"
                  multiple
                  :on-preview="handlePreview"
                  :on-remove="handleRemove"
                  :before-remove="beforeRemove"
                  :limit="1"
                  :on-exceed="handleExceed"
                  :on-success="successFn"
              >

                <el-button type="primary">上传</el-button>

                <template #tip>
                  <div class="el-upload__tip" style="display: flex;flex-direction: column">
                    建议200*200  <img :src="state.ruleForm.logo" style="width: 100px;height: 100px;" v-if="state.ruleForm.logo !='' ">
                  </div>

                </template>


              </el-upload>

            </el-form-item>
          </el-col>
        </el-row>



      </el-form>
    <div style="display: flex;">

      <div class="system-user-search mb15" style="text-align: center;flex: 1;margin: 20px;">

        <el-button size="large" type="primary" class="ml10"  @click="onSubmit()"> 更新 </el-button>

      </div>

    </div>

  </div>
</template>

<script setup lang="ts" name="systemConfig">
import {onMounted, reactive, ref,nextTick} from 'vue';
import {ElMessage, ElMessageBox, UploadProps} from 'element-plus'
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
const uploadURL=ref(import.meta.env.VITE_API_URL+"admin/common/upload/local/image");

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    logo:'',
    title: ''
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
      statusZH='等待放币';
    }
    if (status == '2'){
      statusZH='审核失败';
    }
    if (status == '3'){
      statusZH='提币成功';
    }
    if (row.traderCategory==0){
      row.traderCategoryZH="合约交易员"
    }else {
      row.traderCategoryZH="衍生品交易员"
    }

    codeUrl.value=row.address;

    state.dialog.title = '交易员详情';
    state.dialog.submitTxt = '修 改';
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
////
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
  ElMessage.warning(
      `The limit is 3, you selected ${files.length} files this time, add up to ${
          files.length + uploadFiles.length
      } totally`
  )
}
const successFn:UploadProps['onSuccess'] =(files, uploadFiles)=>{
  //文件上传成功=======>>>>>>>{"type":"ok","message":"http://test2023.code2028.xyz/upload/20230105/8d141f7c91cb3e5564843f87a19f327f.jpeg","data":[]}
  console.log("文件上传成功=======>>>>>>>"+files.data);
  state.ruleForm.logo="https://rceexchange.co/"+files.data;

}



// 提交
const onSubmit = () => {
  if (state.ruleForm.logo==""){
    ElMessage.error('请上传logo');
    return false;
  }
  if (state.ruleForm.title==""){
    ElMessage.error('请输入app名称');
    return false;
  }


    useManagerManageApi().updateSystemConfig({
      "logo": state.ruleForm.logo,
      "title": state.ruleForm.title,
      "id":pk.value
    }).then(res => {
      console.log("message==>"+JSON.stringify(res))

      ElMessage.success(res.message);
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    })

};

// 提交
const getDetail = () => {



  useManagerManageApi().systemConfigDetail({
  }).then(res => {
    console.log("message==>"+JSON.stringify(res))
    res= res.data;

    state.ruleForm.title= res.title;
    state.ruleForm.logo= res.logo;


  }).catch(err => {

  })

};

// 暴露变量
defineExpose({
  openDialog,
});
// 页面加载时
onMounted(() => {
  getDetail();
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
