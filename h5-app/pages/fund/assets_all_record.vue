<template>
  <view class="pb-50">
    <u-navbar :title="i18n.financialRecords" showback="true"></u-navbar>

    <!-- 顶部导航栏 -->
    <div style="display: flex;width:80%;margin: 12px;padding-bottom: 8px;justify-content: space-around">
      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
           @click="changeTab(0)">
        <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ $t('assets.funding') }}</span>
      </div>

      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 5px;"
           @click="changeTab(1)">
        <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('assets.spot') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 5px;"
           @click="changeTab(2)">
        <span :class="currentTab==2 ?'activeTab':'normalTab' ">{{ $t('assets.futures') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 5px;"
           @click="changeTab(3)">
        <span :class="currentTab==3 ?'activeTab':'normalTab' ">{{ $t('assets.options') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 5px;"
           @click="changeTab(4)">
        <span :class="currentTab==4 ?'activeTab':'normalTab' ">{{ $t('assets.earn') }}</span>
      </div>
    </div>


    <view class="m-30">
      <view class="mt-30">
        <block v-if="list.length">
          <view class=" box-shadow mb-30 text-white"
                v-for="item in list">

            <view class="p-30 border-radius-20" style="background: #242424;">
              <view class="d-flex-between-center py-10">
                <text class="opacity-50" style="color: #ffffff;">{{$t("beforeBalance")}}</text>

                <text class="font-weight-bold font-size-32" style="color: #ffffff;" v-if="item.coin == 'USDT' ">{{Number(item.beforeBalance).toFixed(6) + " " +item.coin}}</text>

                <text class="font-weight-bold font-size-32" style="color: #ffffff;" v-else>{{Number(item.beforeBalance).toFixed(6) + " " +item.coin}}</text>


              </view>
              <view class="d-flex-between-center py-10">
                <text class="opacity-50" style="color: #ffffff;">{{$t("afterBalance")}}</text>
                <text class="font-weight-bold font-size-32" style="color: #ffffff;"
                >{{Number(item.afterBalance).toFixed(6) + " " +item.coin}}</text>
              </view>

              <view class="d-flex-between-center py-10">
                <text class="opacity-50" style="color: #ffffff;">{{i18n.number}}</text>
                <view class="font-weight-bold font-size-32" style="color: #ffffff;"
                      :style="{color:$utils.getColor(item.changeVal )}">
                  <text v-if="item.changeVal > 0">+{{Number(item.changeVal).toFixed(6) + " " +item.coin}}</text>
                  <text v-else>{{Number(item.changeVal).toFixed(6) + " " +item.coin}}</text>

                </view>
              </view>



              <view class="d-flex-between-center py-10">
                <text class="opacity-50"  style="color: #ffffff;">{{i18n.time}}</text>
                <text class="font-weight-bold"  style="color: #ffffff;">{{item.createTime}}</text>
              </view>

              <view class="py-10 font-size-30" style="color: #ffffff;" v-if="lang == 'zh' ">
                {{$t(item.memo)}}
              </view>
              <view class="py-10 font-size-30" style="color: #fff;" v-else>
                {{$t(item.enMemo)}}
              </view>

            </view>
          </view>

        </block>
        <view>
          <image src="/static/image/svg/empty.png" v-if="list.length == 0" class="mx-auto d-block my-130"
                 style="width: 115rpx;height: 126rpx;margin-top: 200px;"></image>
          <text  v-if="list.length == 0"  class="text-center font-size-22 py-10 d-block" style="color: #939393;">{{$t("common.hasNoData")}}</text>
        </view>
      </view>
    </view>

  </view>
</template>

<script>
export default {
  data() {
    return {
      lang:uni.getStorageSync("lang")||"en",
      currentTab:0,
      currency:0,
      type_id:0,//默认是资金账户
      type_name:'',
      balance:{},
      pageNo:1,
      list:[],
      pageSize:10,
      canGet:true,
      assetsType:{}
    };
  },
  onLoad(e) {

    if(e!=null){
      let currentTab=e.currentTab;
      if(currentTab!=null){
        this.currentTab=e.currentTab;
        this.type_id=e.currentTab;
      }
    }

    this.getLegalLog();
  },
  onShow() {
    // 获取特定币种特定方式的帐变记录
    //this.getLegalLog()
  },
  methods:{
    changeTab(val) {
      this.type_id=val;
      this.currentTab = val;
      this.list=[];
      this.getLegalLog();
    },
    getLegalLog(){

      const {currency,type_id:type,pageNo,pageSize} = this
      let lang=uni.getStorageSync('lang')||'en';
      let data={currency:currency,type:type,page:pageNo,pageSize:pageSize};
      let catid= this.currentTab+1;
      this.$https.initDataToken({
        url: 'uc/walletLog/page?catid='+catid,
        type: 'POST',
        data
      }, (res, msg) => {
        let data = res.data;
        data= data.data;
        console.log(JSON.stringify(data));
        let records = data.records;
        for (let item of records){
          let businessType= item.businessType;
          if (businessType=="SWAP_OPEN_FEE"){
            if (item.changeVal>0) {
              item.changeVal = 0 - item.changeVal;
            }
          }
        }



        this.list= records;

      })
    }
  },
  computed:{
    i18n(){
      return this.$t("fund")
    }
  },
  onReachBottom() {
    this.getLegalLog()
  }
}
</script>

<style lang="scss">
page{
  background: #000000;
}
.activeTab {
  color: #ffffff;
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  font-weight: 600;

}

.normalTab {
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #909090;
  font-weight: 500;
}
</style>
