<template>
  <view style="background: #000000;">



    <view class="m-20" style="background: #000000;">
      <view
          style="background:#000000;background-size:100% 100%;background-repeat: no-repeat;border-radius: 10px;">
        <view class="d-flex align-items-center" style="padding: 10px;margin-left: 10px;">
          <text class="d-block font-size-24 mr-10" style="color: #ffffff;margin-top: -6px;flex: 1;">{{ i18n.convert }}</text>



        </view>
        <view style="margin-top:-5px;margin-left: 20px;">
          <view class="d-flex align-items-baseline">
            <text class="font-size-40 mr-20 font-weight-bold" style="color: #ffffff;">{{convert}}</text>
            <text class="font-size-22" style="color: #ffffff">USDT</text>
          </view>
        </view>
        <view class="d-block font-size-22 mt-8" style="color: #ffffff;margin-left: 20px;display: flex;">
          <view style="color: #fff;line-height: 20px;">{{$t("today_pnl")}}</view>
          <view style="color:#fff;line-height: 20px;margin-left: 3px;">0.0</view>
        </view>
        <view class="d-grid-columns-5 pt-38 mb-40 mx-0" style="height: 86px;">
          <view class="text-center " v-for="(item,index) in subNav" @click="$utils.jump(item.url)">
            <image :src="item.icon"
                   style="width:40px;height: 40px;margin-top: -5px;background: #242424;padding: 10px;border-radius:20px;"></image>


            <text class="d-block font-size-22 mt-12 text-black">
              <span style="color: #ffffff;font-weight: 700;font-size: 12px;opacity: 1;">{{ item.name }}</span>
            </text>
          </view>
        </view>




      </view>
    </view>


    <view style="background: #000000;border-top: 1px solid #242424;">

      <view class="mt-30">

        <view  v-for="item in showList">
          <view class="p-30 mb-10 text-white" style="display: flex;justify-content: space-between;">
            <view style="display: flex;">


              <image :src="'http://h5.ymkuzhan.com/'+item.logo"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>

              <view style="color: #ffffff;line-height: 32px;height: 32px;margin-left: 8px;font-weight: 700;font-size: 15px">
                {{item.coinname }}
              </view>
            </view>
            <view style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 15px;margin-top: 5px;"> {{Number(item.coinBalance).toFixed(2)}}USDT</view>

            </view>
          </view>
        </view>


      </view>
    </view>
  </view>
</template>

<script>

export default {
  data() {
    return {
      currentTab: 0,
      // 0:change,1:lever,2:legal,3:micro
      current: 0,
      convert: 0,
      showList: [],
      originalList: {},
      currentAssetsType: {},
      showNav: true,
    };
  },
  onLoad() {
    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("nav")[4]
    })
  },
  onShow() {

    const i18n = this.$t("fund")
    this.nav = [{
      name: i18n.exchange
    }, {
      name: i18n.leverage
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

    this.$utils.setTabbar(this)
    uni.showTabBar()
    this.getWalletList()
  },
  mounted() {

    this.getFuturesWalletList();
  },
  methods: {

    changeTab(val) {
      this.currentTab = val;
    },
    // tabs通知swiper切换
    tabsChange(index) {
      this.current = index
      this.setShowList()
    },
    getFuturesWalletList() {
      let lang=uni.getStorageSync("lang")||"en";
      this.$https.initDataToken({
        url: 'uc/v2/asset/getFundWalletList?walletType=lever',
              type: 'POST'
            }, (res, msg) => {
        console.log("合约资产2024=》"+JSON.stringify(res.data));
        this.originalList = res.data.data;
        //const convert =  Number(res.lever_wallet.totle);
        let convert =0;
        // let lever_walletUSDT = Number(res.lever_wallet
        //     .totle);
        //
        this.originalList.forEach(item => {
            let coinname=item.coinname;
            let ubalance= item.ubalance;
            if (coinname=='BTC'){
                item.logo='/coin/new_icon_btc_64.png';
            }
            if (coinname=='ETH'){
               item.logo='/coin/new_icon_eth_64.png';
            }
            if (coinname=='LTC'){
               item.logo='/coin/ltc.png';
            }
            if (coinname=='FIL'){
               item.logo='/coin/new_icon_fil_64.png';
            }
          if (coinname=='USDT'){
            item.logo='/coin/icon-USDT.png';
          }
          convert= convert+ ubalance;


        });


        this.convert = convert.toFixed(2)
        this.setShowList()
      })
    },
    setShowList() {

          this.showList = this.originalList;
          this.currentAssetsType = this.$store.state.assetsType[2];

    }
  },
  computed: {
    i18n() {
      return this.$t("fund")
    },
    subNav() {
      const i18n = this.$t("fund")
      return [{
        name: i18n.receive,
        icon: require('static/svg/assets/recharge.svg'),

        url: '/pages/fund/select?url=receive'
      }, {
        name: i18n.withdraw,
        icon: require('static/svg/assets/withdraw.svg'),
        url: '/pages/fund/withdraw'
      },
        {
          name: i18n.transfer,
          icon: require('static/svg/assets/transfer.svg'),
          url: '/pages/fund/transfer2'
        },
        {
          name: this.$t("leftmenu.convert"),
          icon: require('static/svg/f.png'),
          url: '/pages/tx/flashexchange'
        },
        {
          name: i18n.record,
          icon: require('static/svg/b.png'),
          url: '/pages/fund/assets_all_record'
        }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
.nav {
  background: url(../../static/image/icon/nav-shadow.png), #ff0000;
  background-size: auto 100%;
  background-position: 606 rpx;
}

.dealer {
  position: absolute;
  top: 26 rpx;
  right: 0;
  color: #2A64FB;
  border-radius: 31 rpx 0 0 31 rpx;
  background-image: linear-gradient(to right, #ffffff, #ffffff, #ffffff);
  padding: 14 rpx 44 rpx;
  display: flex;
  align-items: center;
}

.activeTab {
  color: #000;
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  font-weight: 600;

}

.normalTab {
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #888888;
  font-weight: 600;
}

</style>
