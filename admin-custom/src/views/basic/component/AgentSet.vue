<template>
  <div class="form-adapt-container layout-pd">

    <el-form :model="state.form" size="default" label-width="100px" class="mt5 mb35">

      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="代理商最高层级" label-width="150px">
            <el-input v-model="state.form.name"
                      placeholder="请输入代理商最高层级" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="7">
          <span class="text-gray-500" style="margin-left: -27px;line-height: 30px;color: #999">%&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;达到最高层级的代理商将无法发展代理商</span>
        </el-col>
      </el-row>














      <el-row class="flex mt15">
        <div style="text-align: left;margin-left: 37px;">
          <el-button size="default" @click="onResetForm">
            <SvgIcon name="ele-RefreshRight" />
            重置
          </el-button>
          <el-button size="default" type="primary" @click="onSubmitForm">
            <SvgIcon name="ele-Check" />
            立即提交
          </el-button>
        </div>
      </el-row>


    </el-form>

  </div>
</template>

<script setup lang="ts" name="pagesListAdapt">
import { reactive } from 'vue';

// 定义变量内容
const state = reactive({
  form: {
    name: '',
    email: '',
    autograph: '',
    occupation: '',
    phone: '',
    sex: '',
    phone1: '',
    phone2: '',
    phone3: '',
    phone4: '',
    phone5: '',
    phone6: '',
  },
});
</script>
