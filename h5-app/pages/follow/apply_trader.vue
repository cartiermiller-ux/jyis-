<template>
  <view class="text-white"  style="overflow-x: hidden;">
    <u-navbar :title="$t('follow.becomeATrader')" showback="true"></u-navbar>
    <view class="list">
      <view class="item" @click="uploadImage">
        <text style="color: #000;opacity: 0.6;">{{$t("setting.avatar")}}</text>
        <view class="right">
          <image :src="uploadImg" class="avatar" mode="aspectFill"></image>
          <text class="iconfont icon-gengduo1 ml-20" style="color: #000;"></text>
        </view>
      </view>
      <view class="item" @click="showPopupFunc('nickname')" style="color: #000;">
        <text style="color: #000;opacity: 0.6;">{{$t("setting.nickname")}}</text>
        <view class="right">
          <text>{{nickname || i18n.nonickname }}</text>
          <text class="iconfont icon-gengduo1 ml-20"></text>
        </view>
      </view>
     <view class="item">
       <text style="color: #000;opacity: 0.6;">{{$t("project_Description")}}</text>
     </view>

      <view class="uni-textarea">
        <textarea placeholder-style="color:#939393"  v-model="introduction"
                  style="color: #000;background: #f1f1f1;width: 100%;border-radius: 8px;margin-top: 5px;padding-top: 5px;padding-left: 5px;"
                  :placeholder="$t('introduce_yourself_ommunity')"/>
      </view>


      <view class="uni-padding-wrap" style="display: flex;margin-top: 10px;">
        <radio-group @change="radioChange"  style="display: flex">
          <label class="uni-list-cell uni-list-cell-pd"  style="display: flex">
            <view>
              <radio value="0" :checked="0 === current" />
            </view>
            <view style="color: #000000;padding-top: 4px;padding-left: 2px;">{{ $t('assets.futures') }}</view>
          </label>
          <label class="uni-list-cell uni-list-cell-pd"   style="display: flex;margin-left: 10px;">
            <view>
              <radio :value="1" :checked="1 === current" />
            </view>
            <view style="color: #000000;padding-top: 4px;padding-left: 2px;">{{ $t('assets.derivatives') }}</view>
          </label>
        </radio-group>
      </view>
    </view>

    <u-popup v-model="showPopup" mode="bottom" length="28%" >
      <view class="m-30">
        <view class="d-flex-between-center font-size-32">
          <text style="color: #000000;">{{showOptions.title}}</text>
          <text class="opacity-50" @click="showPopup = false">{{$t("common.cancel")}}</text>
        </view>
        <view class="mt-30">
          <input type="text" class="input" v-model="value"
                 placeholder-style="color:#333;"
                 style="color: #000000;"
                 :placeholder="showOptions.placeholder">
          <text class="d-block font-size-22 opacity-50 pl-26 mt-20">{{showOptions.desc}}</text>
        </view>
        <button class="error-button mt-40" @click="edit" style="background: #2A64FD;">{{$t("common.confirm")}}</button>
      </view>
    </u-popup>

    <view style="margin-top: 50px;">
      <view style="margin: 20px;">
        <button class="warning-button"  style="color: #ffffff;margin-top: 20px;border-radius: 40px;background: #3348f6;font-size: 16px;font-weight: 700;"
                @click="applyTraderFn">{{$t("submit")}}</button>
      </view>
    </view>


  </view>
</template>

<script>
export default {
  data() {
    return {
      traderCategory:0,
      current:0,
      uploadImg: null,
      retImageUrl:'',
      introduction:'',
      showPopup:false,
      showOptions:{},
      value:'',
      nickname:"",
      showPhotoTypeSelect:false,
      real:{},
      showPopName:null
    };
  },
  onShow() {

  },
  methods:{
    radioChange: function(evt) {
     let val= evt.detail.value;
     console.log("选中---"+val);
     this.traderCategory = val;
    },
    applyTraderFn() {
      this.$https.initDataToken({
        url: 'uc/applyTrader?nickname='+this.nickname+'&traderCategory='+this.traderCategory+'&avatar='+this.uploadImg+'&introduction='+this.introduction,
        type: 'POST'
      }, (res, msg) => {
        let data = res.data
        console.log("提交申请==>"+JSON.stringify(data));
        let code= data.code;
        if (code==0){
          this.$utils.showToast(data.message);

          setTimeout(() => {
            uni.reLaunch({
              url: "/pages/index/index"
            })
          }, 1200)
        }


      })
    },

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
    uploadImage(){
      this.$utils.uploadImage().then(res=>{
        console.log("图片上传====>"+JSON.stringify(res));
        this.uploadImg = "http://h5.ymkuzhan.com/"+res.data;
        this.uploadImg=this.uploadImg.replaceAll('\\','\/');
        console.log("图片地址==>"+this.uploadImg);
      })
    },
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


        this.nickname= value;
      }
      this.showPopup = false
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
.input{
  background: #fafafa;
}
.list{
  margin: 0 30rpx;
  .item{
    @extend .d-flex-between-center;
    height: 110rpx;
    line-height: 110rpx;
    border-bottom: 1px solid #f7f7f7;
    font-size: 32rpx;
    .right{
      @extend .d-flex-between-center;

      .avatar{
        height: 68rpx;
        width: 68rpx;
        border-radius: 50%;
      }

      text{
        font-size: 28rpx !important;
        opacity: .5;
      }
    }
  }
}
</style>
