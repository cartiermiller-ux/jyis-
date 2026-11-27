<template>
  <view style="background: #000;padding-bottom: 80px;">
    <view class="status_bar" style="background: #000;height:10px;"></view>

    <u-navbar :title="$t('home.lockming')"  showback="true" :custom-back="back">
      <navigator url="/pages/lockming/order" slot="right" style="color: #2A64FB;">
        <image src="/static/icon_to_all.png" style="width: 25px; height: 25px;"></image>
      </navigator>
    </u-navbar>



    <view style="background: #000;"  v-if="current== 0">



      <view class="m-20" style="background: #000;" v-if="currentTab == 0">
        <view
            style="background:#242424;background-size:100% 100%;background-repeat: no-repeat;border-radius: 8px;">

          <view class="d-grid-columns-3 pt-24 mb-40 mx-0" style="height: 86px;padding: 15px;">

            <view class="text-left">
              <text class="d-block font-size-22 mt-8 text-black">
                <span style="color: #fff;font-weight: 700;font-size: 12px;opacity: 1;">{{lockAllMoney}}</span>
              </text>
              <text class="d-block font-size-22 mt-12 text-black">
                <span
                    style="color: #939393;font-weight:500;font-size: 12px;opacity: 1;">{{ $t("total_Investment") }}</span>
              </text>
              <text class="d-block font-size-22 mt-4 text-black">
                <span style="color: #939393;font-weight:500;font-size: 12px;opacity: 1;">(USDT)</span>
              </text>
            </view>

            <view class="text-center ">
              <text class="d-block font-size-22 mt-8 text-black">
                <span style="color: #fff;font-weight: 700;font-size: 12px;opacity: 1;">{{todyShouyi}}</span>
              </text>
              <text class="d-block font-size-22 mt-12 text-black">
                <span
                    style="color: #939393;font-weight:500;font-size: 12px;opacity: 1;">{{ $t("yesterday_Earnings") }}</span>
              </text>
              <text class="d-block font-size-22 mt-4 text-black">
                <span style="color: #939393;font-weight:500;font-size: 12px;opacity: 1;">(USDT)</span>
              </text>
            </view>

            <view class="text-right">
              <text class="d-block font-size-22 mt-8 text-black">
                <span style="color: #ffffff;font-weight: 700;font-size: 12px;opacity: 1;">{{allShouyi}}</span>
              </text>
              <text class="d-block font-size-22 mt-12 text-black">
                <span
                    style="color: #939393;font-weight:500;font-size: 12px;opacity: 1;">{{ $t("total_Earnings") }}</span>
              </text>
              <text class="d-block font-size-22 mt-4 text-black">
                <span style="color: #939393;font-weight:500;font-size: 12px;opacity: 1;">(USDT)</span>
              </text>
            </view>


          </view>


        </view>

      </view>


      <view style="background: #000;">
        <view class="m-30" style="background: #000;">
          <view class="p-30  border-radius-20 mb-20" style="background: #242424;" v-for="item in list">
            <view class="d-flex-between-center">
              <text class="font-size-32 font-weight-bold" style="color: #ffffff;">{{ item.title }}</text>
              <text class="font-size-22 px-20 connect_btn"
                    style="border-radius: 18rpx;color: #000;font-size: 12px;padding: 5px;background: #c5ff30;" @click="jump(item)">
                {{ i18n.lockedPositions }}
              </text>
            </view>
            <view class="d-grid-columns-3 mt-30">
              <view class="">
                <text class="d-block font-size-28 opacity-50" style="color: #ffffff;">
                  {{ i18n.minimumSingleTransaction }}
                </text>
                <text class="d-block font-size-28 mt-10 font-weight-bold" style="color: #ffffff;">
                  {{ parseFloat(item.minMoney) }}
                </text>
              </view>
              <view class="">
                <text class="d-block font-size-28 opacity-50" style="color: #ffffff;">{{ i18n.dailyYield }}</text>
                <text class="d-block font-size-28 mt-10 font-weight-bold">
                  <text v-if="item.intro" style="color: #ffffff;">{{ item.intro }}</text>
                  <text v-else style="color: #ffffff;">{{parseFloat(item.rate) }}%</text>
                </text>
              </view>
              <view class="">
                <text class="d-block font-size-28 opacity-50" style="color: #ffffff;">{{ i18n.lockUpPeriod }}</text>
                <text class="d-block font-size-28 mt-10 font-weight-bold" style="color: #ffffff;">
                  {{ item.day }}({{ i18n.day }})
                </text>
              </view>
            </view>
          </view>
        </view>
      </view>

    </view>

    <view style="background: #ffffff;"  v-if="current== 1">
      <view style="display: flex;height: 40px;background: #ffffff;">
        <view style="display: flex;flex-direction: column;flex: 1;margin: 10px;">
<!--          <text style="color: #000000;font-weight: 700;font-size: 20px;">{{ $t("earn") }}</text>-->
          <!--          <text style="color: #939393;font-size: 13px;margin-top: 5px;font-weight: 500">{{ $t("earn1") }}</text>-->
          <!--          <text style="color: #939393;font-size: 13px;margin-top: 5px;font-weight: 500">{{ $t("earn2") }}</text>-->
        </view>
        <view style="width: 110px;display: flex;justify-content: right;align-items: flex-start">
          <image src="/static/4e/o2.png" style="width: 39px;height: 38px;margin-top: 0px;margin-right: 5px;"  @click="$utils.jump('/pages/ieo/order')"></image>
        </view>


      </view>
      <view class="m-30">
        <view class="p-30 box-shadow border-radius-20 mb-20 bg-black text-white"
              v-for="item in ieoList">
          <view>
            <text class="d-block font-size-30" style="color: #000000;">{{item.projectName}}</text>
            <view class="d-flex-between-center mt-20">
              <view class="d-flex align-items-baseline">
                <text class="opacity-50 font-size-24"  style="color: #000000;">{{$t("ieo.lockPeriod")}}:</text>
                <text class="font-weight-bold font-weight-bold ml-12"  style="color: #000000;">{{item.day + i18n.day}}</text>
              </view>

              <text class="tag tag-success" v-if="item.timeStatus === 2"
                    style="background:transparent;border-radius: 12px;width: auto;text-align: center;color: #25A750;font-weight: 500;">&nbsp;{{$t("ieo.ing")}}&nbsp;</text>

              <text class="tag tag-error" v-else-if="item.timeStatus === 3"   style="background: #ca3f64;border-radius: 12px;width: 50px;text-align: center;">{{$t("ieo.done")}}</text>
            </view>
            <view class="d-grid-columns-2 mt-20">
              <view class="d-flex align-items-baseline">
                <text class="opacity-50 font-size-24"  style="color: #000000;">{{$t("ieo.subscribed")}}({{item.coin}}):</text>
                <text class="font-weight-bold font-weight-bold ml-12"  style="color: #000000;">{{parseFloat(item.alreadySoldCnt)}}</text>
              </view>
              <view class="d-flex align-items-baseline">
                <text class="opacity-50 font-size-24"  style="color: #000000;">{{$t("ieo.total")}}({{item.coin}}):</text>
                <text class="font-weight-bold font-weight-bold ml-12"  style="color: #000000;">{{parseFloat(item.allCount)}}</text>
              </view>
            </view>
            <view class="d-grid align-items-baseline" style="grid-template-columns:2fr 1fr">


              <!--          <u-line-progress   :show-percent="true" :percent="Number(item.percentage2)" class="mt-20" v-if="item.surplus2 > 0"-->
              <!--                             active-color="#25A750"></u-line-progress>-->
              <!--					<u-line-progress   :percent="0" class="mt-20" v-else></u-line-progress>-->


              <el-progress :percentage="Number(item.percentage2)"  class="mt-20" text-color="#000000"  color="#25A750"></el-progress>


              <view class="d-flex align-items-baseline justify-content-end">
                <text class="opacity-50 font-size-24"  style="color: #000000;">{{$t("ieo.remaining")}}:</text>
                <text class="font-weight-bold font-weight-bold ml-12"  style="color: #000000;">{{parseFloat(item.surplus2)}}</text>
              </view>
            </view>

            <view style="width: 100%;height:35px;">
              <view class="font-size-22 px-20 connect_btn"  v-if="item.timeStatus === 2"
                    style="border-radius: 18rpx;color: #ffffff;font-size: 12px;background: #3348F6;text-align: center;height:35px;line-height: 35px;font-weight: 600;"
                    @click="$utils.jump('/pages/ieo/subscribe?project_id=' + item.id)">
                {{ $t("ieo.applySubscription") }}
              </view>

            </view>
          </view>

      </view>
    </view>


  </view>


  </view>
</template>

<script>
import IEO from "../ieo/ieo.vue";

import Image from "../component/image/image.vue";
import Ieo from "../ieo/ieo.vue";

export default {
  data() {
    return {
      lockAllMoney:0.00,
      allShouyi: 0.00,
      todyShouyi: 0.00,
      ieoList:[],
      nav() {
        return [{
          name: this.$t("home.lockming")
        }
        ]
      },
      isios: false,
      list: [],
      allUsdt: 0,
      earn_walletUSDT: 0,
      legal_walletUSDT: 0,
      currentTab: 0,
      // 0:change,1:lever,2:legal,3:micro
      current: 0,
      convert: 0,
      showList: [],
      originalList: {},
      currentAssetsType: {},
      showNav: true,
      change_walletUSDT: 0,
      lever_walletUSDT: 0,
      micro_walletUSDT: 0,
      financialBalance: 0,

      mx: 13
    };
  },
  components: {
    Ieo,
    Image
  },
  onLoad() {
    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("nav")[4]
    });


    const lang = uni.getStorageSync('lang') || 'en';

    if (lang == "zh") {
      this.mx = 28;
    } else {
      this.mx = 14;
    }
    this.getLockmingProductList();


  },
  mounted() {
    const lang = uni.getStorageSync('lang') || 'en';

    if (lang == "zh") {
      this.mx = 28;
    } else {
      this.mx = 14;
    }
  },
  onShow() {
    this.isios = this.isiOSFn();
    let token = uni.getStorageSync("token");
    if (token == null || token.length < 10) {
      uni.redirectTo({
        url: '/pages/common/login'
      })
    } else {
      const i18n = this.$t("fund")
      this.nav = [{
        name: this.$t("home.lockming")
      }, {
        name: this.$t("home.ieo")
      },
        // {
        // 	name: i18n.fiat
        // }, {
        // 	name: i18n.second
        // }

      ]
      this.showNav = false
      setTimeout(() => {
        this.showNav = true
      }, 100)

      //this.$utils.setTabbar(this)
      //uni.showTabBar()
      //this.getWalletList();
      const lang = uni.getStorageSync('lang') || 'en';

      if (lang === "zh") {
        this.mx = 28;
      } else {
        this.mx = 14;
      }

      //
      let token = uni.getStorageSync("token");
      if (token && token.length > 10) {

      }
    }
    this.getBigData();
    this.getIEOProject();
  },
  methods: {
    back() {
      uni.switchTab({
        url: '/pages/index/index'
      })
    },
    getBigData() {
      let that = this;
      that.$https.initDataToken({
        url: 'uc/v2024/lockMining/bigData',
        type: 'GET'
      }, (res, msg) => {
        let data = res.data;
        data= data.data;
        console.log("bigdata==>"+JSON.stringify(data));
        that.orderCnt = data.orderCnt;
        that.lock_shouyi= data.lock_shouyi;
        that.lockAllMoney=data.lockAllMoney;
        that.allShouyi=data.allInterest;
        that.todyShouyi=data.todyShouyi;
        if (that.todyShouyi==null){
          that.todyShouyi=0;
        }
        if(that.todyShouyi >= that.allShouyi){
          that.allShouyi = that.todyShouyi;
        }




      })
    },
    homeFn() {
      console.log("返回首页....");
      uni.switchTab({
        url: '/pages/index/index'
      })
    },
    getIEOProject(){
      const data = {pageNo:1,pageSize:100,step:1};
      this.$https.initData({
        url: 'uc/ieo/page-query',
        data,
        type: 'GET'
      }, (res, msg) => {


        const ieoList = res.data;
        console.log("IEO==>"+JSON.stringify(res.data));

        if(ieoList.length){
          this.ieoList = ieoList;
          //this.page++
        }else{
          this.canGet = false
        }
      })
    },

    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>" + userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
    },
    jump(item) {
      uni.navigateTo({
        url: '/pages/lockming/buy?id=' + item.id
      })
    },
    getLockmingProductList() {
      let that = this;
      that.$https.initData({
        url: 'uc/v2024/lockMining/page-query?pageNo=1&pageSize=20&tranType=1',
        type: 'GET'
      }, (res, msg) => {

        console.log("getLockmingProductList======>" + JSON.stringify(res.data));
        that.list = res.data;
      })
    },

    changeNav(val) {
      this.current = val;
      if (val==1){
        this.getIEOProject();
      }
    },
    // tabs通知swiper切换
    tabsChange(index) {
      this.current = index
      this.setShowList()
    },
    getWalletList() {

      let data = {lang: uni.getStorageSync("lang") || "en"};
      this.$https.initDataToken({
        url: 'uc/v2/asset/bigData',
        type: 'GET',
        data
      }, (res, msg) => {

        let result = res.data;
        let data = result.data;

        this.change_walletUSDT = data.spotBalance;
        this.lever_walletUSDT = data.swapBalance;
        this.micro_walletUSDT = 0;

        this.financialBalance = data.financialBalance;

        //let allUsdt=Number(res.allUsdt).toFixed(2);
        //this.allUsdt = allUsdt;


        this.change_walletUSDT = Number(this.change_walletUSDT).toFixed(2);
        this.lever_walletUSDT = Number(this.lever_walletUSDT).toFixed(2);
        this.legal_walletUSDT = Number(this.legal_walletUSDT).toFixed(2);


        this.micro_walletUSDT = Number(this.micro_walletUSDT).toFixed(2);

        this.financialBalance = Number(this.financialBalance).toFixed(2);


        //this.setShowList()
      })
    },
    setShowList() {
      switch (this.current) {
        case 0:
          this.showList = this.originalList.change_wallet.balance;
          this.currentAssetsType = this.$store.state.assetsType[1];
          break;
        case 1:
          this.showList = this.originalList.lever_wallet.balance;
          this.currentAssetsType = this.$store.state.assetsType[2];
          break;
        case 2:
          this.showList = this.originalList.legal_wallet.balance;
          this.currentAssetsType = this.$store.state.assetsType[0];
          break;
        case 3:
          this.showList = this.originalList.micro_wallet.balance;
          this.currentAssetsType = this.$store.state.assetsType[3];
          break;
      }
    }
  },
  computed: {
    i18n() {
      return this.$t("lockming")
    },
    subNav() {
      const i18n = this.$t("fund")
      return [{
        name: i18n.receive,
        icon: require('static/bib/icon_charge.png'),

        url: '/pages/fund/select?url=receive'
      }, {
        name: i18n.withdraw,
        icon: require('static/image/icon/icon_mention.png'),
        url: '/pages/fund/withdraw'
      },
        {
          name: i18n.transfer,
          icon: require('static/image/icon/icon_overturn.png'),
          url: '/pages/fund/transfer2'
        },

      ]
    }
  }
}
</script>

<style lang="scss" scoped>
page,
body,
html {
  background: #000;
}

.nav {
  background: url(../../static/image/icon/nav-shadow.png), #ff0000;
  background-size: auto 100%;
  background-position: 606 rpx;
}

.dealer {
  position: absolute;
  top: 26 rpx;
  right: 0;
  color: #c5ff30;
  border-radius: 31 rpx 0 0 31 rpx;
  background-image: linear-gradient(to right, #ffffff, #ffffff, #ffffff);
  padding: 14 rpx 44 rpx;
  display: flex;
  align-items: center;
}

.activeTab {
  color: #000000;
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  font-weight: 700;


}

.normalTab {
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #939393;
  font-weight: 700;
}

menuBg {
  background: url('http://h5.ymkuzhan.com/image_asset_top_bg_219.png');
  background-size: contain;
  background-position: center 30vh;
  background-repeat: no-repeat;
  background-attachment: fixed;
}

.connect_btn {
  background: #ffffff;
  border-radius: 16px;

}

</style>
