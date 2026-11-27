<template>
  <div class="system-role-dialog-container">
    <el-dialog :title="state.dialog.title" v-model="state.dialog.isShowDialog" width="70%">
      <el-form ref="roleDialogFormRef" :model="state.form" size="default" label-width="90px">

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="交易对" label-width="140px" required>

              <el-input v-model="state.form.symbol" placeholder="请输入交易对" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="启用" label-width="140px">
              <el-radio-group v-model="state.form.enable" class="ml-4">
                <el-radio :label="1" size="large" value="1">启用</el-radio>
                <el-radio :label="0" size="large" value="0">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种" label-width="140px" required>

              <el-input v-model="state.form.coinSymbol" placeholder="请输入币种" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="显示" label-width="140px">
              <el-radio-group v-model="state.form.visible" class="ml-4">
                <el-radio :label="1" size="large">是</el-radio>
                <el-radio :label="0" size="large">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="交易手续费率" label-width="140px" required>
              <el-input v-model="state.form.fee" placeholder="请输入交易手续费率" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最小交易数量" label-width="140px" required>
              <el-input v-model="state.form.minVolume" placeholder="请输入最小交易数量" clearable></el-input>
            </el-form-item>
          </el-col>

        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="排序" label-width="140px">
              <el-input v-model="state.form.sort" placeholder="请输入排序" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种小数精度" label-width="140px">
              <el-input v-model="state.form.coinScale" placeholder="请输入币种小数精度" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>


      </el-form>
      <template #footer>
				<span class="dialog-footer">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">提交</el-button>
				</span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts" name="addGlobalControl">
import {onMounted, reactive, ref, nextTick} from 'vue';
import {ElMessage, ElMessageBox, UploadProps} from 'element-plus'

import {useSwapApi} from '/@/api/swap';
import {useExchangeCoinApi} from "/@/api/exchange/coin";

let roleList = reactive<NewsCateType>({id: 0, name: "请选择"});
const uploadURL = ref(import.meta.env.VITE_API_URL + "admin/common/upload/local/image");
const roleId = ref();
const statusId = ref();
let pk = ref(0);
const statusList = [{id: 1, name: "启用"}, {id: 0, name: "停用"}];
const productTypeList = [{id: "0", name: "USDT"}, {id: "1", name: "WEB3"}, {id: "3", name: "NFT"}];
const publishTypeList = [{id: "0", name: "三方币"}, {id: "1", name: "自开代币"}];
const productRecommendList = [{id: 0, name: "启用"}, {id: 1, name: "热门"}];
const tranStatusList = [{id: 1, name: "启用"}, {id: 0, name: "禁用"}];//id 值"0" 必须使用引号 不然会出错
const strategicPlanList = [{id: "1", name: "策略玩法1"}];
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
  form: {
    symbol: '', // 角色名称
    name: '', // 角色标识
    coinSymbol: '',
    baseSymbol: 'USDT', // 排序
    sort: "", // 角色状态
    coinScale: '', // 备注
    baseCoinScale: '',//'基币小数精度',
    enable: '',//'众筹价格',
    visible: '',//'白皮书地址',
    tiedType: '',//'官网',
    enableBuy: '',//'产品图片',
    enableSell: '',//币种简介',
    amount: '',//'策略方案',
    feePercent: '',//'区块查询URL',
    winFeePercent: '',//'产品类型',
    oods: '',//'发行类型：一般是第三方币',
    openTimeGap: '',//'产品状态  1:启用 0:禁用',
    closeTimeGap: '',//'产品推荐 0:正常 1:推荐',
    remark: '',//'备注',
    leverage: '',
    maintenanceMarginRate: '',
    fee: '',
    closeFee: '',
    minVolume: '',
    leverageType: 2,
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
    console.log("主键enable====" + row.enable);
    pk.value = row.id;
    state.form = row;


    state.dialog.title = '修改现货交易对';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增现货交易对';
    state.dialog.submitTxt = '新 增';
    state.form.symbol = ''
    state.form.name = ''
    state.form.coinSymbol = '';
    state.form.baseSymbol = 'USDT';
    state.form.sort = '';
    state.form.coinScale = ''
    state.form.baseCoinScale = ''
    state.form.enable = ''
    state.form.visible = ''
    state.form.tiedType = ''
    state.form.enableBuy = ''
    state.form.enableSell = ''
    state.form.amount = ''
    state.form.feePercent = ''
    state.form.winFeePercent = ''
    state.form.oods = '';//'发行类型：一般是第三方币',
    state.form.openTimeGap = ''; //'产品状态  1:启用 0:禁用',
    state.form.closeTimeGap = '';//'产品推荐 0:正常 1:推荐',
    state.form.remark = '';//'备注',
    state.form.leverage = '';
    state.form.maintenanceMarginRate = ''
    state.form.openFee = ''
    state.form.closeFee = ''
    state.form.shareNumber = ''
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
  if (!state.form.sort) {
    ElMessage.error('请输入产品排序');
    return false;
  }
  if (state.form.symbol == "") {
    ElMessage.error('请输入交易对名称');
    return false;
  }

  if (state.form.coinSymbol == "") {
    ElMessage.error('请输入币种名称');
    return false;
  }

  if (state.form.coinScale == '') {
    ElMessage.error('请输入币种精度');
    return false;
  }
  if (state.form.fee == '') {
    ElMessage.error('请输入交易手续费率');
    return false;
  }
  if (state.form.minVolume == '') {
    ElMessage.error('请输入最小交易量');
    return false;
  }


  if (state.form.sort == '') {
    ElMessage.error('请输入排序');
    return false;
  }


  if (pk.value != null && pk.value > 0) {
    useExchangeCoinApi().saveSpotSymbol({
      "symbol": state.form.symbol,
      "enable": state.form.enable,
      "coinSymbol": state.form.coinSymbol,
      "visible": state.form.visible,
      "sort": state.form.sort,
      "fee": state.form.fee,
      "minVolume": state.form.minVolume,
      "coinScale": state.form.coinScale,
      "id":pk.value
    }).then(res => {

      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);


    }).catch(err => {

    });
  } else {
    useExchangeCoinApi().saveSpotSymbol({
      "symbol": state.form.symbol,
      "enable": state.form.enable,
      "coinSymbol": state.form.coinSymbol,
      "visible": state.form.visible,
      "sort": state.form.sort,
      "fee": state.form.fee,
      "minVolume": state.form.minVolume,
      "coinScale": state.form.coinScale,
      "id":0
    }).then(res => {


      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);



    }).catch(err => {

    });
  }


  // if (state.dialog.type === 'add') { }
};
const handleRemove: UploadProps['onRemove'] = (file, uploadFiles) => {
  console.log("文件handleRemove==1111==" + JSON.stringify(file));
}

const handlePreview: UploadProps['onPreview'] = (uploadFile) => {
  console.log("文件handlePreview=222===" + JSON.stringify(uploadFile));

}
const beforeRemove: UploadProps['beforeRemove'] = (uploadFile, uploadFiles) => {
  console.log("文件beforeRemove==333==" + JSON.stringify(uploadFile));
  return ElMessageBox.confirm(
      `Cancel the transfert of ${uploadFile.name} ?`
  ).then(
      () => true,
      () => false
  )
}
const handleExceed: UploadProps['onExceed'] = (files, uploadFiles) => {

}
const successFn: UploadProps['onSuccess'] = (files, uploadFiles) => {
  //文件上传成功=======>>>>>>>{"type":"ok","message":"http://test2023.code2028.xyz/upload/20230105/8d141f7c91cb3e5564843f87a19f327f.jpeg","data":[]}
  console.log("文件上传成功=======>>>>>>>" + files.data);
  state.ruleForm.logo = "http://39.98.54.68/" + files.data;
}


let myFiles = ref([])

//选择文件
let onchange = (file) => {
  //myFiles.value.push(file.raw)
  console.log('-------------' + myFiles.value)
}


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
