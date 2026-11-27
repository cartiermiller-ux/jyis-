<template>
  <view class="pb-30 text-white" style="overflow-x: hidden;">
    <u-navbar :title="$t('c2c.c2c')" :showback="false" :is-back="false">
    </u-navbar>
    <!-- 内容 -->
    <view class="mx-30 mt-30">


      <view class="mt-6">


        <div style="display: flex;width:100%;margin: 12px;border-bottom: 1px solid #f1f1f1;padding-bottom: 8px;">
          <div style="width:80px;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
               @click="changeTab(0)">
            <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ $t('c2c.pending') }}</span>
          </div>
          <div style="width: 80px;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
               @click="changeTab(1)">
            <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('c2c.completed') }}</span>
          </div>
          <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;">
          </div>


        </div>


        <!-- 进行中订单 -->
        <view class="list mt-20" style="background: #ffffff;" v-if="orderStatus=='running'">

          <view v-if="list.length >0 "
                v-for="item in list" style="background: #ffffff;">
            <view style="border-bottom: 1px solid #f1f1f1;">
              <view  @click="detailFn(item.id);">
              <view style="display: flex;justify-content: space-between;color: #000000;margin-top: 18px;">
                <view>


                  <view class="d-flex align-items-center">

                    <text class="font-size-32 mr-12" style="color: #000000;" v-if=" currentUID== item.merchantUid ">
                      <span v-if="item.direction == 1 "  style="font-weight: 700;"><span style="color: #EB4B6D;font-weight: 700;">{{$t("c2c.sell")}}</span>{{ item.currencyName }}</span>
                      <span v-if="item.direction == 2 "><span style="color: #31bd65;">{{$t("c2c.buy")}}</span>{{ item.currencyName }}</span>
                    </text>
                    <text class="font-size-32 mr-12" style="color: #000000;" v-else>
                      <span v-if="item.direction == 1 "  style="font-weight: 700;"><span style="color: #31bd65;font-weight: 700;">{{$t("c2c.buy")}}</span>{{ item.currencyName }}</span>
                      <span v-if="item.direction == 2 "><span style="color: #EB4B6D;">{{$t("c2c.sell")}}</span>{{ item.currencyName }}</span>
                    </text>


                  </view>


                </view>

                <view style="display: flex;">

                  <view style="font-size: 12px;line-height: 15px;height: 15px;color: #000000;" v-if=" item.status == 0 ">成交量 38
                  </view>
                  <view
                      style="font-size: 12px;line-height: 15px;height: 15px;border-left: 1px solid #f1f1f1;margin-left: 5px;padding-left: 5px;color: #000000;"
                      v-if=" item.status == 0 ">97%
                  </view>

                  <view style="font-size: 12px;line-height: 15px;height: 15px;color: #000000;" v-if=" item.status == 3 ">待放币</view>
                  <!-- 已经付款 则等待卖家放币 -->


                </view>
              </view>

              <view style="color: #000000;margin-top: 6px;font-size: 14px;">
                {{ item.createDate }}
              </view>


              <view style="display: flex;justify-content: space-between;color: #000000;">
                <view>
                  <view style="margin-top: 5px;color: #939393;font-size: 12px;">{{$t("c2c.price")}} <span style="color: #000000">￥{{ item.price }}</span></view>
                  <view style="display: flex;">
                    <text style="font-size: 12px;line-height: 20px;height: 20px;color: #939393;">{{$t("c2c.num")}}</text>
                    <text style="font-size: 12px;line-height: 20px;height: 20px;color: #000000;">{{ item.amount }} USDT</text>
                  </view>
                  <view style="display: flex;">
                    <view
                        style="border-radius: 8px;border: 1px solid #ffffff;padding-right: 5px;">
                      <text style="font-size: 12px;line-height: 20px;height: 20px;color: #000000">
                        <span style="color: #939393;"></span> <span style="color: #000000;margin-left: 0px;"  v-if="currentUID== item.merchantUid">{{ item.nickname }}</span>
                        <span style="color: #939393;"></span> <span style="color: #000000;margin-left: 0px;"  v-if="currentUID== item.userId">{{ item.merchantName }}</span>
                      </text>
                    </view>
                    <view class="user-num" style="background: transparent">
                      <image @click="closeNotice(popupAd.id)" src="../../static/c2c/q.webp" mode="aspectFit"
                             style="width:15px;height:15px;margin-top: 2px;"></image>
                    </view>

                  </view>
                </view>
                <view>

                  <view></view>
                  <view style="margin-top: 25px;font-weight: 700;font-size: 20px;">
                    {{ Number(item.cny).toFixed(2) }}CNY
                  </view>
                </view>
              </view>
              </view>

              <view style="display: flex;justify-content: space-between;color: #000;margin-top:5px;">
                <view style="display: flex;height: 30px;margin-top: 2px;">
                  <view>
                    <view style="width: 3px;height: 14px;background: #0ba360"></view>
                  </view>
                  <view style="line-height: 14px;height: 14px;margin-left: 2px;color: #000000;font-size:14px;margin-left: 2px;"  v-if="item.payBank== 1">{{ $t('c2c.bankcard') }}</view>
                  <view style="line-height: 14px;height: 14px;margin-left: 2px;color: #000000;font-size:14px;margin-left: 2px;"  v-if="item.payAlipay== 1">{{ $t('c2c.ailipay') }}</view>
                  <view style="line-height: 14px;height: 14px;margin-left: 2px;color: #000000;font-size:14px;margin-left: 2px;"  v-if="item.payWechat== 1">{{ $t('c2c.wx') }}</view>
                </view>

                <view>

                  <view v-if="item.status==0 &&item.direction==2&&item.userId== currentUID" style="color: #848484;">
                    待卖家付款
                  </view>

                  <view v-if="item.status==0 &&item.direction==2&&item.merchantUid== currentUID" style="color: #848484;">
                    <button  @click="confirmPay(item.id)"
                               style="background: #3348f6;font-size: 14px;
                               line-height: 30px;height: 30px;color: #ffffff;margin-bottom: 18px;border: none;border-radius: 15px;"
                               >{{$t("c2c.conPay")}}
                    </button>
                  </view>

                  <view v-if="item.status==1 &&item.direction==2" style="color: #848484;">
                    <text style="line-height: 30px;height: 30px;color: #848484;margin-bottom: 18px;"
                             v-if="item.status == 1 &&  item.merchantUid == currentUID ">{{ $t('c2c.wait4ReceiveCoin') }}
                    </text>
                  </view>

                  <view v-if="item.status==1 &&item.direction==2&&item.userId== currentUID" style="color: #848484;">
                  <button  @click="showInputPayPwdFn(item.id)"
                             style="background: #3348f6;line-height: 30px;height: 30px;color: #ffffff;margin-bottom: 18px;border: none;border-radius: 16px;font-size: 14px;"
                             v-if="item.status == 1 &&  item.userId == currentUID ">{{ $t('c2c.conReceive') }}
                  </button>
                  </view>
                  <!--  --->
                  <view v-if="item.status==0 &&item.direction==1&&item.userId== currentUID" style="color: #848484;">
                    <button  @click="confirmPay(item.id)"
                             style="background: #3348f6;font-size: 14px;
                               line-height: 30px;height: 30px;color: #ffffff;margin-bottom: 18px;border: none;border-radius: 15px;"
                    >{{$t("c2c.conPay")}}
                    </button>
                  </view>
                  <view v-if="item.status==0 &&item.direction==1&&item.merchantUid== currentUID" style="color: #848484;">
                    待买家付款
                  </view>
                  <view v-if="item.status==1 &&item.direction==1&&item.userId== currentUID" style="color: #000000;">
                    {{ $t('c2c.wait4ReceiveCoin') }}
                  </view>

                  <view v-if="item.status==1 &&item.direction==1&&item.merchantUid== currentUID" style="color: #848484;">
                    <button  @click="showInputPayPwdFn(item.id)"
                             style="background: #3348f6;line-height: 30px;height: 30px;color: #ffffff;margin-bottom: 18px;border: none;border-radius: 16px;font-size: 14px;"
                             v-if="item.status == 1 &&  item.merchantUid == currentUID ">{{ $t('c2c.conReceive') }}
                    </button>
                  </view>





                </view>

              </view>


            </view>


          </view>

          <view v-if="list.length ===0 ">
            <image src="/static/image/svg/empty.png"
                   class="mx-auto d-block my-30"
                   style="width: 115rpx;height: 126rpx;margin-top: 120px;"></image>
            <text class="text-center opacity-50 font-size-22 py-0 d-block"
                  style="margin-top:0px;color: #929292;">{{ $t("common.hasNoData") }}
            </text>
          </view>

        </view>

        <!-- 已完成订单 -->
        <view class="list mt-20" style="background: #ffffff;" v-else>
          <view v-if="list.length > 0 " v-for="item in list" style="background: #ffffff;">
            <view style="background: #ffffff;border-bottom: 1px solid #f1f1f1;" >

              <view  @click="detailFn(item.id);">
                <view style="display: flex;justify-content: space-between;color: #fff;margin-top: 18px;">
                  <view>

                    <view class="d-flex align-items-center">


                      <text class="font-size-32 mr-12" style="color: #000000;font-weight: 700;">
                        <!--商家看见的-->
                        <span v-if="item.direction == 1 && item.userId == currentUID" ><span style="color: #31bd65;font-weight: 700;">{{$t("c2c.buy")}}</span>{{ item.currencyName }}</span>
                        <span v-if="item.direction == 1 && item.merchantUid == currentUID"><span
                            style="color: #EB4B6D;font-weight: 700;">出售</span>{{ item.currencyName }}</span>

                        <!--个人看见的-->
                        <span v-if="item.direction == 2 && item.userId == currentUID" ><span style="color: #EB4B6D;">{{$t("c2c.sell")}}</span>{{ item.currencyName }}</span>
                        <span v-if="item.direction == 2 && item.merchantUid == currentUID"><span
                            style="color: #31bd65;">{{$t("c2c.buy")}}</span>{{ item.currencyName }}</span>


                      </text>

                      <view class="user-num" style="background: transparent">

                      </view>
                    </view>


                  </view>

                  <view style="display: flex;justify-content: right;width: 140px;text-align: right"
                  >


                    <view style="font-size: 12px;line-height: 15px;height: 15px;margin-right: -5px;display: flex;"
                          v-if=" item.status == 8 ">
                      交易完成
                      <image src="../../static/jt.png" mode="aspectFit"
                             style="width:17px;height:17px;text-align: right;margin-top: 0px;"></image>

                    </view>



                  </view>
                </view>


                <view style="display: flex;justify-content: space-between;color: #000000;">
                  <view>
                    <view style="color: #000000;opacity: 1.0;font-size: 14px;margin-top: 5px;">
                      <text style="font-size: 12px;line-height: 20px;height: 20px;">{{$t("c2c.price")}}</text>
                      <text style="font-size: 12px;line-height: 20px;height: 20px;">{{ item.price }} CNY</text>
                    </view>
                    <view style="display: flex;">
                      <text style="font-size: 12px;line-height: 20px;height: 20px;">{{$t("c2c.num")}}</text>
                      <text style="font-size: 12px;line-height: 20px;height: 20px;">{{ item.amount }} USDT</text>
                    </view>

                  </view>
                  <view>

                    <view style="margin-top: 22px;font-weight: 700;height: 24px;line-height: 24px;"  v-if="item.cny&&item.cny > 0">
                      {{ Number(item.cny).toFixed(2) }}CNY
                    </view>
                    <view style="margin-top: 22px;font-weight: 700;height: 24px;line-height: 24px;"  v-else>
                      {{ Number(item.price * item.amount).toFixed(2) }}CNY
                    </view>

                  </view>
                </view>

                <view style="display: flex;justify-content: space-between;color: #000000;margin-top: 15px;">
                  <view style="display: flex;height: 30px;margin-top: 0px;">

                    <view style="line-height:30px;height: 30px;margin-left: 2px;display: flex;
				  padding: 3px;padding-left:0px;padding-right: 10px;
				  border-radius: 10px;
				  background: #ffffff;">
                      <view style="background: transparent;font-weight: 400;font-size: 12px;margin-top: -2px;" v-if="item.direction == 1">
                        {{$t("c2c.buyersname")}}
                      </view>
                      <view style="background: transparent;font-weight: 400;font-size: 12px;margin-top: -2px;" v-if="item.direction == 2">
                        {{$t("c2c.sellersname")}}
                      </view>

                      <view class="user-num" style="background: transparent">
                        <image src="/static/4e/avatar.webp" mode="aspectFit" style="width:15px;height:15px;margin-left: 4px;"></image>
                      </view>
                      <view
                          style="border-radius: 8px;display: flex;align-items: center">

                        <text style="font-size: 12px;line-height: 20px;height: 20px;color: #000000;font-weight: 700" v-if="item.merchantUid == currentUID">
                          {{ item.nickname }}
                        </text>
                        <text style="font-size: 12px;line-height: 20px;height: 20px;color: #000000;font-weight: 700" v-else>
                          {{ item.merchantName }}
                        </text>


                      </view>

                    </view>


                  </view>

                  <view style="color: #000000;margin-top: 6px;">
                    {{ item.createDate }}
                  </view>

                </view>
              </view>


              <view style="display: flex;justify-content: right;color: #000000;margin-top:5px;">
                <image src="../../static/msg.png" style="width: 20px;height: 20px;margin:7px;"  @click="$utils.jump('/pages/c2c/msg_list?orderId='+item.id)"></image>
              </view>


            </view>


          </view>
          <view v-if="list.length === 0 ">
            <image src="/static/image/svg/empty.png"
                   class="mx-auto d-block my-30"
                   style="width: 130rpx;height: 142rpx;margin-top: 120px;"></image>
            <text class="text-center opacity-50 font-size-22 py-0 d-block"
                  style="margin-top:0px;color: #929292;">{{ $t("common.hasNoData") }}
            </text>
          </view>
        </view>


        <u-popup v-model="modalShow" border-radius="10" length="90%">
          <view class="p-30">
            <text class="d-block font-size-30 font-weight-bold" style="color: #000;">
              {{ buyDirection ? i18n.sell : i18n.buy }}
            </text>
            <view class="d-flex-between-center border-bottom-white py-16">
              <text class="opacity-50" style="color: #000;">{{ $t('c2c.buy_amount') }}</text>
              <text class="font-weight-bold">
                <input type="number" placeholder="请输入购买数量" style="color: #000;text-align: right"
                       placeholder-style="color:#929292;font-weight:300;"/>
              </text>
            </view>
            <view class="d-flex-between-center border-bottom-white py-16">
              <text class="opacity-50" style="color: #000;">{{ $t('c2c.onePrice') }}</text>
              <text class="font-weight-bold" :class="buyDirection ? 'text-error' : 'text-success'">
                ￥{{ alertInfo.price }}
              </text>
            </view>
            <view class="d-flex-between-center border-bottom-white py-16">
              <text class="opacity-50" style="color: #000;">{{ $t('c2c.pay_info') }}</text>
              <text class="font-weight-bold" style="color: #000;">6214111111111111</br>孙悟空</br>中国邮政储蓄银行
              </text>
            </view>
            <view class="d-flex-between-center border-bottom-white py-16">
              <text class="opacity-50" style="color: #000;">{{ i18n.multiple }}</text>
              <text class="font-weight-bold" style="color: #000;">{{ multiple }}</text>
            </view>
            <view class="d-flex-between-center border-bottom-white py-16">
              <text class="opacity-50" style="color: #000;">{{ i18n.handlingFee }}</text>
              <text class="font-weight-bold" style="color: #000;">{{ handlingFee }}</text>
            </view>
            <view class="d-flex-between-center border-bottom-white py-16">
              <text class="opacity-50" style="color: #000;">{{ i18n.margin }}</text>
              <text class="font-weight-bold" style="color: #000;">{{ margin }}</text>
            </view>
            <view class="d-flex-between-center mt-30">
              <button class="secondary-button font-size-28 w-48 py-0" @click="modalShow = false">
                {{ $t("common.cancel") }}
              </button>
              <button class="w-48 font-size-28 py-0" @click="sureOrder(alertInfo)"
                      :class="buyDirection ? 'error-button' : 'success-button'">{{ $t("common.confirm") }}
              </button>
            </view>
          </view>
        </u-popup>

        <u-popup v-model="withdrawPwdShow" mode="bottom" length="380" contentBackgroundColor="#ffffff"
                 :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">
          <view class="p-30">
            <view style="text-align: center;font-weight: 700;font-size: 15px;color: #000000;">请输入支付密码,确认放行</view>

            <view class="border-bottom-white py-36">

              <text class="font-weight-bold">
                <input type="password" :placeholder="$t('setting.currentPayPassword')"
                       v-model="password"
                       style="color: #000;text-align: left"
                       placeholder-style="color:#929292;font-weight:300;"/>
              </text>
            </view>


            <view class="d-flex-between-center mt-30">
              <button class="secondary-button font-size-28 w-48 py-0"  style="border-radius: 16px;"
                      @click="modalShow = false">
                {{ $t("common.cancel") }}
              </button>
              <button class="w-48 font-size-28 py-0" @click="confirmReceiveMoney"  style="border-radius: 16px;background: #3348f6;"
                      :class="buyDirection ? 'error-button' : 'success-button'">{{ $t("common.confirm") }}
              </button>
            </view>
          </view>
        </u-popup>

      </view>
    </view>

    <C2cTabBar :current-page="1"/>
  </view>
</template>
<script>
import UButton from "../../uview-ui/components/u-button/u-button.vue";
import Index from "../../components/page-animation/index.vue";
import withdraw from "../fund/withdraw.vue";

export default {
  components: {Index, UButton},
  data() {
    return {
      orderStatus:"running",
      currentUID:uni.getStorageSync("uid"),
      currentOrderID:0,
      password:"",
      withdrawPwdShow:false,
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
      status: '0',
      currency_id: 23,
    };
  },
  onShow() {
      console.log("currentUID===>"+this.currentUID);
      this.getUserInfo();
  },
  mounted() {
    this.page = 1;
    this.canGet = true;
    this.list = [];
    this.orderStatus= "running";
    this.getUserOrderList("running");
  },
  methods: {
    getUserInfo(){
      this.$https.initDataToken({
        url: 'uc/getUserInfo',
        type: 'GET',
      }, (res, msg) => {
        let data= res.data;
        data= data.data;
        let currentUID= data.id;
        this.currentUID= currentUID;
        console.log("用户信息c2cMerchant===>"+this.currentUID);
      })
    },
    showInputPayPwdFn(id){
      this.currentOrderID= id;
      this.withdrawPwdShow= true;

    },
    //确认收款
    confirmReceiveMoney() {
      let that = this;
      let lang= uni.getStorageSync("lang")||"en";
      that.$https.initDataToken({
        url: "uc/c2c/confirmReceiveMoney?orderId="+that.currentOrderID+"&lang="+lang+"&inputPwd="+that.password,
        type: "POST"
      }, (res, msg) => {
        if(lang=="zh"){
          that.$utils.showToast("收款成功,平台将自动放币到买家账户");
        }else{
          that.$utils.showToast("Payment successful, the platform will automatically transfer coins to the buyer's account");
        }
        that.withdrawPwdShow= false;
          that.getUserOrderList("running");



      })
    },
    detailFn(id){
      this.$utils.jump('/pages/c2c/c2c_order_detail?id='+id);
    },
    //确认付款
    confirmPay(id) {
      let that = this;
      that.$https.initDataToken({
        url: "uc/c2c/pay?orderId="+id,
        type: "POST"
      }, (res, msg) => {
        that.$utils.showToast("付款成功，请等待卖家放币");
        setTimeout(function() {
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
        this.getUserOrderList("running");
      }
      if (val == 1) {
        this.orderStatus= "complete";
        this.getUserOrderList("complete");
      }


    },
    getUserOrderList(orderStatus) {
      this.list = [];

      this.$https.initDataToken({
        url: "uc/c2c/orderList?pageSize=100&pageNo="+this.page+"&orderStatus="+orderStatus,
        type: "POST"
      }, (res, msg) => {
        let list = res.data;
        list= list.data;
        console.log("list===>"+JSON.stringify(list))
        list= list.records;
        if (list.length >= 0) {
          this.list = list;
          this.page = 1;
        } else {
          this.canGet = false
        }
      })
    },
    async cancel(id) {
      const {i18n} = this
      const ret = this.$utils.showModal(this.$t("common.hint"), i18n.confirmCancel)
      if (!ret) return

    }
  },
  computed: {
    withdraw() {
      return withdraw
    },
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
page{
  background: #ffffff;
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
      padding: 0 rpx 0 rpx;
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
  color: #000000;
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  border-bottom: 2px solid #000000;
  font-weight: 700;
}

.normalTab {
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #848484;
  font-weight: 700;
}
</style>
