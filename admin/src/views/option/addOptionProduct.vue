<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="70%">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品排序" label-width="100px" required>

              <el-input v-model="state.ruleForm.sort" placeholder="请输入产品排序" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品名称" label-width="100px" required>

              <el-input v-model="state.ruleForm.productName" placeholder="请输入产品名称" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="H5名称" label-width="100px" required>

              <el-input v-model="state.ruleForm.h5Name" placeholder="请输入H5名称" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种媒介" label-width="100px" required>

              <el-input v-model="state.ruleForm.currencyMedium" placeholder="请输入币种媒介" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种名称" label-width="100px">

              <el-input v-model="state.ruleForm.coinName" placeholder="请输入币种名称" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="发行量" label-width="100px">

              <el-input v-model="state.ruleForm.issuesNum" placeholder="请输入发行量" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="流通总量" label-width="100px">

              <el-input v-model="state.ruleForm.circulateNum" placeholder="请输入流通总量" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="众筹价格" label-width="100px">

              <el-input v-model="state.ruleForm.crowdfundingPrice" placeholder="请输入众筹价格" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="白皮书地址" label-width="100px">

              <el-input v-model="state.ruleForm.whitePaper" placeholder="请输入白皮书地址" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="官网" label-width="100px">

              <el-input v-model="state.ruleForm.officialWebsite" placeholder="请输入官网" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">


          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品图片" label-width="100px">
              <el-upload
                  v-model:file-list="file"
                  class="upload-demo"
                  :action="uploadURL"
                  multiple



                  :limit="100"
                  :on-exceed="handleExceed"
                  :on-success="successFn"
              >

                <el-button type="primary">上传</el-button>

                <template #tip>
                  <div class="el-upload__tip" style="display: flex;flex-direction: column">
                    建议800*200  <img :src="state.ruleForm.logo" style="width: 100px;height: 100px;">
                  </div>

                </template>


              </el-upload>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种简介" label-width="100px">
              <el-input v-model="state.ruleForm.currencyIntroduction" type="textarea" placeholder="请输入备注" maxlength="150"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="策略方案" label-width="100px">


              <el-select v-model="state.ruleForm.strategicPlan" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in strategicPlanList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>

            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="区块查询" label-width="100px">

              <el-input v-model="state.ruleForm.blockUrl" placeholder="请输入区块查询" clearable></el-input>
            </el-form-item>
          </el-col>


        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品类型" label-width="100px" required>

              <el-select v-model="state.ruleForm.productType" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in productTypeList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="发行类型" label-width="100px"  required>

              <el-select v-model="state.ruleForm.issueType" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in publishTypeList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品状态" label-width="100px"  required>

              <el-select v-model="state.ruleForm.productStatus" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in statusList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品推荐" label-width="100px"  required>

              <el-select v-model="state.ruleForm.recommend" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in productRecommendList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="交易状态" label-width="100px"  required>

              <el-select v-model="state.ruleForm.tranStatus" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in tranStatusList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="产品备注" label-width="100px">
              <el-input v-model="state.ruleForm.remark" placeholder="请选择" clearable></el-input>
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

<script setup lang="ts" name="addGlobalControl">
import {onMounted, reactive, ref,nextTick} from 'vue';
import {ElMessage, ElMessageBox, UploadProps} from 'element-plus'

import { useOptionApi } from '/@/api/option';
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

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    sort: '', // 角色名称
    productName: '', // 角色标识
    h5Name: '',
    currencyMedium: '', // 排序
    coinName: 1, // 角色状态
    issuesNum: '', // 备注
    circulateNum:'',//'流通总量',
    crowdfundingPrice:'',//'众筹价格',
    whitePaper:'',//'白皮书地址',
    officialWebsite:'',//'官网',
    logo:'',//'产品图片',
    currencyIntroduction:'',//币种简介',
    strategicPlan:'',//'策略方案',
    blockUrl:'',//'区块查询URL',
    productType:'',//'产品类型',
    issueType:'',//'发行类型：一般是第三方币',
    productStatus:'',//'产品状态  1:启用 0:禁用',
    recommend:0,//'产品推荐 0:正常 1:推荐',
    tranStatus:'',//'交易状态 1:启用  0:禁用',
    remark:'',//'备注',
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


    state.dialog.title = '修改角色';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增全局空场';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.role_id="";
    state.ruleForm.username="";
    state.ruleForm.password="";
    state.ruleForm.password2="";
    state.ruleForm.remarks="";

    state.ruleForm.role_id = "";
    state.ruleForm.remarks = "";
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
  if (!state.ruleForm.sort){
    ElMessage.error('请输入产品排序');
    return false;
  }
  if (state.ruleForm.productName==""){
    ElMessage.error('请输入产品名称');
    return false;
  }
  if (state.ruleForm.h5Name==""){
    ElMessage.error('请输入H5名称');
    return false;
  }
  if (state.ruleForm.currencyMedium==""){
    ElMessage.error('请输入币种媒介');
    return false;
  }
  //
  if (state.ruleForm.logo==""||state.ruleForm.logo.length<8){
    ElMessage.error('请上传产品图片');
    return false;
  }
  if (!state.ruleForm.productType){
    ElMessage.error('请选择产品类型');
    return false;
  }
  if (!state.ruleForm.productStatus){
    ElMessage.error('请选择产品状态');
    return false;
  }
  if (!state.ruleForm.tranStatus){
    ElMessage.error('请选择交易状态');
    return false;
  }

  if (state.ruleForm.recommend == 0 ||state.ruleForm.recommend == 1){

  }else{
    ElMessage.error('请选择产品推荐');
    return false;
  }





  if (pk.value != null&&pk.value>0){
    useOptionApi().saveProduct({
      "sort": state.ruleForm.sort,
      "productName": state.ruleForm.productName,
      "h5Name": state.ruleForm.h5Name,
      "currencyMedium": state.ruleForm.currencyMedium,
      "coinName": state.ruleForm.coinName,
      "issuesNum": state.ruleForm.issuesNum,
      "circulateNum": state.ruleForm.circulateNum,
      "crowdfundingPrice": state.ruleForm.crowdfundingPrice,
      "whitePaper": state.ruleForm.whitePaper,
      "officialWebsite": state.ruleForm.officialWebsite,
      "logo": state.ruleForm.logo,
      "currencyIntroduction": state.ruleForm.currencyIntroduction,
      "strategicPlan": state.ruleForm.strategicPlan,
      "blockUrl": state.ruleForm.blockUrl,
      "productType": state.ruleForm.productType,
      "issueType": state.ruleForm.issueType,
      "productStatus": state.ruleForm.productStatus,
      "recommend": state.ruleForm.recommend,
      "tranStatus": state.ruleForm.tranStatus,
      "remark": state.ruleForm.remark,
      "id":pk.value

    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    });
  }else {
    useOptionApi().saveProduct({
      "sort": state.ruleForm.sort,
      "productName": state.ruleForm.productName,
      "h5Name": state.ruleForm.h5Name,
      "currencyMedium": state.ruleForm.currencyMedium,
      "coinName": state.ruleForm.coinName,
      "issuesNum": state.ruleForm.issuesNum,
      "circulateNum": state.ruleForm.circulateNum,
      "crowdfundingPrice": state.ruleForm.crowdfundingPrice,
      "whitePaper": state.ruleForm.whitePaper,
      "officialWebsite": state.ruleForm.officialWebsite,
      "logo": state.ruleForm.logo,
      "currencyIntroduction": state.ruleForm.currencyIntroduction,
      "strategicPlan": state.ruleForm.strategicPlan,
      "blockUrl": state.ruleForm.blockUrl,
      "productType": state.ruleForm.productType,
      "issueType": state.ruleForm.issueType,
      "productStatus": state.ruleForm.productStatus,
      "recommend": state.ruleForm.recommend,
      "tranStatus": state.ruleForm.tranStatus,
      "remark": state.ruleForm.remark,

    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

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
