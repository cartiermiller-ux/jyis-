<script>
export default {
  name: "announcement",
  data() {
    return {
      news: [],
    }
  },
  onLoad(options) {
    let  catId=options.catId
    this.getNews(catId);
  },
  methods: {
    // 获取首页公告
    getNews(catId) {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.$https.initData({
        url: 'uc/announcement/page?pageNo=1&pageSize=20&catId='+catId+'&lang='+lang,
        type: 'POST'
      }, (res, msg) => {
        //
        that.news = res.data;

        console.log("新闻==>"+JSON.stringify(that.news));

      })
    },
    //点击公告
    clickNoticeBar(item) {
      uni.navigateTo({
        url: '/pages/common/article?id=' + item.id
      })
    },
  }
}
</script>

<template>
  <view  style="overflow-x: hidden;">
    <view>
      <u-navbar title="Notification" showback="true"></u-navbar>
      <view style="display: flex;justify-content: center;align-items: center;padding: 20px;">
        <view style="background: url('/static/0923/svg-bulletin1726734853210.svg');
      background-size: 100% 100%;width: 100%;height:180px;">
          <div data-v-3b933d94="" class="left"  style="display: flex;flex-direction: column;">
            <h3 style="margin-top: -20px;">RCE Announcement</h3>
            <span data-v-3b933d94="" style="width: 100%;height: auto;">Get RCE latest news anytime,</span>
            <span style="width:100%;height: auto;margin-top: 4px;">anywhere</span>
          </div>
        </view>
      </view>


      <view style="margin: 20px;display: flex;margin-bottom: 150px;flex-direction: column;margin-top:30px;">


        <view style="color: #000;font-weight: 700;font-size: 20px;margin-top: 0px;">{{ $t("home_announcement") }}
        </view>

        <view v-for="item in news">
          <view @click="clickNoticeBar(item)">
            <view style="color: #000000;margin-top: 5px;font-size: 16px;margin-top: 14px;">{{ item.title }}</view>
            <view style="color: #939393;font-size: 12px;margin-top: 4px;">{{ item.createTime }}</view>
          </view>
        </view>


      </view>

    </view>
  </view>
</template>

<style scoped lang="scss">
page{
  background: #ffffff;
}
.title-box {
  width: 91.46667vw;
  min-height: 39.46667vw;
  background-color:#1b1b1b;
  border-radius: 2.13333vw;
  margin: 0 auto 6.66667vw;
  display: flex;
  justify-content: space-between;
  background-size: contain;
  background-position: center;
  background-repeat: no-repeat;
}

.left h3 {
  margin: 0;
  font-size: 5.33333vw;
  padding-top: 50px;
  margin-bottom: 2.4vw;
  margin-left: 15px;

}
.left span {
  font-size: 3.73333vw;
  color:#939393;
  margin-left: 15px;
}
</style>
