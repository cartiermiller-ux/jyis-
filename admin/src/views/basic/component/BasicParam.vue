<template>
  <div class="form-adapt-container layout-pd">

      <el-form :model="state.form" size="default" label-width="100px" class="mt5 mb35">
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="版本号" label-width="140px">
              <el-input v-model="state.form.name" placeholder="请输入版本号" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="USDT汇率"  label-width="140px">
              <el-input v-model="state.form.name" placeholder="请输入USDT汇率" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row :gutter="35">
          <el-col :span="10" class="mb10">
            <el-form-item label="白皮书" label-width="140px">
              <el-input v-model="state.form.name"
                        placeholder="请输入白皮书" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="用户id起始值" label-width="140px">
              <el-input v-model="state.form.name" placeholder="请输入版本号" clearable></el-input>

            </el-form-item>
          </el-col>
          <el-col class="text-center" :span="8">
            <span class="text-gray-500" style="margin-left: -20px;line-height: 30px;">用户id的起始值,仅用于显示</span>
          </el-col>
        </el-row>

        <el-row :gutter="5">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="是否开启充提币功能" label-width="140px">
              <el-radio-group class="ml-4">
                <el-radio label="1" size="large">打开</el-radio>
                <el-radio label="2" size="large">关闭</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="5">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="邀请码必填" label-width="140px">
              <el-radio-group class="ml-4">
                <el-radio label="1" size="large">是</el-radio>
                <el-radio label="2" size="large">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :span="10" class="mb10">
            <el-form-item label="拆盲盒消耗USDT数量" label-width="150px">
              <el-input v-model="state.form.name"
                        placeholder="请输入拆盲盒消耗USDT数量" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :span="10" class="mb10">
            <el-form-item label="注册后跳转" label-width="150px">
              <el-input v-model="state.form.name"
                        placeholder="请输入注册后跳转" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="5">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="是否开启提币功能" label-width="140px">
              <el-radio-group class="ml-4">
                <el-radio label="1" size="large">是</el-radio>
                <el-radio label="2" size="large">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="5">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="背景图片" label-width="140px">
              <el-upload
                  v-model:file-list="fileList"
                  class="upload-demo"
                  action="https://run.mocky.io/v3/9d059bf9-4660-45f2-925d-ce80ad6c4d15"
                  multiple
                  :on-preview="handlePreview"
                  :on-remove="handleRemove"
                  :before-remove="beforeRemove"
                  :limit="3"
                  :on-exceed="handleExceed"
              >
                <el-button type="primary">上传</el-button>
                <template #tip>
                  <div class="el-upload__tip">
                    建议800*200
                  </div>
                </template>
              </el-upload>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="5">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="登录logo" label-width="140px">
              <el-upload
                  v-model:file-list="fileList"
                  class="upload-demo"
                  action="https://run.mocky.io/v3/9d059bf9-4660-45f2-925d-ce80ad6c4d15"
                  multiple
                  :on-preview="handlePreview"
                  :on-remove="handleRemove"
                  :before-remove="beforeRemove"
                  :limit="3"
                  :on-exceed="handleExceed"
              >
                <el-button type="primary">上传</el-button>
                <template #tip>
                  <div class="el-upload__tip">
                    建议200*200
                  </div>
                </template>
              </el-upload>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="5">
          <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
            <el-form-item label="首页logo" label-width="140px">
              <el-upload
                  v-model:file-list="fileList"
                  class="upload-demo"
                  action="https://run.mocky.io/v3/9d059bf9-4660-45f2-925d-ce80ad6c4d15"
                  multiple
                  :on-preview="handlePreview"
                  :on-remove="handleRemove"
                  :before-remove="beforeRemove"
                  :limit="3"
                  :on-exceed="handleExceed"
              >
                <el-button type="primary">上传</el-button>
                <template #tip>
                  <div class="el-upload__tip">
                    建议200*200
                  </div>
                </template>
              </el-upload>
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
