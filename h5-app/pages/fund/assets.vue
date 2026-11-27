<template>
  <view style="background: #000000;padding-bottom: 100px;">
    <view class="status_bar" style="background: #000000;height:10px;"></view>

    <div style="display: flex;width:100%;background: #000000;padding-bottom: 8px;justify-content: left;margin-left: 10px;"  v-if="lang=='zh' ">
      <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
           @click="changeTab(0)">
        <span :class="currentTab==0 ?'activeTab':'normalTab' " >{{$t('assets.overview')}}</span>
      </div>
      <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;" :style="{marginLeft:mx+'px'}"
           @click="changeTab(1)">
        <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{$t('assets.funding')}}</span>
      </div>
      <div style="font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;" :style="{marginLeft:mx+'px'}"
           @click="changeTab(2)">
        <span :class="currentTab==2 ?'activeTab':'normalTab' ">{{$t('assets.spot')}}</span>
      </div>
      <div style="font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;"  :style="{marginLeft:mx+'px'}"
           @click="changeTab(3)">
        <span :class="currentTab==3 ?'activeTab':'normalTab' ">{{$t('assets.futures')}}</span>
      </div>
      <div style="font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;"  :style="{marginLeft:mx+'px'}"
           @click="changeTab(4)">
        <span :class="currentTab==4 ?'activeTab':'normalTab' ">{{$t('assets.options')}}</span>
      </div>
      <div style="font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;"  :style="{marginLeft:mx+'px'}"
           @click="changeTab(5)">
        <span :class="currentTab==5 ?'activeTab':'normalTab' ">{{$t('assets.earn')}}</span>
      </div>
    </div>

    <view v-else>
      <swiper style="height:60px;margin-left: 10px;" :acceleration="true" :display-multiple-items="4" :indicator-dots="false"
              indicator-color="rgba(255, 255, 255, 0.6)"
              indicator-active-color="rgba(7, 193, 96, 0.7)" :autoplay="false" :circular="false">
        <swiper-item v-for="(item,index) in tabList" class="swiper-item8">

          <view class="text-left text-white" style="margin-top:30rpx;background: #000000"  @click="changeTab(item.id)">

            <view style="display: flex;" :class=" currentTab == item.id ? 'activeTab':'normalTab' ">

              <text class="font-size-28 d-block" v-if="lang=='zh' "
                    style="height: 20px;line-height: 20px;font-weight: 700;text-align: center;width: 400px;flex:1;">
                {{ item.name}}
              </text>

              <text class="font-size-30 d-block" v-else
                    style="flex:1;height: 20px;line-height: 20px;font-weight: 700;text-align: center;">
                {{ item.name}}
              </text>

            </view>

          </view>

        </swiper-item>
      </swiper>
    </view>








    <view class="m-20" style="background: #000000;"  v-if="currentTab == 0">
      <view
            style="background:#000000;background-size:100% 100%;background-repeat: no-repeat;border-radius: 10px;">
        <view class="d-flex align-items-center" style="padding: 10px;margin-left: 10px;">
          <text class="d-block font-size-24 mr-10" style="color: #fff;margin-top: -6px;flex: 1;">{{ i18n.convert }}</text>
          <view class="iconfont  font-size-36" style="background: #ffffff;border-radius: 12px;display: flex;flex-direction: row;padding: 5px;" v-if="false">
            <image src="/static/icon_asset_analysis.png" style="width: 16px;height: 16px;margin-left: 5px;"></image>
            <view style="color: #ffffff;font-size: 12px;margin-left: 5px;margin-right: 3px;line-height: 16px;">{{$t("asset_analysis")}}</view>
          </view>
        </view>
        <view style="margin-top:-5px;margin-left: 20px;">
          <view class="d-flex align-items-baseline">
            <text class="font-size-40 mr-20 font-weight-bold" style="color: #fff;">{{allUsdt}}</text>
            <text class="font-size-22" style="color: #eee">USDT</text>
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
    <view style="background: #000000;border-top: 1px solid #242424;"    v-if="currentTab == 0">

      <view class="p-20">

        <view class="p-20 text-white"
              style="display: flex;justify-content: space-between;
              border-bottom: 5px solid #c5ff30;border-radius:1px;margin: 5px;">
          <view style="display: flex;display: flex;flex-direction: column;">
            <view style="color: #ffffff;line-height: 30px;height: 30px;font-weight: 700;font-size:18px;text-align: left;">
              {{$t('my_account')}}
            </view>

          </view>
          <view style="display: flex;justify-content: center;">


          </view>
        </view>



        <view class="p-20 text-white"
              style="display: flex;justify-content: space-between;border-bottom: 1px solid #181818;margin-top:10px;">
          <view style="display: flex;display: flex;flex-direction: column;">
            <view style="color: #ffffff;line-height: 30px;height: 30px;font-weight:700;font-size: 15px;text-align: left;">
              {{$t('assets.fundingAccount')}}
            </view>

          </view>


          <view style="display: flex;justify-content: center;" @click="changeTab(1)">
            <view  style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height:20px;
              height: 20px;margin-top: 5px;text-align: left;">
                {{legal_walletUSDT}} USDT
              </view>
              <view  style="line-height: 14px;height:14px;font-size: 14px;
              justify-content: flex-end;align-items: flex-end;text-align: right;">
                ≈￥{{Number(legal_walletUSDT*rmb).toFixed(2)}}
              </view>
            </view>

            <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height: 34px;
            height: 34px;margin-top: 0px;justify-content: center;align-items: center;vertical-align: center;
            margin-top: 0px;">
              <image src="/static/icon_arrow_right_white_16.png"
                     style="width: 20px;height: 20px;margin-left: 5px;margin-top: 13px;"></image>
            </view>

          </view>

        </view>

        <view class="p-20 text-white" style="display: flex;justify-content: space-between;border-bottom: 1px solid #181818;">
          <view style="display: flex;display: flex;flex-direction: column;">
            <view style="color: #ffffff;line-height: 30px;height: 30px;font-weight: 700;font-size: 15px;text-align: left;">
              {{$t('assets.spotAccount')}}
            </view>


          </view>



          <view style="display: flex;justify-content: center;" @click="changeTab(2)">
            <view  style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height:20px;
              height: 20px;margin-top: 5px;text-align: left;">
                {{change_walletUSDT}} USDT
              </view>
              <view  style="line-height: 14px;height:14px;font-size: 14px;
              justify-content: flex-end;align-items: flex-end;text-align: right;">
                ≈￥{{Number(change_walletUSDT*rmb).toFixed(2)}}
              </view>
            </view>

            <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height: 34px;
            height: 34px;margin-top: 0px;justify-content: center;align-items: center;vertical-align: center;
            margin-top: 0px;">
              <image src="/static/icon_arrow_right_white_16.png"
                     style="width: 20px;height: 20px;margin-left: 5px;margin-top: 13px;"></image>
            </view>

          </view>


        </view>

        <view class="p-20 text-white" style="display: flex;justify-content: space-between;border-bottom: 1px solid #181818;">
          <view style="display: flex;flex-direction: column;">
            <view style="color: #ffffff;
            line-height: 34px;height: 34px;font-weight: 700;font-size: 15px;text-align: left;">
              {{$t('assets.futuresAccount')}}
            </view>
          </view>


          <view style="display: flex;justify-content: center;" @click="changeTab(3)">
            <view  style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height:20px;
              height: 20px;margin-top: 5px;text-align: left;">
                {{lever_walletUSDT}} USDT
              </view>
              <view  style="line-height: 14px;height:14px;font-size: 14px;
              justify-content: flex-end;align-items: flex-end;text-align: right;">
                ≈￥{{Number(lever_walletUSDT*rmb).toFixed(2)}}
              </view>
            </view>

            <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height: 34px;
            height: 34px;margin-top: 0px;justify-content: center;align-items: center;vertical-align: center;
            margin-top: 0px;">
              <image src="/static/icon_arrow_right_white_16.png"
                     style="width: 20px;height: 20px;margin-left: 5px;margin-top: 13px;"></image>
            </view>

          </view>


        </view>

        <view class="p-20 text-white" style="display: flex;justify-content: space-between;border-bottom: 1px solid #181818;">
          <view style="display: flex;flex-direction: column;">

            <view style="color: #ffffff;line-height: 34px;height: 34px;font-weight: 700;
            font-size: 15px;text-align: left;">
              {{$t('assets.optionsAccount')}}
            </view>
          </view>



          <view style="display: flex;justify-content: center;" @click="changeTab(4)">
            <view  style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height:20px;
              height: 20px;margin-top: 5px;text-align: left;">
                {{micro_walletUSDT}} USDT
              </view>
              <view  style="line-height: 14px;height:14px;font-size: 14px;
              justify-content: flex-end;align-items: flex-end;text-align: right;">
                ≈￥{{Number(micro_walletUSDT*rmb).toFixed(2)}}
              </view>
            </view>

            <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height: 34px;
            height: 34px;margin-top: 0px;justify-content: center;align-items: center;vertical-align: center;
            margin-top: 0px;">
              <image src="/static/icon_arrow_right_white_16.png"
                     style="width: 20px;height: 20px;margin-left: 5px;margin-top: 13px;"></image>
            </view>

          </view>


        </view>


        <view class="p-20 text-white" style="display: flex;justify-content: space-between;border-bottom: 1px solid #181818;">
          <view style="display: flex;flex-direction: column;">

            <view style="color: #ffffff;line-height: 34px;height: 34px;
            font-weight: 700;font-size: 15px;text-align: left;">
              {{$t('assets.earnAccount')}}
            </view>
          </view>

          <view style="display: flex;justify-content: center;" @click="changeTab(5)">
            <view  style="display: flex;flex-direction: column;">
              <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height:20px;
              height: 20px;margin-top: 5px;text-align: left;">
                {{earn_walletUSDT}} USDT
              </view>
              <view  style="line-height: 14px;height:14px;font-size: 12px;
              justify-content: flex-end;align-items: flex-end;text-align: right;">
                ≈￥{{Number(earn_walletUSDT*rmb).toFixed(2)}}
              </view>
            </view>

            <view style="color: #ffffff;font-weight: 700;font-size: 15px;line-height: 34px;
            height: 34px;margin-top: 0px;justify-content: center;align-items: center;vertical-align: center;
            margin-top: 0px;">
              <image src="/static/icon_arrow_right_white_16.png"
                     style="width: 20px;height: 20px;margin-left: 5px;margin-top: 13px;"></image>
            </view>

          </view>


        </view>


      </view>
    </view>


     <view   v-if="currentTab == 1" style="background: #ffffff;">
        <AssetsFunding></AssetsFunding>
     </view>
    <view   v-if="currentTab == 2" style="background: #ffffff;">
      <AssetsSpot></AssetsSpot>
    </view>
    <view   v-if="currentTab == 3" style="background: #ffffff;">
      <AssetsFutures></AssetsFutures>
    </view>
    <view   v-if="currentTab == 4" style="background: #ffffff;">
      <AssetsOptions></AssetsOptions>
    </view>
    <view   v-if="currentTab == 5" style="background: #ffffff;">
      <AssetsEarn></AssetsEarn>
    </view>


    <TabBar :current-page="4" style="margin-bottom:0px;"  v-if="isios&&currentTab==0"  />
    <TabBar :current-page="4" style="margin-bottom:0px;"  v-else-if="isios&&currentTab==1"  />
    <TabBar :current-page="4" v-else/>


  </view>
</template>

<script>
import AssetsFunding from "../assets/AssetsFunding";
import AssetsFutures from "../assets/AssetsFutures";
import AssetsSpot from "../assets/AssetsSpot";
import AssetsOptions from "../assets/AssetsOptions";
import AssetsEarn from "../assets/AssetsEarn";
import Invite from "../invite/invite.vue";
export default {
  data() {
    return {
      rmb:7.2877,
      isios:false,
      lang: uni.getStorageSync('lang'),
      tabList:[
        {name:this.$t('assets.overview'),id:0},
        {name:this.$t('assets.funding'),id:1},
        {name:this.$t('assets.spot'),id:2},
        {name:this.$t('assets.futures'),id:3},
        {name:this.$t('assets.options'),id:4},
        {name:this.$t('assets.earn'),id:5},
      ],

      allUsdt:0,
      earn_walletUSDT:0,
      legal_walletUSDT:0,
      currentTab: 0,
      // 0:change,1:lever,2:legal,3:micro
      current: 0,
      convert: 0,
      showList: [],
      originalList: {},
      currentAssetsType: {},
      showNav: true,
      change_walletUSDT:0,
      lever_walletUSDT:0,
      micro_walletUSDT:0,
      financialBalance:0,

      mx:13
    };
  },
  components: {
    Invite,
    AssetsFunding,
    AssetsFutures,
    AssetsSpot,
    AssetsOptions,
    AssetsEarn
  },
  onLoad() {
    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("nav")[4]
    });


    const lang = uni.getStorageSync('lang') || 'en';

    if(lang=="zh"){
      this.mx=28;
    }else {
      this.mx=14;
    }





  },
  mounted() {
	  const lang = uni.getStorageSync('lang') || 'en';

    if(lang==="zh"){
		   this.mx=28;
	  }else {
      this.mx=14;
    }
  },
  onShow() {
    this.isios =  this.isiOSFn();
    let token=uni.getStorageSync("token");
    //判断是否登录是否过期
    this.$https.initDataToken({
      url: 'uc/checkLogin',
      type: 'POST'
    }, (res, msg) => {
      console.log("判断是否登录是否过期===>"+JSON.stringify(res));
      let  data= res.data;
      if (data==false||token===null||token.length<10){
        uni.redirectTo({
          url:'/pages/common/login'
        })
      }




    })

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

      //this.$utils.setTabbar(this)
      //uni.showTabBar()

      this.getWalletList();
      const lang = uni.getStorageSync('lang') || 'en';

      if (lang === "zh") {
        this.mx = 28;
      } else {
        this.mx = 14;
      }


  },
  methods: {
    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>"+userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
    },
    changeTab(val) {
      this.currentTab = val;
    },
    // tabs通知swiper切换
    tabsChange(index) {
      this.current = index
      this.setShowList()
    },
    getWalletList() {

      let data={lang:uni.getStorageSync("lang")||"en"};
            this.$https.initDataToken({
              url: 'uc/v2/asset/bigData',
              type: 'GET',
              data
            }, (res, msg) => {

               let result=res.data;
               let data=result.data;
               console.log("资产==>"+JSON.stringify(data));

                  this.change_walletUSDT=data.spotBalance;
                  this.lever_walletUSDT=data.swapBalance;
              this.optionsBalance= data.optionsBalance;
                  this.micro_walletUSDT = Number(this.optionsBalance).toFixed(2);
              this.legal_walletUSDT= data.fundBalance;

                  this.financialBalance=data.financialBalance;

              this.financialBalance = Number(this.financialBalance).toFixed(2);

              let allUsdt=Number(this.change_walletUSDT)+Number(this.lever_walletUSDT)+Number(this.micro_walletUSDT)+Number(this.legal_walletUSDT)+Number(this.financialBalance);
              this.allUsdt = allUsdt.toFixed(2);


        this.change_walletUSDT = Number(this.change_walletUSDT).toFixed(2);
        this.lever_walletUSDT = Number(this.lever_walletUSDT).toFixed(2);
        this.legal_walletUSDT = Number(this.legal_walletUSDT).toFixed(2);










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
page,
body,
html{
  background: #000000;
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
  color: #ffffff;
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  font-weight: 700;

}

.normalTab {
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #909090;
  font-weight: 700;
}
menuBg{
  background: url('http://192.168.11.4/image_asset_top_bg_219.png');
  background-size: contain;
  background-position:center 30vh;
  background-repeat: no-repeat;
  background-attachment: fixed;
}
</style>
