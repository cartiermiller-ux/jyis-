<template>
  <div class="form-adapt-container layout-pd">

    <el-divider content-position="left">撮合交易</el-divider>
    <el-form :model="state.form" size="default" label-width="100px" class="mt5 mb35">
      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="卖出手续费" label-width="140px">
            <el-input v-model="state.form.name" placeholder="请输入卖出手续费" clearable></el-input>
          </el-form-item>

        </el-col>
        <el-col class="text-center" :span="1">
          <span class="text-gray-500" style="margin-left: -30px;line-height: 30px;">%</span>
        </el-col>

        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="买入手续费"  label-width="140px">
            <el-input v-model="state.form.name" placeholder="请输入买入手续费" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="1">
          <span class="text-gray-500" style="margin-left: -30px;line-height: 30px;">%</span>
        </el-col>
      </el-row>

      <el-divider content-position="left">C2C交易</el-divider>

      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="卖出手续费"  label-width="140px">
            <el-input v-model="state.form.name"
                      placeholder="请输入卖出手续费" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="1">
          <span class="text-gray-500" style="margin-left: -30px;line-height: 30px;">%</span>
        </el-col>
      </el-row>

      <el-divider content-position="left">法币交易</el-divider>

      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="卖出手续费" label-width="140px">
            <el-input v-model="state.form.name"
                      placeholder="请输入卖出手续费" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="1">
          <span class="text-gray-500" style="margin-left: -30px;line-height: 30px;">%</span>
        </el-col>
      </el-row>
      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="未支付超过" label-width="140px">
            <el-input v-model="state.form.name"
                      placeholder="" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="3">
          <span class="text-gray-800" style="margin-left: -30px;line-height: 30px;">分钟,未支付超时将自动取消交易</span>
        </el-col>
      </el-row>

      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="未确认超过" label-width="140px">
            <el-input v-model="state.form.name"
                      placeholder="" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="3">
          <span class="text-gray-800" style="margin-left: -30px;line-height: 30px;">分钟,买方支付后卖方超时未确认将自动确认</span>
        </el-col>
      </el-row>







      <el-divider content-position="left">杠杆交易</el-divider>

      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="交易手数倍数" label-width="140px">
            <el-button size="default" type="primary" @click="onSubmitForm">
              点击设置
            </el-button>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="3">
          <span class="text-gray-500" style="margin-left: -30px;line-height: 30px;color: #999">设置交易的手数和倍数</span>
        </el-col>
      </el-row>

      <el-row :gutter="5">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="止盈止亏功能" label-width="140px">
            <el-radio-group class="ml-4">
              <el-radio label="1" size="large">打开</el-radio>
              <el-radio label="2" size="large">关闭</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="3">
          <span class="text-gray-500" style="margin-left: -27px;line-height: 30px;color: #999">打开用户将可以针对交易设置止盈止亏价</span>
        </el-col>
      </el-row>

      <el-row :gutter="5">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="杠杆交易委托功能" label-width="140px">
            <el-radio-group class="ml-4">
              <el-radio label="1" size="large">打开</el-radio>
              <el-radio label="2" size="large">关闭</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="3">
          <span class="text-gray-500" style="margin-left: -27px;line-height: 30px;color: #999">打开后前台可以进行杠杆交易委托,即限价交易</span>
        </el-col>
      </el-row>


      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="爆仓风险率指标" label-width="150px">
            <el-input v-model="state.form.name"
                      placeholder="请输入拆盲盒消耗USDT数量" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="7">
          <span class="text-gray-500" style="margin-left: -27px;line-height: 30px;color: #999">%&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;用户的风险率达到或低于该值时触发爆仓其它请在币种管理,找到对应法币在交易对中进行设置</span>
        </el-col>
      </el-row>

      <el-divider content-position="left">交割交易</el-divider>

      <el-row :gutter="35">
        <el-col :span="5" class="mb10">
          <el-form-item label="止盈止亏功能" label-width="150px">
            <el-radio-group class="ml-4">
              <el-radio label="1" size="large">概率</el-radio>
              <el-radio label="2" size="large">点控</el-radio>
              <el-radio label="3" size="large">单控</el-radio>
            </el-radio-group>

          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="5">
          <span class="text-gray-500" style="margin-left: -83px;line-height: 30px;color: #999">针对交割合约交易进行设置</span>
        </el-col>
      </el-row>

      <el-row :gutter="35">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" :xl="4" class="mb10">
          <el-form-item label="概率指标" label-width="150px">
            <el-input v-model="state.form.name"
                      placeholder="请输入概率指标" clearable></el-input>
          </el-form-item>
        </el-col>
        <el-col class="text-center" :span="7">
          <span class="text-gray-500" style="margin-left: -27px;line-height: 30px;color: #999">%&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;交割合约交易风控概率达到或大于设定值时才会赢</span>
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
