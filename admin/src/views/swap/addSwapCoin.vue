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
            <el-form-item label="合约名称" label-width="140px">
              <el-input v-model="state.form.name" placeholder="请输入合约名称" clearable></el-input>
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
            <el-form-item label="币种" label-width="140px" required>

              <el-input v-model="state.form.coinSymbol" placeholder="请输入币种" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="计价币种" label-width="140px" required>

              <el-input v-model="state.form.baseSymbol" placeholder="请输入计价币种" :readonly="true"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="合约面值" label-width="140px">

              <el-input v-model="state.form.shareNumber" placeholder="请输入合约面值" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="杠杆倍数类型" label-width="140px">
              <el-radio-group v-model="state.form.leverageType" class="ml-4">
                <el-radio :label="2" size="large">连续倍数</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最高杠杆倍数" label-width="140px">
              <el-input v-model="state.form.leverage" placeholder="请输入最高杠杆倍数" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="维持保证金率" label-width="140px">
              <el-input v-model="state.form.maintenanceMarginRate" placeholder="请输入维持保证金率"
                        clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!--
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="允许开多" label-width="140px">
              <el-radio-group v-model="state.form.enableOpenBuy" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>

            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="允许开空" label-width="140px">
              <el-radio-group v-model="state.form.enableOpenSell" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>


        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="市价开多" label-width="140px" required>
              <el-radio-group v-model="state.form.enableMarketBuy" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="市价开空" label-width="140px"  required>
              <el-radio-group v-model="state.form.enableMarketSell" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="计划委托" label-width="140px"  required>
              <el-radio-group v-model="state.form.enableTriggerEntrust" class="ml-4">
                <el-radio :label="1" size="large">启用</el-radio>
                <el-radio :label="0" size="large">禁止</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">

              <el-form-item label="可交易" label-width="140px"  required>
                <el-radio-group v-model="state.form.enableTriggerEntrust" class="ml-4">
                  <el-radio :label="1" size="large">启用</el-radio>
                  <el-radio :label="0" size="large">禁止</el-radio>
                </el-radio-group>
              </el-form-item>

          </el-col>
        </el-row>

        -->


        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="开仓手续费率" label-width="140px" required>
              <el-input v-model="state.form.openFee" placeholder="请输入开仓手续费率" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="平仓手续费率" label-width="140px">
              <el-input v-model="state.form.closeFee" placeholder="请输入平仓手续费率" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="资金费率结算周期(小时)" label-width="140px" required>
              <el-input v-model="state.form.intervalHour" placeholder="请输入资金费率结算周期(小时)"
                        clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="资金费率" label-width="140px">
              <el-input v-model="state.form.feePercent" placeholder="请输入资金费率" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最小张数" label-width="140px" required>
              <el-input v-model="state.form.minShare" placeholder="请输入最小张数" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="资金费率" label-width="140px">
              <el-input v-model="state.form.maxShare" placeholder="请输入最大张数" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="滑点类型" label-width="140px" required>
              <el-radio-group v-model="state.form.spreadType" class="ml-4">
                <el-radio :label="0" size="large">百分比</el-radio>
                <el-radio :label="1" size="large">固定值</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="滑点" label-width="140px">
              <el-input v-model="state.form.spread" placeholder="请输入滑点" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="基币小数精度" label-width="140px" required>
              <el-input v-model="state.form.baseCoinScale" placeholder="请输入基币小数精度" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="币种小数精度" label-width="140px">
              <el-input v-model="state.form.coinScale" placeholder="请输入币种小数精度" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>


        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="Taker费率" label-width="140px" required>
              <el-input v-model="state.form.takerFee" placeholder="请输入Taker费率" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="Maker费率" label-width="140px">
              <el-input v-model="state.form.makerFee" placeholder="请输入Maker费率" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="合约类型" label-width="140px" required>
              <el-radio-group v-model="state.form.spreadType" class="ml-4">
                <el-radio :label="0" size="large">USDT本位</el-radio>
                <!--                <el-radio :label="1" size="large">币本位</el-radio>-->
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="排序" label-width="140px">
              <el-input v-model="state.form.sort" placeholder="请输入排序" clearable></el-input>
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
    openFee: '',
    closeFee: '',
    shareNumber: '',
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


    state.dialog.title = '修改交易对';
    state.dialog.submitTxt = '修 改';
  } else {
    state.dialog.title = '新增交易对';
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
  if (state.form.leverage == "") {
    ElMessage.error('请输入杠杆倍数');
    return false;
  }
  if (state.form.coinSymbol == "") {
    ElMessage.error('请输入币种名称');
    return false;
  }

  if (state.form.maintenanceMarginRate == '') {
    ElMessage.error('请输入维持保证金率');
    return false;
  }
  if (state.form.openFee == '') {
    ElMessage.error('请输入开仓手续费率');
    return false;
  }
  if (state.form.shareNumber == '') {
    ElMessage.error('请输入合约面值');
    return false;
  }


  if (state.form.sort == '') {
    ElMessage.error('请输入排序');
    return false;
  }


  if (pk.value != null && pk.value > 0) {
    useSwapApi().updateSwapCoin({
      "symbol": state.form.symbol,
      "name": state.form.name,
      "coinSymbol": state.form.coinSymbol,
      "baseSymbol": state.form.baseSymbol,
      "sort": state.form.sort,
      "coinScale": state.form.coinScale,
      "baseCoinScale": state.form.baseCoinScale,
      "enable": state.form.enable,
      "visible": state.form.visible,
      "tiedType": state.form.tiedType,
      "enableBuy": state.form.enableBuy,
      "enableSell": state.form.enableSell,
      "amount": state.form.amount,
      "feePercent": state.form.feePercent,
      "winFeePercent": state.form.winFeePercent,
      "oods": state.form.oods,
      "openTimeGap": state.form.openTimeGap,
      "closeTimeGap": state.form.closeTimeGap,
      "id": pk.value,
      "leverage": state.form.leverage,
      "openFee": state.form.openFee,
      "closeFee": state.form.closeFee,
      "shareNumber": state.form.shareNumber

    }).then(res => {
      setTimeout(() => {
        closeDialog();
        emit('refresh');
      }, 500);
    }).catch(err => {

    });
  } else {
    useSwapApi().updateSwapCoin({
      "symbol": state.form.symbol,
      "name": state.form.name,
      "coinSymbol": state.form.coinSymbol,
      "baseSymbol": state.form.baseSymbol,
      "sort": state.form.sort,
      "coinScale": state.form.coinScale,
      "baseCoinScale": state.form.baseCoinScale,
      "enable": state.form.enable,
      "visible": state.form.visible,
      "tiedType": state.form.tiedType,
      "enableBuy": state.form.enableBuy,
      "enableSell": state.form.enableSell,
      "amount": state.form.amount,
      "feePercent": state.form.feePercent,
      "winFeePercent": state.form.winFeePercent,
      "oods": state.form.oods,
      "openTimeGap": state.form.openTimeGap,
      "closeTimeGap": state.form.closeTimeGap,

      "leverage": state.form.leverage,
      "openFee": state.form.openFee,
      "closeFee": state.form.closeFee,
      "shareNumber": state.form.shareNumber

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
