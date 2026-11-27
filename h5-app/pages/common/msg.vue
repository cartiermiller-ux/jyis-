<template>
  <view>
    <u-navbar :title="$t('home_mail')" showback="true"  :custom-back="backFn"></u-navbar>
    <view style="width: 100%;margin-top: 20px;">
      <view v-if="data&&data.length > 0 ">
        <view v-for="item in data">
          <view @click="clickNoticeBar(item)" style="background: #f8f8f8;margin: 5px;padding: 1px;border-radius: 4px;">
            <view style="color: #fff;margin: 15px;font-size: 16px;margin-left: 10px;">{{ item.title }}</view>
            <view
                style="color: #848484;font-size: 12px;margin-top: 4px;text-align: right;margin: 15px;font-size: 16px;margin-right: 10px;">
              {{ item.sendTime }}
            </view>
          </view>
        </view>
      </view>


      <view style="margin: auto auto;width: 80px;height:93px;" v-else>
        <image src="/static/image/svg/empty.png" style="width:80px;height: 93px;"></image>
        <view style="text-align: center;color: #888888;">暂无数据</view>
      </view>


    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      article:{},
      data: [],
    };
  },
  onLoad(options) {
    const {id} = options
    this.id = id
  },
  onShow() {
    this.getMessage()
  },
  methods:{
    clickNoticeBar(item) {
      uni.navigateTo({
        url: '/pages/common/msgdetail?id=' + item.id
      })
    },
    getMessage() {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.$https.initDataToken({
        url: 'uc/message/list?lang=' + lang,
        type: 'POST'
      }, (res, msg) => {
        //console.log("新闻==>"+JSON.stringify(res.data));
        that.data = res.data;
        that.data= that.data.data;
        console.log("站内信==>"+JSON.stringify(that.data));

        that.data.forEach((item) => {
          item.sendTime = this.myformatdate(item.sendTime);
        });
      })
    },



    backFn(){
      uni.switchTab({
        url: '/pages/index/index'
      })
    },
    getNewsDetail(){
      this.$u.api.index.getNewsDetail(this.id).then(res=>{
        this.article = res.message
      })
    }
  }
}
</script>

<style lang="scss">
page{
  background: #000;
}
</style>
