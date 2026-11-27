<template>
	<div class="system-user-container layout-padding">
		<el-card shadow="hover" class="layout-padding-auto">
      <div style="display: flex;">
        <div class="system-user-search mb15" style="text-align: left;width: 120px;">
          <el-button size="default" type="success" class="ml10" @click="onOpenAddUser('add')">
            <el-icon>
              <ele-FolderAdd />
            </el-icon>
            新增
          </el-button>
        </div>
        <div class="system-user-search mb15" style="text-align: right;flex: 1;">
          <span>用户名:</span>
          <el-input size="default" placeholder="请输入用户名" v-model="username"
                    style="max-width: 180px;margin-left: 10px;"> </el-input>
          <el-button size="default" type="primary" class="ml10" @click="getPage();">
            <el-icon>
              <ele-Search />
            </el-icon>
            查询
          </el-button>

          <el-button size="default" type="info" class="ml10" @click="resetFn()"> 重置 </el-button>

        </div>
      </div>










			<el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
				<el-table-column type="index" label="序号" width="60" />
				<el-table-column prop="username" label="用户名" show-overflow-tooltip align="center"></el-table-column>
				<el-table-column prop="googleKey" label="谷歌密钥" show-overflow-tooltip align="center"></el-table-column>
				<el-table-column prop="roleName" label="绑定角色" show-overflow-tooltip align="center"></el-table-column>

				<el-table-column prop="mobilePhone" label="电话" show-overflow-tooltip align="center"></el-table-column>

				<el-table-column prop="status" label="状态" show-overflow-tooltip align="center">
					<template #default="scope">
						<el-tag type="success" v-if="scope.row.status == 0 ">已启用</el-tag>
						<el-tag type="info" v-else>禁用</el-tag>
					</template>
				</el-table-column>
				<el-table-column prop="remark" label="备注" show-overflow-tooltip align="center"></el-table-column>
				<el-table-column prop="createDate" label="创建时间" show-overflow-toolti align="center"></el-table-column>
				<el-table-column label="操作" width="180" align="center">


            <template #default="scope">

                <el-button size="small"  type="primary" @click="onOpenEditUser('edit', scope.row)"  v-if="scope.row.username !='root' ">修改</el-button>
              <!--
              <el-button size="small"  type="danger" @click="onRowDel(scope.row)"  v-if="scope.row.username !='root' ">删除</el-button>
              -->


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
		<UserDialog ref="userDialogRef" @refresh="getPage()" />
    <EditUserDialog ref="editDialogRef" @refresh="getPage()" />
	</div>
</template>

<script setup lang="ts" name="systemUser">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useAdminApi } from '/@/api/admin';



// 引入组件
const UserDialog = defineAsyncComponent(() => import('/@/views/system/user/dialog.vue'));
const EditUserDialog = defineAsyncComponent(() => import('/@/views/system/user/edit_user_dialog.vue'));
const username=ref("");
// 定义变量内容
const userDialogRef = ref();
const editDialogRef= ref();
const state = reactive<SysUserState>({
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
const resetFn = () => {
  username.value="";
  getPage();
}
// 初始化表格数据
const getPage = () => {
  state.tableData.loading = true;
  useAdminApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
    "username":username.value
  }).then(res => {
    let data=res.data.records;
    let count=res.data.total;
    state.tableData.data = data;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

// 打开新增用户弹窗
const onOpenAddUser = (type: string) => {
	userDialogRef.value.openDialog(type);
};
// 打开修改用户弹窗
const onOpenEditUser = (type: string, row: RowUserType) => {
	editDialogRef.value.openDialog(type, row);
};




// 删除用户
const onRowDel = (row: RowUserType) => {
	ElMessageBox.confirm(`此操作将永久删除账户名称：“${row.userName}”，是否继续?`, '提示', {
		confirmButtonText: '确认',
		cancelButtonText: '取消',
		type: 'warning',
	})
		.then(() => {
      getPage();
			ElMessage.success('删除成功');
		})
		.catch(() => {});
};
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

<style scoped lang="scss">
.system-user-container {
	:deep(.el-card__body) {
		display: flex;
		flex-direction: column;
		flex: 1;
		overflow: auto;
		.el-table {
			flex: 1;
		}
	}
}
</style>
