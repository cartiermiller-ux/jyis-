<template>
	<div class="system-role-container layout-padding">
		<div class="system-role-padding layout-padding-auto layout-padding-view">
			<div class="system-user-search mb15">


				<el-button size="default" type="success" class="ml10" @click="onOpenAddRole('add')">
					<el-icon>
						<ele-FolderAdd />
					</el-icon>
					新建
				</el-button>
			</div>
			<el-table :data="state.tableData.data" v-loading="state.tableData.loading" style="width: 100%">
				<el-table-column type="index" label="排序" width="60" />
				<el-table-column prop="role" label="角色名称" show-overflow-tooltip></el-table-column>
				<el-table-column prop="updateBy" label="最后修改人" show-overflow-tooltip></el-table-column>
				<el-table-column prop="updateTime" label="最后修改时间" show-overflow-tooltip></el-table-column>
				<el-table-column prop="status" label="功能权限" show-overflow-tooltip>
					<template #default="scope">
            <el-button size="small"  type="success" @click="onOpenEditRole('edit', scope.row)">功能权限</el-button>

					</template>
				</el-table-column>

				<el-table-column label="操作" width="160">
					<template #default="scope">
						<el-button size="small" type="primary" @click="onOpenNameEditRole('edit', scope.row)"
							>编辑</el-button
						>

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
		</div>
		<RoleDialog ref="roleDialogRef" @refresh="getPage()" />

    <RoleDialog1 ref="roleNameDialogRef" @refresh="getPage()" />

	</div>
</template>

<script setup lang="ts" name="systemRole">
import { defineAsyncComponent, reactive, onMounted, ref } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useRoleManageApi } from '/@/api/role';

// 引入组件
const RoleDialog = defineAsyncComponent(() => import('/@/views/system/role/dialog.vue'));
const RoleDialog1 = defineAsyncComponent(() => import('/@/views/system/role/dialog_role.vue'));

// 定义变量内容
const roleDialogRef = ref();
const roleNameDialogRef = ref();

const state = reactive<SysRoleState>({
	tableData: {
		data: [],
		total: 0,
		loading: false,
		param: {
			search: '',
			pageNum: 1,
			pageSize: 10,
		},
	},
});
const getPage = () => {
  state.tableData.loading = true;
  useRoleManageApi().page({
    "pageNo": state.tableData.param.pageNum,
    "pageSize": state.tableData.param.pageSize,
  }).then(res => {
    let count=res.data.totalElements;
    state.tableData.data = res.data.content;
    state.tableData.total = count;
    setTimeout(() => {
      state.tableData.loading = false;
    }, 0);


  }).catch(err => {

  })
}

// 打开新增角色弹窗
const onOpenAddRole = (type: string) => {
  roleNameDialogRef.value.openDialog(type);
};
// 打开修改角色弹窗
const onOpenEditRole = (type: string, row: Object) => {
	roleDialogRef.value.openDialog(type, row);
};

// 打开修改角色弹窗
const onOpenNameEditRole = (type: string, row: Object) => {
  roleNameDialogRef.value.openDialog(type, row);
};


// 删除角色
const onRowDel = (row: RowRoleType) => {
	ElMessageBox.confirm(`此操作将永久删除角色名称：“${row.roleName}”，是否继续?`, '提示', {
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
.system-role-container {
	.system-role-padding {
		padding: 15px;
		.el-table {
			flex: 1;
		}
	}
}
</style>
