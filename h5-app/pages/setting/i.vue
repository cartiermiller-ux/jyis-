<template>
  <view class="" style="background: #000000;">
    <view class="pb-60 px-30" style="background: #000000;">
      <image src="/static/toobit/icon_back.png"  style="width: 22px;height: 22px;margin-top: 20px;"
             @click="backFn"></image>

      <navigator :url="$store.state.token ? '/pages/setting/setting' : '/pages/index/index'" class="text-white d-flex align-items-center justify-content-between mt-30">
        <view class="d-flex  align-items-center">
          <image :src="retImageUrl" class="border-radius-50per border" mode="aspectFill" style="width: 80rpx;height:80rpx;"></image>
          <view class="ml-22">
            <text class="d-block font-size-36 font-weight-bold" style="color: #ffffff;">{{user.id ? showWalletAddress : $t("common.plsLogin")}}</text>
            <text class="d-block font-size-22 opacity-50 mt-4" v-if="user.id" style="color: #ffffff;">ID:{{user.id}}</text>
            <text class="d-block font-size-22 opacity-50 mt-4" v-if="user.score" style="color: #ffffff;">{{i18n.score}}:{{Number(user.score)}}</text>
          </view>
        </view>

        <image src="/static/icon_arrow_right_white_16.png" style="width:20px;height:20px;margin-left: 5px;"></image>
      </navigator>

      <view class="fanli text-black mt-40" style="background: #000000;">
        <view class="d-flex justify-content-between align-items-center">
          <text class="font-size-32 " style="color: #ffffff;">{{$t("leftmenu.shortcuts")}}</text>
          <text style="color: #000000;"></text>
<!--          <text class="iconfont text-black icon-gengduo1 font-size-32 text-white" style="color: #000000;"></text>-->
        </view>

        <view class="data mt-20" style="background: #000000;margin-top: 10px;padding: 0;margin-top: 10px;">
          <view class="w-33 text-center" @click="$utils.jump('/pages/invite/invite')" style="margin-left: 0;padding-left: 0;">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/invite.png" style="width: 30px;height: 30px;text-align: center"></image>
            </view>
            <text class="d-block font-size-24 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.referral")}}</text>
          </view>

          <view class="w-33 text-center"  @click="$utils.jump('/pages/helpcentermain')">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/cs.png" style="width: 30px;height: 30px;text-align: center"></image>
            </view>
            <text class="d-block font-size-24 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.support")}}</text>
          </view>

          <view class="w-33 text-center"  @click="downloadApp">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/android.png" style="width: 26px;height: 26px;text-align: center;margin-top: 2px;"></image>
            </view>
            <text class="d-block font-size-24 mt-18"  style="color: #ffffff;text-align: center;margin-top: -2px;">
               Android App
            </text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #ffffff;width: 100%;">

            </view>
            <text class="d-block font-size-24 mt-4"  style="color: #000000;text-align: center">

            </text>
          </view>

        </view>
      </view>

      <view class="fanli text-black mt-40" style="background: #000000;">
        <view class="d-flex justify-content-between align-items-center">
          <text class="font-size-32 " style="color: #ffffff;">{{$t("leftmenu.trade")}}</text>
          <text style="color: #000000;"></text>
<!--          <text class="iconfont text-black icon-gengduo1 font-size-32 text-white" style="color: #000000;"></text>-->
        </view>

        <view class="data mt-20" style="background: #000000;margin-top: 10px;">
          <view class="w-33 text-center"   @click="$utils.jump('/pages/tx/flashexchange')">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/flash.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.convert")}}</text>
          </view>

          <view class="w-33 text-center"  @click="$utils.jump('/pages/spot?from=market&currency_name=BTC&legal_name=USDT&currency_id=32')" >
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/bibi.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.spot")}}</text>
          </view>

          <view class="w-33 text-center"   @click="$utils.jump('/pages/contract?from=market&currency_name=BTC&legal_name=USDT&currency_id=32')">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/contract.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.usdtM")}}</text>
          </view>

          <view class="w-33 text-center"  @click="$utils.jump('/pages/transaction/options','switchTab')">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/second.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.second_future")}}</text>
          </view>

        </view>

        <view class="data" style="background: #000000;margin-top: 20px;"  v-if="false">
          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/bib/icon_my_home_second1.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center">{{$t("leftmenu.second_future")}}</text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/bib/icon_my_home_o.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center">{{$t("leftmenu.options")}}</text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/bib/svg-simulate.1706855913596.svg" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center">{{$t("leftmenu.demo_trading")}}</text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center"></text>
          </view>

        </view>

      </view>

      <view class="fanli text-black mt-40" style="background: #000000;">
        <view class="d-flex justify-content-between align-items-center"   @click="$utils.jump('/pages/financial/index')">
          <text class="font-size-32 " style="color: #ffffff;">{{$t("leftmenu.grow")}}</text>
          <text style="color: #ffffff;"></text>
<!--          <text class="iconfont text-black icon-gengduo1 font-size-32 text-white" style="color: #000000;"></text>-->
        </view>

        <view class="data  mt-20" style="background: #000000;margin-top: 10px;">

          <view class="w-33 text-center"  @click="financialFn">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/hc/ai.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.earn")}}</text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center"></text>
          </view>
          <view class="w-33 text-center">
            <view class="d-block" style="color: #ffffff;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center"></text>
          </view>
          <view class="w-33 text-center">
            <view class="d-block" style="color: #ffffff;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center"></text>
          </view>




        </view>
      </view>

      <view class="fanli text-black mt-40" style="background: #000000;">
        <view class="d-flex justify-content-between align-items-center">
          <text class="font-size-32 " style="color: #ffffff;">{{$t("leftmenu.rewards_perks")}}</text>
          <text style="color: #ffffff;"></text>
<!--          <text class="iconfont text-black icon-gengduo1 font-size-32 text-white" style="color: #000000;"></text>-->
        </view>

        <view class="data  mt-20" style="background: #000000;margin-top: 10px;">


          <view class="w-33 text-center"  @click="$utils.jump('/pages/invite/invite')">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/hc/invite.png" style="width: 28px;height: 28px;text-align: center;margin-top: -2px;"></image>
            </view>
            <text class="d-block font-size-22 mt-0"  style="color: #ffffff;text-align: center;margin-top: -4px;">{{$t("leftmenu.referral")}}</text>
          </view>

          <view class="w-33 text-center" @click="$utils.jump('/pages/rewardscenter')">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/hc/jl.png" style="width: 20px;height: 20px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-10"  style="color: #ffffff;text-align: center">{{$t("leftmenu.rewards_center")}}</text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center"></text>
          </view>
          <view class="w-33 text-center" >
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center"></text>
          </view>




        </view>
      </view>


      <view class="fanli text-black mt-40" style="background: #000000;" v-if="false">
        <view class="d-flex justify-content-between align-items-center">
          <text class="font-size-32 " style="color: #ffffff;">{{$t("leftmenu.community_Governance")}}</text>
          <text style="color: #ffffff;"></text>
<!--          <text class="iconfont text-black icon-gengduo1 font-size-32 text-white" style="color: #000000;"></text>-->
        </view>

        <view class="data  mt-20" style="background: #000000;margin-top: 10px;">

          <view class="w-33 text-center" @click="$utils.jump('/pages/uzxdao/uzxdao')">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/hc/dao.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">RCE DAO</text>
          </view>

          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center"></text>
          </view>
          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center"></text>
          </view>
          <view class="w-33 text-center">
            <view class="d-block" style="color: #000000;width: 100%;">

            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center"></text>
          </view>




        </view>
      </view>

      <view class="fanli text-black mt-40" style="background: #000000;">
        <view class="d-flex justify-content-between align-items-center">
          <text class="font-size-32 " style="color: #ffffff;">{{$t("leftmenu.help")}}</text>
          <text style="color: #000000;"></text>

        </view>

        <view class="data  mt-20" style="background: #000000;margin-top: 10px;">


          <view class="w-33 text-center"  @click="sqFn">
            <view class="d-block" style="color: #ffffff;width: 100%;">
              <image src="/static/hc/sq.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-22 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.community")}}</text>
          </view>

          <view class="w-33 text-center"   @click="$utils.jump('/pages/helpcentermain')">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/static/hc/cs.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-24 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.help")}}</text>
          </view>

          <view class="w-33 text-center" @click="$utils.jump('/pages/announcement')">
            <view class="d-block" style="color: #000000;width: 100%;">
              <image src="/\static/hc/gg.png" style="width: 24px;height: 24px;text-align: center"></image>
            </view>
            <text class="d-block font-size-24 mt-4"  style="color: #ffffff;text-align: center">{{$t("leftmenu.announcements")}}</text>
          </view>


                    <view class="w-33 text-center">
                      <view class="d-block" style="color: #000000;width: 100%;">

                      </view>
                      <text class="d-block font-size-22 mt-4"  style="color: #000000;text-align: center;margin-top: -2px;"></text>
                    </view>




        </view>
      </view>

      <view style="display: flex;margin-top: 40px;" @click="$utils.jump('/pages/aboutmain');"   v-if="false">
        <view style="flex: 1;"></view>
        <view style="display: flex;">
          <view>
            <image data-v-e21dcd32="" src="/static/logo/logo.png" alt="RCE"
                   style="width: 40px;height: 40px;border-radius: 20px;margin-top: -10px;"></image>
          </view>

          <span data-v-e21dcd32="" style="margin-left: 5px;color: #ffffff">About RCE</span>
          <view>
            <image src="/static/icon_arrow_right_white_16.png" style="width: 16px;height: 16px;margin-top:2px;justify-content: center;vertical-align: center;"></image>
          </view>

        </view>
        <view style="flex: 1;"></view>
      </view>

      <button class="warning-button mt-28 connect_btn"  style="background: #ca3f64;color: #FFFFFF;border-radius: 22px;" v-if="$store.state.token"
              @click="logout">{{$t("common.logout")}}</button>









      <u-popup v-model="showLanguage" mode="bottom" length="60%" :title="$t('setting.selectLang')">
        <view class="popup-list">
          <view class="popup-list-item" v-for="item in langs" :key="item.value" :class="{active : item.selected}"  @click="setLang(item)">
            <text style="color: #ffffff;">{{item.name}}</text>
          </view>
        </view>
      </u-popup>

      <u-popup v-model="showDefaultCurrency" mode="bottom" length="80%" :title="$t('setting.selectCoinType')">
        <view class="popup-list">
          <view class="popup-list-item" v-for="(item,index) in $store.state.fiats" :key="item.currency_code" :class="{active : item.currency_code == $store.state.fiat.currency_code }" @click="saveFiat(index)">
            <text class="pl-18 pr-14 font-size-32" style="color: #000;">{{item.currency_code}}</text>
          </view>
        </view>
      </u-popup>
    </view>

  </view>
</template>

<script>
import {langs} from "./data.js"
import myNavbar from "../../uview-ui/components/u-navbar/my-navbar.vue";
import UImage from "../../uview-ui/components/u-image/u-image.vue";
export default {
  data() {
    return {
      showWalletAddress:uni.getStorageSync("loginAccount"),
      //retImageUrl:require('static/image/icon/man.png'),
      retImageUrl:require('static/4e/avatar.webp'),
      user:{},
      langs:null,
      lang:null,
      fiats:null,
      //显示修改默认法币
      showDefaultCurrency:false,
      //显示修改默认语言
      showLanguage:false,
    }
  },
  components: {
    UImage,
    myNavbar
  },
  onShow() {
    let token = uni.getStorageSync("token");
    //判断是否登录是否过期
    this.$https.initDataToken({
      url: 'uc/checkLogin',
      type: 'POST'
    }, (res, msg) => {
      console.log("判断是否登录是否过期===>" + JSON.stringify(res));
      let data = res.data;
      data= data.data;

      if (data == false || token === null || token.length < 10) {
        uni.redirectTo({
          url: '/pages/common/login'
        })
      }
    })

    this.setDefaultLang()
    this.getUserInfo();



    if (localStorage.getItem("walletAddress")){
      this.showWalletAddress= localStorage.getItem("walletAddress");//user.username
    }

  },
  methods:{
    downloadApp() {
      window.location.href = 'http://h5.ymkuzhan.com/hc0504.apk'
    },
    sqFn(){
      window.location.href="https://t.me/Rusk_AMemecoin"
    },
    financialFn(){
      this.$utils.jump('/pages/financial/index')
    },
    backFn(){
      // alert(1);
      uni.switchTab({
        url: '/pages/index/index'
      })

      // let back = getCurrentPages();
      // if(back && back.length > 1) {
      //   uni.navigateBack({
      //     delta: 1
      //   });
      // } else {
      //   history.back();
      // }

    },
    setDefaultLang(){
      let langsData = langs.map(el=>{
        el.selected = false
        return el
      })
      const lang = uni.getStorageSync('lang') || 'en'
      const has = langsData.findIndex(item => item.value == lang)
      this.lang = langsData[has]

      langsData[has].selected = true
      this.langs = langsData
    },
    //保存法币
    saveFiat(index){
      const fiat = this.$store.state.fiats[index]
      this.$store.commit('saveFiat',fiat)
      this.showDefaultCurrency = false
    },
    navFunc(item){
      const {openType,url} = item
      if(openType === 'url'){
        uni.navigateTo({
          url
        })
      }else if(openType === 'popup'){
        this[url] = true
      }
    },
    setLang(item){
      let langs = this.langs.map(el=>{
        el.selected = false
        if(el.value === item.value) el.selected = true
        return el
      })
      this.langs = langs
      this._i18n.locale = item.value
      this.lang = item
      uni.setStorageSync('lang',item.value)
      this.$store.commit('setLang', item.value)
      setTimeout(()=>
      {					this.showLanguage = false
      },200)
    },
    //获取个人信息
    getUserInfo(){
      this.$https.initDataToken({
        url: 'uc/getUserInfo',
        type: 'GET',
      }, (res, msg) => {
        console.log("用户信息setting.vue===>"+JSON.stringify(res.data.data));
        this.user = res.data.data;
        if (this.user.avatar&&this.user.avatar.length>10) {
          this.retImageUrl = this.user.avatar;
        }
        this.$store.commit('refreshUser',res.data.data)
      })
    },
    //退出登陆
    async logout(){
      const ret = await this.$utils.showModal(this.$t("common.hint"),this.$t("setting.confirmLogout"))
      if(!ret) return;
      const lang = uni.getStorageSync('lang') || 'en';

      this.$https.initDataToken({
        url: 'uc/logout?lang='+lang,
        type: 'POST',
      }, (res, msg) => {
        console.log("退出===>"+JSON.stringify(res));
        if (lang==="vi"){
          this.$utils.showToast("Thoát thành công");
        }else if (lang==="en"){
          this.$utils.showToast("Exit successful");
        }else if (lang==="th"){
          this.$utils.showToast("ออกจากความสำเร็จ");
        }else if (lang==="id"){
          this.$utils.showToast("Keluar berhasil");
        }else if (lang==="zh"){
          this.$utils.showToast("退出登录成功");
        }
        else{
          this.$utils.showToast(res);
        }

        this.$store.commit('deleteUser')
        setTimeout(()=>{
          uni.reLaunch({
            url:'/pages/index/index'
          })
        },1200)
      })
    }
  },
  computed:{
    i18n(){
      return this.$t("setting");
    },
    navs(){
      const _i18n = this._i18n
      const message = _i18n.messages[_i18n.locale].setting
      return [
        // {
        // 	name:message.bill,
        // 	value:'Bill',
        // 	image:require('static/image/icon/setting-icon-1.png'),
        // 	show:true,
        // 	openType:'url',
        // 	url:'/pages/setting/bill',
        // },
        {
          name:message.wallet,
          value:'Receiving Account',
          image:require('static/image/icon/setting-icon-2.png'),
          show:true,
          openType:'url',
          url:'/pages/setting/wallet',
        },
        {
          name:message.banks,
          value:'Banks',
          image:require('static/image/icon/buycoin1.png'),
          show:true,
          openType:'url',
          url:'/pages/setting/bank',
        },
        // {
        // 	name:message.banksInternational,
        // 	value:'Banks - International',
        // 	image:require('static/image/icon/setting-icon-13.png'),
        // 	show:true,
        // 	openType:'url',
        // 	url:'/pages/setting/bank_international',
        // },
        {
          name:message.securitySettings,
          value:'Security settings',
          image:require('static/image/icon/setting-icon-3.png'),
          show:true,
          openType:'url',
          url:'/pages/setting/security',
        },
        // {
        // 	name:message.coupon,
        // 	value:'Coupon',
        // 	image:require('static/image/icon/setting-icon-4.png'),
        // 	show:true,
        // 	openType:'url',
        // 	url:'/pages/setting/coupon',
        // },
        // {
        // 	name:message.systemNotification,
        // 	value:'System notification',
        // 	image:require('static/image/icon/setting-icon-5.png'),
        // 	show:false,
        // 	openType:'url',
        // 	url:'',
        // },
        // {
        // 	name:message.defaultFiatCurrency,
        // 	value:'Default fiat currency',
        // 	image:require('static/image/icon/setting-icon-6.png'),
        // 	show:true,
        // 	openType:'popup',
        // 	url:'showDefaultCurrency',
        // },
        {
          name:message.language,
          value:'Language',
          image:require('static/image/white/lang.png'),
          show:true,
          openType:'popup',
          url:'showLanguage',
        },
        // {
        // 	name:message.faq,
        // 	value:'FAQ',
        // 	image:require('static/image/icon/help0608.png'),
        // 	show:true,
        // 	openType:'url',
        // 	url:'/pages/common/faq',
        // },
        // {
        // 	name:message.operationalCompliance,
        // 	value:'Operational Compliance',
        // 	image:require('static/image/icon/setting-icon-9.png'),
        // 	show:true,
        // 	openType:'url',
        // 	url:'/pages/setting/operational_compliance',
        // },
        // {
        // 	name:message.share,
        // 	value:'Share',
        // 	image:require('static/image/icon/setting-icon-10.png'),
        // 	show:false,
        // 	openType:'url',
        // 	url:'/pages/setting/share',
        // },
        // {
        // 	name:message.contactUs,
        // 	value:'Contact us',
        // 	image:require('static/image/icon/setting-icon-11.png'),
        // 	show:true,
        // 	openType:'url',
        // 	url:'/pages/common/contactus',
        // },
        {
          name:message.aboutUs,
          value:'About us',
          image:require('static/image/icon/setting-icon-12.png'),
          show:true,
          openType:'url',
          url:'/pages/common/aboutus',
        },
      ]
    }
  }

}
</script>

<style lang="scss" scoped>
page{
  background: #000000;
}
.fanli{
  @extend .linear-gradient-button;
  //border-radius: 60rpx 20rpx 60rpx 20rpx;
  // background-image:linear-gradient(60deg,#ff174d,#724685);
  padding:0px;
  padding-bottom: 0;
  overflow: hidden;
  .haoyou{
    font-size: 22rpx;
    padding: 0rpx 30rpx;
    color: #fff;
    background-image:linear-gradient(to right,#ff174d,#724685);
    border-radius: 20rpx;
  }
  .data{
    margin:0 6rpx;
    margin-top: 0rpx;
    background-color:rgba(255,255,255,.1) ;
    padding: 0;
    display: flex;
    justify-content: space-between;
  }
}

.setting-nav{
  .item{
    margin-bottom: 12rpx;
    padding:  26rpx 32rpx;
    border-radius: 12rpx;
    box-shadow: 0px 0px 8.9px 1.1px rgba(0, 0, 0, 0.05);
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-size: 32rpx;
    .image{
      width: 48rpx;
      height: 48rpx;
      margin-right: 17rpx;
    }

  }
}

// 弹出层列表
.popup-list{
  .popup-list-item{
    height: 96rpx;
    line-height: 96rpx;
    padding: 0 30rpx;
    font-size: 32rpx;
    position: relative;
    display: flex;
    align-items: center;
    &:before{
      content: "";
      position: absolute;
      left: 30rpx;
      right: 30rpx;
      bottom: 0;
      height: 2rpx;
      background-color: #242424;
    }
    &.active{
      background-color: #242424;
      &:after{
        content: "";
        width: 36rpx;
        height: 20rpx;
        background-image: url('../../static/image/icon/setting-icon-20.png');
        background-size: cover;
        position: absolute;
        right: 80rpx;
        top: 50%;
        margin-top: -10rpx;
      }
    }
  }
}

.button-base{
  background-image: linear-gradient(to right,#dd1d46,#f9577a);
  color: #fff;
}
.connect_btn{
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #1FA2FF), color-stop(55.21%, #12D8FA), to(#A6FFCB));
  background: -webkit-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: -o-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: linear-gradient(90deg, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
</style>
