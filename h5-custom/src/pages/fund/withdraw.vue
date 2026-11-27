<template>
  <view class="text-white">
    <u-navbar :title="i18n.withdraw2" showback="true">
      <navigator url="/pages/fund/withdraw_logs" slot="right">
        <image src="/static/icon_to_all.png" style="width: 52rpx; height: 52rpx;"></image>
      </navigator>
    </u-navbar>


    <view class="mx-36 py-20">
      <view class="px-0 py-10  border-radius-10"  style="background: #242424;">
        <view class="select-coin" @click="showSelect=true">
          <view class="d-flex justify-content-between">
            <text class="font-size-32" style="color: #ffffff;margin-left: 4px;">{{ selectCoin.text + " " + i18n.withdraw2 }}</text>
          </view>
          <view class="">
            <text class="iconfont icon-xiala text-ddd font-size-22 ml-16" style="color: #ffffff;margin-right: 4px;"></text>
          </view>
        </view>
      </view>

<!--      <u-action-sheet :list="coins0" v-model="showSelect" style="background: #000000"-->
<!--                      @click="confirmSelect" :cancelText="i18ncommon.cancel"></u-action-sheet>-->

      <u-popup v-model="showSelect" mode="bottom" length="900" contentBackgroundColor="#000000"
               :mask-custom-style="{background: 'rgba(0, 0, 0, 0.2)'}" :border-radius="0">
        <view class="px-30 market" style="background: #000000;margin-top:0px;padding-top: 10px;">
          <view class="search d-flex align-items-center py-20"
                style="background: #242424;height: 32px;border-radius: 12px;line-height: 32px;">
            <image src="/static/bib/icon_common_search.png"
                   style="width: 15px;height: 15px;margin-left: 10px;margin-top:2px;">
              <input type="text" class="input" :placeholder="$t('common.search')" confirm-type="search"
                     placeholder-style="font-size:13px;color:#939393;" style="background: transparent;color: #ffffff;"
                     @input="filterQuotation">
          </view>


          <view class="d-grid py-20" style="grid-template-columns:1.1fr 1fr 1fr;">



            <view class="d-flex align-items-center font-size-22" v-for="(item,index) in coins0"
                  :class="item.align">
              <text style="color: #939393;">{{ item.name }}</text>
            </view>




          </view>



          <scroll-view scroll-y="true" style="height: 660rpx;">
            <!--
            <view class="market-item" v-for="item in quotation" v-if="currentNavAll==1"
                  @click="jumpOptions(item.currencyName,32,item.id)">
              <view class="left">
                <text class="d-block">
                  <text class="font-size-28 font-weight-bold" style="color: #000000;">{{ item.currencyName }}</text>
                  <text class="font-size-22 opacity-50">/USDT</text>
                </text>
                <text class="d-block font-size-22 opacity-50">24H:{{ Number(item.volume) | setPrecision(2) }}
                </text>
              </view>
              <view class="text-center">
                <text class="d-block font-size-30 font-weight-bold" style="color: #000000;">
                  {{ item.close | setPrecision(2) }}
                </text>
              </view>
              <view class="">
                <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}"
                      style="border-radius:4px;width: 60px;font-size: 12px;height: 20px;line-height: 20px;">
                  <spn v-if="isNaN(item.change)">0.00%</spn>
                  <spn v-else>{{ item.change + '%' }}</spn>
                </view>
              </view>
            </view>
            -->

            <view class="market-item" v-for="item in coins0"
                  @click="confirmSelect(item)">
              <view style="width: 100%;border-bottom: 1px solid #242424;padding-bottom: 10px;">

                  <text class="font-size-28 font-weight-bold" style="color: #ffffff;text-align: center;width: 100%">{{ item.text }}</text>


              </view>

            </view>




          </scroll-view>

        </view>
      </u-popup>




      <view class="d-flex font-size-34 mt-28 withdraw_type" v-if="false">
        <text class="mr-20 item" :class="type == 0 ? 'active' : ''" @click="type=0">{{ i18n.withdrawToAddress }}</text>
        <!--
        <text class="mr-20 item" :class="type == 1 ? 'active' : ''" @click="type=1">{{i18n.withdrawToCard}}</text>
        <text class="item" :class="type == 2 ? 'active' : ''"  style="color: #FFFFFF;"
              @click="type=2">{{i18n.withdrawToCardInternational}}</text>
        -->

      </view>
      <!-- 收款地址 -->
      <view class="u-border-bottom  pb-16 withdraw-input-wrap pb-16 pt-28 "

      >
        <view class="d-flex-between-center">
          <text class="d-block font-size-32" style="color: #666;">{{ i18n.withdrawAddress }}</text>
        </view>
        <view class="input-group">
          					<input type="text"  v-model="withdrawAddress"
                           :placeholder="i18n.plsSelectWithdrawAddress"  style="color: #ffffff;"
                           placeholder-style="color:#939393;font-size:14px;"
                           class="input" >
<!--          <view style="color: #ffffff;margin-top: 3px;" v-if="selectAddress">{{ selectAddress.address }}</view>-->
<!--          <view style="color: #444;margin-top: 3px;" v-else>{{ i18n.plsSelectWithdrawAddress }}</view>-->

          <text class="absolute-text iconfont icon-xiala text-white  font-size-22"></text>
        </view>
      </view>
      <!-- 体现到银行卡 -->
      <view class="u-border-bottom  pb-16 withdraw-input-wrap pb-16 pt-28 " v-if="type == 1">
        <view class="d-flex-between-center">
          <text class="d-block font-size-32" style="color: #939393;">{{ $t('c2c.bankcard') }}</text>
        </view>
        <view class="input-group">
          <input type="text" v-if="card && card.bank_account" :value="card.bank_account" disabled class="input"
                 style="color: #000;">

          <button v-else class="warning-button py-0 font-size-22 w-50 mx-auto" style="color: #FFFFFF;"
                  @click="$utils.jump('/pages/setting/bank')">{{ i18n.addCard }}
          </button>
        </view>
      </view>
      <!-- 体現到银行卡 國際 -->
      <template v-if="type == 2">
        <view class="u-border-bottom  pb-16 withdraw-input-wrap pb-16 pt-28 ">
          <view class="d-flex-between-center">
            <text class="d-block font-size-32">{{ i18n.card }}</text>
          </view>
          <view class="input-group">
            <input type="text" v-if="card_international && card_international.data[0]"
                   :value="card_international.data[0]" disabled class="input">
            <button v-else class="warning-button py-0 font-size-22 w-50 mx-auto" style="color: #FFFFFF"
                    @click="$utils.jump('/pages/setting/bank_international')">{{ i18n.addCard }}
            </button>
          </view>
        </view>
      </template>
      <!-- 转账数量 -->
      <view class="u-border-bottom  pb-16 withdraw-input-wrap pb-16 pt-28 ">
        <view class="d-flex-between-center">
          <text class="d-block font-size-32" style="color: #666;">{{ i18n.withdrawNumber }}</text>
          <text style="color: #939393;">{{ i18n.canUse }}<span style="color: #fff;font-weight: 700;" class="ml-14">{{ legal_balance }} {{ selectCoin.text }}</span>
          </text>
        </view>
        <view class="input-group">
          <input type="digit"  inputmode="decimal" v-model="number" class="input" :placeholder="i18n.plsIptWithdrawNumber"
                 style="color: #ffffff;"
                 placeholder-style="color:#939393;font-size:14px"
                 @blur="checkNumber">
          <text class="absolute-text" style="color: #ffffff;font-weight: 700;" @click="number=legal_balance;">{{ i18n.all }}</text>
        </view>
      </view>
      <!-- 手续费 -->
      <text class="d-block text-right" style="height: 70rpx;line-height: 70rpx;">
        <span style="color: #939393;">{{ i18n.leastNumber }}</span> <span class="ml-14"
                                                                          style="color: #000000;opacity: 1;">{{ min_number }} {{ selectCoin.text }}</span>
      </text>
      <!-- 到账数量 -->
      <view class="u-border-bottom  pb-16 withdraw-input-wrap pb-16 pt-28 ">
        <view class="d-flex-between-center">
          <text class="d-block font-size-32" style="color: #939393;">{{ i18n.canGetNumber }}</text>
        </view>
        <view class="input-group">
          <input type="text" class="input" disabled :value="canGetNumber" style="color: #ffffff;">
        </view>
      </view>
      <!-- 手续费 -->
      <text class="d-block text-right" style="height: 70rpx;line-height: 70rpx;">
        <text style="color: #939393;">{{ i18n.handlingFee }}</text>
        <text class="ml-26" style="color: #ffffff;">{{ number- canGetNumber }} {{ selectCoin.text }}</text>
      </text>

      <button class="warning-button mt-70 connect_btn" style="color: #000000;"
              @click="withdraw">{{ $t("common.confirm") }}
      </button>

      <view style="color: #ca3f64;margin-top: 20px;">
        Dear user, if you need a bank card to withdraw funds, please contact online customer service
      </view>

    </view>
  </view>
</template>
<script>
// 收款
export default {
  data() {
    return {

      currentNav: 0,
      coins0: [
        {
          id:23,
          text:'USDT'
        },{
          id:32,
          text:'BTC'
        },{
          id:35,
          text:'ETH'
        }
      ],
      coins1: [
        {
          id:58,
          text:this.$t('c2c.bankcard21')
        }
      ],

      selectCoin: {},
      showSelect: false,
      min_number: 0, //最低提现金额
      legal_balance: 0,//余额
      rate: 0,//手续费,
      number: null,
      showSelectAddress: false,
      originWalletAddress: [],
      walletAddress: [],
      withdrawAddress:"",
      type: 0, //0地址，1银行卡,
      card: {},
      card_international: {}
    };
  },
  onLoad() {
    this.selectCoin = {
      id: 23,
      text: 'USDT'
    }
  },
  onShow() {
    let  that = this;

    that.coins0=[];
    that.$https.initData({
      url: 'uc/api/home/findAllWallets',
      type: 'POST',
    }, (res, msg) => {
      let coinList= res.data;
      for (let item of coinList){
        let vo={id:0,text:item.name};
        this.coins0.push(vo);
      }

      that.confirmSelect(that.selectCoin);
    })

    this.getWalletInfo();
  },
  methods: {

    confirmSelect(item){
      let that = this;
      const lang=localStorage.getItem("lang");
      //console.log("index==>"+index);
      // if (index==0){
      //   this.selectCoin.text="USDT";
      // }
      // if (index==1){
      //   this.selectCoin.text="BTC";
      // }
      // if (index==2){
      //   this.selectCoin.text="ETH";
      // }
      that.selectCoin.text= item.text;


      let data={lang:lang};
      that.$https.initDataToken({
        url: 'uc/v2/asset/getFundWalletList',
        type: 'POST',
        data
      }, (res, msg) => {
        let data=res.data.data;
        console.log("资金账户余额==>"+JSON.stringify(data));
        for(let i=0;i<data.length;i++){
          let item=data[i];
          let coinname=item.coinname;

            if (coinname=="BTC"){

              that.legal_balance = Number(item.balance).toFixed(6);
            }



            if (coinname=="ETH"){

              that.legal_balance = Number(item.balance).toFixed(2);
            }



            if (coinname=="USDT"){

              that.legal_balance = Number(item.balance).toFixed(2);
            }



          if(that.selectCoin.text==coinname){
            that.legal_balance = Number(item.balance).toFixed(6);
          }
        }

        that.showSelect= false;
      })







    },
    getWalletInfo() {
      const {id: currency} = this.selectCoin

        let data = {coin: this.selectCoin.text};
        this.$https.initDataToken({
          url: 'uc/withdraw/withdrawFee',
          type: 'POST',
          data
        }, (res, msg) => {
          //this.legal_balance = Number(res.legal_balance)
          //this.min_number = Number(res.min_number)
          let data = res.data;
          this.min_number= data.money;

          this.rate = Number(data.data);
          console.log("费率==>" + this.rate);

        })



    },
    checkNumber(e) {
      const {i18n, min_number, selectCoin} = this
      const value = Number(e.detail.value)

      if (value < min_number && value != 0) {
        return this.$utils.showToast(i18n.leastNumber + min_number + selectCoin.text)
      }
      if (value > this.legal_balance){
        return this.$utils.showToast(this.$t("insufficient_balance"))
      }


    },
    getWalletAddressList() {
      let coin = this.selectCoin.text;
      console.log("币种==>" + coin);
      this.$https.initDataToken({
        url: 'uc/v2/withdrawWalletList?coin=' + coin,
        type: 'POST',
      }, (res, msg) => {
        this.walletAddress = res.data.data;
        console.log("查询钱包地址==>" + JSON.stringify(this.walletAddress));
        if (this.walletAddress.length === 0) {
          if (this.currentNav === 0) {
            this.showSelectAddress = true;//提示新增银行卡
          }
        } else {

          //this.walletAddress = this.originWalletAddress.filter(item=>item.currency == this.selectCoin.id)
          this.selectAddress = this.walletAddress[0];
        }

      })
    },
    selectAddressFunc(item) {
      this.selectAddress = item
      setTimeout(() => {
        this.showSelectAddress = false
      }, 300);

      console.log("选中的币种CNY=>" + JSON.stringify(item));


    },
    withdraw() {
      const {i18n, withdrawAddress, number, rate, selectCoin, type, card, card_international} = this
      if (!withdrawAddress) {
        //没有提币地址
        return this.$utils.showToast(i18n.plsSelectWithdrawAddress)
      }
      if (this.number < this.min_number && this.number != 0) {
        return this.$utils.showToast(i18n.leastNumber + this.min_number + selectCoin.text)
      }

      const address = withdrawAddress;
      if (!number || number == 0) {
        //没有金额
        return this.$utils.showToast(i18n.plsIptWithdrawNumber)
      }
      const currency = selectCoin.id
      let lang = uni.getStorageSync('lang') || 'en';
      let data = {address: withdrawAddress, currency: currency, number: number, rate: rate, type: type, lang: lang};

      let unit = selectCoin.text;

      if (number > this.legal_balance){
        return this.$utils.showToast(this.$t("insufficient_balance"))
      }

      this.$https.initDataToken({
        url: 'uc/withdraw/apply/code?unit=' + unit + '&address=' + withdrawAddress + '&amount=' + number,
        type: 'POST'
      }, (res, msg) => {
        let retInfo = res.data;
        if (retInfo.code == 0) {
          this.$utils.showToast(this.$t("withdraw_commit_tip"));
          setTimeout(() => {
            uni.reLaunch({
              url: "/pages/index/index"
            })
          }, 1200)
        } else {
          //提现返回==>{"data":null,"code":500,"message":"可用余额不足","user":null,"state":null,"money":null,"totalPage":null,"totalElement":null}
          let message = retInfo.message;
          if (message == "可用余额不足" || message == "可用餘額不足") {
            this.$utils.showToast(this.$t("insufficient_balance"));
          } else {
            setTimeout(() => {
              uni.reLaunch({
                url: "/pages/index/index"
              })
            }, 1200)
          }


        }


        console.log("提现返回==>" + JSON.stringify(retInfo));


      });


      ///////


    },
    getCard() {
      this.$https.initDataToken({
        url: 'user/cash_info',
        type: 'POST',

      }, (message, msg) => {
        this.card = message;
        console.log(JSON.stringify(this.card));

      })
    },
    getCardInternational() {
      let data = {lang: uni.getStorageSync("lang")};
      this.$https.initDataToken({
        url: 'user/cash_info_international',
        type: 'POST',
        data
      }, (message, msg) => {
        this.card_international = message;
      })
    }
  },
  computed: {
    i18n() {
      return this.$t("fund")
    },
    i18ncommon() {
      return this.$t("common")
    },
    canGetNumber() {
      const value = this.number - this.rate * this.number;
      if (value > 0) return value
      return 0
    }
  },
  watch: {
    'selectCoin.id'() {
      this.getWalletInfo()
      this.walletAddress = this.originWalletAddress.filter(item => item.currency === this.selectCoin.id)
      this.selectAddress = this.walletAddress.length ? this.walletAddress[0] : {}
    },
  },
}
</script>
<style lang="scss" scoped>
page {
  background: #000000;
}

.select-coin {
  margin: 3px;
  @extend .d-flex,
  .align-items-center,
  .justify-content-between;
  border-bottom: 1px solid #242424;

  &:last-child {
    border-bottom: none;
  }

  .type {
    background-color: $uni-color-success;
    border-radius: 22 rpx;
    color: #fff;
    padding: 6 rpx 18 rpx;
    font-size: 20 rpx;
  }

  &.cannot {
    view {
      opacity: .3;
    }

    .type {
      background-color: #d6d6d6;
    }
  }
}

.chain {
  margin-top: 16 rpx;

  .item {
    font-size: 28 rpx;
    height: 46 rpx;
    line-height: 46 rpx;
    padding: 0 30 rpx;
    border-radius: 24 rpx;
    border: 1px solid #333;
    color: #333;
    opacity: .5;
    margin-right: 18 rpx;

    &.active {
      opacity: 1;
      color: $uni-color-success;
      border-color: $uni-color-success;
      background-color: #e5f8f2;
    }
  }
}

.withdraw-input-wrap {
  .input-group {
    position: relative;

    .input {
      height: 80 rpx;
      line-height: 80 rpx;
      font-size: 28 rpx;
      background: none;
      padding: 0;
    }

    .absolute-btn {
      position: absolute;
      font-size: 22 rpx;
      height: 42 rpx;
      line-height: 42 rpx;
      color: #9fa3ab;
      border-radius: 22 rpx;
      background-color: #f2f5fc;
      right: 0;
      top: 50%;
      transform: translateY(-50%);
    }

    .absolute-text {
      position: absolute;
      font-size: 28 rpx;
      color: #296acf;
      right: 0;
      top: 50%;
      transform: translateY(-50%);
    }
  }
}

.withdraw-alert {
  font-size: 22 rpx !important;
  padding: 22 rpx 34 rpx;
  background-color: #4D4D4D;
  margin-top: 54 rpx;
  border-radius: 10 rpx;
  position: relative;

  &::after {
    content: "";
    display: block;
    width: 28 rpx;
    height: 18 rpx;
    background: url("/static/image/icon/withdraw-icon-1.png");
    background-size: cover;
    position: absolute;
    top: -18rpx;
    left: 80 rpx;
  }

  text {
    line-height: 32 rpx;
    display: block;
    color: #ccc !important;
  }
}

.withdraw_type {
  .item {
    position: relative;
    padding-bottom: 8 rpx;

    &:after {
      display: block;
      position: absolute;
      content: "";
      left: 30%;
      bottom: 0;
      right: 30%;
      height: 4 rpx;
      border-radius: 6 rpx;
      background-color: $uni-color-333;
    }

    &.active:after {
      background-color: $uni-color-warning;
    }
  }
}

.connect_btn {
  //background: -webkit-gradient(linear, left top, right top, color-stop(10%, #1FA2FF), color-stop(55.21%, #12D8FA), to(#A6FFCB));
  //background: -webkit-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  //background: -o-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  //background: linear-gradient(90deg, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);

  background: #c5ff30;
  border-radius: 20px;
  color: #fff;
}


.market {
  color: rgba(255, 255, 255, .7);

  .search {
    border-bottom: 2 rpx solid rgba(255, 255, 255, .1);

    .input {
      height: 38 rpx;
      flex: 1;
      color: #000000;

      .input-placeholder {
        color: #838383;
      }
    }
  }

  .market-item {
    overflow: hidden;
    padding: 6px;
    padding-left: 0px;
    border-top: 2 rpx solid #000;
    align-items: center;
    display: flex;

    justify-content: center;
    text-align: center;

  }
}

</style>
