<template>
  <div class="home app_content" style="padding-bottom: 100px;overflow-x: hidden">
    <!-- 导航栏 -->
    <view
        class="px-36 d-flex justify-content-between py-24 align-items-center overflow-hidden box-shadow position-relative"
        style="z-index: 1;">
      <!-- 我的 -->
      <image src="/static/mall/back.png" style="width: 40rpx; height: 40rpx;" @click="homeFn"></image>
      <!-- 网站标题 -->
      <text class="font-size-36 w-75 text-center line-1 linear-gradient-text" style="color: #000000;font-weight: 700;">
        {{$t('noticeList')}}
      </text>
      <image class="img-box" src="/static/mall/msg.png" style="visibility: hidden"></image>
    </view>

  <view class="pb-50">



    <view class="m-30">
      <view class="mt-30">
        <block v-if="list.length">


          <view v-for="item in list">
            <view class="py-10" style="display: flex;justify-content: center;">
              <text class="opacity-50" style="color: #000;text-align: center;">{{ item.addtime }}</text>
            </view>
            <view class="p-30 box-shadow border-radius-20 mb-30 bg-black text-white" style="margin-top: 4px;">

              <view class="py-10">
                <text class="font-weight-bold" style="color: #000;">{{ item.title }}</text>
              </view>
              <view class="py-10 font-size-30" style="color: #000;" v-html=" item.content ">

              </view>
            </view>
          </view>


        </block>
        <!--
        <default-page v-else></default-page>
        -->
      </view>
    </view>

  </view>
  </div>

</template>

<script>
export default {
  data() {
    return {
      currency: 0,
      type_id: 0,
      type_name: '',
      balance: {},
      page: 1,
      list: [],
      canGet: true,
      assetsType: {}
    };
  },
  onShow() {
    // 获取特定币种特定方式的帐变记录
    this.getLegalLog()
  },
  methods: {
    homeFn() {

      location.href = "/";
    },
    convertUnixTimestamp(unixTimestamp) {
      // 创建一个新的JavaScript Date对象，乘以1000以将参数转换为毫秒
      var date = new Date(unixTimestamp * 1000);

      let y=date.getFullYear();
      let m=date.getMonth();
      let d=date.getDate();
      // 从时间戳中获取小时部分
      var hours = date.getHours();

      // 从时间戳中获取分钟部分
      var minutes = "0" + date.getMinutes();

      // 从时间戳中获取秒部分
      var seconds = "0" + date.getSeconds();

      // 格式化时间为HH:MM:SS格式
      var formattedTime = y+'-'+m+'-'+d+' '+hours + ':' + minutes.substr(-2) + ':' + seconds.substr(-2);

      return formattedTime;
    },
    getLegalLog() {
      let that = this;
      let url = "https://m.pixmanias.cc/index/home/message_ctrl";
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",  //指定服务器返回的数据类型
        //jsonpCallback: "showData",  //指定回调函数名称
        success: function (response) {
          let data = response.data;
          //uni.stopPullDownRefresh();

          data = data.message;

          for (let i=0;i<data.length;i++){
            let po=data[i];
            let addtime= that.convertUnixTimestamp(po.addtime);
            po.addtime= addtime;
          }


          that.list = data;



        }

      });
    }
  },
  computed: {
    i18n() {
      return this.$t("fund")
    }
  },
  onReachBottom() {
    this.getLegalLog()
  }
}
</script>

<style lang="scss">
.home {
  overflow: hidden;
  padding-top: var(--status-bar-height);
  position: relative;
  background: #ffffff;
  background-repeat: no-repeat;
  background-size: 100% 530 rpx;
  background-position: left top;
  padding-bottom: 180 rpx;
}
.img-box {
  width: 20px;
  height: 20px;
}
</style>
