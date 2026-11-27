<template>
  <div class="system-dic-container layout-padding">

      <el-form ref="roleDialogFormRef" :model="state.ruleForm" size="default" label-width="90px">

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="平台币" label-width="100px" required>
              <el-select v-model="state.ruleForm.symbol" placeholder="请选择" size="default"  @change="getPriceFn"
                         style="width: 100%;">
                <el-option
                    v-for="item in coinList"
                    :key="item.name"
                    :label="item.name"
                    :value="item.name"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="当前价格" label-width="100px" required>
              <el-input v-model="state.ruleForm.price" placeholder="请稍后.." readonly></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最低价格" label-width="100px" required>

              <el-input v-model="state.ruleForm.minPrice" placeholder="请输入最低价格" clearable></el-input>
            </el-form-item>
          </el-col>

          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="最高价格" label-width="100px" required>

              <el-input v-model="state.ruleForm.maxPrice" placeholder="请输入最高价格" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="35">
          <el-col :xs="12" :sm="12" :md="12" :lg="12" :xl="12" class="mb20">
            <el-form-item label="上升/下降" label-width="100px" required>
              <el-select v-model="state.ruleForm.operation" placeholder="请选择" size="default" style="width: 100%;">
                <el-option
                    v-for="item in operationList"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                />
              </el-select>
            </el-form-item>
          </el-col>

        </el-row>
        <el-form-item label="提示"  v-if="false">
           <label style="color: red">必须是纽约时间</label>
        </el-form-item>
        <el-form-item label="开始时间" required>
          <el-col :span="11">
            <el-date-picker type="date" placeholder="选择日期" v-model="state.ruleForm.fromDate" style="width: 100%;" ></el-date-picker>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="11">
            <el-time-picker placeholder="选择时间" v-model="state.ruleForm.fromTime" style="width: 100%;" format="HH:mm"></el-time-picker>
          </el-col>
        </el-form-item>

        <el-form-item label="结束时间" required>
          <el-col :span="11">
            <el-date-picker type="date" placeholder="选择日期" v-model="state.ruleForm.toDate" style="width: 100%;" ></el-date-picker>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="11">
            <el-time-picker placeholder="选择时间" v-model="state.ruleForm.toTime" style="width: 100%;" format="HH:mm"></el-time-picker>
          </el-col>
        </el-form-item>








				<span class="dialog-footer"  style="display: flex;justify-content: right;align-items: flex-end;margin-top: 10px;">
					<el-button @click="onCancel" size="default">取 消</el-button>
					<el-button type="primary" @click="onSubmit" size="default">提交</el-button>
				</span>











      </el-form>


  </div>
</template>

<script setup lang="ts" name="kline_control_index">
import {onMounted, reactive, ref} from 'vue';
import {ElMessage, ElMessageBox, UploadProps} from 'element-plus'

import { useKlineControlApi } from '/@/api/kline_control';
import {useHomeApi} from "/@/api/home";
let  roleList=reactive<NewsCateType>({id:0,name:"请选择"});
const uploadURL=ref(import.meta.env.VITE_API_URL+"admin/common/upload/local/image");
const roleId=ref();
const statusId=ref();
let  pk=ref(0);
const operationList=[{id:1,name:"拉高"},{id:-1,name:"拉低"}];

const coinList=[{id:"0",name:"HC"},{id:"1",name:"RUSK"},{id:"2",name:"BTC"},{id:"3",name:"ETH"},{id:"4",name:"LTC"},{id:"5",name:"TRX"},{id:"6",name:"BNB"},{id:"7",name:"UNI"},{id:"8",name:"ORDI"},{id:"9",name:"FIL"},{id:"10",name:"TRUMP"},{id:"11",name:"USDCAD"},{id:"12",name:"AUDJPY"},{id:"13",name:"EURCHF"},{id:"14",name:"EURAUD"},{id:"15",name:"GOLD"},{id:"16",name:"USOIL"}];

const publishTypeList=[{id:"0",name:"三方币"},{id:"1",name:"自开代币"}];
const productRecommendList=[{id:0,name:"启用"},{id:1,name:"热门"}];
const tranStatusList=[{id:1,name:"启用"},{id:0,name:"禁用"}];//id 值"0" 必须使用引号 不然会出错
const strategicPlanList=[{id:"1",name:"策略玩法1"}];
const getPriceFn = () => {
  let symbo=state.ruleForm.symbol;
  symbo=symbo.toLowerCase();
  useKlineControlApi().getPrice(symbo).then(res => {
      let data = res.data;
      console.log("当前币价=="+JSON.stringify(data));
      let close = data.close;
    state.ruleForm.price= close;

  }).catch(err => {})
}

// 定义子组件向父组件传值/事件
const emit = defineEmits(['refresh']);
import { useRouter } from "vue-router";
import {fa} from "element-plus/es/locale";

// 定义变量内容
const roleDialogFormRef = ref();
const state = reactive({
  ruleForm: {
    fromDate:'',
    fromTime:'',
    toDate:'',
    toTime:'',
    operation:1,
    price:'',
    coin:'',
    fromYear: '',
    fromMonth: '',
    fromDay: '',
    fromH: '',
    fromMinute: '',
    toYear: '',
    toMonth: '',
    toDay: '',
    toH: '',
    toMinute: '',
    minPrice: '',
    maxPrice: '',
    symbol: '',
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

// 关闭弹窗
const closeDialog = () => {
  state.dialog.isShowDialog = false;
};
// 取消
const onCancel = () => {
  closeDialog();
};
const getDateStr=(date:Date) =>{
  var year = date.getFullYear();
  var month = ('0' + (date.getMonth() + 1)).slice(-2);
  var day = ('0' + date.getDate()).slice(-2);
  return year + '-' + month + '-' + day;
}
const getTimeStr = (date:Date) =>{
  var hours = ('0' + date.getHours()).slice(-2);
  var minutes = ('0' + date.getMinutes()).slice(-2);
  var seconds = ('0' + date.getSeconds()).slice(-2);

  return hours + ':' + minutes + ':' + seconds;
}
// 提交
const onSubmit = () => {
  if (!state.ruleForm.symbol){
    ElMessage.error('请选择平台币');
    return false;
  }
  if (state.ruleForm.fromDate==""){
    ElMessage.error('请选择开始日期');
    return false;
  }
  if (state.ruleForm.fromTime==""){
    ElMessage.error('请选择开始时间');
    return false;
  }
  //
  if (state.ruleForm.toDate==""){
    ElMessage.error('请选择结束日期');
    return false;
  }
  if (state.ruleForm.toTime==""){
    ElMessage.error('请选择结束时间');
    return false;
  }





  if (state.ruleForm.minPrice==""){
    ElMessage.error('请输入最低价格');
    return false;
  }
  if (state.ruleForm.maxPrice==""){
    ElMessage.error('请输入最高价格');
    return false;
  }


  let fromDateStr= getDateStr(state.ruleForm.fromDate);
  console.log("fromDateStr==>"+fromDateStr);

  let fromTimeStr= getTimeStr(state.ruleForm.fromTime);
  console.log("fromTimeStr==>"+fromTimeStr);
  //

  let toDateStr= getDateStr(state.ruleForm.toDate);
  console.log("toDateStr==>"+toDateStr);

  let toTimeStr= getTimeStr(state.ruleForm.toTime);
  console.log("toTimeStr==>"+toTimeStr);


  let operation= state.ruleForm.operation;
  if (operation >0){
    useKlineControlApi().saveKline({
      "fromDate": fromDateStr,
      "fromTime": fromTimeStr,
      "toDate": toDateStr,
      "toTime": toTimeStr,

      "minPrice": state.ruleForm.minPrice,
      "maxPrice": state.ruleForm.maxPrice,
      "symbol": state.ruleForm.symbol,
      "id":pk.value

    }).then(res => {
      ElMessage.success("操作成功");
      const router = useRouter();
      setTimeout(() => {
        router.push({ path: "/kline_control/klineControlPage" });
      }, 1000);
    }).catch(err => {

    });
  }else {
    useKlineControlApi().saveDownKline({
      "fromDate": fromDateStr,
      "fromTime": fromTimeStr,
      "toDate": toDateStr,
      "toTime": toTimeStr,

      "minPrice": state.ruleForm.minPrice,
      "maxPrice": state.ruleForm.maxPrice,
      "symbol": state.ruleForm.symbol,

    }).then(res => {
      setTimeout(() => {
        const router = useRouter();
        setTimeout(() => {
          router.push({ path: "/kline_control/klineControlPage" });
        }, 1000);
      }, 500);
    }).catch(err => {

    });
  }


  // if (state.dialog.type === 'add') { }
};





let myFiles = ref([])

//选择文件
let onchange = (file) => {
  //myFiles.value.push(file.raw)
  console.log('-------------' + myFiles.value)
}


// 暴露变量
defineExpose({

});
// 页面加载时
onMounted(() => {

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
