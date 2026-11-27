<template>
  <view style="background: #000000;">



    <view class="m-20" style="background: #000000;">
      <view
          style="background:#000000;background-size:100% 100%;background-repeat: no-repeat;border-radius: 10px;">
        <view class="d-flex align-items-center" style="padding: 10px;margin-left: 10px;">
          <text class="d-block font-size-24 mr-10" style="color: #fff;margin-top: -6px;flex: 1;">{{ i18n.convert }}</text>



        </view>
        <view style="margin-top:-5px;margin-left: 20px;">
          <view class="d-flex align-items-baseline">
            <text class="font-size-40 mr-20 font-weight-bold" style="color: #fff;">{{convert}}</text>
            <text class="font-size-22" style="color: #fff">USDT</text>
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


    <view   style="background: #000000;border-top: 1px solid #242424;">

      <view class="mt-0">

        <view  v-for="item in showList">
          <view class="p-30 text-white"
                style="display: flex;justify-content: space-between;border-bottom: 1px solid #242424;">
            <view style="display: flex;">
              <image v-if="item.coinname=='USDT' "
                     src="http://h5.ymkuzhan.com/coin/icon-USDT.png" style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image  v-else
                  :src="'http://h5.ymkuzhan.com'+item.logo" style="width: 32px;height: 32px;margin-left: -2px;"></image>

              <view style="color: #ffffff;line-height: 32px;height: 32px;margin-left: 8px;font-weight: 700;font-size: 15px;">
               {{item.coinname }}
              </view>
            </view>
            <view style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 14px;margin-top: 5px;"  v-if="item.coinname==='USDT'"> {{Number(item.balance).toFixed(2)}} USDT</view>

              <view style="color: #ffffff;font-weight: 700;font-size: 14px;display: flex;flex-direction: column;"  v-else>

                <view style="margin-top: 0px;color: #ffffff;" v-if="item.coinname=='BTC' ">{{Number(item.balance).toFixed(6)}} {{item.coinname}}</view>
                <view style="margin-top: 0px;color: #ffffff;" v-else-if="item.coinname=='ETH' ">{{Number(item.balance).toFixed(5)}} {{item.coinname}}</view>
                <view style="margin-top: 0px;color: #ffffff;" v-else>{{Number(item.balance).toFixed(4)}} {{item.coinname}}</view>


                <view  style="line-height: 14px;height:14px;font-size: 12px;
              justify-content: flex-end;align-items: flex-end;text-align: right;">
                  ≈￥{{Number(item.ubalance).toFixed(2)}}
                </view>

              </view>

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
    });
    console.log("资金模块onLoad-----");
    this.getSpotWalletList();
  },
  mounted() {
    console.log("资金模块mounted-----");
    this.getSpotWalletList();
  },
  onShow() {
    console.log("资金模块onShow-----");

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
    uni.showTabBar();
    this.getSpotWalletList();

  },
  methods: {
    changeTab(val) {
      this.currentTab = val;
    },


    getSpotWalletList() {
      console.log("加载资金模块======");
      let lang=uni.getStorageSync("lang")||"en";
      this.$https.initDataToken({
        url: 'uc/v2/asset/getFundWalletList?walletType=change',
        type: 'POST'
      }, (res, msg) => {
        console.log("现货钱包2024==>"+JSON.stringify(res.data));
        this.originalList = res.data.data;
        //const convert = Number(res.change_wallet.totle);
        let convert=0;
        //let change_walletUSDT = Number(res.change_wallet.totle);
        let change_walletUSDT = 0;
        console.log("change_walletUSDT=>" + change_walletUSDT);



        this.originalList.forEach(item => {
          let coinname=item.coinname;
          coinname=coinname.toLowerCase();
            //item.logo= require('static/coin/'+coinname+'.png');

          let ubalance = item.ubalance;
          convert= convert + ubalance;
        });






        this.convert = convert.toFixed(2)
        this.setShowList()
      })
    },
    setShowList() {

      this.showList = this.originalList;
      this.currentAssetsType = this.$store.state.assetsType[1];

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
