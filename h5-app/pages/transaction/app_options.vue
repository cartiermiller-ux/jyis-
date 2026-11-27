<template>
  <view style="background: #000000;">
    <scroll-view  scroll-y="true"  style="background: #000000;">


    <view class="status_bar"></view>
    <view class="mx-30 pt-30">
      <view class="d-flex-between-center">


      </view>

      <view class="d-flex-between-center mt-50 text-white ">
        <u-icon name="arrow-leftward" class="backBtn" size="38" color="#ffffff"></u-icon>
        <view class="d-flex align-items-center font-weight-bold opacity-75" @click="showSelectCoin=true">
          <u-icon name="list-dot" size="42" class="position-relative" style="top: 2rpx;"></u-icon>
          <text class="font-size-40 mx-10">{{ currency_name + '/' + legal_name }}</text>
          <text v-if="symbolQuotation.change" class="tag"
                :class="symbolQuotation.change > 0 ? 'tag-success' : 'tag-error'">{{ symbolQuotation.change }}%
          </text>
        </view>
        <view class="d-flex align-items-center">


          <u-icon name="order" size="42" :color="$baseColor" class="mr-20"
                  @click="$utils.jump('/pages/transaction/seconds_order?match_id='+matchId+'&currency_id='+currency_id,'redirectTo')"></u-icon>


          <u-icon name="star-fill" size="42" :color="$baseColor" v-if="optionalId" @click="delOptional">
          </u-icon>
          <u-icon name="star" size="42" :color="$baseColor" v-else @click="addOptional"></u-icon>
        </view>
      </view>
    </view>
    <!-- 所有行情列表 -->
    <u-popup v-model="showSelectCoin" mode="top" length="780" contentBackgroundColor="#333333"
             :mask-custom-style="{background: 'rgba(0, 0, 0, 0.7)'}" :border-radius="0">
      <view class="status_bar"></view>
      <view class="px-30 market">
        <view class="search d-flex align-items-center py-20">
          <u-icon name="search" size="38"></u-icon>
          <input type="text" class="input" :placeholder="$t('common.search')" confirm-type="search"
                 @input="filterQuotation">
        </view>
        <view class="d-grid py-20" style="grid-template-columns:1.1fr 1fr 1fr;">
          <view class="d-flex align-items-center font-size-22 opacity-50" v-for="(item,index) in quotationNav"
                :class="item.align">
            <text>{{ item.name }}</text>
          </view>
        </view>
        <scroll-view scroll-y="true" style="height: 600rpx;">
          <view class="market-item" v-for="item in quotation"
                @click="jump(item.currencyName,32,item.id)">
            <view class="left">
              <text class="d-block">
                <text class="font-size-28 font-weight-bold">{{ item.currencyName }}</text>
                <text class="font-size-22 opacity-50">/USDT</text>
              </text>
              <text class="d-block font-size-22 opacity-50">24H:
                {{ Number(item.volume) | setPrecision(2) }}
              </text>
            </view>
            <view class="text-center">
              <text class="d-block font-size-30 font-weight-bold">
                {{ item.close | setPrecision(2) }}
              </text>
            </view>
            <view class="">
              <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}">
                {{ item.change + '%' }}
              </view>
            </view>
          </view>
        </scroll-view>

      </view>
    </u-popup>
    <!-- 一些数据 -->
    <view class="d-flex-between-center p-30" style="height: 152rpx;">
      <block v-if="symbolQuotation.close">
        <view class="">
          <text class="d-block font-size-40 font-weight-bold"
                :style="{color:$utils.getColor(symbolQuotation1.change)}">
            {{ Number(symbolQuotation1.close).toFixed(4) }}
          </text>
          <view class="d-flex align-items-baseline mt-10">
            <text class="font-size-22 opacity-30 text-white">
              {{ (symbolQuotation1.close * $store.state.fiat.rate).toFixed(2) }}{{ $store.state.fiat.currency_code }}
            </text>
            <text class="font-size-22 ml-12"
                  :style="{color:$utils.getColor(symbolQuotation1.change)}">{{ symbolQuotation1.change }}%
            </text>
          </view>
        </view>
        <view class="">
          <view class="d-flex">
            <text class="d-block opacity-30 text-white font-size-22">{{ i18n.dayHigh }}</text>
            <text class="d-block font-size-22 opacity-80 text-white ml-20">{{ symbolQuotation1.high }}</text>
          </view>
          <view class="d-flex mt-8">
            <text class="d-block opacity-30 text-white font-size-22">{{ i18n.dayLow }}</text>
            <text class="d-block font-size-22 opacity-80 text-white ml-20">{{ symbolQuotation1.low }}</text>
          </view>
        </view>
      </block>
      <data-loading v-else></data-loading>
    </view>
    <!-- k线图 -->
    <klinechart :currency_name="currency_name" :legal_name="legal_name"  ref="child"
                @getSocketData="getSocketData"  @buyListFn="buyListFn" @sellListFn="sellListFn"
                @buyListCountFn="buyListCountFn" @sellListCountFn="sellListCountFn"
                :precision="symbolQuotation.precision_length">
    </klinechart>

    <!-- 委托挂单 -->
    <!-- <u-gap height="20" bg-color="#333333"></u-gap> -->
    <view class="px-30">
      <text class="d-block font-size-32 py-20 text-white opacity-75">{{ i18n.entrustPendingOrder }}</text>
      <view class="d-flex overflow-hidden">
        <view class="text-white w-50">
          <text class="d-block font-size-20 opacity-30 pb-20">{{ i18n.buyUp }}</text>
          <view class="d-flex-between-center px-10 py-16 position-relative font-size-22" v-for="item in buyList">
            <text class="opacity-75">{{ item[1] }}</text>
            <text :style="{color:$downColor}">{{ item[0] }}</text>
            <view class="position-absolute opacity-20" style="top: 0;bottom: 0;right: 0;"
                  :style="{background:$downColor,width:(item[1]/buyListCount*100*10+'%')}"></view>
          </view>
        </view>
        <view class="text-white w-50">
          <text class="d-block font-size-20 opacity-30 pb-20">{{ i18n.buyDown }}</text>
          <view class="d-flex-between-center px-10 py-16 position-relative font-size-22" v-for="item in sellList">
            <text :style="{color:$upColor}">{{ item[0] }}</text>
            <text class="opacity-75">{{ item[1] }}</text>
            <view class="position-absolute opacity-20" style="top: 0;bottom: 0;left: 0;"
                  :style="{background:$upColor,width:(item[1]/sellListCount*100*10+'%')}"></view>
          </view>
        </view>
      </view>
    </view>


    <!-- 秒合约 -->
    <block v-if="currentNav == 1">
      <!-- 浮动的按钮工具 -->
      <view class="footer font-size-22" v-if="symbolQuotation1.close">
        <view class="btn btn1" @click="funA">
          <text class="">{{ Number(symbolQuotation1.close).toFixed(4) }}</text>
          <text class="d-block font-size-22">{{ i18n.buyUp }}</text>
        </view>
        <view class="btn btn2" @click="funB">
          <text class="">{{ Number(symbolQuotation1.close).toFixed(4) }}</text>
          <text class="d-block font-size-22">{{ i18n.buyDown }}</text>
        </view>
      </view>

      <!-- 弹出秒合约购买 -->
      <u-popup v-model="showBuyConfirm" mode="bottom" length="52%" contentBackgroundColor="rgba(255, 255, 255,1)"
               :border-radius="10">
        <view class="p-30">
          <view style="display: flex;">
            <text class="d-block font-size-30 font-weight-bold" style="flex: 1">{{ i18n.orderConfirm }}</text>
            <view>
              <view @click="showBuyConfirm = false">
                {{ $t("common.cancel") }}
              </view>
            </view>
          </view>


          <view class="d-flex-between-center border-bottom-white py-40">
            <text class="opacity-50">{{ i18n.tradingPair }}</text>
            <text class="font-weight-bold">{{ currency_name + '/' + legal_name }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50">{{ i18n.direction }}</text>
            <text class="font-weight-bold" :class="buyDirection == 1 ? 'text-success' : 'text-error'">
              {{ buyDirection == 1 ? i18n.buyUp : i18n.buyDown }}
            </text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50">{{ i18n.currentPrice }}</text>
            <text class="font-weight-bold">{{ symbolQuotation1.close }}</text>
          </view>
          <view class="border-bottom-white py-16">
            <text class="opacity-50">{{ i18n.selectTime }}</text>

            <view class="d-flex-between-center mt-16" v-if="buyDirection == 1">

              <text v-for="item in timers" class="tag w-20 text-center font-size-30 d-block"
                    :class="currentTimer == item ? 'tag-success py-12' : 'tag-plain-success py-10'"

                    @click="currentTimerFn(item)">{{ item }}s

                <span style="font-size: 16rpx"  v-if="item === 30">win70%</span>
                <span style="font-size: 16rpx"  v-if="item === 60">win80%</span>

                <span style="font-size: 16rpx"  v-if="item === 120">win90%</span>
                <span style="font-size: 16rpx;"  v-if="item === 180">win100%</span>
              </text>

            </view>







            <view class="d-flex-between-center mt-16" v-else-if="buyDirection == 2">
              <text v-for="item in timeList" class="tag w-20 text-center font-size-30 d-block"
                    :class="currentTimer == item ? 'tag-error py-12' : 'tag-plain-error py-10'"
                    @click="currentTimerFn(item)">{{ item.seconds }}s
                <span style="font-size: 16rpx">win{{Number(item.profit_ratio).toFixed(0)}}%</span>


              </text>

            </view>
          </view>

          </br>

          <text class="opacity-50 py-16" style="width: 100px;">{{ i18n.number1 }}</text>

          <view class="py-16" style="border:1px solid #f1f1f1;margin-top: 5px;display: flex;">
            <input type="digit" inputmode="decimal" v-model="number" class="trade-input mt-10 " :placeholder="amountTip" style="flex: 1;padding-left: 5px;">
          </view>

          <text class="d-block mt-8 font-size-24 opacity-75">
            {{ i18n.balance + ':' + Number(microInsurance).toFixed(4) + 'USDT' }}
          </text>

          <view class="d-flex-between-center mt-30">

            <button class="w-80 font-size-28 py-0" @click="submit"
                    :class="buyDirection == 1 ? 'success-button' : 'error-button'">{{ $t("common.confirm") }}
            </button>
          </view>

        </view>
      </u-popup>

      <!-- 秒合约购买后的计时弹窗 -->
      <u-popup v-model="showCountDown" mode="bottom" length="52%" contentBackgroundColor="rgba(255, 255, 255,1)"
               @close="showCountDown = false" :closeable="true" :closeOnClickOverlay="true"
               :border-radius="2" :mask-close-able="true">
        <view class="p-30">

          <view class="" v-if="actualPL==null">
            <text class="count-down bg-primary">{{ countDownTime }}</text>
          </view>

          <view class="" v-else>
            <text class="actualPL bg-primary" :class="actualPL>0?'green':'red'">
              {{ actualPL > 0 ? '+' : '' }}{{ actualPL }}
            </text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16 mt-40">
            <text class="opacity-50">{{ i18n.tradingPair }}</text>
            <text class="font-weight-bold">{{ currency_name + '/' + legal_name }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50">{{ i18n.direction }}</text>
            <text class="font-weight-bold" :class="buyInfo.type == 1 ? 'text-success' : 'text-error'">
              {{ buyInfo.type == 1 ? i18n.buyUp : i18n.buyDown }}
            </text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50">{{ i18n.buyPrice }}</text>
            <text class="font-weight-bold">{{ Number(buyInfo.open_price).toFixed(4) }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16" v-if="showCurrentPrice == true">
            <text class="opacity-50">{{ i18n.currentPrice }}</text>
            <text class="font-weight-bold">{{ symbolQuotation1.close }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50">{{ i18n.number }}</text>
            <text class="font-weight-bold">{{ number }}USDT</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16 font-weight-bold" v-if="actualPL==null">
            <text class="opacity-50">{{ i18n.expectedPL }}</text>
            <text :style="{color:$utils.getColor(expectedPL)}">{{ expectedPL }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16 font-weight-bold" v-else>
            <text class="opacity-50">{{ i18n.actualPL }}</text>
            <text :style="{color:$utils.getColor(actualPL)}">{{ actualPL }}</text>
          </view>
          <button class="mt-36 font-size-28 py-0 primary-button" @click="continueTrade">{{ i18n.continueTrade }}
          </button>
        </view>
      </u-popup>
      <!-- 如还有倒计时，则显示 -->
      <view class="fixed-count-down" v-if="countDownTime && !showCountDown"
            :style="{backgroundColor:$utils.getColor(expectedPL)}" @click="showCountDown=true">
        <text class="font-size-28">{{ countDownTime }}s</text>
        <text class="font-size-36">{{ expectedPL }}</text>
      </view>
    </block>
    </scroll-view>

  </view>
</template>
<script>

export default {
  data() {
    return {

      tVal:0,
      closeVal:0,
      openVal:0,

      currentVal:[],
      matchId:32,
      timeList:[],
      amountTip: "Please enter the amount",
      showCurrentPrice: true,
      currency_name: '',
      legal_name: '',
      currency_id: 0,
      showSelectCoin: false,
      originalQuotation: [],
      quotation: [],
      symbolQuotation: {},
      symbolQuotation1: {},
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
      roomId: '',
      platform: '',
      pageVisible: false,
      socketOpen: false,
      pushUUID: "",
    };
  },
  onLoad(options) {
    const {
      from,
      currency_name,
      legal_name,
      currency_id,
        token
    } = options
    this.from = from || ''
    this.currency_name = currency_name || "BTC"
    this.legal_name = legal_name || "USDT"
    this.currency_id = currency_id || 32
    //this.getMarketDepthData()

    uni.setStorageSync('token', token);
    this.$store.commit('setToken', token);




    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("home.market")
    });

    this.getLeverDeal(this.currency_id, 23);
    this.getDepthFn();


    let url = "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotation?coin="+this.currency_name.toLowerCase();
    let data = [];
    let that=this;
    uni.request({
      url: url,
      method: "GET",
      dataType: "json",  //指定服务器返回的数据类型
      //jsonpCallback: "showData",  //指定回调函数名称
      success: function (response) {
        data = response.data;

        data=data.data;
        let close=data.close;
        that.symbolQuotation.close=close;
        that.symbolQuotation1.close=close;
        let currency_id=data.id;
        that.symbolQuotation.currency_id=currency_id;
        that.symbolQuotation.legal_id=23;


      }
    });

    let pushUUID = uni.getStorageSync("pushUUID");
    if (pushUUID == null || pushUUID.length < 10) {
      pushUUID = this.uuid();

      uni.setStorageSync('pushUUID', pushUUID)
    }
    this.pushUUID = pushUUID;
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

    document.addEventListener('UniAppJSBridgeReady', function() {
      document.querySelector('.backBtn').addEventListener('click', function(evt) {
        var target = evt.target;

          var action = target.getAttribute('data-action');
          if(action === 'navigateTo') {
            uni.navigateBack({  //uni.navigateTo跳转的返回，默认1为返回上一级
              delta: 1
            });
          }

      });
    });



  },
  mounted() {
    //this.subMarketDepth();
  },
  methods: {
    sellListCountFn(sellListCount){
      this.sellListCount= sellListCount;
    },
    buyListCountFn(buyListCount){
      this.buyListCount= buyListCount;
    },
    buyListFn(buyList){

      this.buyList=buyList;
    },
    sellListFn(sellList){

      this.sellList=sellList;

    },

    uuid() {
      var s = [];
      var hexDigits = "0123456789abcdef";
      for (var i = 0; i < 36; i++) {
        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1);
      }
      s[14] = "4"; // bits 12-15 of the time_hi_and_version field to 0010
      s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1); // bits 6-7 of the clock_seq_hi_and_reserved to 01
      s[8] = s[13] = s[18] = s[23] = "-";

      var uuid = s.join("");
      return uuid;
    },
    getDepthFn(){
      let that=this;
      let url = "http://h5.ymkuzhan.com/market/binance/spot/depth2?symbol=BTCUSDT";
      let data = [];
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",  //指定服务器返回的数据类型
        //jsonpCallback: "showData",  //指定回调函数名称
        success: function (response) {
          data = response.data;


          let inData=data.data.asks;
          let outData=data.data.bids;

          let[inlist,outList] = [inData,outData];
          let [max, max1] = [0, 0];
          for (let i in inData) {

            inlist[i].price = inlist[i][0];
            inlist[i].number = inlist[i][1];
            //inlist[i].all = that.getRandom;
            max = inlist[i].number > max ? inlist[i].number : max;
          }

          that.inMaxValue = max;
          that.buyList = inlist.slice(0,6);

          for (let i in outList) {
            outList[i].price = outList[i][0];
            outList[i].number = outList[i][1];
            max1 = outList[i].number > max1 ? outList[i].number : max;
            that.sellMaxValue = outList[i].number;
            //outList[i].all = that.getRandom;
          }
          that.sellMaxValue = max1;
          that.sellList = outList.slice(0,6);

          that.buyListCount = that.buyList.reduce((total, item) => {
            return total + item[1] * 1
          }, 0);

          that.sellListCount = that.sellList.reduce((total, item) => {
            return total + item[1] * 1
          }, 0);





        }
      });
    },


    funA(){
      this.buyDirection=1;
      this.showBuyConfirm=true;
      this.getLeverDeal(this.currency_id, 23);

    },
    funB(){
      this.buyDirection=2;
      this.showBuyConfirm=true;
      this.getLeverDeal(this.currency_id, 23);

    },
    currentTimerFn(item) {
      this.currentTimer = item;

      //
      if (item === 30){
        let po=this.timeList[0];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);
        this.amountTip= min_amount+"-"+max_amount+"usdt";
      }
      if (item === 60){
        let po=this.timeList[1];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);
        this.amountTip= min_amount+"-"+max_amount+"usdt";
      }
      if (item === 120){
        let po=this.timeList[2];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);
        this.amountTip= min_amount+"-"+max_amount+"usdt";
      }
      if (item === 180){
        let po=this.timeList[3];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);
        this.amountTip= min_amount+"-"+max_amount+"usdt";
      }

    },
    //获取杠杆的一些信息和持仓列表
    getLeverDeal(currency_id, legal_id) {
      //getMicroDeal: (currency_id,legal_id) => vm.$u.post("/microtrade/micro_deal",{currency_id,legal_id}),
      //this.$u.api.market.getMicroDeal(currency_id, legal_id).then(res => {
      let data={currency_id:currency_id,legal_id:legal_id};
      this.$https.initDataToken({
        url: 'microtrade/micro_deal',
        type: 'POST',
        data
      }, (res, msg) => {
        let user_lever = res.user_lever || 0
        //this.user_lever = Number(user_lever).toFixed(4)
        this.microInsurance = Number(user_lever).toFixed(4);
        this.matchId=res.matchId;
      })
    },

    //获取秒合约的秒数
    getSecondsSeconds() {
      let that= this;
      //getSecondsSeconds: () => vm.$u.get("/microtrade/seconds"),
      //that.$u.api.market.getSecondsSeconds().then(res => {
      this.$https.initDataToken({
        url: 'microtrade/seconds',
        type: 'GET'
      }, (res, msg) => {
        that.timers = res.map(item => item.seconds)
        that.currentTimer = that.timers[0];

        that.timeList=res;
        let po=res[0];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);
        that.amountTip= min_amount+"-"+max_amount+"usdt";

      })
    },

    subMarketDepth() {
      let that = this;

      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      that.pushUUID = pushUUID;
      let userId = that.pushUUID;
      let url = 'ws://h5.ymkuzhan.com/market/websocket2/' + userId;


      let currencyNameStr=this.currency_name.toLowerCase();

      uni.connectSocket({
        url: url
      });
      uni.onSocketOpen(function (res) {

        that.socketOpen = true;
        //that.sendSocketMessage();

      });
      uni.onSocketError(function (res) {

      });
      uni.onSocketMessage(function (res) {
        try {
          let data = res.data;

          data = JSON.parse(data);
          //
          let coin = data.coin;
          coin=coin.toLowerCase();
          //
          let cmd = data.cmd;

          if (cmd === "depth") {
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
              that.buyList = inlist.slice(0, 6);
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
              that.sellList = outList.slice(0, 6);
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
          }

          if (cmd === "kline") {
            let msgTxt = data.msgTxt;
            msgTxt = JSON.parse(msgTxt);
            let k = msgTxt.k;
            //console.log('收到服务器内容kline==>' + JSON.stringify(msgTxt));
            let symbol = currencyNameStr;
            //console.log("当前币种===>"+currencyNameStr);

            let close = k.c;
            let high = k.h;
            let vol = k.v;
            let low = k.l;
            let open = k.o;
            //console.log('收到服务器内容close1111==>' + close+" symbol="+symbol+"  coin="+coin);
            let symbolStr = currencyNameStr + "USDT";
            //console.log("symbolStr==>" + symbolStr + " coin=>" + coin);
            if (currencyNameStr == coin) {
              close = Number(close).toFixed(2);
              that.symbolQuotation1.now_price=close;
              that.symbolQuotation1.close=close;

              let chg = (close - open) / open;
              let chg100 = chg * 100;
              chg100 = parseFloat(chg100);
              //jo.change = chg100;
              //console.log("chg100=="+chg100);
              if (chg100 < 0) {
                let chg100B = -chg100;
                //jo.change = -chg100B.toFixed(2);
              } else {
                //jo.change = chg100.toFixed(2);
              }

              const currentVal = {
                id: Number(k.t),
                timestamp: Number(k.t),
                open: Number(k.o),
                high: Number(k.h),
                low: Number(k.l),
                close: Number(k.c),
                volume: Number(k.v),
              }

              //that.currentVal = currentVal;
              //:tVal="tVal" :closeVal="closeVal" :openVal="openVal"
              that.tVal=Number(k.t);
              that.closeVal=Number(k.c);
              that.openVal=Number(k.o);
              //console.log("传递实时数据====>"+Number(k.t));
              //that.$emit('getKlineData',Number(k.t));
              //that.$refs.child.updateKlineData(currentVal);

              that.symbolQuotation.now_price = close;
              that.symbolQuotation.close = close;

              that.symbolQuotation1.now_price = close;
              that.symbolQuotation1.close = close;


            }




          }


          //////


        } catch (e) {
          console.log(e);
        }


      });

    },


    getQuotation() {
      const optionalList = [];
      let that = this;
      uni.request({
        url: "http://h5.ymkuzhan.com/market/binance/redis/getHomeLatestQuotations",
        type: "GET",
        dataType: "json",
        success: function (response) {

          let quotationList = response.data.data;


          that.quotation = quotationList.map(item => {
            item.precision_length = 4;
            let change= Number(100*(item.close - item.open)/item.open);
            change=change.toFixed(2);
            item.change=change;
            if (item.currencyName==="SHIB"){
              item.change="0.52";
            }
            if (item.currencyName==="DOGE"){
              item.change="-0.67";
            }
            if (item.currencyName==="TESLA"){
              item.change="0.1";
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
      let change = 100 * (data.close - data.open) / data.open;
      //console.log("change更新顶部数据" + change);
      change = Number(change).toFixed(2);

      this.symbolQuotation1 = data;
      this.symbolQuotation1.change = change;


    },
    //获取子组件socket返回的data
    // getSocketData(data) {
    //   if (this.currency_name == data.currency_name && this.legal_name == data.legal_name) {
    //     this.symbolQuotation = {
    //       ...this.symbolQuotation,
    //       ...data
    //     }
    //   }
    //
    //   const has = this.originalQuotation.findIndex(item => item.currency_name == data.currency_name && item
    //       .legal_name == data.legal_name)
    //   if (has > -1) {
    //     let obj = {
    //       ...this.originalQuotation[has],
    //       ...data,
    //     }
    //     this.originalQuotation.splice(has, 1, obj)
    //   }
    // },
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
      if (currency_name === this.currency_name  && currency_id === this.currency_id) this.showSelectCoin = false
      const url = `/pages/transaction/options?currency_name=${currency_name}&legal_name=USDT&currency_id=${currency_id}`
      uni.reLaunch({
        url
      })
    },


    //查看是否已添加自选
    async checkOptional() {
      const token = this.$store.state.token
      if (!token) return
      //getOptionalList: () => vm.$u.get("/optional/list"),
      //const ret = await this.$u.api.market.getOptionalList()
      this.$https.initDataToken({
        url: 'optional/list',
        type: 'GET'
      }, (res, msg) => {
        const item = res.find(item => item.currency_id === this.currency_id)
        if (item) {
          this.optionalId = item.id
        }
      });
    },
    //添加自选
    addOptional() {
      this.$u.throttle(()=>{
        const {
          currency_name,
          i18n
        } = this
        let data={symbol:currency_name + '/USDT'};
        let symbol=currency_name + '/USDT';
        this.$https.initDataToken({
          url: 'tx/favor/add?symbol='+symbol,
          type: 'POST',
          //data
        }, (res, msg) => {
          this.optionalId = res.id
          this.$utils.showToast(i18n.addOptionalSuccess)
        })
      },1200)
    },
    // 删除自选
    delOptional() {
      this.$u.throttle(() => {
        const {
          optionalId,
          i18n
        } = this

        let data={id:optionalId};
        this.$https.initDataToken({
          url: 'optional/del',
          type: 'POST',
          data
        }, (res, msg) => {
          this.optionalId = 0
          this.$utils.showToast(i18n.delOptionalSuccess)
        })
      }, 1200)
    },
    // 获取已购买的秒合约列表和余额
    getPayable() {
      // const token = this.$store.state.token
      // if (!token) return
      // this.$u.api.market.getPayable().then(res => {
      //   const data = res.message.find(item => item.id == this.currency_id)
      //   //this.microInsurance = data.user_wallet.micro_with_insurance
      // })
    },
    //提交购买
    submit() {
      this.actualPL = null;
      let amountTipStr = "Please enter the amount";
      this.number=Number(this.number);
      if (this.number==null||this.number===""||this.number<=0){
        this.$utils.showToast(amountTipStr);
        return false;
      }

      if (this.currentTimer === 30) {
        let po=this.timeList[0];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);

        let amountTipStr = "Please enter the amount["+min_amount+"-"+max_amount+"USDT]";
        if (this.number<min_amount||this.number>max_amount){
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      if (this.currentTimer === 60) {
        let po=this.timeList[1];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);

        let amountTipStr = "Please enter the amount["+min_amount+"-"+max_amount+"USDT]";
        if (this.number<min_amount||this.number>max_amount){
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      if (this.currentTimer === 120) {
        let po=this.timeList[2];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);

        let amountTipStr = "Please enter the amount["+min_amount+"-"+max_amount+"USDT]";
        if (this.number<min_amount||this.number>max_amount){
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      if (this.currentTimer === 180) {
        let po=this.timeList[3];
        let min_amount=po.min_amount;
        min_amount=Number(min_amount).toFixed(0);
        let max_amount=po.max_amount;
        max_amount=Number(max_amount).toFixed(0);

        let amountTipStr = "Please enter the amount["+min_amount+"-"+max_amount+"USDT]";
        if (this.number<min_amount||this.number>max_amount){
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }

      this.$u.throttle(() => {
        const {buyDirection, symbolQuotation, currentTimer, number, i18n} = this
        // match_id,currency_id,type,seconds,number
        const {id, legal_id} = symbolQuotation
        if (!number || !this.$u.test.amount(number)) {
          this.$utils.showToast(i18n.plsIptCrtNumber)
          return false
        }
        let  currencyName=this.currency_name;


        let data={currencyName:currencyName,
          currency_id:symbolQuotation.currency_id,
          type:buyDirection,
          seconds:currentTimer,
          lang:uni.getStorageSync("lang")||"en",
          number:number};
        this.$https.initDataToken({
          url: 'microtrade/submitV2',
          type: 'POST',
          data
        }, (res, msg) => {

          this.number="";
          this.showBuyConfirm = false;
          this.buyInfo = res;
          this.showCountDown = true

          this.showCurrentPrice = false;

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

              let data={id:this.buyInfo.id};
              this.$https.initDataToken({
                url: 'microtrade/get_result',
                type: 'GET',
                data
              }, (res, msg) => {
                this.actualPL = Number(res.fact_profits)
                //console.log(res);
              });
              // this.continueTrade()
            }
          }, 1000)
          //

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

      const {symbolQuotation1, buyInfo, countDownTime} = this
      const open_price = buyInfo.open_price ? Number(buyInfo.open_price) : 0
      //如果countDownTime==0，就不用计算了
      //如果还没下单，也不用计算
      if (!open_price || !countDownTime) return 0

      const newprice = Number(symbolQuotation1.close)
      const buyDirection = Number(buyInfo.type)

      // open_price == newprice ，盈亏为0
      if (open_price === newprice) return 0

      // 如果购买方向和当前涨跌情况相同,则计算结果为 (number * profit_ratio) / 100
      const number = Number(this.number);
      const profit_ratio = Number(buyInfo.profit_ratio);
      //alert("开始预测盈亏number===>"+number+"  profit_ratio==>"+profit_ratio);
      if ((buyDirection === 1 && newprice > open_price) || (buyDirection === 2 && open_price > newprice)) {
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
  padding-bottom: 120 rpx;
}
</style>
<style lang="scss" scoped>
page,
body,
html {
  padding-bottom: 120 rpx;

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
      background-image: url('../../static/image/icon/k-icon-1.png');

    }

    &.btn2 {
      background-image: url('../../static/image/icon/k-icon-2.png');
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
  width: 100px;
  height: 100px;
  display: flex;
  margin: 0 auto;
  justify-content: center;
  align-items: center;
  font-size: 66rpx;
  color: #fff;
  border-radius: 50px;
}

.fixed-count-down {
  position: fixed;
  left: 30rpx;
  width: 80px;
  height: 80px;
  border-radius: 60px;
  bottom: 10vh;
  z-index: 10;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  flex-direction: column;
}
</style>
