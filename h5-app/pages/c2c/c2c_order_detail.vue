<template>
  <view class="pb-30"  style="overflow-x: hidden;">
    <u-navbar :title="$t('c2c.c2c_order')" showback="true">
      <navigator url="/pages/c2c/msg_list" slot="right" style="color: #2A64FB;">
        <image src="../../static/msg.png" style="width: 20px;height: 20px;"></image>
      </navigator>
    </u-navbar>
    <!-- 内容 -->
    <view class="mx-30 mt-0">


      <view class="mt-6">


        <!-- 已完成订单 -->
        <view class="list mt-0" style="background: #ffffff;">
          <view style="background: #ffffff;">
            <view style="background: #ffffff;border-bottom: 1px solid #f7f7f7;padding-bottom: 5px;">
              <view style="display: flex;justify-content: space-between;color: #000;margin-top: 18px;">
                <view>
                  <view style="display: flex;justify-content: space-between;margin-top: 15px;">

                    <view  style="display: flex;width: 200px;">
                      <view style="color: #000;line-height: 30px;height: 30px;">
                        {{$t("c2c.orderID")}}
                      </view>
                      <view style="color: #000;line-height: 30px;height: 30px;margin-left: 3px;">
                        {{ item.orderNo }}
                      </view>
                    </view>
                    <view
                        style="font-size: 12px;line-height: 30px;height: 30px;color: #25A750;font-weight: 700;display: flex;
                        flex: 1;justify-content: right;text-align: right"
                        v-if=" item.status == 8 ">{{$t("c2c.order_is_complete")}}

                    </view>
                  </view>
                  <view class="d-flex align-items-center" style="margin-top: 5px;">


                    <view class="d-flex align-items-center">

                      <text class="font-size-32 mr-12" style="color: #000000;" v-if=" currentUID== item.merchantUid ">
                        <span v-if="item.direction == 1 " style="font-weight: 700;"><span
                            style="color: #EB4B6D;font-weight: 700;">{{$t("c2c.sell")}}</span>{{ item.currencyName }}</span>
                        <span v-if="item.direction == 2 "><span style="color: #31bd65;font-weight: 700;">{{$t("c2c.buy")}}</span>{{
                            item.currencyName
                          }}</span>
                      </text>
                      <text class="font-size-32 mr-12" style="color: #000000;font-weight: 700;" v-else>
                        <span v-if="item.direction == 1 " style="font-weight: 700;"><span
                            style="color: #31bd65;font-weight: 700;">{{$t("c2c.buy")}}</span>{{ item.currencyName }}</span>
                        <span v-if="item.direction == 2 "><span style="color: #EB4B6D;font-weight: 700;">{{$t("c2c.sell")}}</span>{{
                            item.currencyName
                          }}</span>
                      </text>


                    </view>


                    <view class="user-num" style="background: transparent">

                    </view>
                  </view>


                </view>

              </view>


              <view style="display: flex;color: #000;flex-direction: column;">
                <view
                    style="display: flex;color: #000000;opacity: 1.0;margin-top: 5px;justify-content: space-between;">
                  <text style="line-height: 20px;height: 20px;">{{$t("c2c.price")}}</text>

                  <text style="line-height: 20px;height: 20px;">{{ item.price }} CNY</text>
                </view>

                <view
                    style="display: flex;color: #000000;opacity: 1.0;margin-top: 5px;justify-content: space-between;">
                  <text style="line-height: 20px;height: 20px;">{{$t("c2c.num")}}</text>
                  <text style="line-height: 20px;height: 20px;"><span style="">{{
                      item.amount
                    }}</span><span style="margin-left: 3px;">USDT</span></text>
                </view>
                <view
                    style="display: flex;color: #000000;opacity: 1.0;margin-top: 5px;justify-content: space-between;">
                  <text style="line-height: 20px;height: 20px;">
                    {{$t("c2c.order_amount")}}
                  </text>
                  <text style="line-height: 20px;height: 20px;"
                        v-if="item.cny&&item.cny > 0">
                    {{ Number(item.cny).toFixed(2) }}CNY
                  </text>
                  <text style="line-height: 20px;height: 20px;" v-else>
                    {{ Number(item.price * item.amount).toFixed(2) }}CNY
                  </text>
                </view>


                <view
                    style="line-height: 20px;height: 20px;display: flex;justify-content: space-between;margin-top: 10px;">
                  <view style="">{{$t("c2c.buyersname")}}</view>
                  <text style="line-height: 20px;height: 20px;color: #000000;margin-left: 3px;">
                    {{ item.nickname }}
                  </text>
                </view>


                <view
                    style="line-height: 20px;height: 20px;display: flex;justify-content: space-between;margin-top: 10px;">
                  <view style="">{{$t("c2c.order_time")}}</view>
                  <text style="line-height: 20px;height: 20px;color: #000000;margin-left: 3px;">
                    {{ item.createDate }}
                  </text>
                </view>

                <view v-if="item.status==1 &&item.direction==1&&item.userId== currentUID"
                      style="color: #000000;justify-content: right;display: flex;margin-top: 4px;">
                  <view>{{ $t('c2c.wait4ReceiveCoin') }}</view>
                </view>


              </view>

              <view style="display: flex;margin-top: 10px;border-bottom: 1px solid #f1f1f1;">

              </view>

              <view style="display: flex;justify-content: space-between;margin-top: 10px;">
                <view style="color: #000;">
                  {{$t("c2c.account_information")}}
                </view>
                <view style="color: #000;display: flex;">
                  <text style="height: 16px;line-height: 16px;">{{ item.userCashInfo.bankAccount }}</text>
                  <span><image src="/static/c2c/copy.png" @click="copyFn(item.userCashInfo.bankAccount)"
                               style="width: 15px;height: 15px;margin-left: 4px;"></image></span>
                </view>
              </view>
              <view style="display: flex;justify-content: space-between;margin-top: 10px;">
                <view style="color: #000;">
                  {{$t("c2c.bank_name")}}
                </view>
                <view style="color: #000;">
                  {{ item.userCashInfo.bankName }}
                </view>
              </view>
              <view style="display: flex;justify-content: space-between;margin-top: 10px;">
                <view style="color: #000;">
                  {{$t("c2c.truename")}}
                </view>
                <view style="color: #000;display: flex;">
                  <text style="height: 16px;line-height: 16px;">{{ item.userCashInfo.realName }}</text>
                  <span><image src="/static/c2c/copy.png" @click="copyFn(item.userCashInfo.realName)"
                               style="width: 15px;height: 15px;margin-left: 4px;"></image></span>
                </view>
              </view>


              <view style="margin-top: 20px;">

                <view @click="$utils.jump('/pages/c2c/appeal?orderId='+item.id)"
                      style="border-radius: 22px;text-align: center;border: 1px solid #000000;
                       color: #000000;width: 100%;height: 40px;line-height: 40px;"
                      v-if="item.status==8||item.status==1">{{$t("c2c.appeal_against")}}
                </view>

                <view v-if="item.status==0 &&item.direction==1&&item.userId== currentUID" style="color: #848484;">
                  <button @click="confirmPay(item.id)"
                          style="background: #3348f6;
                               line-height: 40px;height: 40px;color: #ffffff;margin-bottom: 18px;border: none;border-radius: 22px;"
                  >{{ $t("c2c.conPay") }}
                  </button>
                </view>

              </view>


            </view>


          </view>

        </view>


      </view>
    </view>
  </view>
</template>
<script>
import UButton from "../../uview-ui/components/u-button/u-button.vue";
import Index from "../../components/page-animation/index.vue";
import Image from "../component/image/image.vue";

export default {
  components: {Image, Index, UButton},
  data() {
    return {
      currentUID: 0,//当前用户uid
      item: {},
      id: 0,
      buyDirection: "",
      alertSellInfo: {},//出售弹出框字段数组
      alertInfo: {},//购买弹出框字段数组
      modalShow: false,
      modalSellShow: false,
      currentTab: 0,
      page: 1,
      canGet: true,
      list: [],
      sortNav: [{
        name: '综合排名',
      }, {
        name: '近2周收益',
      }, {
        name: '累计收益',
      }, {
        name: '累计交易笔数',
      }, {
        name: '当前跟随人数',
      }, {
        name: '近2周胜率',
      }],
      activeSotrNav: 0,
      showOnlyHasLocation: false,
      showSelectSortNav: false,
      is_sure: '0',
      currency_id: 23,
    };
  },
  onLoad(option) {
    let id = option.id;
    this.id = id;

  },
  onShow() {

  },
  mounted() {
    this.page = 1;
    this.canGet = true;
    this.list = []
    this.getOrderDetailFn(this.id);
  },
  methods: {
    copyFn(val) {
      uni.setClipboardData({
        data:val,
      });
    },
    //购买下单请求
    confirmReceiveMoney(id) {
      let that = this;
      this.$u.api.c2c.confirmReceiveMoney(id).then(res => {
        if (res.type == "ok") {
          that.$utils.showToast(res.message);
          that.page = 1;
          that.merchantOrderList();

        } else {
          that.$utils.showToast(res.message)
        }
      })


    },

    //确认付款
    confirmPay(id) {
      let that = this;
      that.$https.initDataToken({
        url: "uc/c2c/pay?orderId=" + id,
        type: "POST"
      }, (res, msg) => {
        that.$utils.showToast("付款成功，请等待卖家放币");
        setTimeout(function () {
          that.page = 1;
          that.getUserOrderList("running");
        }, 1000);
      })


    },
    // 下单
    order(item) {
      let that = this;
      that.modalShow = true;
      this.alertInfo = item;
    },
    changeTab(val) {
      this.currentTab = val;
      if (val == 0) {
        this.is_sure = "0";
      }
      if (val == 1) {
        this.is_sure = "1";
      }
      this.merchantOrderList();

    },
    getOrderDetailFn(orderId) {
      this.$https.initDataToken({
        url: 'uc/c2c/orderDetail?orderId=' + orderId,
        type: 'GET',
      }, (res, msg) => {
        let data = res.data;
        data = data.data;
        let order = data.order;
        this.item = order;
        this.currentUID = data.currentUID;

        console.log("c2c订单详情===>" + JSON.stringify(data));
      })
    },

    async cancel(id) {
      const {i18n} = this
      const ret = this.$utils.showModal(this.$t("common.hint"), i18n.confirmCancel)
      if (!ret) return

    }
  },
  computed: {
    i18n() {
      return this.$t("follow")
    },
    actionSheetSortNav() {
      return this.sortNav.map((item, index) => {
        item.text = item.name;
        item.disabled = false;
        if (index == this.activeSotrNav) item.disabled = true;
        return item
      })
    }
  },
  onReachBottom() {
    this.getTraderList()
  }
}
</script>
<style lang="scss" scoped>
page {
  background: #FFFFFF;
}

.deposit {
  @extend .border-radius-20;
  color: white;
  padding: 0 28 rpx;
  padding-top: 38 rpx;
  position: relative;

  .earnings-wrap {
    margin: 0 -28rpx;
    margin-top: 30 rpx;

    .earnings {
      padding: 30 rpx 28 rpx 28 rpx 28 rpx;
      background-color: rgba(255, 255, 255, .1);
    }
  }

  .dealer {
    position: absolute;
    top: 26 rpx;
    right: 0;
    color: #7f612e;
    border-radius: 31 rpx 0 0 31 rpx;
    background-image: linear-gradient(to right, #d9c39b, #fef8cb);
    padding: 14 rpx 44 rpx;
    display: flex;
    align-items: center;
  }
}

.sort-nav {
  margin-top: 16 rpx;
  display: flex;
  justify-content: space-between;

  .item {
    font-size: 26 rpx;
    color: rgba(51, 51, 51, .5);
    border: 1px solid #eff2fb;
    background-color: #eff2fb;
    border-radius: 8 rpx;
    padding: 2 rpx 7 rpx;
    margin-right: 12 rpx;

    &.active {
      background-color: #fff;
      border: 1px solid #d6173a;
      color: #d6173a;
    }
  }
}

.list {
  .item {
    @extend .box-shadow,
    .border-radius-20,
    .pt-30,
    .pb-40,
    .px-28,
    .bg-black,
    .mb-12;

    .user-num {
      @extend .d-flex,
      .align-items-center;
      border-radius: 6 rpx;
      background-color: #ecf2ff;
      color: #3084fa;
      padding: 2 rpx 8 rpx;
    }

    .status {
      font-size: 28 rpx;
      padding: 8 rpx 20 rpx;
      border-radius: 8 rpx;
      border: 2 rpx solid #fc7600;
    }

    .status-1 {
      @extend .status;
      color: #fc7600;
      border-color: #fc7600;
    }

    .status-2 {
      @extend .status;
      color: #fff;
      border-color: #3482fe;
      background-color: #3482fe;
    }

    .nums-item {
      width: 33.33%;
      margin-top: 20 rpx;

      text {
        display: block;
      }

      .text-1 {
        font-size: 22 rpx;
        opacity: .5;
      }

      .text-2 {
        font-size: 32 rpx;
        margin-top: 12 rpx;
      }
    }
  }
}

.activeTab {
  color: #000;
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  border-bottom: 2px solid #2A64FB;
  font-weight: 700;
}

.normalTab {
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #929292;
  font-weight: 700;
}
</style>
