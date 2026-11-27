<template>
  <view>
    <u-navbar :title="i18n.entrust" :customBack="backTo" showback="true"></u-navbar>
    <view class="p-30">

      <div
          v-if="lang == 'zh' "
          style="display: flex;width:160px;margin: 0px;padding-bottom: 8px;justify-content: space-around;background: #000;">
        <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000;"
             @click="changeTab(0)">
          <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ $t('transaction.currentEntrust') }}</span>
        </div>
        <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000;"
             @click="changeTab(1)">
          <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('transaction.historyEntrust') }}</span>
        </div>


      </div>

      <div  v-else
            style="display: flex;width:80%;margin: 0px;padding-bottom: 8px;justify-content: space-around;background: #000;">
        <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000;"
             @click="changeTab(0)">
          <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ $t('transaction.currentEntrust') }}</span>
        </div>
        <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000;"
             @click="changeTab(1)">
          <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('transaction.historyEntrust') }}</span>
        </div>


      </div>

      <view class="mt-30">
        <view class="p-20 box-shadow border-radius-20 mb-20 bg-black text-white" v-for="item in list">
          <view class="d-flex-between-center py-10 ">
            <text class="opacity-50" style="color: #fff;">{{ i18n.tradingPair }}</text>
            <text class="font-weight-bold" style="color: #fff;">
              {{ item.coinSymbol }}/USDT
            </text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{ i18n.direction }}</text>
            <text class="font-weight-bold" :class="item.direction ===0 ? 'text-success' : 'text-error'">
              {{ item.direction === 0 ? i18n.buy : i18n.sell }}
            </text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{ i18n.price }}</text>

            <text class="font-weight-bold  opacity-90" style="color: #fff;"  v-if="item.price<=0">{{ i18n.marketPrice }}</text>
            <text class="font-weight-bold  opacity-90" style="color: #fff;"  v-else>{{ Number(item.price).toFixed(4) }}</text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{ i18n.number }}</text>
            <text class="font-weight-bold  opacity-90" style="color: #fff;">{{ Number(item.amount) }}</text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{ i18n.entrustTime }}</text>
            <text class="font-weight-bold  opacity-90" style="color: #fff;">{{ item.dayStr }}&nbsp;{{ item.timeStr }}</text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{ i18n.status }}</text>
            <text class="font-weight-bold  font-weight-bold" v-if="item.status == '0' ">{{$t('transaction.doing')}}</text>
            <text class="font-weight-bold  font-weight-bold" v-else>{{ i18n.complete }}</text>
          </view>
        </view>
      </view>
      <default-page v-if="!list.length"></default-page>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      lang:uni.getStorageSync("lang"),
      currentTab:0,
      page: 1,
      canGet: true,
      originalList: [],
      list: [],
      limit: 10,
      type: 0, // 0全部，1买入，2卖出,
      showNav: true,
      symbol: "", //1需要navigateback，0，需要redirect
    };
  },
  onLoad(options) {
    this.symbol = options.symbol || "BTC";
  },
  onShow() {
    this.page = 1
    this.canGet = true
    this.originalList = []
    this.list = []

    this.showNav = false
    setTimeout(() => {
      this.showNav = true
    }, 100)

    this.spotTrustList()
  },
  methods: {
    spotTrustList() {
      const {page, limit} = this
      //getAllCoinTradeList: (object) => vm.$u.post("/transaction_complete",object),
      //this.$u.api.market.getAllCoinTradeList({page,limit}).then(res=>{
      let data = {page: page, limit: limit};
      this.$https.initDataToken({
        url: 'tx/spot/spotTrustList?symbol='+this.symbol,
        type: 'GET',
        data
      }, (res, msg) => {
            let data= res.data.content;
            console.log("当前委托==>"+JSON.stringify(data));

            this.list = data || [];
            for (let po of this.list) {
              let time = po.time;

              const date = new Date(time);
              let year = date.getFullYear();
              if (year == "2024") {
                year = "24";
              }

              const month = String(date.getMonth() + 1).padStart(2, '0');
              const day = String(date.getDate()).padStart(2, '0');
              const hours = String(date.getHours()).padStart(2, '0');
              const minutes = String(date.getMinutes()).padStart(2, '0');
              const seconds = String(date.getSeconds()).padStart(2, '0');
              po.dayStr = year + '-' + month + '-' + day;
              po.timeStr = hours + ":" + minutes + ":" + seconds;
            }

      })
    },

    spotHistoryTrustList() {
      const {page, limit} = this
      //getAllCoinTradeList: (object) => vm.$u.post("/transaction_complete",object),
      //this.$u.api.market.getAllCoinTradeList({page,limit}).then(res=>{
      let data = {page: page, limit: limit};
      this.$https.initDataToken({
        url: 'tx/spot/spotHistoryTrustList?symbol='+this.symbol,
        type: 'GET',
        data
      }, (res, msg) => {
        let data= res.data.data;
        console.log("当前委托==>"+JSON.stringify(data));

        this.list = data || [];
        for (let po of this.list) {
          let time = po.time;

          const date = new Date(time);
          let year = date.getFullYear();
          if (year == "2024") {
            year = "24";
          }

          const month = String(date.getMonth() + 1).padStart(2, '0');
          const day = String(date.getDate()).padStart(2, '0');
          const hours = String(date.getHours()).padStart(2, '0');
          const minutes = String(date.getMinutes()).padStart(2, '0');
          const seconds = String(date.getSeconds()).padStart(2, '0');
          po.dayStr = year + '-' + month + '-' + day;
          po.timeStr = hours + ":" + minutes + ":" + seconds;
        }

      })
    },


    filterList() {
      const {type} = this
      if (type === 0) {
        this.list = this.originalList
      } else {
        this.list = this.originalList.filter(item => item.way === type)
      }
    },
    changeTab(val) {
      this.currentTab = val
      if (val==0){
        this.spotTrustList();
      }else{
        this.spotHistoryTrustList();
      }
    },
    backTo() {
      uni.navigateTo({
          url: '/pages/spot'
        })
    }


  },
  onReachBottom() {
    this.getCoinTradeList()
  },
  computed: {
    i18n() {
      return this.$t("transaction")
    },
    nav() {
      const i18n = this.$t("transaction")
      return [{
        name: i18n.currentEntrust
      }, {
        name: i18n.historyEntrust
      }]
    }
  }

}
</script>

<style lang="scss">
page {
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
  color: #939393;
  font-weight: 600;
}
.tag-success {
  background: #25A750;
}

.tag-error {
  background: #ca3f64;
}
</style>
