<template>
  <view class="text-white"  style="overflow-x: hidden;">
    <u-navbar :title="$t('feedback')" showback="true" style="color: #000000;"></u-navbar>
    <view class="list">


      <view class="border-radius-20 mt-20 d-flex justify-content-center align-items-center" id="imgID"
            style="width: 100%;height: 400rpx;background: #f8f8f8;" @click="uploadAvatar">
        <image :src="imgUrl" style="width: 100%;height: 100%;" v-if="imgUrl" class="border border-radius-20"></image>
        <u-icon name="plus" size="50" color="#000000" v-else></u-icon>
      </view>




      <view class="item"  style="color: #fff;display: flex;flex-direction: column;">
        <text style="color: #000;opacity: 0.6;">{{$t("c2c.connect")}}</text>
        <view>
          <input type="text" v-model="contact" class="login-input"
                 style="color: #000000;background: #f8f8f8;width: 100%;padding-left: 5px;
                 border-radius: 10px;" placeholder-style="color:#939393;padding-left: 3px;"
                 :placeholder="$t('c2c.connect')"
                 confirm-type="next">
        </view>
      </view>
      <view class="item" style="margin-top: 50px;">
        <text style="color: #000;opacity: 0.6;">{{$t("feedback")}}</text>
      </view>

      <view class="uni-textarea">
        <textarea v-model="remark"
                  style="color: #000;background: #f8f8f8;width: 100%;border-radius: 8px;margin-top: 5px;padding-top: 5px;padding-left: 5px;"
                  placeholder-style="color:#939393;padding-left: 5px;"
                  :placeholder="$t('feedback_content')"/>
      </view>


      <!-- <view class="item">
        <text>{{$t("setting.authentication2")}}</text>
        <view class="right">
          <text v-if="real.advanced_review_status == 0" class="text-error">{{i18n.noaudit}}</text>
          <text v-else-if="real.advanced_review_status == 1" class="text-warning">{{i18n.auditing}}</text>
          <text v-else-if="real.advanced_review_status == 2" class="text-success">{{i18n.hasaudit}}</text>
          <text class="iconfont icon-gengduo1 ml-20"></text>
        </view>
      </view> -->
    </view>
    <view class="login-btn-group" style="display: flex;justify-content: center;align-items: center;padding: 20px;">
    <button class="warning-button"
            style="color: #ffffff;width: 100%;height: 50px;line-height: 50px;
            border-radius: 35px;background: #3348f6;font-size: 18px;font-weight: 700;"
            @click="saveFn">{{$t("submit")}}</button>
    </view>

  </view>
</template>

<script>
export default {
  data() {
    return {
      contact:"",
      remark:"",
      title:"",
      imgUrl:"",
      signature:'signature',
      showPopup:false,
      showOptions:{},
      value:'',
      //展示选择相册还是相机
      showPhotoTypeSelect:false,
      real:{},
      showPopName:null
    };
  },
  onShow() {

  },
  methods:{

    showPopupFunc(name){
      this.showPopName = name
      const options = this.$t("setting.grxxOptions")
      this.showOptions = options[name]
      this.showPopup = true
    },
    showPhotoFunc(index){
      const sourceType = index == 0 ? ['camera'] : ['album']
      uni.chooseImage({
        count: 1, //默认9
        sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
        sourceType, //从相册选择
        success: function (res) {

        }
      });
    },
    async uploadAvatar(){
      const ret = await this.$utils.uploadImage();
      console.log("上传图片返回==>"+JSON.stringify(ret));
      this.imgUrl="http://h5.ymkuzhan.com/"+ret.data;

    },
    //修改昵称或者个性签名
    saveFn(){
      const {showPopName,value,showOptions} = this

        if(this.title==null||this.title.length==0){
          //return this.$utils.showToast("Please enter title")
        }

        if(this.remark==null||this.remark==""){
          return this.$utils.showToast(this.$t('feedback_content'))
        }
        const lang = uni.getStorageSync('lang') || 'en';
        let data={};
        this.$https.initDataToken({
          url: 'uc/feedback?title='+this.title+'&remark='+this.remark+'&contact='+this.contact+'&imgUrl='+this.imgUrl,
          type: 'POST',
          data
        }, (res, msg) => {
          this.$utils.showToast(this.$t("common.success"))
          setTimeout(() => {
            uni.reLaunch({
              url: "/pages/index/index"
            })
          }, 1200)


        })

    }
  },
  computed:{
    i18n(){
      return this.$t("setting")
    },
    photoTypes(){
      const lang = this.$t("setting")
      return [
        // #ifdef APP-PLUS
        {
          text:lang.photograph,
        },
        // #endif
        {
          text:lang.selectFromAlbum,
        }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
page{
  background: #ffffff;
}
.list{
  margin: 0 30rpx;
  .item{

    height: 110rpx;
    line-height: 110rpx;
    border-bottom: 0px solid #f7f7f7;
    font-size: 32rpx;
    .right{
      @extend .d-flex-between-center;


      text{
        font-size: 28rpx !important;
        opacity: .5;
      }
    }
  }
}

.login-input:hover,.login-input:focus{
  border: 1px solid #ffffff;
  height: 40px;
}
.login-input{
  border: 1px solid #242424;
  height: 40px;
}
</style>
