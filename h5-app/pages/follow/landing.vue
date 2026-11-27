<script>
import Image from "../component/image/image.vue";

export default {
  name: "landing",
  components: {Image},
  data() {
    return {
      auditStatus:"",
      lang: '',
      url: '',
      enoughMoney:0,
      levelMoney:0,
    };
  },
  mounted() {
    this.initApplyTrader();
  },
  methods: {
    back() {
      uni.navigateTo({
        url: '/pages/follow/square'
      })
    },
    goApplyPage(){
      uni.navigateTo({
        url: '/pages/follow/apply_trader'
      })
    },
    homeFn() {
      console.log("返回首页....");
      uni.switchTab({
        url: '/pages/index/index'
      })
    },
    initApplyTrader() {//普通用户的跟单订单列表
      this.$https.initDataToken({
        url: 'uc/initApplyTrader',
        type: 'POST'
      }, (res, msg) => {
        let data = res.data
        data=data.data;
        console.log("返回限==>"+JSON.stringify(data));
        this.enoughMoney= data.enoughMoney;
        this.levelMoney= data.levelMoney;
        this.auditStatus= data.auditStatus;

      })
    },
  }
}
</script>

<template>
  <view  style="overflow-x: hidden;">
    <u-navbar showback="true" :custom-back="back">
      <navigator slot="right" style="color: #2A64FB;" @click="homeFn">
        <image src="/static/follow/close.png" style="width: 42rpx; height: 42rpx;" @click="homeFn"></image>
      </navigator>
    </u-navbar>


    <view style="display: flex;margin: 20px;">
      <view style="color: #000000;font-size: 27px;font-weight: 700;">{{$t("follow.a")}}</view>
      <span style="color: #3348f6;font-size: 27px;font-weight: 700;">RCE</span>
      <view style="color: #000000;font-size: 27px;font-weight: 700;">{{$t("follow.b")}}</view>
    </view>

    <view style="display: flex;margin: 20px;color: #5c5f69;font-size: 18px;margin-top: -10px;">
      {{$t("follow.c")}}
    </view>

    <view style="border-bottom: 1px solid #f1f1f1;"></view>

    <view style="display: flex;margin:20px;">
      <view>
        <image src="/static/follow/a.png" style="width: 50px;height: 50px;"></image>
      </view>
      <view>
        <view style="color: #000000;margin-left: 10px;font-size: 19px;font-weight: 700;margin-top: 2px;">
          {{$t("follow.d")}}
        </view>
        <view style="color: #5c5f69;margin-left: 10px;"> {{$t("follow.e")}}</view>
      </view>
    </view>


    <view style="display: flex;margin:20px;">
      <view>
        <image src="/static/follow/b.png" style="width: 50px;height: 50px;"></image>
      </view>
      <view>
        <view style="color: #000000;margin-left: 10px;font-size: 19px;font-weight: 700;margin-top: 2px;">
          {{$t("follow.f")}}
        </view>
        <view style="color: #5c5f69;margin-left: 10px;">{{$t("follow.f1")}}</view>
      </view>
    </view>


    <view style="display: flex;margin:20px;">
      <view>
        <image src="/static/follow/c.png" style="width: 50px;height: 50px;"></image>
      </view>
      <view>
        <view style="color: #000000;margin-left: 10px;font-size: 19px;font-weight: 700;margin-top: 2px;">{{$t("follow.g")}}
        </view>
        <view style="color: #5c5f69;margin-left: 10px;">{{$t("follow.g1")}}</view>
      </view>
    </view>


    <div class="tip"  v-if="enoughMoney == -1"
         style="color: #000000;margin: 20px;margin-top: 50px;"> {{$t("follow.t0")}}<span>{{levelMoney}} USDT</span>
      , {{$t("follow.t1")}} <span class="btn"  @click="$utils.jump('/pages/fund/select?url=receive')">{{$t("home.recharge")}}</span></div>

    <view v-if="auditStatus=='AUDITING' ">
        <view style="color: #000000;margin: 20px;margin-top: 50px;">{{$t("follow.t2")}}</view>
    </view>


    <view style="margin-top: 50px;"   v-if="enoughMoney ==1">
      <view style="margin: 20px;">
        <button class="warning-button"  style="color: #ffffff;margin-top: 20px;border-radius: 40px;background: #3348f6;font-size: 16px;font-weight: 700;"
                @click="goApplyPage">{{$t("follow.apply")}}</button>
      </view>
    </view>
    <view style="margin-top: 50px;"   v-else>
      <view style="margin: 20px;">
        <button class="warning-button"  disabled
                style="color: #ffffff;margin-top: 20px;border-radius: 40px;background: #3348f6;font-size: 16px;font-weight: 700;opacity: 0.5;"
                >{{$t("follow.apply")}}</button>
      </view>
    </view>


  </view>

</template>

<style scoped lang="scss">
page{
  background: #ffffff;
}
.tip span {
  color: #f0551c;
}

.tip span.btn {
  color: #3348f6;
  margin-left: 1.067vw;
}
</style>
