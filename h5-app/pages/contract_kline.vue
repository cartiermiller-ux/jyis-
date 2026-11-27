<template>
  <view style="background: #000000;padding-bottom:0px;overflow-x: hidden;">

    <!-- 一些数据 -->
    <view class="d-flex-between-center p-20" style="height: 152rpx;display: flex;background: #000000">

      <view class="">
        <text class="d-block font-size-40 font-weight-bold"
              :style="{color:$utils.getColor(symbolQuotation1.change)}">{{ Number(symbolQuotation1.close).toFixed(8) }}
        </text>
        <view class="d-flex align-items-baseline mt-10">

          <text class="font-size-22" v-if="lang=='zh' " style="color: #ffffff;">
            ≈&nbsp;{{ (symbolQuotation1.close * 7.2).toFixed(2) }}&nbsp;CNY
          </text>
          <text class="font-size-22" v-else style="color: #ffffff;">≈&nbsp;{{ symbolQuotation1.close.toFixed(2) }}&nbsp;USD</text>

          <text class="font-size-22 ml-12"
                :style="{color:$utils.getColor(symbolQuotation1.change)}">{{ symbolQuotation1.change }}%
          </text>
        </view>
      </view>
      <view class="" style="display: flex;flex-direction: column;">
        <view class="d-flex">
          <text class="d-block opacity-60 font-size-22"   style="color: #ffffff;">{{ i18n.dayHigh }}</text>
          <text class="d-block font-size-22 ml-20"  style="color: #ffffff;">{{ symbolQuotation1.high }}</text>
        </view>
        <view class="d-flex mt-8">
          <text class="d-block opacity-60 font-size-22"  style="color: #ffffff;">{{ i18n.dayLow }}</text>
          <text class="d-block font-size-22 ml-20"  style="color: #ffffff;">{{ symbolQuotation1.low }}</text>
        </view>
      </view>

    </view>
    <!-- k线图 -->
    <Klinechart :currency_name="currency_name" :legal_name="legal_name"
                @buyListFn="buyListFn" @sellListFn="sellListFn"
                @buyListCountFn="buyListCountFn" @sellListCountFn="sellListCountFn"
                @getSocketData="getSocketData" :precision="symbolQuotation.precision_length">
    </Klinechart>

    <!-- 委托挂单 -->
    <!-- <u-gap height="20" bg-color="#333333"></u-gap> -->
    <view class="px-10" style="padding-bottom:0px;">

      <div
          style="display: flex;width:100%;background: #000000;padding-bottom: 8px;justify-content: left;margin-left:0px;">
        <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
             @click="changeTab(0)">
          <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ i18n.entrustPendingOrder }}</span>

          <view v-if="currentTab==0" style="height: 2px;margin-top: 4px;text-align: center" class="connect_btn"></view>
        </div>

        <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left:50px;"
             :style="{marginLeft:mx+'px'}"
             @click="changeTab(1)">
          <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ i18n.completeOrder }}</span>
          <view v-if="currentTab==1" style="height: 2px;margin-top: 4px;" class="connect_btn"></view>
        </div>

      </div>
      <view style="display: flex;width: 100%;margin-top:5px;" v-if="currentTab ==0 ">
        <view style="text-align: left;font-size: 12px;color: #8B909C;flex: 1;">{{ i18n.buy }}</view>

        <view style="text-align: left;font-size: 12px;color: #8B909C;flex: 1;">{{ i18n.sell }}</view>
      </view>


      <view class="d-flex overflow-hidden" v-if="currentTab ==0 " style="margin-top: 5px;">
        <view class="text-white w-50">
          <view class="d-flex-between-center px-10 py-16 position-relative font-size-22" v-for="item in buyList">
            <text class="opacity-75" style="color: #ffffff">{{ item[1] }}</text>
            <text :style="{color:$downColor}">{{ item[0] }}</text>
            <view class="position-absolute opacity-20" style="top: 0;bottom: 0;right: 0;"
                  :style="{background:$downColor,width:(item[1]/buyListCount*100*10+'%')}"></view>
          </view>
        </view>
        <view class="text-white w-50">

          <view class="d-flex-between-center px-10 py-16 position-relative font-size-22" v-for="item in sellList">
            <text :style="{color:$upColor}">{{ item[0] }}</text>
            <text class="opacity-75" style="color: #ffffff">{{ item[1] }}</text>
            <view class="position-absolute opacity-20" style="top: 0;bottom: 0;left: 0;"
                  :style="{background:$upColor,width:(item[1]/sellListCount*100*10+'%')}"></view>
          </view>
        </view>
      </view>

      <view v-if="currentTab ==1 ">


        <view class="d-flex-between-center px-10 py-16 position-relative"
              style="display: flex;flex-direction: row;width: 100%;height: 100%;">
          <text style="flex: 1;color: #939393;font-size: 12px;">{{ $t('transaction.time') }}</text>
          <text style="flex: 1;text-align: center;color: #939393;font-size: 12px;">{{ $t('transaction.direction') }}
          </text>

          <text style="flex: 1;text-align: center;color: #939393;font-size: 12px;">{{ $t('transaction.price') }}</text>
          <text style="flex: 1;text-align: right;color: #939393;font-size: 12px;">{{ $t('transaction.amount') }}</text>
        </view>
        <view class="d-flex-between-center px-10 py-16 position-relative font-size-22"
              style="display: flex;flex-direction: column;width: 100%;justify-content: center;align-items: center;"
              v-for="itemC in tradeList">
          <view style="display: flex;flex-direction: row;width: 100%;height: 100%;">
            <text style="flex: 1;color: #999999">{{ itemC.time }}</text>
            <text style="flex: 1;text-align: center;color: #60B584;" v-if="itemC.isBuyerMaker">
              {{ $t("transaction.buy") }}
            </text>
            <text style="flex: 1;text-align: center;color: #DE4a56" v-else>{{ $t("transaction.sell") }}</text>
            <text style="flex: 1;text-align: center;">{{ Number(itemC.price).toFixed(2) }}</text>
            <text style="flex: 1;text-align: right;">{{ itemC.qty }}</text>
          </view>
        </view>


      </view>

    </view>

    <!-- 合约 -->
    <block>
      <view class="footer font-size-28" style="background: #000000;">
        <view class="btn btn1 connect_btn"
              style="border-radius: 26px;font-size: 16px;height: 40px;margin:10px;background: #31bd50;color: #ffffff;font-weight: 600;"
              @click="$utils.jump(`/pages/usdtcontract?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <text class="d-block" style="color: #ffffff;">{{ $t("transaction.long") }}</text>
        </view>
        <view class="btn btn1 connect_btn"
              style="border-radius: 26px;font-size: 16px;height: 40px;margin:10px;background: #ca3f64;color: #ffffff;font-weight: 600;"
              @click="$utils.jump(`/pages/usdtcontract?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <text class="d-block" style="color: #ffffff;">{{ $t("transaction.short") }}</text>
        </view>


      </view>
    </block>


  </view>
</template>
<script>
import Klinechart from "../components/klinechart/klinechart.vue";

export default {
  props: {
    currency_name: {
      type: String,
      default: "BTC"
    },
    legal_name: {
      type: String,
      default: "USDT"
    },
  },
  data() {
    return {
      currency_name: '',
      legal_name: '',
      currency_id: 0,
      showSelectCoin: false,
      originalQuotation: [],
      quotation: [],
      symbolQuotation: {},
      symbolQuotation1: {close: 0, change: 0},
      // 交易数据
      buyList: [],
      sellList: [],
      buyListCount: 0,
      sellListCount: 0,
      optionalId: 0,
      //买张买跌,
      showBuyConfirm: false,
      buyDirection: 1, // 1买涨，2：买跌
      timers: [],
      currentTimer: 0, //当前选择的时间
      number: '', // 数量,
      microInsurance: 0,//秒合约账户余额,
      //倒计时
      showCountDown: false,
      actualPL: null, // 實際盈虧，為null時顯示倒計時
      buyInfo: {},
      countDown: null, //倒计时的interval
      countDownTime: 0, //倒计时的总时间,
      showNav: true,
      currentNav: 1,
      from: "index",
      lang: localStorage.getItem("lang") || "en",
      cnyusdt: 7.21,
      mx: 30,
      tradeList: [],
      currentTab: 0,
      ws: null,
    };
  },
  onLoad(options) {
    const {
      from,
      currency_name,
      legal_name,
      currency_id
    } = options
    this.from = from || ''
    this.currency_name = currency_name || "BTC";
    //console.log("当前币种1219==>" + this.currency_name);

    this.legal_name = legal_name || "USDT"
    this.currency_id = currency_id || 32
    //this.getMarketDepthData()

    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("home.market")
    });

    this.getLeverDeal(this.currency_id, 23);

    let that = this;
    let tmp = that.currency_name;
    if (tmp == "LSH") {
      tmp = "LTC";
    }
    if (tmp == "WWZ") {
      tmp = "BCH";
    }
    if (tmp == "LZBF") {
      tmp = "AAVE";
    }
    if (tmp == "XGFC") {
      tmp = "DASH";
    }
    if (tmp == "PMBM") {
      tmp = "SOL";
    }
    if (tmp == "hccoin"||tmp == "HCCOIN") {
      tmp = "agld";
    }

    uni.request({
      url: "http://h5.ymkuzhan.com/market/binance/spot/trades?symbol=" + tmp + "USDT&limit=20",
      type: "GET",
      dataType: "json",
      success: function (response) {
        that.tradeList = JSON.parse(response.data.data);

        for (let po of that.tradeList) {

          let timestamp = po.time;
          let dateObj = new Date(timestamp);

          let hours = dateObj.getHours(); // 小时
          let minutes = dateObj.getMinutes(); // 分钟
          let seconds = dateObj.getSeconds(); // 秒钟

          po.time = hours + ":" + minutes + ":" + seconds;

        }
      }
    });


  },
  mounted() {

    let tmp = this.currency_name.toLowerCase();
    if (tmp=="rusk"){
      tmp="rusk"
    }
    uni.request({
      url: "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotation?coin=" + tmp,
      type: "GET",
      dataType: "json",
      success: function (response) {
        let data = response.data.data;


        if (!this.symbolQuotation1) {
          this.symbolQuotation1 = {close: data.close, change: 0}
        } else {
          this.symbolQuotation1.close = data.close;
        }

        //console.log("this.symbolQuotation1.close初始价格==>"+this.symbolQuotation1.close)

      }
    });

    this.getMarketDepthData()

    this.getDepthFn();
  },
  onShow() {

    uni.hideTabBar()
    this.showNav = false
    setTimeout(() => {
      this.showNav = true
    }, 100)

    //获取秒合约的秒数
    this.getSecondsSeconds()

    this.getQuotation()
    //查看是否已添加自选
    this.checkOptional()

    //获取易购列表和余额
    this.getPayable()

    // uni.request({
    // 	url:'https://nftcc.hujinsuo06.vip/all-seller'
    // })


  },
  components: {
    Klinechart
  },
  methods: {
    getDepthFn() {
      let that = this;
      let currencyNameStr = that.currency_name;
      currencyNameStr = currencyNameStr.toUpperCase();


      if (currencyNameStr == "LSH") {
        currencyNameStr = "LTC";
      }

      if (currencyNameStr == "WWZ") {
        currencyNameStr = "BCH";
      }
      if (currencyNameStr == "LZBF") {
        currencyNameStr = "ETC";
      }
      if (currencyNameStr == "XGFC") {
        currencyNameStr = "DASH";
      }
      if (currencyNameStr == "PMBM") {
        currencyNameStr = "SOL";
      }
      // if (currencyNameStr=="HCCOIN"){
      //   currencyNameStr="AGLD"
      // }
      let url = "http://h5.ymkuzhan.com/market/binance/spot/depth2?symbol=" + currencyNameStr + "USDT";
      let data = [];
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",  //指定服务器返回的数据类型
        //jsonpCallback: "showData",  //指定回调函数名称
        success: function (response) {
          data = response.data;
          let inData = data.data.asks;
          let outData = data.data.bids;


          let [inlist, outList] = [inData, outData];
          let [max, max1] = [0, 0];
          for (let i in inData) {
            inlist[i].price = inlist[i][0];
            inlist[i].number = inlist[i][1];
            //inlist[i].all = that.getRandom;
            max = inlist[i].number > max ? inlist[i].number : max;
          }

          that.inMaxValue = max;
          that.buyList = inlist.slice(0, 10);

          for (let i in outList) {
            outList[i].price = outList[i][0];
            outList[i].number = outList[i][1];
            max1 = outList[i].number > max1 ? outList[i].number : max;
            that.sellMaxValue = outList[i].number;
            //outList[i].all = that.getRandom;
          }
          that.sellMaxValue = max1;
          that.sellList = outList.slice(0, 10);

          that.buyListCount = that.buyList.reduce((total, item) => {
            return total + item[1] * 1
          }, 0);

          that.sellListCount = that.sellList.reduce((total, item) => {
            return total + item[1] * 1
          }, 0);


        }
      });
    },
    changeTab(val) {
      this.currentTab = val;
    },
    //获取杠杆的一些信息和持仓列表
    getLeverDeal(currency_id, legal_id) {
      this.$u.api.market.getLeverDeal(currency_id, legal_id).then(res => {
        let user_lever = res.message.user_lever || 0
        //this.user_lever = Number(user_lever).toFixed(4)
        this.microInsurance = Number(user_lever).toFixed(4)
      })
    },

    //获取秒合约的秒数
    getSecondsSeconds() {
      this.$u.api.market.getSecondsSeconds().then(res => {
        this.timers = res.message.map(item => item.seconds)
        this.currentTimer = this.timers[0]
      })
    },
    // 获取所有行情
    getQuotation() {
      const optionalList = [];
      let that = this;
      uni.request({
        url: "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotations",
        type: "GET",
        dataType: "json",
        success: function (response) {

          let quotationList = response.data.data;


          that.quotation = quotationList.map(item => {
            item.precision_length = 4;
            let change = Number(100 * (item.close - item.open) / item.open);
            change = change.toFixed(2);
            item.change = change;
            let currencyName = item.currencyName;
            if (currencyName == that.currency_name) {
              that.symbolQuotation1 = item;
              //console.log("遍历币种===>358行情==>"+that.symbolQuotation1.close);
            }

            return item
          })

          if (optionalList.length) {
            let optional = []
            optionalList.forEach(item => {
              const has = that.quotation.find(el => item.id === el.currency_id)
              if (has) optional.push(has)
            })
            that.optionalList = optional
          } else {
            that.currentNav = 1
            that.optionalList = []
          }

          //对quotation进行排序检测
          //this.quotation = this.quotationOriginal;

          //that.setData(that.quotation);

          uni.setStorageSync('quotation', this.quotation);


        }

      });
    },

    getSocketData(data) {

      let change = data.change;

      change = Number(change).toFixed(2);

      this.symbolQuotation1 = data;
      //console.log("回调过来0410==>"+JSON.stringify(data));
      this.symbolQuotation1.change = change;

      let low = data.low;
      let high = data.high;
      this.symbolQuotation1.high = high;
      this.symbolQuotation1.low = low;


    },

    sellListCountFn(sellListCount) {
      this.sellListCount = sellListCount;
    },
    buyListCountFn(buyListCount) {
      this.buyListCount = buyListCount;
    },
    buyListFn(buyList) {
      this.buyList = buyList;
    },
    sellListFn(sellList) {
      this.sellList = sellList;
    },

    filterQuotation(e) {
      let val = e.detail.value
      if (!val) {
        this.quotation = this.originalQuotation
      } else {
        this.quotation = this.originalQuotation.filter(el => {
          val = val.toLowerCase()
          let currency_name = el.currency_name.toLowerCase()
          let legal_name = el.legal_name.toLowerCase()
          if (currency_name.indexOf(val) > -1 || legal_name.indexOf(val) > -1) {
            return el
          }
        })
      }
    },
    // 跳转
    jump(currency_name, legal_name, currency_id) {
      if (currency_name == this.currency_name && legal_name == this.legal_name && currency_id == this.currency_id) this.showSelectCoin = false
      const url = `/pages/transaction/contract_kline?currency_name=${currency_name}&legal_name=USDT&currency_id=${currency_id}`
      uni.reLaunch({
        url
      })
    },


    getMarketDepthData() {
      let that = this;
      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      that.pushUUID = pushUUID;
      let userId = that.pushUUID;

      let currencyNameStr = that.currency_name.toLowerCase();
      if (currencyNameStr=="hccoin"){
        currencyNameStr="agld"
      }

      that.ws = new WebSocket("ws://h5.ymkuzhan.com/market/websocket2/" + userId);

      // 监听连接成功
      that.ws.onopen = () => {
        console.log("WebSocket 连接成功");
      };

      // 接收服务器消息
      that.ws.onmessage = (event) => {
        let data= event.data
        //console.log("盘口推送===>"+JSON.stringify(data));

        data = JSON.parse(data);

        let coin = data.coin;
        let cmd = data.cmd;


        //if (cmd == "depth"&&coin == currencyNameStr) {
        if (cmd == "depth") {

          if (coin == currencyNameStr) {
            let msgTxt = data.msgTxt;

            msgTxt = JSON.parse(msgTxt);

            let bids = msgTxt.bids;
            if (bids) {

              //bids=JSON.parse(bids);

            }
            let asks = msgTxt.asks;
            if (asks) {
              //asks=JSON.parse(asks);
              //console.log('asks-->>深度0101收到服务器内容==>' + JSON.stringify(asks));
            }

            if (bids == null) {
              bids = [];
            }
            let inData = bids;
            if (asks == null) {
              asks = [];
            }
            let outData = asks.reverse();
            let [inlist, outList] = [inData, outData];
            let [max, max1] = [0, 0];


            if (inData && inData.length > 0) {
              for (let i in inData) {
                inlist[i].price = inlist[i][0];
                inlist[i].number = inlist[i][1];
                //inlist[i].all = that.getRandom;
                max = inlist[i].number > max ? inlist[i].number : max;
              }
              that.inMaxValue = max;
              that.buyList = inlist.slice(0, 10);
            }


            if (outList && outList.length > 0) {
              for (let i in outList) {
                outList[i].price = outList[i][0];
                outList[i].number = outList[i][1];
                max1 = outList[i].number > max1 ? outList[i].number : max;
                that.sellMaxValue = outList[i].number;
                //outList[i].all = that.getRandom;
              }
              that.sellMaxValue = max1;
              that.sellList = outList.slice(0, 10);
            }


            if (that.buyList && that.buyList.length > 0) {
              that.buyListCount = that.buyList.reduce((total, item) => {
                return total + item[1] * 1
              }, 0);
            }
            if (that.sellList && that.sellList.length > 0) {
              that.sellListCount = that.sellList.reduce((total, item) => {
                return total + item[1] * 1
              }, 0);
            }

            //
            // that.$emit('updateDepthData',{buyList:that.buyList,sellList:that.sellList,
            //   buyListCount:that.buyListCount,sellListCount:that.sellListCount});

            that.$emit('sellListFn', that.sellList);
            that.$emit('buyListFn', that.buyList);

            that.$emit('sellListCountFn', that.buyListCount);
            that.$emit('buyListCountFn', that.sellListCount);
          }

        }
      };

      // 监听错误
      that.ws.onerror = (error) => {
        console.error("WebSocket 错误:", error);
      };

      // 监听连接关闭
      that.ws.onclose = () => {
        console.log("WebSocket 连接关闭");
      };
    },


    //查看是否已添加自选
    async checkOptional() {
      this.$https.initDataToken({
        url: 'tx/favor/findV2024',
        type: 'POST',
        //data
      }, (res, msg) => {
        let data = res.data;
        if (data) {
          let favList = data.data;
          const item = favList.find(item => item.symbol === this.currency_name + '/USDT')
          if (item) {
            this.optionalId = 9999999;
          }

        }

      })


    },
    //添加自选
    addOptional() {
      this.$u.throttle(() => {
        const {
          currency_name,
          i18n
        } = this
        let data = {symbol: currency_name + '/USDT'};
        let symbol = currency_name + '/USDT';
        this.$https.initDataToken({
          url: 'tx/favor/add?symbol=' + symbol,
          type: 'POST',
          //data
        }, (res, msg) => {
          this.optionalId = 9999999;
          this.$utils.showToast(i18n.addOptionalSuccess)
        })

      }, 1200)
    },
    // 删除自选
    delOptional() {
      this.$u.throttle(() => {
        const {
          optionalId,
          i18n
        } = this

        let symbolStr = this.currency_name + '/USDT';
        this.$https.initDataToken({
          url: 'tx/favor/delete?symbol=' + symbolStr,
          type: 'POST'
        }, (res, msg) => {
          this.optionalId = 0
          this.$utils.showToast(i18n.delOptionalSuccess)
        })
      }, 1200)
    },


    // 获取已购买的秒合约列表和余额
    getPayable() {
      const token = this.$store.state.token
      if (!token) return
      this.$u.api.market.getPayable().then(res => {
        const data = res.message.find(item => item.id == this.currency_id)
        //this.microInsurance = data.user_wallet.micro_with_insurance
      })
    },
    //提交购买
    submit() {
      this.actualPL = null;
      this.$u.throttle(() => {
        const {buyDirection, symbolQuotation, currentTimer, number, i18n} = this
        // match_id,currency_id,type,seconds,number
        const {id, legal_id} = symbolQuotation
        if (!number || !this.$u.test.amount(number)) {
          this.$utils.showToast(i18n.plsIptCrtNumber)
          return false
        }

        this.$u.api.market.buySeconds(id, legal_id, buyDirection, currentTimer, number).then(res => {
          this.buyInfo = res.message
          this.showCountDown = true

          this.countDownTime = Number(this.buyInfo.seconds)
          if (this.countDown) clearInterval(this.countDown)
          this.countDown = setInterval(() => {

            if (this.countDownTime >= 1) {
              this.countDownTime--
            } else {
              this.countDownTime = 0;
              clearInterval(this.countDown)
              this.countDown = null
              // 獲取交易結果
              this.$u.api.market.getResult(this.buyInfo.id).then((res) => {
                let _data = res.message;
                this.actualPL = Number(_data.fact_profits)

              });
              // this.continueTrade()
            }
          }, 1000)
        })
      }, 1200)

    },
    //接收seconds信息
    getSecondsList(data) {

    },
    //继续交易
    continueTrade() {
      // 关闭所有弹窗
      this.showBuyConfirm = false
      this.showCountDown = false
    },
    //返回
    back() {
      const from = this.from || 'index'
      const url = `/pages/${from}/${from}`
      uni.reLaunch({
        url
      })

    }
  },
  computed: {
    i18n() {
      return this.$t("transaction")
    },
    symbol() {
      return this.currency_name + '/' + this.legal_name
    },
    nav() {
      const i18n = this.$t("transaction")
      return [{
        name: i18n.futures
      }, {
        name: i18n.seconds
      }, {
        name: i18n.coins
      }]
    },
    quotationNav() {
      const i18n = this.$t("transaction")
      return [{
        name: i18n.tradingPair,
        align: ''
      },
        {
          name: i18n.lastPrice,
          align: 'justify-content-center'
        },
        {
          name: i18n.todayChange,
          align: 'justify-content-end'
        }]
    },
    //预计盈亏，
    expectedPL() {
      // 计算方法
      // open_price 购买时的价格，newprice实时价格

      const {symbolQuotation, buyInfo, countDownTime} = this
      const open_price = buyInfo.open_price ? Number(buyInfo.open_price) : 0
      //如果countDownTime==0，就不用计算了
      //如果还没下单，也不用计算
      if (!open_price || !countDownTime) return 0

      const newprice = Number(symbolQuotation.close)
      const buyDirection = Number(buyInfo.type)

      // open_price == newprice ，盈亏为0
      if (open_price == newprice) return 0

      // 如果购买方向和当前涨跌情况相同,则计算结果为 (number * profit_ratio) / 100
      const number = Number(buyInfo.number)
      const profit_ratio = Number(buyInfo.profit_ratio)
      if ((buyDirection == 1 && newprice > open_price) || (buyDirection == 2 && open_price > newprice)) {
        return parseFloat(((number * profit_ratio) / 100).toFixed(4))
      }

      // 如果购买方向和当前涨跌情况相反,则计算结果为 - number
      return parseFloat((number * -1).toFixed(4))

    }
  },
  onHide() {
    // if(this.countDown){
    // 	clearInterval(this.countDown)
    // }
  },
  onUnload() {

  }

}
</script>

<style>
page {

  background: #000000;
}
</style>
<style lang="scss" scoped>
page,
body,
html {


}

.actualPL {
  width: 200 rpx;
  height: 200 rpx;
  display: flex;
  margin: 0 auto;
  justify-content: center;
  align-items: center;
  font-size: 66 rpx;
  color: #fff;
  border-radius: 50%;

  &.green {
    background: #35AD7A !important;
  }

  &.red {
    background: #FF5c51 !important;
  }
}

.market {
  color: rgba(255, 255, 255, .7);

  .search {
    border-bottom: 2 rpx solid rgba(255, 255, 255, .1);

    .input {
      height: 38 rpx;
      flex: 1;

      .input-placeholder {
        color: #fff;
      }
    }
  }

  .market-item {
    overflow: hidden;
    padding: 20 rpx 0;
    border-top: 2 rpx solid rgba(255, 255, 255, .1);
    align-items: center;
    display: grid;
    grid-template-columns: 1.1fr 1fr 1fr;

    .right {
      margin-left: auto;
      width: 120 rpx;
      height: 50 rpx;
      line-height: 50 rpx;
      text-align: center;
      border-radius: 10 rpx;
      background-color: #15be97;
      color: #fff;
      font-size: 24 rpx;
    }
  }
}

.footer {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 20;
  border-radius: 20 rpx 20 rpx 0 0;
  padding: 20 rpx 30 rpx;
  color: rgba(255, 255, 255, .5);
  display: flex;
  align-items: center;
  justify-content: space-between;

  .btn {
    color: rgba(255, 255, 255, .9);
    text-align: center;
    width: 49.8%;
    background-size: 100% 100%;
    height: 80 rpx;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;

    &.btn1 {
      //background-image: url('../../static/image/icon/k-icon-1.png');

    }

    &.btn2 {
      //background-image: url('../../static/image/icon/k-icon-2.png');
      position: relative;
      //left: -20rpx;
    }
  }
}

.trade-input {
  border: 2 rpx solid #eee;
  border-radius: 10 rpx;
  display: block;
  padding: 14 rpx 20 rpx;
  font-weight: bold;

  .input-placeholder {
    color: rgba(51, 51, 51, 0.4);
    font-weight: normal;
  }
}

.count-down {
  width: 200 rpx;
  height: 200 rpx;
  display: flex;
  margin: 0 auto;
  justify-content: center;
  align-items: center;
  font-size: 66 rpx;
  color: #fff;
  border-radius: 50%;
}

.fixed-count-down {
  position: fixed;
  right: 30 rpx;
  width: 120 rpx;
  height: 120 rpx;
  border-radius: 50%;
  bottom: 10vh;
  z-index: 10;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  flex-direction: column;
}

.connect_btn {
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #000000), color-stop(55.21%, #000000), to(#000000));
  background: -webkit-linear-gradient(left, #000000 10%, #000000 55.21%, #000000 100%);
  background: -o-linear-gradient(left, #000000 10%, #000000 55.21%, #000000 100%);
  background: linear-gradient(90deg, #000000 10%, #000000 55.21%, #000000 100%);

  justify-content: center;
  align-items: center;

  text-align: center;
}

.activeTab {
  color: #ffffff;
  font-weight: 700;
}

.normalTab {
  color: #909090;
  font-weight: normal;
}
</style>
