<template>
  <div class="system-role-dialog-container">
    <el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenAddDic('add')">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新增
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>产品名称:</span>
          <el-input size="default" placeholder="请输入产品名称" style="max-width: 180px" v-model="productName"  class="m-2"> </el-input>
          <el-select v-model="productStatus" placeholder="状态" size="default" style="width: 150px;margin-left: 5px;"  class="m-2">
            <el-option
                v-for="item in statusList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
          <el-button size="default" type="primary" class="ml10"  style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10" @click="resetQueryFn();"> 重置 </el-button>

        </div>
      </div>

      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">

        <el-table-column prop="id" label="ID" show-overflow-tooltip width="80px"></el-table-column>
        <el-table-column prop="h5Name" label="前台名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="productName" label="产品名称" show-overflow-tooltip></el-table-column>

        <el-table-column prop="currencyMedium" label="币种媒介" show-overflow-tooltip></el-table-column>
        <el-table-column prop="coinName" label="币种名称" show-overflow-tooltip></el-table-column>
        <el-table-column prop="currencyIntroduction" label="币种简介" show-overflow-tooltip></el-table-column>

        <el-table-column prop="issueType" label="发行类型" show-overflow-tooltip width="150px">
          <template #default="scope">
            <template v-if="scope.row.issueType == '0' ">
              三方币
            </template>
            <template v-else>
              自开代币
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="productType" label="产品类型" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.tranStatus == '0' ">
              USDT
            </template>
            <template v-else-if=" scope.row.tranStatus == '1' ">
              WEB3
            </template>
            <template v-else>
              NFT
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="tranStatus" label="交易状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.tranStatus == '1' ">
              启用
            </template>
            <template v-else>
              禁用
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="leverAssets" label="发行时间" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="!scope.row.leverAssets">
              0
            </template>
            <template v-else>
              {{scope.row.leverAssets}}
            </template>
          </template>
        </el-table-column>


        <el-table-column prop="issuesNum" label="发行数量" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="!scope.row.issuesNum">
              0
            </template>
            <template v-else>
              {{scope.row.issuesNum}}
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="circulateNum" label="流通总量" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="!scope.row.circulateNum">
              无
            </template>
            <template v-else>
              {{scope.row.circulateNum}}
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="logo" label="产品图标" show-overflow-tooltip  align="center">
          <template #default="scope">
            <template v-if="!scope.row.logo">
              无
            </template>
            <template v-else>
              <img  :src="scope.row.logo" style="width: 30px;height: 30px;"/>
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="productStatus" label="状态" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.productStatus == '1'">
              启用
            </template>
            <template v-else>
              禁用
            </template>
          </template>
        </el-table-column>
        <el-table-column prop="recommend" label="是否推荐" show-overflow-tooltip>
          <template #default="scope">
            <template v-if="scope.row.recommend == '1'">
              推荐
            </template>
            <template v-else>
              普通
            </template>
          </template>
        </el-table-column>

        <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>





        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button size="small" type="primary" @click="onOpenEditDic('edit', scope.row)">修改</el-button>

          </template>
        </el-table-column>
      </el-table>
      <el-pagination
          @size-change="onHandleSizeChange"
          @current-change="onHandleCurrentChange"
          class="mt15"
          :pager-count="5"
          :page-sizes="[10, 20, 30]"
          v-model:current-page="state.tableData.param.pageNum"
          background
          v-model:page-size="state.tableData.param.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="state.tableData.total"
      >
      </el-pagination>
    </el-card>
  </div>
</template>

<script setup lang="ts" name="addOptionConfig">
import {onMounted, reactive, ref,nextTick} from 'vue';
import { ElMessage } from 'element-plus'

import { useOptionApi } from '/@/api/option';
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
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    odds: '', // 角色名称
    seconds: '', // 角色标识
    win: '',
    minMoney: '', // 排序
    maxMoney: '', // 角色状态
    status: '', // 备注
    remark:''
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


    state.dialog.title = '修改期权交易配置';
    state.dialog.submitTxt = '修 改';

  } else {
    state.dialog.title = '新增期权交易配置';
    state.dialog.submitTxt = '新 增';
    // 清空表单，此项需加表单验证才能使用
    // nextTick(() => {
    // 	roleDialogFormRef.value.resetFields();
    // });
    state.ruleForm.odds="";
    state.ruleForm.seconds="";
    state.ruleForm.win="";
    state.ruleForm.minMoney="";
    state.ruleForm.maxMoney="";

    state.ruleForm.status = "";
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
// 提交
const onSubmit = () => {
  if (state.ruleForm.seconds==""){
    ElMessage.error('请输入时间值');
    return false;
  }
  if (state.ruleForm.odds==""){
    ElMessage.error('请输入赔率');
    return false;
  }
  if (state.ruleForm.win==""){
    ElMessage.error('请输入币价涨跌百分比(达到才能赢),范围0-1之间');
    return false;
  }
  if (state.ruleForm.minMoney==""){
    ElMessage.error('请输入下单最低金额');
    return false;
  }
  if (state.ruleForm.maxMoney==""){
    ElMessage.error('请输入下单最高金额');
    return false;
  }
  if (!state.ruleForm.status){
    ElMessage.error('请选择状态');
    return false;
  }


  if (pk.value != null&&pk.value>0){
    useOptionApi().saveOptionConfig({
      "seconds": state.ruleForm.seconds,
      "odds": state.ruleForm.odds,
      "win": state.ruleForm.win,
      "minMoney": state.ruleForm.minMoney,
      "maxMoney":state.ruleForm.maxMoney,
      "status":state.ruleForm.status,
      "remark":state.ruleForm.remark,
      "id":pk.value
    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 0);
    }).catch(err => {

    })
  }else {
    useOptionApi().saveOptionConfig({
      "seconds": state.ruleForm.seconds,
      "odds": state.ruleForm.odds,
      "win": state.ruleForm.win,
      "minMoney": state.ruleForm.minMoney,
      "maxMoney":state.ruleForm.maxMoney,
      "status":state.ruleForm.status,
      "remark":state.ruleForm.remark,
    }).then(res => {
      //alert(JSON.stringify(res));
      if (res.type=="error"){
        ElMessage.error(res.message);
      }else{
        setTimeout(() => {
          closeDialog();
          emit('refresh');
        }, 0);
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
