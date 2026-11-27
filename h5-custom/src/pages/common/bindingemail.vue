<template>
  <view class="login-wrap"  style="background: #ffffff;">


    <view style="display: flex;justify-content: space-between;margin: 20px;">
      <view>

        <image src="/static/uzx/icon_wrong_mark_white_24.png" style="width: 30px;height: 30px;" @click="homeFn"></image>


      </view>
      <view>

      </view>
    </view>

    <view class="login-container text-white"  style="margin-top: -20px;">


      <view class="d-flex-between-center" style="margin-top: 20px;">
        <text class="d-block font-size-48 my-8 font-weight-bold linear-gradient-text"
              style="line-height: 66rpx;color: #000000;">{{$t('bind_email')}}</text>
        <text class="font-size-32 opacity-75" style="color: #000000;"></text>
      </view>








      <view class="">
        <!-- 手机和邮箱 -->
        <view class="login-input-group d-flex" style="background: #ffffff;border-radius: 10px;">




          <input type="text" v-model="usestring" class="login-input" placeholder-style="color:#939393"
                 style="color: #000000;padding-left: 10px;"
                 :placeholder="i18n.email">

        </view>
        <!-- 验证码 -->
        <block>
          <view class="login-input-group" v-if="loginActive != 2"  style="background: #ffffff;border-radius: 10px;">

            <input type="text" v-model="code" class="login-input"  placeholder-style="color:#939393"
                   style="color: #000000;padding-left: 5px;"
                   :placeholder="i18n.emailcodePlaceholder">

            <view class="send-code-button connect_btn" :class="hasSend ? 'send' : ''" @click="getCode">
              <text class="d-block h-100 w-100" v-if="!hasSend">{{i18n.send}}</text>
              <text class="d-block h-100 w-100 text-white" v-else>{{seconds}}s</text>
            </view>
          </view>
        </block>









        <view class="login-btn-group" style="margin-top: 10px;">

          </view>
          <button class="warning-button connect_btn"  style="color: #ffffff;margin-top: 30px;border-radius: 40px;background: #3348f6;"
                  @click="register">{{$t('common.confirm')}}</button>
        </view>
      </view>
    </view>







  </view>
</template>

<script>
import {langs} from "./../setting/data.js"

import USelect from "../../uview-ui/components/u-select/u-select.vue";
export default {
  components: {USelect},
  data() {
    return {
      phone:'',
      showFromList:false,
      area:"+1",
      fromAccounts:[{text:'1'},{text:'86'},{text:'84'},{text:'66'},{text:'62'}],
      mobile_must:"",
      invite_code_must:"",
      logo1:"",
      logo2:"",
      langNew:'',
      usestring: '',
      password: '',
      re_password:"",
      invitecode:"",
      code:"",
      // 当前是那种注册方式
      loginActive: 1,
      // 是否已发送验证码
      hasSend:false,
      area_code:null,
      seconds:120,
      secondsInterval:null,
      showLanguage:false,
      langs: null,
      regNavList2:[],
    };
  },
  onLoad(options) {
    const {extension_code} = options;
    //console.log("extension_code=>"+extension_code);
    if(extension_code) {
      this.invitecode = extension_code;
    }


    //getAppConfig: () => vm.$u.get("/getAppConfig?key=invite_code_must"),
    this.$https.initData({
      url: 'getRegConfig',
      type: 'GET'
    }, (res, msg) => {

      this.mobile_must=res.mobile_must;

      this.invite_code_must=res.invite_code_must;


    })



    const _this = this
    uni.setNavigationBarTitle({
      title:_this.$t("common.register")
    })

    const systemInfo = uni.getSystemInfoSync();
    if (systemInfo.platform === 'h5' || systemInfo.platform === 'webview') {
      console.log('当前运行环境是H5');
      let lang = "en";
      var lang0 = navigator.language;
      if (lang0 == "zh-CN" || lang0 == "zh") {
        lang = "zh";
      }
      if (lang0 == "en-US" || lang0 == "en") {
        lang = "en";
      }
      if (lang0 == "vi-VN" || lang0 == "vi") {  //越南
        lang = "vi";
      }
      if (lang0 == "th-TH" || lang0 == "th") {  //泰国
        lang = "th";
      }
      if (lang0 == "id-ID" || lang0 == "id") {  //泰国
        lang = "id";
      }
      this._i18n.locale = lang;

      uni.setStorageSync('lang', lang);
      this.$store.commit('setLang', lang);
    }


    this.langNew = uni.getStorageSync("lang")||"en";

    // this.$https.initData({
    //   url: 'logo',
    //   type: 'GET'
    // }, (res, msg) => {
    //   //console.log(JSON.stringify(res));
    //   let message=res;
    //   this.logo1=message[0].value;
    //   this.logo2=message[1].value;
    // })

  },
  onShow() {
    this.area_code = uni.getStorageSync('area_code') || "+86"
    this.setDefaultLang()
  },
  methods:{
    homeFn(){
      uni.reLaunch({
        url: "/pages/index/index"
      })
    },
    clickFromActionSheet(i){
      this.area= this.fromAccounts[i].text;
      console.log("i==>"+i);
    },
    setDefaultLang() {
      let langsData = langs.map(el => {
        el.selected = false
        return el
      })
      const lang = this.$store.state.lang || 'en'
      const has = langsData.findIndex(item => item.value === lang)
      langsData[has].selected = true
      this.langs = langsData;

      if (lang==="zh") {
        this.area = this.fromAccounts[1].text;
      }
      if (lang==="vi") {
        this.area = this.fromAccounts[2].text;
      }
      if (lang==="th") {
        this.area = this.fromAccounts[3].text;
      }
      if (lang==="id") {
        this.area = this.fromAccounts[4].text;
      }

    },
    //设置语言
    setLang(item) {
      let langs = this.langs.map(el => {
        el.selected = false
        if (el.value == item.value) el.selected = true
        return el
      })
      this.langs = langs
      this._i18n.locale = item.value
      //this.lang = item
      uni.setStorageSync('lang', item.value)
      this.$store.commit('setLang', item.value)

      this.langNew=item.value;

      //location.reload();

      setTimeout(() => {
        this.showLanguage = false
      }, 200);

      //
      const lang = this.$store.state.lang || 'en'
      if (lang==="en") {
        this.area = this.fromAccounts[0].text;
      }
      if (lang==="zh") {
        this.area = this.fromAccounts[1].text;
      }
      if (lang==="vi") {
        this.area = this.fromAccounts[2].text;
      }
      if (lang==="th") {
        this.area = this.fromAccounts[3].text;
      }
      if (lang==="id") {
        this.area = this.fromAccounts[4].text;
      }



    },
    //发送验证码
    getCode(){
      // 设置节流,防止频繁点击
      this.$u.throttle(()=>{
        const {usestring,hasSend,i18n} = this

        if(hasSend) return

          //如果是邮箱
          if(!this.$u.test.email(usestring) || !usestring){
            this.$utils.showToast(i18n.plsInputEmail)
            return false
          }

        //发送接口

        console.log("-发送接口Email--");

        let data={email:usestring,lang:"zh_CN"};
        //
        this.hasSend = true
        this.secondsInterval = setInterval(() => {
          this.seconds = this.seconds - 1
          if (this.seconds === 0) {
            clearInterval(this.secondsInterval)
            this.hasSend = false
            this.seconds = 120
          }
        }, 1000)

        //
        this.$https.initData({
          url: 'uc/bind/email/codeV2',
          type: 'POST',
          data
        }, (res, msg) => {
          this.$utils.showToast(res);
          //倒计时

        })


      },1000)
    },
    async register(){
      let {usestring,code,i18n} = this

        //如果是邮箱
        if(!this.$u.test.email(usestring) || !usestring){
          this.$utils.showToast(i18n.plsInputEmail)
          return false
        }





      const lang = uni.getStorageSync('lang') || 'en';

      let params = {};
      params["email"] = usestring;

      params["code"] = code;

      let url="uc/binding/emailV2?email="+usestring+"&code="+code;
      this.$https.initDataToken({
        url: url,
        type: 'POST'
      }, (res, msg) => {
        console.log("email绑定返回"+JSON.stringify(res));
        this.$utils.showToast(res.message)

        setTimeout(() => {
          uni.reLaunch({
            url: "/pages/index/index"
          })
        }, 1200)


      })

    }
  },
  computed: {
    i18ncommon() {
      return this.$t("common")
    },
    lang() {
      return lang
    },
    i18n() {
      return this.$t("common")
    },

    regNavList() {
      return [
        {
          name: this.$t('common').account
        },
        {
          name: this.$t('common').email
        }
      ]
    }








  }
}
</script>

<style lang="scss">
page{
  background: #000000;
}
.login-wrap {
  height: 240vh;
  background-color: #ffffff;

  .login-container {
    position: fixed;
    left: 10px;
    right: 10px;
    bottom: 20px;
    top: 100px;
    padding: 40rpx;
    padding-bottom: 20rpx;
    //background-color: $uni-color-black;
    border-radius: 10px;
    min-height: 55vh;
  }
}

.send-code-button{
  position: absolute;
  height: 58rpx;
  line-height: 58rpx;
  @extend .font-size-28;
  border-radius: 20rpx;
  background-color: $uni-color-warning;
  padding: 0 40rpx;
  right: 0;
  bottom: 8rpx;
  transition: all .3s ease 0s;
  color: #000000;
  &.send{
    background-color: rgba(0,0,0,.05);
    color: #333;
  }
}

// 弹出层列表
.popup-list {
  .popup-list-item {
    height: 96rpx;
    line-height: 96rpx;
    padding: 0 30rpx;
    @extend .font-size-32;
    position: relative;
    display: flex;
    align-items: center;
    color: #939393;
    &:before {
      content: "";
      position: absolute;
      left: 30rpx;
      right: 30rpx;
      bottom: 0;
      height: 2rpx;
      //background-color: #000000;
    }

    &.active {
      background-color: #000000;
      color: #ffffff;
      &:after {
        content: "";
        width: 36rpx;
        height: 36rpx;
        background-image: url('./../../static/uzx/icon_coin_select_yes.png');
        background-size: cover;
        position: absolute;
        right: 80rpx;
        top: 50%;
        margin-top: -10rpx;

      }
    }
  }
}

.connect_btn{
  background: #c0dd2b;

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}

.tran_btn{
  background: #c0dd2b;
  border-radius: 20px;
  text-align: center;
  color: #000000;


}
.login-input:hover,.login-input:focus{
  border: 1px solid #1a1a1a;
}
.login-input{
  border: 1px solid #ccc;
  border-radius: 8px;
}

</style>
