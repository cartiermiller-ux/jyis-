<template>
  <view>
    <view class="" style="background: #000;overflow-x: hidden">
      <view class="pb-60 px-30" style="background: #000;">
        <u-navbar  showback="true" :title="$t('setting.aboutUs')" :custom-back="backFn">
          <!-- <view slot="right" class="nav-right text-333" @click="showFilter=true">
            <text>全部</text>
            <text class="iconfont icon-shaixuan"></text>
          </view> -->
        </u-navbar>
    <video
        id="myVideo"
        src="http://h5.ymkuzhan.com/v0409.mp4"
        controls
        :poster="posterUrl"
        style="width: 100%;"
    ></video>
<!--    <button @click="play">播放</button>-->
<!--    <button @click="pause">暂停</button>-->
  </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      posterUrl: "/static/logo/logo.png"
    };
  },
  onShow() {
    let that = this;
    setTimeout(() => {
      that.play();
    }, 100)
  },
  methods: {
    backFn(){
      uni.navigateTo({
        url: '/pages/setting/i'
      })
    },
    play() {
      this.videoCtx.play();
    },
    pause() {
      this.videoCtx.pause();
    }
  },
  mounted() {
    this.videoCtx = uni.createVideoContext('myVideo');
  }
};
</script>
<style lang="scss" scoped>
page{
  background: #000;
}
</style>
