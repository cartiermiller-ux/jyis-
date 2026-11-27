<template>
  <div class="system-dic-container layout-padding">
    <el-card shadow="hover" class="layout-padding-auto">
      <div>




        <el-row :gutter="35" style="margin-top: 5px;">

          <span style="margin-left: 15px;">返佣分类:</span>
          <el-select v-model="searchForm.type" placeholder="请选择返佣分类" size="default" style="width: 150px;margin-left: 10px;"
                     class="m-2">
            <el-option
                key=""
                label="请选择返佣分类"
                value=""
            />
            <el-option
                key="0"
                label="开仓手续费返佣"
                value="0"/>
            <el-option
                key="1"
                label="平仓手续费返佣"
                value="1"/>


            <el-option
                key="2"
                label="平级奖励"
                value="2"/>
            <el-option
                key="3"
                label="平台手续费收入"
                value="3"/>

          </el-select>
          <el-input size="default" placeholder="用户ID" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.memberId"  class="m-2"> </el-input>

          <el-input size="default" placeholder="用户手机号" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.phone"  class="m-2"> </el-input>
          <el-input size="default" placeholder="用户邮箱" style="max-width: 180px;margin-left: 10px;" v-model="searchForm.email"  class="m-2"> </el-input>






          <el-button size="default" type="primary" class="ml10" style="margin-left: 5px;" @click="getPage()">
            <el-icon>
              <ele-Search/>
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10"> 重置</el-button>

        </el-row>

      </div>





      <el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%;">


        <el-table-column prop="id" label="ID" show-overflow-tooltip align="center"></el-table-column>
        <el-table-column prop="id" label="用户ID" show-overflow-tooltip align="center">
          <template #default="scope">
            {{ scope.row.memberId }}

          </template>
        </el-table-column>
        <el-table-column prop="mobilePhone" label="用户手机号" show-overflow-tooltip align="center">
        </el-table-column>
        <el-table-column prop="fromMember.id" label="来源用户ID" show-overflow-tooltip align="center">

        </el-table-column>

        <el-table-column prop="fromMember.mobilePhone" label="来源用户手机号" show-overflow-tooltip align="center">

        </el-table-column>
        <el-table-column prop="type" label="类型" show-overflow-tooltip align="center">
          <template #default="scope">
            <template v-if="scope.row.type == 0 ">
              <span style="background:#42b983;color:#FFF;padding:3px 5px;border-radius:5px">开仓手续费返佣</span>
            </template>
            <template v-else-if="scope.row.type == 1 ">
              <span style="background:#FF0000;color:#FFF;padding:3px 5px;border-radius:5px">平仓手续费返佣</span>
            </template>
            <template v-else-if="scope.row.type == 2 ">
              <span style="background:#562ff6;color:#FFF;padding:3px 5px;border-radius:5px">平级奖励</span>
            </template>
            <template v-else>
              <span style="background:#f8a640;color:#FFF;padding:3px 5px;border-radius:5px">平台手续费收入</span>
            </template>

          </template>

        </el-table-column>

        <el-table-column prop="num" label="返佣数量" show-overflow-tooltip align="center">
        </el-table-column>

        <el-table-column prop="coin.name" label="佣金币种" show-overflow-tooltip align="center">
        </el-table-column>

        <el-table-column prop="contractOrderEntrust.id" label="委托id" show-overflow-tooltip width="150px" align="center">
        </el-table-column>

        <el-table-column prop="contractOrderEntrust.id" label="返佣时间" show-overflow-tooltip width="150px" align="center">
          <template #default="scope">
            {{dtime(scope.row.createTime).format('YYYY-MM-DD HH:mm:ss')}}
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
    <DicDialog ref="dicDialogRef" @refresh="getPage()"/>
  </div>
</template>

<script setup lang="ts" name="inviteRankList">
import {defineAsyncComponent, reactive, onMounted, ref} from 'vue';
import {ElMessageBox, ElMessage} from 'element-plus';
import {useInvitationApi} from '/@/api/invitation';
import dtime from 'time-formater'
import { formatDate } from '/@/utils/formatTime';
import {Session} from "/@/utils/storage";
// 引入组件
const DicDialog = defineAsyncComponent(() => import('/@/views/swap/addSwapCoin.vue'));

// 定义变量内容
const dicDialogRef = ref();
const seconds = ref("");
const statusId = ref("");
const entrustTypeList = [{id: "", name: "请选择委托分类"}, {id: 0, name: "开仓"}, {id: 1, name: "平仓"}];

const state = reactive<SysDicState>({
  tableData: {
    data: [],
    total: 0,
    loading: false,
    param: {
      pageNum: 1,
      pageSize: 10,
    },
  },
});
let coinList=reactive([]);
let searchForm= reactive({
  rankType: 0,
  mobilePhone: null,
  pageNumber: null,
  pageNo: state.tableData.param.pageNum,
  pageSize: state.tableData.param.pageSize
});


const getPage = () => {
  state.tableData.loading = true;
  useInvitationApi().contractRewardList(searchForm).then(res => {
    let data = res.data.content;
    let count = res.data.totalElements;
    state.tableData.data = data;
    for (let i = 0; i < data.length; i++) {
      data[i].index = i + 1;
    }

    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}
// 初始化表格数据
const getTableData = () => {
  state.tableData.loading = true;
  const data = [];
  for (let i = 0; i < 2; i++) {
    data.push({
      dicName: i === 0 ? '角色标识' : '用户性别',
      fieldName: i === 0 ? 'SYS_ROLE' : 'SYS_UERINFO',
      describe: i === 0 ? '这是角色字典' : '这是用户性别字典',
      status: true,
      createTime: new Date().toLocaleString(),
      list: [],
    });
  }
  state.tableData.data = data;
  state.tableData.total = state.tableData.data.length;
  // setTimeout(() => {
  //   state.tableData.loading = false;
  // }, 0);
  state.tableData.loading = false;
};
// 打开新增字典弹窗
const onOpenAddDic = (type: string) => {
  dicDialogRef.value.openDialog(type);
};
// 打开修改字典弹窗
const onOpenEditDic = (type: string, row: RowDicType) => {
  dicDialogRef.value.openDialog(type, row);
};

const onRowDel = (row: RowDicType) => {
  ElMessageBox.confirm(`此操作将永久删除这条记录吗，是否继续?`, '提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    deleteFn(row.id);


  })
      .catch(() => {
      });
};
const deleteFn = (id: number) => {
  useOptionApi().delOptionConfig({
    "id": id,
  }).then(res => {
    console.log(JSON.stringify(res));
    if (res.code == 0) {
      ElMessage.success("删除成功");
      setTimeout(() => {
        getPage();
      }, 500);
    }

  }).catch(err => {

  })
}

// 分页改变
const onHandleSizeChange = (val: number) => {
  state.tableData.param.pageSize = val;
  getPage();
};
// 分页改变
const onHandleCurrentChange = (val: number) => {
  state.tableData.param.pageNum = val;
  getPage();

};
// 页面加载时
onMounted(() => {


  getPage();

});
</script>
<style scoped>
.demo-date-picker {
  display: flex;
  flex-direction: row-reverse;
  width: 100%;
  padding: 0;
  flex-wrap: wrap;
}

.demo-date-picker .block {
  padding: 30px 0;
  text-align: center;
  border-right: solid 1px var(--el-border-color);
  flex: 1;
}

.demo-date-picker .block:last-child {
  border-right: none;
}

.demo-date-picker .demonstration {
  display: block;
  color: var(--el-text-color-secondary);
  font-size: 14px;
  margin-bottom: 20px;
}
</style>
