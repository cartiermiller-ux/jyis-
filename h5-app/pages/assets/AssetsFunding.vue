<template>
  <view style="background: #000000;">


    <view class="m-20" style="background: #000000;">
      <view
          style="background:#000000;background-size:100% 100%;background-repeat: no-repeat;border-radius: 10px;">
        <view class="d-flex align-items-center" style="padding: 10px;margin-left: 10px;">
          <text class="d-block font-size-24 mr-10" style="color: #fff;margin-top: -6px;flex: 1;">{{
              i18n.convert
            }}
          </text>


        </view>
        <view style="margin-top:-5px;margin-left: 20px;">
          <view class="d-flex align-items-baseline">
            <text class="font-size-40 mr-20 font-weight-bold" style="color: #fff;">{{ convert }}</text>
            <text class="font-size-22" style="color: #fff">USDT</text>
          </view>
        </view>
        <view class="d-block font-size-22 mt-8" style="color: #000;margin-left: 20px;display: flex;">
          <view style="color: #fff;line-height: 20px;">{{ $t("today_pnl") }}</view>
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

        <view v-for="item in showList">
          <view class="p-30 text-white"
                style="display: flex;justify-content: space-between;border-bottom: 1px solid #242424;">
            <view style="display: flex;">

              <image v-if="item.currency_name==='CNY' "
                     src="http://h5.ymkuzhan.com/coin/cny.png"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else-if=" item.coinname==='THB' "
                     :src="'http://h5.ymkuzhan.com/'+item.logo"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else-if="item.coinname==='IDR' "
                     :src="'http://h5.ymkuzhan.com/'+item.logo"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else-if="item.coinname==='VND' "
                     :src="'http://h5.ymkuzhan.com/'+item.logo"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else-if="item.coinname==='USDT' "
                     src="http://h5.ymkuzhan.com/coin/icon-USDT.png"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else-if="item.coinname==='BTC' "
                     src="http://h5.ymkuzhan.com/coin/btc.png"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else-if="item.coinname==='ETH' "
                     src="http://h5.ymkuzhan.com/coin/eth.png"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>
              <image v-else
                     :src="'http://h5.ymkuzhan.com/'+item.logo"
                     style="width: 32px;height: 32px;margin-left: -2px;"></image>


              <view
                  style="color: #ffffff;line-height: 32px;height: 32px;margin-left: 8px;font-weight: 500;font-size: 15px">


                <view style="color: #ffffff;font-weight: 500;font-size: 15px;margin-top: 5px;"
                      v-if=" item.coinname==='CNY' ">CNY
                </view>
                <view style="color: #ffffff;font-weight: 500;font-size: 15px;margin-top: 5px;"
                      v-else-if=" item.coinname==='THB' ">THB
                </view>
                <view style="color: #ffffff;font-weight: 500;font-size: 15px;margin-top: 5px;"
                      v-else-if=" item.coinname==='IDR' ">IDR
                </view>
                <view style="color: #ffffff;font-weight: 500;font-size: 15px;margin-top: 5px;"
                      v-else-if=" item.coinname==='VND' ">VND
                </view>
                <view style="color: #ffffff;font-weight: 700;font-size: 15px;margin-top: 2px;" v-else>
                  {{ item.coinname }}
                </view>

              </view>
            </view>
            <view style="display: flex;flex-direction: column;">

              <view style="color: #ffffff;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-if="item.coinname==='CNY' "> {{ Number(item.legal_balance).toFixed(2) }} CNY
              </view>
              <view style="color: #000000;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='THB' "> {{ item.legal_balance }} THB
              </view>
              <view style="color: #000000;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='IDR' "> {{ item.legal_balance }} IDR
              </view>
              <view style="color: #000000;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='VND' "> {{ Number(item.legal_balance).toFixed(2) }} VND
              </view>

              <view style="color: #000000;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='USD' "> {{ Number(item.legal_balance).toFixed(2) }} USD
              </view>
              <view style="color: #000000;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='EUR' "> {{ Number(item.legal_balance).toFixed(2) }} EUR
              </view>
              <view style="color: #000000;font-weight: 500;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='GBP' "> {{ Number(item.legal_balance).toFixed(2) }} GBP
              </view>


              <view style="color: #ffffff;font-weight: 700;font-size: 15px;margin-top: 5px;"
                    v-else-if=" item.coinname==='USDT' ">
                {{ Number(item.balance).toFixed(2) }} USDT
              </view>
              <view style="color: #ffffff;font-weight: 700;font-size: 14px;display: flex;flex-direction: column;margin-top: 5px;"  v-else>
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
      langA: '',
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

  },
  mounted() {
    //console.log("资金模块mounted-----");
    this.getWalletList();
  },
  onShow() {
    //console.log("资金模块onShow-----");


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


  },
  methods: {
    changeTab(val) {
      this.currentTab = val;
    },
    // tabs通知swiper切换

    getWalletList() {
      this.langA = uni.getStorageSync('lang') || 'en';
      console.log("资金模块onShow-----" + this.langA);


      this.$https.initDataToken({
        url: 'uc/v2/asset/getFundWalletList?lang=' + this.langA,
        type: 'POST'
      }, (res, msg) => {
        let data = res.data.data;



        this.originalList = data;

        let convert = 0;

        for (let item of this.originalList) {
          let ubalance = item.ubalance;
          console.log("资金账户ubalance==>" + ubalance);
          convert = convert + ubalance;
        }


        this.convert = convert.toFixed(2)
        this.setShowList()
      })
    },
    setShowList() {

      this.showList = this.originalList;
      //this.currentAssetsType = this.$store.state.assetsType[1];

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
page {
  background: #ffffff;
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
