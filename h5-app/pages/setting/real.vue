<template>
  <view class="text-white"  style="overflow-x: hidden;">
    <u-navbar :title="i18n.authentication" showback="true"></u-navbar>
    <!-- 初级认证 -->
    <view class="p-30 m-30 box-shadow bg-black border-radius-20" >


      <view class="mt-20">
        <text class="d-block font-size-28" style="color: #666;">{{ i18n.real_name }}</text>
        <view class="login-input-group mt-10" style="border: 1px solid #fafafa;">
          <input type="text" v-model="form1.name" class="login-input" :disabled="form1.disabled"
                 style="color: #000000;border: 1px solid #e1e1e1;border-radius: 4px;"
                 :placeholder="$t('setting.plsIptName')" placeholder-style="color:#939393;">
        </view>
      </view>
      <view class="mt-30">
        <text class="d-block font-size-28" style="color: #666;">{{ i18n.idcard }}/{{i18n.passport}}</text>
        <view class="login-input-group mt-10">
          <input type="text" v-model="form1.card_id" class="login-input" :disabled="form1.disabled"
                 style="color: #000000;border: 1px solid #e1e1e1;border-radius: 4px;"
                 :placeholder="$t('setting.plsIptCorrectIdcard')" placeholder-style="color:#939393;">
        </view>
      </view>

    </view>

    <view class="p-30 m-30 box-shadow border-radius-20">


      <view class="text-center">
        <view class="d-flex justify-content-around mt-30">
          <view class="">
            <view class="upload-wrap" @click="uploadImage('front')">
              <u-icon name="plus" size="40" v-if="!form2.front_pic"  style="color: #000000"></u-icon>
              <image class="w-100 h-100" :src="form2.front_pic" mode="aspectFill" v-else></image>
            </view>
            <text class="d-block mt-20">{{ i18n.uploadIdcardFront }}</text>
          </view>
          <view class="">
            <view class="upload-wrap" @click="uploadImage('reverse')">
              <u-icon name="plus" size="40" v-if="!form2.reverse_pic" style="color: #000000"></u-icon>
              <image class="w-100 h-100" :src="form2.reverse_pic" mode="aspectFill" v-else></image>
            </view>
            <text class="d-block mt-20">{{ i18n.uploadIdcardReverse }}</text>
          </view>
        </view>
      </view>


      <button class="mt-50 py-0 connect_btn" @click="submit2"
              style="color: #000000;border-radius: 22px;">{{ $t("common.confirm") }}
      </button>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      retImageUrl:'',
      type: '1',
      real: {},
      types: [],
      form1: {
        id_type: 0,
        name: '',
        card_id: '',
        disabled: false
      },
      form2: {
        front_pic: '',
        reverse_pic: "",
        disabled: false
      }
    };
  },
  onLoad(options) {
    const {type} = options
    this.type = type || '1'
    this.types = [
      this.i18n.idCard,
      this.i18n.passport,
      this.i18n.driverLicense
    ]
  },
  onShow() {
    //检查认证状态
    this.getUserRealState()
  },
  methods: {
    //{"real_status":1,"review_status":2,"advanced_review_status":0,"real_data":{"id":239,"user_id":596,"name":"忽必烈","card_id":"1000000000000","create_time":1704529576,"review_status":2,"review_time":0,"front_pic":"","reverse_pic":"","hand_pic":"","remark":null,"certificate_type":0,"advanced_user":0}}
    getUserRealState() {

      this.$https.initDataToken({
        url: 'uc/approve/real/detail',
        type: 'POST',
      }, (res, msg) => {
        console.log(JSON.stringify(res));
        let data= res.data;
        data=data.data;
        let id= data.id;
        if (id>0){
          let auditStatus= data.auditStatus;
          if (auditStatus==1){
            //this.$utils.showToast("Real name authentication review in progress");
            // setTimeout(() => {
            //   uni.navigateBack({
            //     delta: 1
            //   })
            // }, 1200)
          }

        }


      })
    },
    //提交初级认证
    submit1() {
      let lang = uni.getStorageSync('lang') || 'en';
      this.$u.throttle(() => {
        const {form1, i18n} = this
        if (!form1.name) {
          this.$utils.showToast(i18n.plsIptName)
          return false
        }
        if (this.$utils.charTest(form1.name)) {
          this.$utils.showToast(this.$t("common.specialChart"))
          return false
        }
        if (!form1.card_id || form1.card_id.length < 6) {
          this.$utils.showToast(i18n.plsIptCorrectIdcard)
          return false
        }

        let data = {
          id_type: form1.id_type,
          name: form1.name,
          card_id: form1.card_id,
          real_type: 1,
          lang: lang
        };
        this.$https.initDataToken({
          url: 'user/primary_certification',
          type: 'POST',
          data
        }, (res, msg) => {
          this.$utils.showToast(res)
          setTimeout(() => {
            uni.navigateBack({
              delta: 1
            })
          }, 1200)
        })

      }, 1200)
    },
    //上传图片
    uploadImage(type) {
      if (this.form2.disabled) return
      this.$utils.uploadImage().then(res => {
        console.log("照片返回=>"+JSON.stringify(res));
        if (type === 'front') {
          this.form2.front_pic = "http://h5.ymkuzhan.com/"+res.data;
        } else if (type === 'reverse') {
          this.form2.reverse_pic = "http://h5.ymkuzhan.com/"+res.data;
        }
      })
    },
    submit2() {


      if (!this.form2.front_pic) {
        this.$utils.showToast(this.$t("common.pls") + this.i18n.uploadIdcardFront)
        return false
      }
      if (!this.form2.reverse_pic) {
        this.$utils.showToast(this.$t("common.pls") + this.i18n.uploadIdcardReverse)
        return false
      }

      let realName= this.form1.name;
      let idCard= this.form1.card_id;
      let idCardFront= this.form2.front_pic;
      let idCardBack= this.form2.reverse_pic;
      let handHeldIdCard= "https://test.com/";

      this.$https.initDataToken({
        url: 'uc/approve/real/name?realName='+realName+'&idCard='+idCard+'&idCardFront='+idCardFront+'&idCardBack='+idCardBack+'&handHeldIdCard='+handHeldIdCard,
        type: 'POST'
      }, (res, msg) => {

        console.log("提交返回==>"+JSON.stringify(res));
        let  data= res.data;
        let code=data.code;
        if (code==0){
          this.$utils.showToast("Real name authentication application successful, please wait for audit");
          setTimeout(() => {
            uni.switchTab({
              url: '/pages/index/index'
            })
          }, 1200)
        }





      })

    }
  },
  computed: {
    i18n() {
      return this.$t("setting")
    }
  }
}
</script>

<style lang="scss" scoped>
page{
  background: #ffffff;
}
.connect_btn{
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #1FA2FF), color-stop(55.21%, #12D8FA), to(#A6FFCB));
  background: -webkit-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: -o-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: linear-gradient(90deg, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
}
</style>
