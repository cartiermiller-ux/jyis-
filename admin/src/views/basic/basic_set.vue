<template>
  <el-tabs type="border-card">
    <el-tab-pane>
      <template #label>
        <span><i class="el-icon-date"></i> 通知设置</span>
      </template>
      <NoticeSet/>
    </el-tab-pane>
    <el-tab-pane label="基础参数">
      <BasicParam/>
    </el-tab-pane>
    <el-tab-pane label="交易设置">
      <TransactionSet/>
    </el-tab-pane>
    <el-tab-pane label="代理商设置">
      <AgentSet/>
    </el-tab-pane>
    <!--
    <el-tab-pane label="安全中心">安全中心</el-tab-pane>
    -->

  </el-tabs>
</template>
<script setup lang="ts" name="basicSet">
import { defineAsyncComponent, onMounted, reactive, computed } from 'vue';
// 引入组件
const NoticeSet = defineAsyncComponent(() => import('/@/views/basic/component/NoticeSet.vue'));
const BasicParam = defineAsyncComponent(() => import('/@/views/basic/component/BasicParam.vue'));
const TransactionSet = defineAsyncComponent(() => import('/@/views/basic/component/TransactionSet.vue'));
const AgentSet = defineAsyncComponent(() => import('/@/views/basic/component/AgentSet.vue'));

</script>
