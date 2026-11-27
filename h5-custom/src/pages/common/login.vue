<template>
  <view class="login-wrap"  style="background: #000000;overflow: hidden;">



    <view class="login-container text-white">

      <view style="display: flex;justify-content: space-between;margin: 10px;">
        <view>

          <image src="/static/hc/close.png" style="width: 30px;height: 30px;" @click="homeFn"></image>


        </view>
        <view>
          <image src="/static/hc/cs.png" @click="csFn"

                 style="width: 24px;height: 24px;text-align: center"></image>
        </view>
      </view>






      <view class="d-flex-between-center"  style="margin-top:0px;">
        <text class="d-block font-size-48 my-8 font-weight-bold linear-gradient-text" style="line-height: 66rpx;color: #ffffff;">{{i18n.login}}</text>
        <text class="font-size-32" @click="showLanguage=true" style="color: #000000;">{{i18n.selectLang}}</text>
      </view>
      <view>
        <!-- 邮箱/手机/用户名 -->
        <view class="login-input-group">
          <input type="text" v-model="user_string" class="login-input"
                 style="color: #ffffff;padding-left: 10px;border-radius: 10px;" placeholder-style="color:#939393"

                 :placeholder="'Email/'+i18n.account" confirm-type="next" @confirm="passwordFocus=true">
        </view>
        <view class="login-input-group">
          <input type="text" v-model="password" :focus="passwordFocus"
                 style="color: #ffffff;padding-left: 10px;border-radius: 10px;" placeholder-style="color:#939393"
                 value="123456"
                 @blur="passwordFocus=false" class="login-input" :placeholder="i18n.password" :password="true" @confirm="login">
        </view>

        <view class="mt-30 d-flex-between-center">
          <view class="d-flex align-items-center ">
            <text class="iconfont text-secondary mr-12"  :style="rememberPassword? 'color:#ffffff':'' "
                  :class="rememberPassword ? 'icon-checkbox-ok' : 'icon-checkbox'" @click="rememberPasswordFunc"></text>
            <text style="color: #909090;margin-left: 5px;">{{i18n.rememberPassword}}</text>
          </view>
          <!-- <navigator class="text-warning" url="/pages/common/forget">
            {{i18n.forgetPassword}}
          </navigator> -->
        </view>

        <view class="login-btn-group">
          <view class="d-flex mt-60 mb-16" style="color: #909090;">
            {{i18n.noaccount}}&nbsp;
            <navigator url="/pages/common/register" class="ml-4" style="color: #ffffff;font-weight: 700;margin-left: 15px;"><p style="margin-left: 5px;padding-top: 1px;">{{i18n.register}}</p></navigator>
          </view>
          <button class="warning-button"  style="color: #000000;margin-top: 20px;border-radius: 40px;background: #c5ff30;font-size: 16px;font-weight: 700;"
                  @click="login">{{i18n.login}}</button>
        </view>
      </view>
    </view>

    <view class="kefu" @click="$utils.jump('/pages/kefu/index')" v-if="false">
      <image src="../../static/image/icon/home-nav-14.png" style="width: 36rpx;height: 41rpx;"></image>
    </view>

    <!-- 选择语言的popup -->
    <u-popup v-model="showLanguage" mode="bottom" length="85%" :title="i18n.selectLang">
      <view class="popup-list">
        <view class="popup-list-item" v-for="item in langs" :key="item.value" :class="{active : item.selected}"
              @click="setLang(item)">
          <text>{{item.name}}</text>
        </view>
      </view>
    </u-popup>
  </view>
</template>
<script>
import {langs} from "./../setting/data.js"
export default {
  data() {
    return {
      cs:"",//客服地址
      logo1:"",
      logo2:"",
      password: "",
      user_string: "",
      showLanguage:false,
      langs: null,
      passwordFocus: false,
      rememberPassword:uni.getStorageSync('rememberPassword') || false
    };
  },
  onLoad() {
    const _this = this
    uni.setNavigationBarTitle({
      title:_this.$t("common.login")
    });

    let lang=uni.getStorageSync("lang")||"en";
    // var lang0 = navigator.language;这里只能H5使用
    // if (lang0=="zh-CN"||lang0=="zh"){
    //   lang="zh";
    // }
    // if (lang0=="en-US"||lang0=="en"){
    //   lang="en";
    // }
    // if (lang0=="vi-VN"||lang0=="vi") {  //越南
    //   lang="vi";
    // }
    // if (lang0=="th-TH"||lang0=="th") {  //泰国
    //   lang="th";
    // }
    // if (lang0=="id-ID"||lang0=="id") {  //泰国
    //   lang="id";
    // }

    // this._i18n.locale = lang;
    // this.lang = lang;
    // uni.setStorageSync('lang', lang);
    // this.$store.commit('setLang', lang);

    this.$https.initData({
      url: 'uc/getCS',
      type: 'GET',
    }, (res, msg) => {
      this.cs= res.data;
    })

  },
  onShow() {
    this.setDefaultLang()
  },
  computed: {
    i18n() {
      return this.$t("common")
    }
  },
  methods: {
    csFn(){
      location.href=this.cs;
    },
    homeFn(){
      uni.reLaunch({
        url: "/pages/index/index"
      })
    },
    setDefaultLang() {
      let lang = uni.getStorageSync("lang");


      console.log('当前运行环境是H5  lang=>'+lang);
      let lang0 = navigator.language;
      if (lang0=="zh-CN"||lang0=="zh"){
        lang="zh";
      }
      if (lang0=="en-US"||lang0=="en"){
        lang="en";
      }
      if (lang0=="vi-VN"||lang0=="vi") {  //越南
        lang="vi";
      }
      if (lang0=="th-TH"||lang0=="th") {  //泰国
        lang="th";
      }
      if (lang0=="id-ID"||lang0=="id") {  //泰国
        lang="id";
      }





      let langsData = langs.map(el => {
        el.selected = false
        return el
      })

      const has = langsData.findIndex(item => item.value == lang)
      langsData[has].selected = true
      this.langs = langsData
    },
    //设置语言
    setLang(item) {
      let langs = this.langs.map(el => {
        el.selected = false
        if (el.value === item.value) el.selected = true
        return el
      })
      this.langs = langs
      this._i18n.locale = item.value
      this.lang = item
      uni.setStorageSync('lang', item.value)
      this.$store.commit('setLang', item.value)

      setTimeout(() => {
        this.showLanguage = false
      }, 200)
    },
    login() {
      this.$u.throttle(async () => {
        let {
          user_string,
          password
        } = this
        if (!user_string) {
          this.$utils.showToast(this.i18n.plsInputUsername)
          return false
        }
        if (!password) {
          this.$utils.showToast(this.i18n.passwordPlaceholder)
          return false
        }
        if(this.$utils.charTest(user_string) || this.$utils.charTest(password) ){
          this.$utils.showToast(this.$t("common.specialChart"))
          return false
        }
        let lang = uni.getStorageSync('lang') || 'en';
        //
        user_string = this.user_string.trim();

        let data = {};
        data["email"] = user_string;
        data["password"] = this.password;
        //data["lang"] = lang;

        this.$https.initData({
          url: 'uc/v2/login',
          data,
          type: 'POST'
        }, (res, msg) => {
          console.log("login.vue登录返回===>"+JSON.stringify(res));
          //{"data":null,"code":500,"message":"用戶名或密碼不正確","user":null,"state":null,"money":null,"totalPage":null,"totalElement":null}
          let data=res.data;
          let token=data.Authorization;
          let uid= data.id;
          uni.setStorageSync('uid',uid);

          uni.setStorageSync('token',token);
          uni.setStorageSync('loginAccount',user_string);

          uni.setStorageSync('walletAddress',user_string);
          this.$store.commit('setToken',token);
          this.$utils.showToast(this.i18n.login_success)
          if (this.rememberPassword) {
            uni.setStorageSync('loginAccount', user_string)
            uni.setStorageSync('loginPassword', password)
          } else {
            //uni.removeStorageSync('loginAccount')
            //uni.removeStorageSync('loginPassword')
          }
          let lang = uni.getStorageSync('lang') || 'en';


          setTimeout(() => {
            uni.reLaunch({
              url: "/pages/index/index"
            })
          }, 1200)



        })






      }, 1000)
    },
    rememberPasswordFunc(){
      this.rememberPassword = !this.rememberPassword
      uni.setStorageSync('rememberPassword',this.rememberPassword)
    }
  }
}
</script>
<style lang="scss" scoped>
.login-wrap {
  height: 100vh;
  background-color: #000000;

  .login-container {
    position: fixed;
    left: 10px;
    right: 10px;
    bottom: 20px;
    top: 50px;
    padding: 40rpx;
    padding-bottom: 20rpx;
    //background-color: $uni-color-black;
    border-radius: 10px;
    min-height: 55vh;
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
    color: #666;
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
      background-color: #f1f1f1;
      color: #000000;
      font-weight: 700;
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
input::placeholder{
  color: #939393;
}
.connect_btn{
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #c5ff30), color-stop(55.21%, #c5ff30), to(#c5ff30));
  background: -webkit-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: -o-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: linear-gradient(90deg, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
.login-input:hover,.login-input:focus{
  border: 1px solid #e1e1e1;
}
.login-input{
  background: #242424;
}
</style>
