<template>
  <view class="text-white"  style="overflow-x: hidden;">
    <u-navbar :title="i18n.editCopy" showback="true">
      <u-icon name="trash" style="margin-right: 30rpx;color: #000;" size="40" slot="right" @click="cancelCopytrade"
              v-if="showCancel"></u-icon>
    </u-navbar>
    <view class="px-30">
      <view>
        <view class="d-grid-columns-5 pt-38 mb-40 mx-0"
              style="height: 86px;display: flex;
              background: #fafafa;border-radius: 6px;
              justify-content: space-around;margin-top: 20px;">

          <view class="text-center" style="flex: 1;">
            <text class="d-block font-size-22 mt-12 text-black">
              <span style="color: #000;font-weight: 700;font-size: 15px;opacity: 1;text-align: left;width: 100%;">{{Number(profit_fen*100).toFixed(2)}}%</span>
            </text>
            <text class="d-block font-size-22 mt-12 text-black">
              <span style="color: #8B909C;font-size: 14px;opacity: 1;">{{$t("profit_fen")}}</span>
            </text>
          </view>

          <view class="text-center" style="flex: 1;">
            <text class="d-block font-size-22 mt-12 text-black">
              <span style="color: #000;font-weight: 700;font-size: 15px;opacity: 1;text-align: left;width: 100%;">0.00</span>
            </text>
            <text class="d-block font-size-22 mt-12 text-black">
              <span style="color: #8B909C;font-size: 14px;opacity: 1;">{{$t("assets_require")}}</span>
            </text>
          </view>
        </view>
      </view>
      <view class="py-10 u-border-bottom">
        <view class="d-flex mt-20" style="display: flex">
          <view  :class="activeCopyType == 0 ? 'activeTab' : 'normalTab'"  @click="activeCopyType=0">{{i18n.copyType1}}</view>

          <view  :class="activeCopyType == 1 ? 'activeTab' : 'normalTab'"
                 style="margin-left: 10px;"
                 @click="activeCopyType=1">{{i18n.copyType2}}</view>
        </view>

      </view>


      <view class="uni-form-item uni-column  position-relative" style="margin-top: 10px;"  v-if="activeCopyType == 0">
        <view class="title" style="color: #000000;font-weight: 500;">{{$t("follow.margin_each_order")}}</view>
        <input class="logininput uni-input" name="input" :placeholder="$t('follow.please_enter')+'10-9999999'" v-model="amountPerOrder"
               placeholder-style="color:#929292;font-weight: 400;"
               style="height: 40px;border-radius: 4px;padding-left: 5px;background: #ffffff;margin-top: 10px;color: #000000;font-size: 18px;font-weight: 700;"/>
        <text class="position-absolute"
              style="bottom: 21rpx;right: 20rpx;color: #5c5f69;font-size: 18px;font-weight: 700">
          USDT
        </text>
      </view>

      <view class="uni-form-item uni-column  position-relative" style="margin-top: 10px;"  v-else>
        <view class="title" style="color: #000000;font-weight: 500;">每单跟单保证金比例</view>
        <input class="logininput uni-input" name="input" placeholder="请输入10-9999999" v-model="amountPerOrder"
               placeholder-style="color:#929292;font-weight: 400;"
               style="height: 40px;border-radius: 4px;padding-left: 5px;background: #ffffff;margin-top: 10px;color: #000000;font-size: 18px;font-weight: 700;"/>
        <text class="position-absolute"
              style="bottom: 21rpx;right: 20rpx;color: #5c5f69;font-size: 18px;font-weight: 700">
          %
        </text>
      </view>




      <view class="uni-form-item uni-column  position-relative" style="margin-top: 30px;">
        <view class="title" style="color: #000000;font-weight: 500;">{{$t("follow.total_copy_amount")}}</view>
        <input class="logininput uni-input" name="input" :placeholder="copyTradeMinAmount+'-9999999'" v-model="allInvestAmount"
               placeholder-style="color:#929292;font-weight: 400"
               style="color: #000000;font-size: 18px;font-weight: 700;
               height: 40px;border-radius: 4px;padding-left: 5px;background: #ffffff;margin-top: 10px;">
        <text class="position-absolute"
              style="bottom: 21rpx;right: 90rpx;color: #5c5f69;font-size: 18px;font-weight: 700">USDT</text>
        <view class="position-absolute"
              style="bottom: 21rpx;right: 20rpx;color: #3348f6;font-size: 18px;font-weight: 700;">{{$t("follow.all")}}</view>
      </view>


      <view class="uni-form-item uni-column  position-relative" style="margin-top: 10px;display: flex;display: flex;justify-content: space-between">
        <view class="title" style="color: #5c5f69;font-weight: 450">{{$t("follow.swap_wallet_balance")}}</view>
        <view class="title" style="color: #000000;margin-top:0px;margin-left: 2px;font-weight: 700;display: flex;">
          <text style="line-height: 25px;height: 25px;margin-left: 4px;">{{Number(lever_balance).toFixed(2)}}&nbsp;USDT</text>
          <image src="../../static/follow/transfer.png" @click="$utils.jump('/pages/fund/transfer2')"
                 style="width: 20px;height: 20px;margin-left: 4px;"></image>
        </view>
      </view>




      <view class="uni-form-item uni-column  position-relative" style="margin-top: 10px;">
        <view class="title" style="color: #000000;font-weight: 500;display: flex;" @click="showTpsl = !showTpsl">
          <view>{{$t("advanced_setting")}}</view>
          <view v-if="!showTpsl"><image src="/static/follow/down.png" style="width: 15px;height: 15px;margin-top: 5px;"></image></view>
          <view v-else><image src="/static/follow/up.png" style="width: 12px;height: 12px;margin-top: 5px;margin-left: 2px;"></image></view>
        </view>
      </view>
      <view class="uni-form-item uni-column  position-relative" style="margin-top: 10px;"  v-if="showTpsl">
        <view class="title" style="color: #000000;font-weight: 500;">{{$t("lever.styPrice")}}</view>
        <input class="logininput uni-input" name="input"
               type="digit" inputmode="decimal"
               v-model="target_profit_price"
               placeholder-style="color:#929292;"
               style="height: 40px;border-radius: 4px;padding-left: 5px;background: #ffffff;margin-top: 10px;"/>
        <text class="position-absolute"
              style="bottom: 21rpx;right: 20rpx;color: #5c5f69;font-size: 18px;font-weight: 700">
          %
        </text>
      </view>
      <view class="uni-form-item uni-column  position-relative" style="margin-top: 10px;"  v-if="showTpsl">
        <view class="title" style="color: #000000;font-weight: 500;">{{$t("lever.stsPrice")}}</view>
        <input class="logininput uni-input" name="input"
               type="digit" inputmode="decimal"
               v-model="stop_loss_price"
               placeholder-style="color:#929292;"
               style="height: 40px;border-radius: 4px;padding-left: 5px;background: #ffffff;margin-top: 10px;"/>
        <text class="position-absolute"
              style="bottom: 21rpx;right: 20rpx;color: #5c5f69;font-size: 18px;font-weight: 700">
          %
        </text>
      </view>





      <view class="mt-30">
        <button class="warning-button py-4 font-size-28 mb-20" @click="submit" style="color: #ffffff;background: #3348f6;border-radius: 22px;">
          {{ $t("common.confirm") }}
        </button>

        <view class="mt-0 d-flex-between-center">
          <view class="d-flex align-items-center " @click="rememberPasswordFunc">

            <image :src="zyzsIv"
                   style="width: 20px;height: 20px;margin: 6px;"></image>

            <text style="color: #939393;"><text class="ml-8 " style="color: #000;font-size: 14px;">
              {{ i18n.beforeCopy }}
              <text @click="jump" style="color: #3348f6;opacity: 1;font-weight: 400;font-size: 14px;">《{{ i18n.copyAgreement }}》</text>
            </text></text>
          </view>

          <view style="flex: 1;"></view>
        </view>

      </view>
    </view>
  </view>
</template>

<script>
import Image from "../component/image/image.vue";
import Index from "../mine/index.vue";

export default {
  components: {Index, Image},
  data() {
    return {
      profit_fen:"",
      copyTradeMinAmount:0,
      lang:uni.getStorageSync('lang'),
      traderId:"",
      showTpsl:false,
      lever_balance:0.00,
      amountPerOrder:"",
      allInvestAmount:0.00,
      activeCopyType: 0,
      number: 1,
      hasRead: false,
      showCancel: false,
      follow_user_id: 0,
      zyzs: true,
      zyzsIv: "/static/uzx/icon_coin_select_yes.png",
      target_profit_price: "",//止盈
      stop_loss_price: "",//止损
    };
  },
  onLoad(options) {
    const {traderId} = options
    this.traderId = traderId;
    console.log("语言===>"+this.lang);
  },
  onShow() {
    let that = this;
    that.$https.initDataToken({
      url: 'uc/initCopyTrader/param',
      type: 'GET',
    }, (res, msg) => {
      let message=res;
      that.copyTradeMinAmount=message.data.data.copyTradeMinAmount;
      that.profit_fen=message.data.data.profit_fen;
      console.log("that.copyTradeMinAmount==>"+that.copyTradeMinAmount);

    });

  },
  methods: {
    rememberPasswordFunc() {

      this.zyzs = !this.zyzs;
      if (this.zyzs) {
        this.zyzsIv = "/static/uzx/icon_coin_select_yes.png";
      } else {
        this.zyzsIv = "/static/uzx/icon_coin_select_no.png";
      }

    },
    getCopytradeOrder() {
      this.$u.api.copytrade.getCopytradeOrder(this.uid).then(res => {

      })
    },
    submit() {

        const {activeCopyType: activeCopyType, number: numerical, zyzs, i18n} = this
        if (!zyzs) {
          this.$utils.showToast(`${i18n.beforeCopy}《${i18n.copyAgreement}》`)
          return
        }
        ////跟随,type:0 固定金额，2固定比例
        //follow: (trader_user_id,number,type) => vm.$u.post("/follow/follow",{trader_user_id,number,type}),
        //this.$u.api.follow.follow(uid,numerical,type).then(res=>{
        let lang = uni.getStorageSync('lang');
        let data = {
          amountPerOrder:this.amountPerOrder,
          allInvestAmount:this.allInvestAmount,
          traderId: this.traderId,

          followerCategory:this.activeCopyType,
          lang: lang,
          sl:this.stop_loss_price,
          tp:this.target_profit_price

        };
        this.$https.initDataToken({
          url: "uc/copyTrader/join",
          type: "GET",
          data
        }, (res, msg) => {
          this.$utils.showToast(res)

          setTimeout(() => {
            uni.reLaunch({
              url: "/pages/index/index"
            })
          }, 1200)

        })

    },
    async cancelCopytrade() {
      const res = await this.$utils.showModal(this.$t("common.hint"), this.$t("copytrade.confirmCancelFollow"))
      if (!res) return
      //cancelFollow: (follow_user_id) => vm.$u.post("/follow/cancel",{follow_user_id}),
      //this.$u.api.copytrade.cancelFollow(this.uid).then(res=>{
      let data = {follow_user_id: this.uid};
      this.$https.initDataToken({
        url: "follow/cancel",
        type: "POST",
        data
      }, (res, msg) => {
        this.$utils.showToast(res)
        this.showCancel = false
      })
    },
    jump() {
      const lang = this.$store.state.lang
      const url = '/pages/follow/agreement_' + lang
      uni.navigateTo({
        url
      })
    }
  },
  computed: {
    i18n() {
      return this.$t("follow")
    },
    copyType() {
      const i18n = this.$t("follow")
      return [
        {
          id: 2,
          name: i18n.copyType2
        },
          {
        id: 1,
        name: i18n.copyType1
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
.px-40 {
  padding-left: 40 rpx !important;
  padding-right: 40 rpx !important;
}
.activeTab {
  color: #000000;
  //width: 100px;
  border-width: 12px;
  padding-bottom: 8px;
  border-bottom: 2px solid #000000;
}

.normalTab {
  //width: 100px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #8B909C;
  //border-bottom: 2px solid #07c67b;
}
.logininput:hover,.logininput:focus{
  border:1px solid #3348f6;
}
.logininput{
  border: 1px solid #ddd;
}
</style>
