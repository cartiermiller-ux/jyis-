<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="80%" style="height: 80%;">

      <el-form :model="state.form" size="default" class="mb35" style="margin-top:0px;">
        <el-row :gutter="35" style="display: flex;justify-content: center;">
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
            总资产：{{memberPO.allAssets}}
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
            AI量化：{{memberPO.ai}}
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
            合约盈亏：{{memberPO.swapProfitLoss}}
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20" align="center">
            期权盈亏：{{memberPO.secondProfitLoss}}
          </el-col>
        </el-row>
        <el-divider border-style="dashed"  style="margin-top: -10px;"/>
        <el-row :gutter="35">
          <el-col :span="10" class="mb10">
            <el-form-item label="会员账户" label-width="100px">
              <el-input v-model="state.form.username"
                        :readonly="true"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="会员ID" label-width="100px">
              <el-input v-model="state.form.id" :readonly="true"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="邀请码" label-width="100px">
              <el-input v-model="state.form.promotionCode" :readonly="true"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="邀请人" label-width="100px">
              <el-input v-model="state.form.inviterId" :readonly="true"></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="用户类型" label-width="100px">
              <el-input v-model="state.form.autograph" clearable></el-input>
            </el-form-item>
          </el-col>

        </el-row>

        <el-row :gutter="35">
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="会员状态" label-width="100px">
              <el-input v-model="state.form.name" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="注册时间" label-width="100px">
              <el-input v-model="state.form.registrationTime" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="登陆IP" label-width="100px">
              <el-input v-model="state.form.ip" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="备注" label-width="100px">
              <el-input v-model="state.form.memo" placeholder="请输入备注" clearable></el-input>
            </el-form-item>
          </el-col>

        </el-row>
        <el-row :gutter="35">
          <el-col :xs="6" :sm="6" :md="6" :lg="6" :xl="6" class="mb20">
            <el-form-item label="控制输赢" label-width="100px">
              <el-select v-model="state.form.controlVa" placeholder="请选择" size="default" style="width: 150px;margin-left: 10px;"  class="m-2">
                <el-option
                    v-for="item in controlTypeList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>

        </el-row>

        <el-row class="flex mt15">
          <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20" align="right">
            <el-button size="default" type="primary" @click="updateMemberInfo">
              <SvgIcon name="ele-Check" />
              立即提交
            </el-button>
          </el-col>
        </el-row>



      </el-form>



    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="MemberDetailDialog">
import {onMounted, reactive, ref, nextTick, defineAsyncComponent} from 'vue';
import { ElMessage } from 'element-plus'

import { useManagerManageApi } from '/@/api/manager';

const MemberAccountInfo = defineAsyncComponent(() => import('/@/views/option/component/ControlMemberAccountInfo.vue'));
const MemberCKRecord = defineAsyncComponent(() => import('/@/views/member/component/MemberCKRecord.vue'));
const MemberWinLoseRecord = defineAsyncComponent(() => import('/@/views/member/component/MemberWinLoseRecord.vue'));
const MemberAssets= defineAsyncComponent(() => import('/@/views/member/component/MemberAssets.vue'));
const MemberSwapAssets= defineAsyncComponent(() => import('/@/views/member/component/MemberSwapAssets.vue'));
const controlTypeList=[{id:"",name:"请选择"},{id:0,name:"不控制"},{id:1,name:"盈利"},{id:-1,name:"亏损"}];
let memberInfo =reactive({});
let memberPO=reactive({});

let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const statusList=[{id:1,name:"正常"},{id:0,name:"禁用"}];
const memberTypeList=[{id:"",name:"请选择"},{id:1,name:"普通账户"},{id:1,name:"代理账户"},{id:2,name:"打枪账户"},{id:3,name:"员工账户"}];


const updateMemberInfo = () =>{
  useManagerManageApi().updateMemberInfo({
    "id": pk.value,
    "memo": state.form.memo,
    "controlVa":state.form.controlVa
  }).then(res => {
    console.log("更新会员信息==>"+JSON.stringify(res));
    ElMessage.success(res.message);

    setTimeout(() => {
      closeDialog();
      emit('refresh');
    }, 500);
  });
}


// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  dialog: {
    isShowDialog: false,
    type: '',
    title: '',
    submitTxt: '',
  },
  form: {
    id:"",
    username: '',
    email: '',
    promotionCode: '',
    inviterId: '',
    phone: '',
    controlVa: '',
    registrationTime: '',
    ip: '',
    memo: '',
    phone4: '',
    phone5: '',
    phone6: '',
  },
});

// 打开弹窗
const openDialog = (row: RowRoleType) => {

  memberInfo.value=""+row.id;
  pk.value=row.id;
  console.log("弹出层主页面ID==>"+JSON.stringify(row.id));
  state.dialog.title = '控制用户输赢';
  getMemberDetail();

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
const getMemberDetail = () => {
  console.log("弹出层主页面PK.id==>"+JSON.stringify(pk.value));
  if (pk.value != null&&pk.value>0) {

    useManagerManageApi().getMemberDetail({
      "id": pk.value
    }).then(res => {
      console.log("res.code==>"+res.code);
      if (res.code == 0) {
        memberPO=res.data.member;
        //memberInfo =memberPO;
        console.log("memberPO==>"+JSON.stringify(memberPO));
        //
        console.log("第一个tab.memberPO==>"+JSON.stringify(memberPO));
        state.form.controlVa=memberPO.controlVa;

        state.form.username=memberPO.username;
        state.form.id=memberPO.id;
        state.form.promotionCode=memberPO.promotionCode;
        let inviterIdStr=memberPO.inviterId;
        if (inviterIdStr==null){
          inviterIdStr="";
        }
        state.form.inviterId=inviterIdStr;
        state.form.registrationTime=memberPO.registrationTime;
        let ipStr=memberPO.ip;
        if (ipStr==null){
          ipStr="";
        }
        state.form.ip=ipStr;
        let memo=memberPO.memo;
        if (memo==null){
          memo="";
        }
        state.form.memo=memo;



      } else {

        // setTimeout(() => {
        //   closeDialog();
        //   emit('refresh');
        // }, 500);
        ElMessage.error(res.message);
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
