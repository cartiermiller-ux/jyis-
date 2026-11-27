<template>
  <view class="pb-50">
    <u-navbar :title="$t('fund.record2')" showback="true"></u-navbar>



    <view class="m-30">
      <view class="mt-30">
        <block v-if="list.length">
          <view class=" box-shadow mb-30 bg-black text-white"
                v-for="item in list">

            <view class="p-30 border-radius-20" style="background: #f7f7f7;">
              <view class="d-flex-between-center py-10">
                <text class="opacity-50" style="color: #000000;">{{$t("beforeBalance")}}</text>

                <text class="font-weight-bold font-size-32" style="color: #000000;" v-if="item.coin == 'USDT' ">{{Number(item.beforeBalance).toFixed(6) + " " +item.coin}}</text>

                <text class="font-weight-bold font-size-32" style="color: #000000;" v-else>{{Number(item.beforeBalance).toFixed(6) + " " +item.coin}}</text>


              </view>
              <view class="d-flex-between-center py-10">
                <text class="opacity-50" style="color: #000000;">{{$t("afterBalance")}}</text>
                <text class="font-weight-bold font-size-32" style="color: #000000;"
                >{{Number(item.afterBalance).toFixed(6) + " " +item.coin}}</text>
              </view>

              <view class="d-flex-between-center py-10">
                <text class="opacity-50" style="color: #000000;">{{i18n.number}}</text>
                <view class="font-weight-bold font-size-32" style="color: #000000;"
                      :style="{color:$utils.getColor(item.changeVal )}">
                  <text v-if="item.changeVal > 0">+{{Number(item.changeVal).toFixed(6) + " " +item.coin}}</text>
                  <text v-else>{{Number(item.changeVal).toFixed(6) + " " +item.coin}}</text>

                </view>
              </view>



              <view class="d-flex-between-center py-10">
                <text class="opacity-50"  style="color: #000000;">{{i18n.time}}</text>
                <text class="font-weight-bold"  style="color: #000000;">{{item.createTime}}</text>
              </view>
              <view class="py-10 font-size-30" style="color: #000000;" v-if="lang == 'zh' ">
                {{$t(item.memo)}}
              </view>
              <view class="py-10 font-size-30" style="color: #000000;" v-else>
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
        url: 'uc/convert/orders',
        type: 'POST',
        data
      }, (res, msg) => {
        let data = res.data;
        data= data.data;
        console.log(JSON.stringify(data));
        let records = data.records;
        for (let item of records){
          let businessType= item.businessType;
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
  color: #000000;
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  font-weight: 600;

}

.normalTab {
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #939393;
  font-weight: 600;
}
</style>
