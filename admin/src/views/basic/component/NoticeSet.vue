<template>
  <div class="form-adapt-container layout-pd">

    <el-divider content-position="left">客服设置</el-divider>

    <el-form :model="state.form" size="default" label-width="100px" class="mt35 mb35">
      <el-row :gutter="35">
        <el-col :span="10" class="mb10">
          <el-form-item label="在线客服"  label-width="140px">
            <el-input v-model="state.form.name"
                      placeholder="请输入在线客服链接" clearable></el-input>
          </el-form-item>
        </el-col>
      </el-row>

    </el-form>





    <el-divider content-position="left">邮件参数</el-divider>

      <el-form :model="state.form" size="default" label-width="100px" class="mt35 mb35">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="邮箱账号">
              <el-input v-model="state.form.name" placeholder="请输入邮箱账号" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="端口">
              <el-input v-model="state.form.email" placeholder="请输入端口" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="发件人">
              <el-input v-model="state.form.autograph" placeholder="请输入发件人" clearable></el-input>
            </el-form-item>
          </el-col>

        </el-row>



        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="Token密码">
              <el-input v-model="state.form.name" placeholder="请输入Token密码" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="Host">
              <el-input v-model="state.form.email" placeholder="请输入Host" clearable></el-input>
            </el-form-item>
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


    <el-divider content-position="left">短信参数</el-divider>

      <el-form :model="state.form" size="default" label-width="100px" class="mt35 mb35">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="国内短信appid"  label-width="140px">
              <el-input v-model="state.form.name" placeholder="请输入国内短信appid" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="国内短信appkey" label-width="140px">
              <el-input v-model="state.form.email" placeholder="请输入国内短信appkey" clearable></el-input>
            </el-form-item>
          </el-col>


        </el-row>



        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="国际短信appid" label-width="140px">
              <el-input v-model="state.form.name" placeholder="请输入国际短信appid" clearable></el-input>
            </el-form-item>
          </el-col>
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb20">
            <el-form-item label="国际短信appkey" label-width="140px">
              <el-input v-model="state.form.email" placeholder="请输入国际短信appkey" clearable></el-input>
            </el-form-item>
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
