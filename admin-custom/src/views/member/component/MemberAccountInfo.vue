<template>
  <div class="form-adapt-container layout-pd">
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

      <el-row class="flex mt15">
        <el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20" align="right">
          <el-button size="default" type="primary" @click="updateMemberInfo">
            <SvgIcon name="ele-Check" />
            立即提交
          </el-button>
        </el-col>
      </el-row>



    </el-form>
  </div>
</template>

<script setup lang="ts" name="MemberAccountInfo">
import {onMounted, reactive, ref} from 'vue';
import {useManagerManageApi} from "/@/api/manager";
import {ElMessage} from "element-plus";
const props = defineProps(["memberInfo"]);
const uid = props.memberInfo;
let memberPO=reactive({});
console.log("第一个tab==>uid===>"+uid);

onMounted(() => {
  getMemberDetail();
});
const updateMemberInfo = () =>{
  useManagerManageApi().updateMemberInfo({
    "id": uid,
    "memo": state.form.memo
  }).then(res => {
      console.log("更新会员信息==>"+JSON.stringify(res));
    ElMessage.success(res.message);
  });
}
const getMemberDetail = () => {
  if (uid>0) {
    useManagerManageApi().getMemberDetail({
      "id": uid
    }).then(res => {
      console.log("res.code==>"+res.code);
      if (res.code == 0) {
        memberPO=res.data.member;
        // eslint-disable-next-line no-console
        console.log("第一个tab.memberPO==>"+JSON.stringify(memberPO));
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

// 定义变量内容
const state = reactive({
  form: {
    id:"",
    username: '',
    email: '',
    promotionCode: '',
    inviterId: '',
    phone: '',
    sex: '',
    registrationTime: '',
    ip: '',
    memo: '',
    phone4: '',
    phone5: '',
    phone6: '',
  },
});
</script>
