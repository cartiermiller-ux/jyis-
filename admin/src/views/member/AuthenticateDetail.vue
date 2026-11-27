<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="869px">
      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">

          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="客户名称" label-width="100px">
              <el-input v-model="state.ruleForm.memberName" placeholder="请输入链类型" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="身份证号码">
              <el-input v-model="state.ruleForm.IDCard" placeholder="请输入质押天数" clearable  style="width: 300px;"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最小金额" label-width="100px">

                <el-radio-group v-model="state.ruleForm.auditStatus" class="ml-4">
                  <el-radio :label="1" size="large">审核通过</el-radio>
                  <el-radio :label="0" size="large">审核驳回</el-radio>
                </el-radio-group>

            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="驳回理由" label-width="100px">
              <el-input v-model="state.ruleForm.rejectReason" placeholder="请输入驳回理由" clearable></el-input>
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

import { useManagerManageApi } from '/@/api/manager';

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
    auditStatus:'',
    memberName: '', // 角色名称
    IDCard: '', // 角色标识
    imgUrlArr: [],
    rejectReason: '', // 排序
    status:''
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
const onSubmit = () => {
  if (state.ruleForm.auditStatus == '1') {
    useManagerManageApi().MemberRealNameDetail({
      "chainType": state.ruleForm.chainType,
      "day": state.ruleForm.day,
      "rate": state.ruleForm.rate,
      "minMoney": state.ruleForm.minMoney,
      "maxMoney": state.ruleForm.maxMoney,
      "tranType": state.ruleForm.tranType,
      "remark": state.ruleForm.remark,
    }).then(res => {
      //alert(JSON.stringify(res));
      if (res.code == 500 || res.code == 401) {
        ElMessage.error(res.message);
      } else {
        setTimeout(() => {
          closeDialog();
          emit('refresh');
        }, 500);
      }

    }).catch(err => {

    })
  } else {
    if (state.ruleForm.rejectReason == "") {
      ElMessage.error('请输入驳回理由');
      return false;
    }
    if (pk.value != null && pk.value > 0) {
      useManagerManageApi().memberCheckNotPass({
        "url": pk.value,
        "rejectReason": state.ruleForm.rejectReason,

      }).then(res => {
        setTimeout(() => {
          closeDialog();
          emit('refresh');
        }, 500);
      }).catch(err => {

      })
    }
  }
}



// 暴露变量
defineExpose({
  openDialog,
});
// 页面加载时
onMounted(() => {
  useManagerManageApi().MemberRealNameDetail({
    "id": pk.value,
  }).then(res => {
    console.log(JSON.stringify(res));


    state.ruleForm.memberName = res.data.realName;
    state.ruleForm.IDCard = res.data.idCard;
    state.ruleForm.imgUrlArr = [
      res.data.identityCardImgFront,
      res.data.identityCardImgInHand,
      res.data.identityCardImgReverse
    ];
    state.ruleForm.status = res.data.auditStatus;


  }).catch(err => {

  })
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
