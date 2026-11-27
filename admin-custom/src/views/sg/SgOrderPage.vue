<template>
  <div class="system-dic-dialog-container">
    <el-dialog title="申购订单" v-model="state.dialog.isShowDialog" width="80%" >

      <el-alert title="申购订单查询" type="warning" :closable="false" class="mb20"> </el-alert>

      <el-table :data="state2.tableData.data" v-loading="state2.tableData.loading" style="width: 100%">
        <el-table-column type="index" label="序号" width="80" />
        <el-table-column prop="currency_name" label="申购币种" show-overflow-tooltip></el-table-column>

        <el-table-column prop="title" label="支付币种" show-overflow-tooltip></el-table-column>

        <el-table-column prop="coin_amount" label="申购数量" show-overflow-tooltip></el-table-column>
        <el-table-column prop="price" label="价格" show-overflow-tooltip></el-table-column>
        <el-table-column prop="total_price" label="总价" show-overflow-tooltip></el-table-column>
        <el-table-column prop="created_at" label="申购时间" show-overflow-tooltip></el-table-column>
        <el-table-column prop="passed_amount" label="审核通过数量" show-overflow-tooltip></el-table-column>


        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button size="small" text type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>
            <el-button size="small" text type="primary" @click="onRowDel(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
          @size-change="onHandleSizeChange"
          @current-change="onHandleCurrentChange"
          class="mt15"
          :pager-count="5"
          :page-sizes="[10, 20, 30]"
          v-model:current-page="state2.tableData.param.pageNum"
          background
          v-model:page-size="state2.tableData.param.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="state2.tableData.total"
      >
      </el-pagination>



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
import {ElMessage, UploadProps, UploadUserFile} from "element-plus";
import { useSgManageApi } from '/@/api/sg';
const Editor = defineAsyncComponent(() => import('/@/components/editor/index.vue'));
const  cId=ref();
const  lang=ref();
let projectID=ref(0);
let  newsCatList=reactive<NewsCateType>({"id":0,"name":"请选择"});
let lang_list=reactive({});
const fileList = ref<UploadUserFile[]>([
  {
    name: 'element-plus-logo.svg',
    url: 'https://element-plus.org/images/element-plus-logo.svg',
  }
])

const handleRemove: UploadProps['onRemove'] = (file, uploadFiles) => {
  console.log(file, uploadFiles)
}

const handlePreview: UploadProps['onPreview'] = (uploadFile) => {
  console.log(uploadFile)
}

const handleExceed: UploadProps['onExceed'] = (files, uploadFiles) => {
  ElMessage.warning(
      `The limit is 3, you selected ${files.length} files this time, add up to ${
          files.length + uploadFiles.length
      } totally`
  )
}

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const dicDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    dicName: '', // 字典名称
    fieldName: '', // 字段名
    status: true, // 字典状态
    list: [] as ListType[], // 子集字段 + 属性值
    describe: '', // 字典描述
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

const state2 = reactive<SysDicState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
      cId: cId.value,
    },
  },
});
const getPage = () => {
  state2.tableData.loading = true;
  console.log("产品id===="+projectID.value);
  //alert("产品id===="+projectID.value);

  useSgManageApi().orderPage({
    "pageNo": state2.tableData.param.pageNum,
    "limit": state2.tableData.param.pageSize,
    "project_id":projectID.value
  }).then(res => {
    console.log(JSON.stringify(res));
    let count=res.count;
    state2.tableData.data = res.data;
    state2.tableData.total = count;
    setTimeout(() => {
      state2.tableData.loading = false;
    }, 500);


  }).catch(err => {

  })
}

// 打开弹窗
const openDialog = (row: RowDicType) => {
  console.log("弹窗获取到的值==>"+JSON.stringify(row));
  let id=row.id;
  projectID.value=id;
  console.log("弹窗获取到的值==>"+id);
  state.dialog.isShowDialog = true;

  getPage();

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
  console.log("查询订单===》");

});
</script>
