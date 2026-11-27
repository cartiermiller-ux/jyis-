<template>
  <div class="form-adapt-container layout-pd">

    <el-form :model="state.form" size="default" label-width="100px" class="mt5 mb35">
      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="老板业务管理系统" label-width="140px">
            <el-input v-model="state.form.boss"   clearable></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="主管业务管理系统"  label-width="140px">
            <el-input v-model="state.form.manager"  clearable></el-input>
          </el-form-item>
        </el-col>
      </el-row>


      <el-row :gutter="35">
        <el-col :span="10" class="mb10">
          <el-form-item label="员工业务管理系统" label-width="140px">
            <el-input v-model="state.form.employee"
                      clearable></el-input>
          </el-form-item>
        </el-col>
      </el-row>


      <el-row :gutter="5">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="Logo" label-width="140px">

            <el-upload
                v-model:file-list="file"
                class="upload-demo"
                action="http://test2023.code2028.xyz/api/upload"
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
                  建议800*200  <img :src="state.form.logo1" style="width: 100px;height: 100px;">
                </div>

              </template>


            </el-upload>


          </el-form-item>
        </el-col>
      </el-row>
















      <el-row class="flex mt15">
        <div style="text-align: left;margin-left: 37px;">
          <el-button size="default" @click="onResetForm">
            <SvgIcon name="ele-RefreshRight" />
            重置
          </el-button>
          <el-button size="default" type="primary" @click="updateFn">
            <SvgIcon name="ele-Check" />
            立即提交
          </el-button>
        </div>
      </el-row>


    </el-form>

  </div>
</template>

<script setup lang="ts" name="pagesListAdapt">
import {onMounted, reactive, ref} from 'vue';
import {NextLoading} from "/@/utils/loading";
import {Local} from "/@/utils/storage";
import {useLoginApi} from "/@/api/login";
import { ElMessage, ElMessageBox } from 'element-plus'

import type { UploadProps, UploadUserFile } from 'element-plus'
import axios from 'axios'
import {useSalesmanManageApi} from "/@/api/salesman";


// 定义变量内容
const state = reactive({
  form: {
    boss: '',
    manager: '',
    employee: '',
    logo1: '',

  },
});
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
  console.log("文件上传成功=======>>>>>>>"+files.message);
  state.form.logo1=files.message;
}




let myFiles = ref([])

//选择文件
let onchange = (file) => {
  myFiles.value.push(file.raw)
  console.log('-------------' + myFiles.value)
}

const  updateFn = () => {
  useLoginApi().updateNewSysInfo({
    "boss": state.form.boss,
    "manager": state.form.manager,
    "employee": state.form.employee,
    "logo1": state.form.logo1,
    "id":"1"
  }).then(res => {
    Local.set("NewSysInfo-boss",state.form.boss);
    Local.set("NewSysInfo-manager",state.form.manager);
    Local.set("NewSysInfo-employee",state.form.employee);
    Local.set("NewSysInfo-logo1",state.form.logo1);

    setTimeout(() => {
      ElMessage.success("更新成功");
    }, 500);
  }).catch(err => {
    ElMessage.error(err);
  })
}



onMounted(() => {
  useLoginApi().getNewSysInfo({}).then(res => {
    console.log(JSON.stringify(res));
    const message=res.message;
    const boss=message.boss;

    state.form.boss=boss;

    const  manager=message.manager;
    state.form.manager=manager;

    const  employee=message.employee;
    state.form.employee=employee;

    const  logo1=message.logo1;
    state.form.logo1=logo1;



    Local.set("NewSysInfo-boss",boss);
    Local.set("NewSysInfo-manager",manager);
    Local.set("NewSysInfo-employee",employee);
    Local.set("NewSysInfo-logo1",logo1);


  });
});


</script>
