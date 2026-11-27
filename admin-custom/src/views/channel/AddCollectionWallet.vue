<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="869px">
      <el-form ref="dialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
        <el-row :gutter="35">
          <el-col :xs="8" :sm="8" :md="8" :lg="8" :xl="8" class="mb20">
            <el-form-item label="币种"  label-width="120px">
              <el-input v-model="state.ruleForm.name" placeholder="请输入展示名称"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="16" :sm="16" :md="16" :lg="16" :xl="16" class="mb20">

              <el-form-item label="最小充值数量"  label-width="120px">
                <el-input v-model="state.ruleForm.minVal" type="text" placeholder="请输入最小充值数量"></el-input>
              </el-form-item>

          </el-col>
        </el-row>


        <el-row :gutter="35">
          <el-col :xs="8" :sm="8" :md="8" :lg="8" :xl="8" class="mb20">
            <el-form-item label="链名称1" label-width="120px">
              <el-input v-model="state.ruleForm.chainName" placeholder="请输入链名称" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="16" :sm="16" :md="16" :lg="16" :xl="16" class="mb20">
            <el-form-item label="收款地址1"  label-width="120px" required>
              <el-input v-model="state.ruleForm.tokenAddress" placeholder="请输入收款地址" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="8" :sm="8" :md="8" :lg="8" :xl="8" class="mb20">
            <el-form-item label="链名称2" label-width="120px">
              <el-input v-model="state.ruleForm.chainName1" placeholder="请输入链名称2" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="16" :sm="16" :md="16" :lg="16" :xl="16" class="mb20">
            <el-form-item label="收款地址2"  label-width="120px" required>
              <el-input v-model="state.ruleForm.tokenAddress1" placeholder="请输入收款地址2" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="8" :sm="8" :md="8" :lg="8" :xl="8" class="mb20">
            <el-form-item label="链名称3" label-width="120px">
              <el-input v-model="state.ruleForm.chainName2" placeholder="请输入链名称3" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="16" :sm="16" :md="16" :lg="16" :xl="16" class="mb20">
            <el-form-item label="收款地址3"  label-width="120px" required>
              <el-input v-model="state.ruleForm.tokenAddress2" placeholder="请输入收款地址3" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="8" :sm="8" :md="8" :lg="8" :xl="8" class="mb20">
            <el-form-item label="链名称4" label-width="120px">
              <el-input v-model="state.ruleForm.chainName3" placeholder="请输入链名称4" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="16" :sm="16" :md="16" :lg="16" :xl="16" class="mb20">
            <el-form-item label="收款地址4"  label-width="120px" required>
              <el-input v-model="state.ruleForm.tokenAddress3" placeholder="请输入收款地址4" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>









        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="状态"  label-width="120px">
              <el-select v-model="state.ruleForm.status" placeholder="请选择状态" size="default" style="width: 300px;">
                <el-option
                    v-for="item in statusList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="备注"  label-width="120px">
              <el-input v-model="state.ruleForm.remark" type="text" placeholder="请输入备注"></el-input>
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

import { usePlatformWalletApi } from '/@/api/platformWallet';
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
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
const dialogFormRef = ref();
const state = reactive({
  ruleForm: {
    name: '',
    precision: '',
    tokenAddress: '',
    chainName: '',

    tokenAddress1: '',
    chainName1: '',

    tokenAddress2: '',
    chainName2: '',

    tokenAddress3: '',
    chainName3: '',





    chainType: '',

    contractAddress: '',
    logo: '',
    status: '',
    remark: '',
    minVal:0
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


    state.dialog.title = '修改收款钱包';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增收款钱包';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.name="";
    state.ruleForm.precision="";
    state.ruleForm.tokenAddress="";
    state.ruleForm.chainType="";
    state.ruleForm.chainName="";

    state.ruleForm.contractAddress="";
    state.ruleForm.logo="";
    state.ruleForm.remark="";
    state.ruleForm.status="";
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

  if (state.ruleForm.name==""){
    ElMessage.error('请输入展示名称');
    return false;
  }

  if (state.ruleForm.tokenAddress==""){
    ElMessage.error('请输入收款地址');
    return false;
  }


  if (pk.value != null&&pk.value>0){
    let remark= state.ruleForm.remark;
    if (remark==null||remark=="null"){
      remark="";
    }
    usePlatformWalletApi().save({
      "name": state.ruleForm.name,

      "tokenAddress": state.ruleForm.tokenAddress,
      "chainName":state.ruleForm.chainName,

      "tokenAddress1": state.ruleForm.tokenAddress1,
      "chainName1":state.ruleForm.chainName1,

      "tokenAddress2": state.ruleForm.tokenAddress2,
      "chainName2":state.ruleForm.chainName2,

      "tokenAddress3": state.ruleForm.tokenAddress3,
      "chainName3":state.ruleForm.chainName3,


      "minVal":state.ruleForm.minVal,
      "logo": state.ruleForm.logo,
      "remark": remark,
      "status": state.ruleForm.status,
      "id":pk.value
    }).then(res => {

      if (res.code == 500 || res.code == 401){
        ElMessage.error(res.message);
      }
      if (res.code == 0){
        ElMessage.success(res.message);
      }


      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);


    }).catch(err => {})



  }else {

    let remark= state.ruleForm.remark;
    if (remark==null||remark=="null"){
      remark="";
    }
    usePlatformWalletApi().save({
      "name": state.ruleForm.name,

      "tokenAddress": state.ruleForm.tokenAddress,

      "chainName":state.ruleForm.chainName,

      "tokenAddress1": state.ruleForm.tokenAddress1,
      "chainName1":state.ruleForm.chainName1,

      "tokenAddress2": state.ruleForm.tokenAddress2,
      "chainName2":state.ruleForm.chainName2,

      "tokenAddress3": state.ruleForm.tokenAddress3,
      "chainName3":state.ruleForm.chainName3,


      "minVal":state.ruleForm.minVal,
      "logo": state.ruleForm.logo,
      "remark": remark,
      "status": state.ruleForm.status,
      "id":0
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
// 获取菜单结构数据
const getMenuData = () => {
  state.menuData = [
    {
      id: 1,
      label: '系统管理',
      children: [
        {
          id: 11,
          label: '菜单管理',
          children: [
            {
              id: 111,
              label: '菜单新增',
            },
            {
              id: 112,
              label: '菜单修改',
            },
            {
              id: 113,
              label: '菜单删除',
            },
            {
              id: 114,
              label: '菜单查询',
            },
          ],
        },
        {
          id: 12,
          label: '角色管理',
          children: [
            {
              id: 121,
              label: '角色新增',
            },
            {
              id: 122,
              label: '角色修改',
            },
            {
              id: 123,
              label: '角色删除',
            },
            {
              id: 124,
              label: '角色查询',
            },
          ],
        },
        {
          id: 13,
          label: '用户管理',
          children: [
            {
              id: 131,
              label: '用户新增',
            },
            {
              id: 132,
              label: '用户修改',
            },
            {
              id: 133,
              label: '用户删除',
            },
            {
              id: 134,
              label: '用户查询',
            },
          ],
        },
      ],
    },
    {
      id: 2,
      label: '权限管理',
      children: [
        {
          id: 21,
          label: '前端控制',
          children: [
            {
              id: 211,
              label: '页面权限',
            },
            {
              id: 212,
              label: '页面权限',
            },
          ],
        },
        {
          id: 22,
          label: '后端控制',
          children: [
            {
              id: 221,
              label: '页面权限',
            },
          ],
        },
      ],
    },
  ];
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
