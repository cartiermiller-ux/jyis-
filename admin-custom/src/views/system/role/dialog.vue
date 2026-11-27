<template>
	<div class="system-role-dialog-container">
		<el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="769px">
			<el-form  v-loading="loading"
             ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">
				<el-row :gutter="35">

					<el-col :xs="24" :sm="24" :md="24" :lg="24" :xl="24" class="mb20">
						<el-form-item label="菜单权限">
							<el-tree
                       ref="treeRef"

                       :data="state.menuData" :props="state.menuProps"
                       :default-checked-keys="permissionList"
                       node-key="id"
                       show-checkbox class="menu-data-tree" />
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer>
				<span class="dialog-footer">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">确定</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>

<script setup lang="ts" name="systemRoleDialog">
import {nextTick, reactive, ref} from 'vue';
import { ElTree } from 'element-plus'
import { useRoleManageApi } from '/@/api/role';
let  pk=ref(0);
let  permissionList=reactive([]);
// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);
const treeRef = ref<InstanceType<typeof ElTree>>();
// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
	ruleForm: {
		roleName: '', // 角色名称
		roleSign: '', // 角色标识
		sort: 0, // 排序
		status: true, // 角色状态
		describe: '', // 角色描述
	},
	menuData: [] as TreeType[],
	menuProps: {
		children: 'children',
		label: 'label',
    id:'id'
	},
	dialog: {
		isShowDialog: false,
		type: '',
		title: '',
		submitTxt: '',
	},
});
const loading = ref(true);
// 打开弹窗
const openDialog = (type: string, row: RowRoleType) => {
	if (type === 'edit') {
		state.ruleForm = row;
		state.dialog.title = '编辑角色';
		state.dialog.submitTxt = '修 改';
    pk.value=row.id;

    state.ruleForm = row;
    permissionList=[];
    loading.value=true;
    useRoleManageApi().detail({
      "id": state.ruleForm.id,
    }).then(res => {
      console.log(JSON.stringify(res.data));
      let permissionList=res.data;
      setTimeout(() => {
        nextTick(() => {
          loading.value=false;
          treeRef.value!.setCheckedKeys(permissionList, false);
        });
      }, 500);


    }).catch(err => {
      loading.value=false;
    })



    // for (let i=0;i<tmpArray.length;i++){
    //   let idValue=tmpArray[i];
    //   permissionList.push(idValue);
    // }

	} else {
		state.dialog.title = '新增角色';
		state.dialog.submitTxt = '新 增';
		// 清空表单，此项需加表单验证才能使用
		// nextTick(() => {
		// 	roleDialogFormRef.value.resetFields();
		// });
	}
	state.dialog.isShowDialog = true;
	getMenuData();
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
	closeDialog();
  const permissionStr=treeRef.value!.getCheckedKeys(false);
  console.log(permissionStr);

  useRoleManageApi().updateRole({
    "permission": permissionStr,
    "id": state.ruleForm.id,
  }).then(res => {
    console.log(JSON.stringify(res));
    setTimeout(() => {

    }, 500);


  }).catch(err => {

  })


	emit('refresh');
	// if (state.dialog.type === 'add') { }
};
// 获取菜单结构数据
const getMenuData = () => {
	state.menuData = [
    {
      id: 1000,
      label: '会员管理',
      children: [
        {
          id: 1002,
          label: '会员列表',
          children: [
            {
              id: 1003,
              label: '编辑',

            },
            {
              id: 1004,
              label: '页面权限',
            },
          ],
        },
        {
          id: 1005,
          label: '在线会员',
          children: [
            {
              id: 1006,
              label: '页面权限',
            },
          ],
        },
        {
          id: 1105,
          label: '代理列表',
          children: [
            {
              id: 1006,
              label: '页面权限',
            },
          ],
        },
        {
          id: 1205,
          label: '登录日志',
          children: [
            {
              id: 1006,
              label: '页面权限',
            },
          ],
        },

      ],
    },


    {
      id: 2000,
      label: '期权交易',
      children: [
        {
          id: 2002,
          label: '个人场控',
          children: [
            {
              id: 2003,
              label: '页面权限',
            },
            {
              id: 2004,
              label: '页面权限',
            },
          ],
        },
        {
          id: 2005,
          label: '全局控制',
          children: [
            {
              id: 2006,
              label: '页面权限111',
            },
          ],
        },
        {
          id: 2305,
          label: '产品管理',
          children: [
            {
              id: 2006,
              label: '页面权限111',
            },
          ],
        },
        {
          id: 2405,
          label: '期权交易配置',
          children: [
            {
              id: 2006,
              label: '页面权限111',
            },
          ],
        },
        {
          id: 2500,
          label: '期权手续费配置',
          children: [
            {
              id: 2501,
              label: '页面权限111',
            },
          ],
        },
        {
          id: 2600,
          label: '期权交易订单',
          children: [
            {
              id: 2601,
              label: '订单列表',
            },
          ],
        },
      ],
    },

    {
      id: 2600,
      label: '挖矿管理',
      children: [
        {
          id: 2601,
          label: '质押挖矿',
          children: [
            {
              id: 1602,
              label: '编辑',

            },
            {
              id: 1603,
              label: '页面权限',
            },
          ],
        },
        {
          id: 2700,
          label: '非质押挖矿',
          children: [
            {
              id: 1006,
              label: '页面权限',
            },
          ],
        },
        {
          id: 2800,
          label: '钱包授权管理',
          children: [
            {
              id: 1006,
              label: '页面权限',
            },
          ],
        },
        {
          id: 2900,
          label: '质押套餐配置',
          children: [
            {
              id: 1006,
              label: '页面权限',
            },
          ],
        },
        {
          id: 2950,
          label: '非质押套餐配置',
          children: [
            {
              id: 29501,
              label: '列表查看',
            },
          ],
        },

      ],
    },



    {
      id: 3000,
      label: '挖矿管理',
      children: [
        {
          id: 3001,
          label: '前端控制',
          children: [
            {
              id: 3002,
              label: '页面权限',
            },
            {
              id: 3003,
              label: '页面权限',
            },
          ],
        },
        {
          id: 3004,
          label: '后端控制',
          children: [
            {
              id: 3005,
              label: '页面权限',
            },
          ],
        },
      ],
    },
    {
      id: 4000,
      label: '通道管理',
      children: [
        {
          id: 4001,
          label: '前端控制',
          children: [
            {
              id: 4002,
              label: '页面权限',
            },
            {
              id: 4003,
              label: '页面权限',
            },
          ],
        },
        {
          id: 4004,
          label: '后端控制',
          children: [
            {
              id: 4005,
              label: '页面权限',
            },
          ],
        },
      ],
    },
    {
      id: 5000,
      label: '内容管理',
      children: [
        {
          id: 5001,
          label: '前端控制',
          children: [
            {
              id: 5002,
              label: '页面权限',
            },
            {
              id: 5003,
              label: '页面权限',
            },
          ],
        },
        {
          id: 5004,
          label: '后端控制',
          children: [
            {
              id: 5005,
              label: '页面权限',
            },
          ],
        },
      ],
    },

    {
      id: 6000,
      label: '报表管理',
      children: [
        {
          id: 6001,
          label: '前端控制',
          children: [
            {
              id: 6002,
              label: '页面权限',
            },
            {
              id: 6003,
              label: '页面权限',
            },
          ],
        },
        {
          id: 6004,
          label: '后端控制',
          children: [
            {
              id: 6005,
              label: '页面权限',
            },
          ],
        },
      ],
    },

    {
      id: 7000,
      label: '资金管理',
      children: [
        {
          id: 7001,
          label: '前端控制',
          children: [
            {
              id: 7002,
              label: '页面权限',
            },
            {
              id: 7003,
              label: '页面权限',
            },
          ],
        },
        {
          id: 7004,
          label: '后端控制',
          children: [
            {
              id: 7005,
              label: '页面权限',
            },
          ],
        },
      ],
    },

		{
			id: 8000,
			label: '平台设置',
			children: [
				{
					id: 8001,
					label: '菜单管理',
					children: [
						{
							id: 8002,
							label: '菜单新增',
						},
						{
							id: 8003,
							label: '菜单修改',
						},
						{
							id: 8004,
							label: '菜单删除',
						},
						{
							id: 8005,
							label: '菜单查询',
						},
					],
				},
				{
					id: 8006,
					label: '角色管理',
					children: [
						{
							id: 8007,
							label: '角色新增',
						},
						{
							id: 8008,
							label: '角色修改',
						},
						{
							id: 8009,
							label: '角色删除',
						},
						{
							id: 8010,
							label: '角色查询',
						},
					],
				},
				{
					id: 8011,
					label: '用户管理',
					children: [
						{
							id: 8012,
							label: '用户新增',
						},
						{
							id: 8013,
							label: '用户修改',
						},
						{
							id: 8014,
							label: '用户删除',
						},
						{
							id: 8015,
							label: '用户查询',
						},
					],
				},
			],
		},
		{
			id: 9000,
			label: '系统管理',
			children: [
				{
					id: 9001,
					label: '前端控制',
					children: [
						{
							id: 9002,
							label: '页面权限',
						},
						{
							id: 9003,
							label: '页面权限',
						},
					],
				},
				{
					id: 9004,
					label: '后端控制',
					children: [
						{
							id: 9005,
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
</script>

<style scoped lang="scss">
.system-role-dialog-container {
	.menu-data-tree {
		width: 100%;
    height: 100%;
		border: 1px solid var(--el-border-color);
		border-radius: var(--el-input-border-radius, var(--el-border-radius-base));
		padding: 5px;
	}
}
</style>
