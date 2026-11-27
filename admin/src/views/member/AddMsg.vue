<template>
  <div class="system-dic-dialog-container">
    <el-dialog title="新增站内消息" v-model="state.dialog.isShowDialog" width="80%" >




      <el-form ref="dicDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">


        <el-row :gutter="35">
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20">
            <el-form-item label="标题">
              <el-input v-model="state.ruleForm.title" placeholder="请输入标题" clearable></el-input>
            </el-form-item>
          </el-col>

          <div class="mb-2 flex items-center text-sm">
            <el-radio-group v-model="radio1" class="ml-4">
              <el-radio label="1" size="large">全部用户</el-radio>
              <el-radio label="0" size="large">指定用户</el-radio>
            </el-radio-group>
          </div>

          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20"  v-if="radio1 == 0">
            <el-form-item label="用户1">
              <el-input v-model="receiverId" placeholder="请输入用户id或者email" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20"  v-if="radio1 == 0">
            <el-form-item label="用户2">
              <el-input v-model="receiverId2" placeholder="请输入用户id或者email" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20"  v-if="radio1 == 0">
            <el-form-item label="用户3">
              <el-input v-model="receiverId3" placeholder="请输入用户id或者email" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20"  v-if="radio1 == 0">
            <el-form-item label="用户4">
              <el-input v-model="receiverId4" placeholder="请输入用户id或者email" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="18" :md="18" :lg="18" :xl="18" class="mb20"  v-if="radio1 == 0">
            <el-form-item label="用户5">
              <el-input v-model="receiverId5" placeholder="请输入用户id或者email" clearable></el-input>
            </el-form-item>
          </el-col>


        </el-row>



        <el-card shadow="hover" header="详情">

          <Editor v-model:get-html="state.editor.htmlVal" v-model:get-text="state.editor.content" :disable="state.editor.disable" />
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
import {useMsgApi} from "/@/api/msg";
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
    linkUrl: '',
    title:'',
    broadcast:1,
    content:'',
  },
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
  editor: {
    htmlVal: '',
    content:'',
    disable: false,
  },
});
const radio1 = ref('1')
const receiverId=ref('')
const receiverId2=ref('')
const receiverId3=ref('')
const receiverId4=ref('')
const receiverId5=ref('')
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
    //ElMessage.error('请上传图片');
    //return false;
  }

  useMsgApi().saveMessage({
    "url":state.ruleForm.url,
    "id":pk.value,
    "title":state.ruleForm.title,
    "content":state.editor.content,
    "broadcast":radio1.value,
    "receiverId":receiverId.value,
    "receiverId2":receiverId2.value,
    "receiverId3":receiverId3.value,
    "receiverId4":receiverId4.value,
    "receiverId5":receiverId5.value
  }).then(res => {

    setTimeout(() => {
      closeDialog();
      emit('refresh');
    }, 500);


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
