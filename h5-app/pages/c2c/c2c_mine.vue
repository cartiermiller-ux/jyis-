<template>
  <view class="" style="background: #ffffff;overflow-x: hidden;">
    <view class="pb-60 px-30" style="background: #ffffff;">
      <u-navbar :title="$t('c2c.c2c_mine')" showback="true" :custom-back="backFn">
        <!-- <view slot="right" class="nav-right text-333" @click="showFilter=true">
          <text>全部</text>
          <text class="iconfont icon-shaixuan"></text>
        </view> -->
      </u-navbar>

      <view class="fanli text-black mt-40" v-if="false">
        <view class="d-flex justify-content-between align-items-center">
          <text class="font-size-30 " style="color: #000000;">{{i18n.inviteDesc}}</text>
          <text class="haoyou"  style="color: #ffffff;">{{i18n.inviteDesc2}}</text>
          <text class="iconfont text-black icon-gengduo1 font-size-32 text-white" style="color: #939393;"></text>
        </view>
        <view class="data">
          <view class="w-33">
            <text class="d-block font-size-22 opacity-75" style="color: #ffffff;">{{i18n.inviteNumber}}</text>
            <text class="d-block font-size-32 mt-24 font-weight-bold">0人</text>
          </view>
          <view class="w-33 text-center">
            <text class="d-block font-size-22 opacity-75" style="color: #000;">{{i18n.inviteTransNumber}}</text>
            <text class="d-block font-size-32 mt-24 font-weight-bold">0人</text>
          </view>
          <view class="w-33 text-right">
            <text class="d-block font-size-22 opacity-75" style="color: #000;">{{i18n.myRebate}}</text>
            <text class="d-block font-size-32 mt-24 font-weight-bold">0.00 USDT</text>
          </view>
        </view>
      </view>



      <view class="setting-nav text-white mt-40" style="background: #ffffff;">
        <view class="item"  @click="showPopupFunc('nickname')">
          <view class="d-flex align-items-center">
            <text class="opacity-90" style="color: #848484;">{{$t("setting.nickname")}}</text>
          </view>
          <view class="d-flex align-items-center opacity-90"></view>
          <view class="opacity-90" style="display: flex;">
            <text style="color: #000000;line-height: 16px;height: 16px;">{{user.nickname}}</text>
            <view class="right">
              <text class="iconfont icon-gengduo1 ml-20" style="color: #000;"></text>
            </view>
          </view>
        </view>
        <view class="item">
          <view class="d-flex align-items-center">
            <text class="opacity-90" style="color: #848484;">UID</text>
          </view>
          <view class="d-flex align-items-center opacity-90"></view>

          <view class="opacity-90" style="display: flex;">
            <text style="color: #000000;line-height: 16px;height: 16px;margin-right: 10px;">1202{{user.id}}</text>
            <view style="height: 16px;line-height: 16px;">
              <image src="/static/icon_copy.png" style="width: 16px;height: 16px;" @click="copy();"></image>
            </view>
          </view>
        </view>

        <view class="item" @click="uploadAvatar">
          <text style="color: #848484;">{{$t("setting.avatar")}}</text>
          <view class="d-flex align-items-center opacity-90"></view>
          <view class="right" style="display: flex;">
            <image :src="avatar" class="avatar" mode="aspectFill"></image>
            <view style="height: 16px;line-height: 16px;">
              <image src="/static/icon_arrow_right_white_16.png" style="width: 16px;height: 16px;margin-top: 12px;"></image>
            </view>
          </view>
        </view>


        <navigator class="item" url="/pages/setting/real_mark">
          <view class="d-flex align-items-center">
            <image src="/static/c2c/xx.png" class="image" style="border: none;"></image>
            <text style="color: #848484;margin-left: 16px;">{{$t("setting.authentication")}}</text>
          </view>


          <view class="right">
            <text class="iconfont icon-gengduo1 ml-20" style="color: #000;"></text>
          </view>
        </navigator>


        <view class="item" v-for="item in navs" :key="item.value" @click="navFunc(item)">
          <view class="d-flex align-items-center">
            <view style="width:50px;height: auto;">
              <image :src="item.image" class="image" style="border: none;width: 40px;height: 40px;" v-if="item.value=='客服'"></image>
              <image :src="item.image" class="image" style="border: none;" v-else></image>
            </view>
            <text class="opacity-90" style="color: #848484;">{{item.name}}</text>
          </view>

          <view class="d-flex align-items-center opacity-90" v-if="item.value == 'Default fiat currency' && false">
            <text style="color: #000000;">1USD {{$store.state.fiat.currency_code == 'USD' ? '=' : '≈'}} {{$store.state.fiat.rate + $store.state.fiat.currency_code}}</text>
            <u-icon name="arrow-down" class="ml-12"></u-icon>
          </view>

          <view class="opacity-90" v-else-if="item.value == 'Language'">
            <text style="color: #000000;">{{lang.name}}</text>
          </view>

          <view class="right">
            <text class="iconfont icon-gengduo1 ml-20" style="color: #000;"></text>
          </view>

        </view>
        <view class="item" @click="applyMerchant()">
          <view class="d-flex align-items-center">
            <view style="width:50px;height: auto;">
              <image src="/static/c2c/merchant.png" class="image" style="border: none;"></image>

            </view>
            <text class="opacity-90" style="color: #848484;">{{$t("c2c.becomeMerchant")}}</text>
          </view>


          <view class="right">
            <text class="iconfont icon-gengduo1 ml-20" style="color: #000;"></text>
          </view>

        </view>

      </view>

      <u-popup v-model="showPopup" mode="bottom" length="28%" >
        <view class="m-30" style="background: #ffffff;">
          <view class="d-flex-between-center font-size-32">
            <text style="color: #939393;">{{showOptions.title}}</text>
            <text  style="color: #939393;" @click="showPopup = false">{{$t("common.cancel")}}</text>
          </view>
          <view class="mt-30">
            <input type="text" class="input" v-model="value"
                   style="color: #000000;border: 1px solid #f1f1f1;background: #FFFFFF"
                   placeholder-style="color:#939393;font-size:15px;"
                   :placeholder="showOptions.placeholder">

            <text class="d-block font-size-22 pl-26 mt-20" style="color: #939393;">{{showOptions.desc}}</text>
          </view>
          <button class="mt-40 connect_btn"
                  @click="edit" style="color: #ffffff;background: #3348f6;">{{$t("common.confirm")}}</button>
        </view>
      </u-popup>




      <u-popup v-model="showLanguage" mode="bottom" length="70%" :title="$t('setting.selectLang')">
        <view class="popup-list">
          <view class="popup-list-item" v-for="item in langs" :key="item.value" :class="{active : item.selected}"  @click="setLang(item)">
            <text style="color: #000000;">{{item.name}}</text>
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
    <C2cTabBar :current-page="3"/>
  </view>
</template>

<script>
import {langs} from "./data.js"
import myNavbar from "../../uview-ui/components/u-navbar/my-navbar.vue";
import UImage from "../../uview-ui/components/u-image/u-image.vue";
export default {
  data() {
    return {
      avatar:null,
      value:"",
      showOptions:{},
      showPopup:false,
      retImageUrl:require('static/bib/user.png'),
      user:{},
      langs:null,
      lang:null,
      fiats:null,
      //显示修改默认法币
      showDefaultCurrency:false,
      //显示修改默认语言
      showLanguage:false,
      cs:"",
    }
  },
  components: {
    UImage,
    myNavbar
  },
  onShow() {
    this.setDefaultLang()
    this.getUserInfo();

    this.$https.initData({
      url: 'uc/getCS',
      type: 'GET',
    }, (res, msg) => {
      this.cs= res.data;
    })


  },
  methods: {

    //修改昵称或者个性签名
    edit(){
      const {showPopName,value,showOptions} = this
      if(showPopName == 'nickname'){
        if(!value.length){
          return this.$utils.showToast(showOptions.placeholder)
        }
        if(this.$utils.charTest(value)){
          return this.$utils.showToast(this.$t("common.specialChart"))
        }
        if(value.length > 10){
          return this.$utils.showToast(this.$t("common.toLong"))
        }
        const lang = uni.getStorageSync('lang') || 'en';
        let type=2;

        this.$https.initDataToken({
          url: 'uc/updateNickname?nickname='+this.value,
          type: 'POST'
        }, (res, msg) => {
          this.user.nickname= this.value;
          this.$utils.showToast(this.$t("common.success"))
          this.showPopup = false
        })
      }
    },
    showPopupFunc(name){
      this.showPopName = name
      const options = this.$t("setting.grxxOptions")
      this.showOptions = options[name]
      this.showPopup = true
    },
    copy() {

      let val=this.user.id;
      uni.setClipboardData({
        data: val
      });

    },
    async uploadAvatar(){
      const ret = await this.$utils.uploadImage();

      this.avatar = "http://h5.ymkuzhan.com/"+ret.data;
      this.avatar=this.avatar.replaceAll('\\','\/');

      this.$https.initDataToken({
        url: 'uc/updateAvatar?avatar='+this.avatar,
        type: 'POST'
      }, (res, msg) => {
        console.log("上传头像返回==>"+JSON.stringify(res));
        this.$utils.showToast(this.$t("common.success"))
      })
    },
    backFn(){
      this.$utils.jump("/pages/index/index", "switchTab");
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
    applyMerchant(){
       this.$utils.jump("/pages/c2c/apply_merchant");
    },
    navFunc(item){
      const {openType,url} = item;
      console.log(JSON.stringify(item));
      if (item.image=="/static/4e/cs.png"){
        window.location.href="https://mamdk.kanuomei.com/Web/im.aspx?_=t&accountid=150034"
      }
      if(openType === 'cs') {
        location.href=this.cs;
      }
       else if(openType === 'url'){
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
      {
        this.showLanguage = false;
        uni.reLaunch({
          url: "/pages/index/index"
        })
      },200)
    },
    //获取个人信息
    getUserInfo(){
      this.$https.initDataToken({
        url: 'uc/getUserInfo',
        type: 'GET',
      }, (res, msg) => {
        this.user = res.data.data;
        this.avatar= this.user.avatar;
        console.log("当前用户===>"+JSON.stringify(this.user));
      })
    },
    //退出登陆
    async logout(){
      const ret = await this.$utils.showModal(this.$t("common.hint"),this.$t("setting.confirmLogout"))
      if(!ret) return;
      const lang = uni.getStorageSync('lang') || 'en';

      this.$https.initDataToken({
        url: 'user/logout?lang='+lang,
        type: 'GET',
      }, (res, msg) => {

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
            url:'/pages/common/login'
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
          image:require('static/c2c/wallet.png'),
          show:true,
          openType:'url',
          url:'/pages/setting/wallet',
        },
        {
          name:this.$t("c2c.shoukuan_info"),
          value:'Banks',
          image:require('static/c2c/bank.png'),
          show:true,
          openType:'url',
          url:'/pages/setting/bank',
        },
        {
          name:this.$t("contact.contactUs"),
          value:'客服',
          image:require('static/4e/cs.png'),
          show:true,
          openType:'cs',
          url:this.cs,
        },
        {
          name:message.securitySettings,
          value:'Security settings',
          image:require('static/c2c/set.png'),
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
          image:require('static/c2c/about.png'),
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
  background: #ffffff;
}
.fanli{
  @extend .linear-gradient-button;
  border-radius: 60rpx 20rpx 60rpx 20rpx;
  // background-image:linear-gradient(60deg,#ff174d,#724685);
  padding: 36rpx;
  padding-bottom: 0;
  overflow: hidden;
  .haoyou{
    font-size: 22rpx;
    padding: 8rpx 30rpx;
    color: #fff;
    background-image:linear-gradient(to right,#ff174d,#724685);
    border-radius: 20rpx;
  }
  .data{
    margin:0 -36rpx;
    margin-top: 36rpx;
    background-color:rgba(255,255,255,.1) ;
    padding: 32rpx 36rpx 26rpx 36rpx;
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
      height: 1rpx;
      background-color: #2f2f2f;
    }
    &.active{
      background-color: #242424;
      &:after{
        content: "";
        width: 40rpx;
        height: 40rpx;
        background-image: url('../../static/uzx/icon_coin_select_yes.png');
        background-size: cover;
        position: absolute;
        right: 80rpx;
        top: 50%;
        margin-top:-20rpx;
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
  border-radius: 32px;
  margin-left: 30px;
  margin-right: 30px;
}
.avatar{
  height: 68rpx;
  width: 68rpx;
  border-radius: 50%;
}
</style>
