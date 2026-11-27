<template>
  <div class="system-dic-dialog-container">
    <el-dialog title="新增轮播广告" v-model="state.dialog.isShowDialog" width="80%" >




      <el-form ref="dicDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-form-item label="封面">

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
                  建议800*200  <img :src="state.ruleForm.url" style="width: 100px;height: 100px;" v-if="state.ruleForm.url !='' ">
                </div>

              </template>


            </el-upload>

        </el-form-item>


        <el-row :gutter="35">
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20">
            <el-form-item label="新闻标题">
              <el-input v-model="state.ruleForm.name" placeholder="请输入新闻标题" clearable></el-input>
            </el-form-item>

          </el-col>


          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-row :gutter="35" v-for="(v, k) in state.ruleForm.list" :key="k">
              <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
                <el-form-item :prop="`list[${k}].label`">
                  <template #label>
                    <el-button type="primary" circle size="small" @click="onAddRow" v-if="k === 0">
                      <el-icon>
                        <ele-Plus />
                      </el-icon>
                    </el-button>
                    <el-button type="danger" circle size="small" @click="onDelRow(k)" v-else>
                      <el-icon>
                        <ele-Delete />
                      </el-icon>
                    </el-button>
                    <span class="ml10">字段</span>
                  </template>
                  <el-input v-model="v.label" style="width: 100%" placeholder="请输入字段名"> </el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
                <el-form-item label="属性" :prop="`list[${k}].value`">
                  <el-input v-model="v.value" style="width: 100%" placeholder="请输入属性值"> </el-input>
                </el-form-item>
              </el-col>
            </el-row>
          </el-col>
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
            <el-form-item label="内容摘要">
              <el-input v-model="state.ruleForm.describe" type="textarea" placeholder="请输入内容摘要" maxlength="150"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20">
            <el-form-item label="跳转地址">
              <el-input v-model="state.ruleForm.linkUrl" placeholder="请输入跳转地址URL" clearable></el-input>
            </el-form-item>

          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="24" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="分类">
            <el-select v-model="state.ruleForm.location" class="m-2" placeholder="请选择" size="default">
              <el-option
                  v-for="item in newsCatList"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
              />
            </el-select>
            </el-form-item>

          </el-col>

          <el-col :xs="24" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="语言">
              <el-select v-model="state.ruleForm.lang" class="m-2" placeholder="请选择语言" size="default" style="margin-left: 5px;">
                <el-option
                    v-for="vo in lang_list"
                    :key="vo.id"
                    :label="vo.name"
                    :value="vo.id"
                />
              </el-select>
            </el-form-item>

          </el-col>

        </el-row>

        <el-card shadow="hover" header="详情">

          <Editor v-model:get-html="state.editor.htmlVal" v-model:get-text="state.editor.textVal" :disable="state.editor.disable" />
        </el-card>


      </el-form>
      <template #footer>
				<span class="dialog-footer">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">{{ state.dialog.submitTxt }}</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="systemDicDialog">
import {defineAsyncComponent, onMounted, reactive, ref} from 'vue';
import {ElMessage, ElMessageBox, UploadProps, UploadUserFile} from "element-plus";
import {useBannerApi} from "/@/api/banner";
import {useAppConfigManageApi} from "/@/api/appconfig";
const Editor = defineAsyncComponent(() => import('/@/components/editor/index.vue'));
const  cId=ref();
const  lang=ref();
const uploadURL=ref(import.meta.env.VITE_API_URL+"admin/common/upload/local/image");
let  newsCatList=[{id:'',name:"请选择"},{id:'1',name:"H5首页"},{id:'2',name:"其他位置"}];

const lang_list=[{id:'',name:"请选择"},{id:'zh',name:"中文"},{id:'en',name:"英文"}];
const pk=ref("");

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const dicDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    location: '', //图片在前端显示位置
    lang: '', //语言
    status: true, // 字典状态
    list: [] as ListType[], // 子集字段 + 属性值
    describe: '', // 字典描述
    url:'',
    linkUrl: ''
  },
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
  editor: {
    htmlVal:
        '',
    disable: false,
  },
});

// 打开弹窗
const openDialog = (type: string, row: RowDicType) => {
  if (type === 'edit') {
    if (row.fieldName === 'SYS_UERINFO') {
      row.list = [
        { id: Math.random(), label: 'sex', value: '1' },
        { id: Math.random(), label: 'sex', value: '0' },
      ];
    } else {
      row.list = [
        { id: Math.random(), label: 'role', value: 'admin' },
        { id: Math.random(), label: 'role', value: 'common' },
        { id: Math.random(), label: 'roleName', value: '超级管理员' },
        { id: Math.random(), label: 'roleName', value: '普通用户' },
      ];
    }
    state.ruleForm = row;
    state.dialog.title = '修改字典';
    state.dialog.submitTxt = '确定';
  } else {
    state.dialog.title = '新增字典';
    state.dialog.submitTxt = '确定';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	dicDialogFormRef.value.resetFields();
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
// 提交
const onSubmit = () => {
  closeDialog();
  emit('refresh');
  // if (state.dialog.type === 'add') { }

  if (state.ruleForm.url==""){
    ElMessage.error('请上传图片');
    return false;
  }

    useBannerApi().saveOrUpdate({
      "url":state.ruleForm.url,
      "id":pk.value,
      "lang":state.ruleForm.lang,
      "location":state.ruleForm.location,
    }).then(res => {

      // setTimeout(() => {
      //   closeDialog();
      //   emit('refresh');
      // }, 500);


    }).catch(err => {

    })




};
// 新增行
const onAddRow = () => {
  state.ruleForm.list.push({
    id: Math.random(),
    label: '',
    value: '',
  });
};
// 删除行
const onDelRow = (k: number) => {
  state.ruleForm.list.splice(k, 1);
};

// 暴露变量
defineExpose({
  openDialog,
});

// 页面加载时
onMounted(() => {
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
  console.log("文件上传成功=======>>>>>>>"+files.data);
  state.ruleForm.url=import.meta.env.VITE_API_URL+files.data;
}




let myFiles = ref([])

//选择文件
let onchange = (file) => {
  myFiles.value.push(file.raw)
  console.log('-------------' + myFiles.value)
}

</script>
