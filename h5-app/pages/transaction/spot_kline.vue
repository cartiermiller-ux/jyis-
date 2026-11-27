<template>
  <view style="background: #000000;padding-bottom: 200px;overflow-x: hidden;">
    <view class="status_bar"></view>
    <view class="mx-30 pt-30">


      <view class="d-flex-between-center mt-10 text-white ">

        <image src="/static/icon_bar_back_white.png" style="width: 22px;height: 22px;"
               @click="back"></image>
        <view class="d-flex align-items-center font-weight-bold" @click="showSelectCoin=true">

          <text class="font-size-40 mx-10" style="color: #ffffff;">{{ currency_name + '/' + legal_name }}</text>
          <text v-if="symbolQuotation.change" class="tag"
                :style="{color:$utils.getColor(symbolQuotation.change)}">{{ symbolQuotation.change }}%
          </text>
          <image src="/static/icon_triangle_down_white_16.png" style="width:20px;height:20px;margin-left:2px;"></image>
        </view>
        <view class="d-flex align-items-center">
          <!-- 合约订单 -->
          <u-icon name="order" size="42" :color="$baseColor" class="mr-20"
                  @click="$utils.jump(`/pages/transaction/contract_order?currency_id=${symbolQuotation.currency_id}&legal_id=${symbolQuotation.legal_id}`,'redirectTo')"
                  v-if="currentNav == 0 && symbolQuotation.id"></u-icon>
          <!-- 秒合约订单 -->
          <u-icon name="order" size="42" :color="$baseColor" class="mr-20"
                  @click="$utils.jump('/pages/transaction/seconds_order?match_id='+symbolQuotation.id,'redirectTo')"
                  v-else-if="currentNav == 1 && symbolQuotation.id"></u-icon>
          <!-- 币币订单 -->
          <u-icon name="order" size="42" :color="$baseColor" class="mr-20"
                  @click="$utils.jump('/pages/transaction/currency_order','redirectTo')"
                  v-else-if="currentNav == 2 && symbolQuotation.id"></u-icon>
          <!--          <u-icon name="star-fill" size="42" :color="$baseColor" v-if="optionalId" @click="delOptional">-->
          <!--          </u-icon>-->
          <!--          <u-icon name="star" size="42" :color="$baseColor" v-else @click="addOptional"></u-icon>-->

          <image src="/static/icon_collect_yes.png" v-if="optionalId" @click="delOptional"
                 style="width: 20px;height: 20px;"></image>


          <image src="/static/icon_collect_no.png" v-if="!optionalId" @click="addOptional"
                 style="width: 20px;height: 20px;"></image>


        </view>
      </view>
    </view>
    <!-- 所有行情列表 -->
    <u-popup v-model="showSelectCoin" mode="bottom" length="780" contentBackgroundColor="#000000"
             :mask-custom-style="{background: 'rgba(0, 0, 0, 0.3)'}" :border-radius="0">
      <view class="status_bar"></view>
      <view class="px-30 market" style="background: #111111;margin-top: 20px;">
        <view style="height: 10px;"></view>
        <view class="search d-flex align-items-center py-20"
              style="background: #242424;height: 32px;border-radius: 12px;line-height: 32px;">
          <image src="/static/bib/icon_common_search.png"
                 style="width: 15px;height: 15px;margin-left: 10px;margin-top:2px;">
            <input type="text" class="input" :placeholder="$t('common.search')" confirm-type="search"
                   placeholder-style="font-size:13px;"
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

      <view class="">
        <text class="d-block font-size-40 font-weight-bold"
              :style="{color:$utils.getColor(symbolQuotation1.change)}">{{ Number(symbolQuotation1.close).toFixed(4) }}
        </text>
        <view class="d-flex align-items-baseline mt-10">
          <text class="font-size-22 text-white"  v-if="lang=='zh' ">≈&nbsp;{{(symbolQuotation1.close * cnyusdt).toFixed(2)}}&nbsp;CNY</text>
          <text class="font-size-22 text-white"  v-else>≈&nbsp;{{symbolQuotation1.close.toFixed(2)}}&nbsp;USD</text>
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

    </view>
    <!-- k线图 -->
    <klinechart :currency_name="currency_name" :legal_name="legal_name" @getSocketData="getSocketData"
                :precision="symbolQuotation.precision_length">
    </klinechart>

    <!-- 委托挂单 -->
    <!-- <u-gap height="20" bg-color="#333333"></u-gap> -->
    <view class="px-30" style="padding-bottom: 100px;">

      <div style="display: flex;width:100%;background: #000000;padding-bottom: 8px;justify-content: left;margin-left: 10px;">
        <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
             @click="changeTab(0)">
          <span :class="currentTab==0 ?'activeTab':'normalTab' " >{{i18n.entrustPendingOrder}}</span>

          <view v-if="currentTab==0" style="height: 2px;margin-top: 4px;" class="connect_btn"></view>
        </div>

        <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left:50px;" :style="{marginLeft:mx+'px'}"
             @click="changeTab(1)">
          <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{i18n.completeOrder}}</span>
          <view v-if="currentTab==1" style="height: 2px;margin-top: 4px;" class="connect_btn"></view>
        </div>

      </div>
      <view style="display: flex;width: 100%;margin-top: 10px;" v-if="currentTab ==0 ">
        <view style="text-align: left;font-size: 12px;color: #939393;">{{i18n.buy}}</view>
        <view  style="text-align: left;font-size: 12px;color: #000000;">{{i18n.buyDown}}</view>
        <view  style="text-align: center;flex: 1;font-size: 12px;color: #939393;">{{$t('transaction.sell')}}(USDT)</view>
        <view  style="text-align: right;font-size: 12px;color: #000000;">{{i18n.sell}}</view>
        <view  style="text-align: right;font-size: 12px;color: #000000;">{{i18n.buyDown}}</view>
      </view>


      <view class="d-flex overflow-hidden" v-if="currentTab ==0 ">

        <view class="text-white w-50">



          <view class="d-flex-between-center px-10 py-16 position-relative font-size-22" v-for="item in buyList">
            <text class="opacity-75">{{item[1]}}</text>
            <text  :style="{color:$downColor}">{{item[0]}}</text>
            <view class="position-absolute opacity-20" style="top: 0;bottom: 0;right: 0;" :style="{background:$downColor,width:(item[1]/buyListCount*100*10+'%')}"></view>
          </view>
        </view>
        <view class="text-white w-50">

          <view class="d-flex-between-center px-10 py-16 position-relative font-size-22" v-for="item in sellList">
            <text  :style="{color:$upColor}">{{item[0]}}</text>
            <text class="opacity-75" >{{item[1]}}</text>
            <view class="position-absolute opacity-20" style="top: 0;bottom: 0;left: 0;" :style="{background:$upColor,width:(item[1]/sellListCount*100*10+'%')}"></view>
          </view>
        </view>
      </view>

      <view v-if="currentTab ==1 ">


        <view  class="d-flex-between-center px-10 py-16 position-relative"  style="display: flex;flex-direction: row;width: 100%;height: 100%;">
          <text style="flex: 1;color: #939393;font-size: 12px;">{{$t('transaction.time')}}</text>
          <text  style="flex: 1;text-align: center;color: #939393;font-size: 12px;">{{$t('transaction.direction')}}</text>

          <text  style="flex: 1;text-align: center;color: #939393;font-size: 12px;">{{$t('transaction.price')}}</text>
          <text  style="flex: 1;text-align: right;color: #939393;font-size: 12px;">{{$t('transaction.amount')}}</text>
        </view>
        <view class="d-flex-between-center px-10 py-16 position-relative font-size-22"   style="display: flex;flex-direction: column;width: 100%;justify-content: center;align-items: center;" v-for="itemC in tradeList">
          <view style="display: flex;flex-direction: row;width: 100%;height: 100%;">
            <text style="flex: 1;color: #999999">{{ itemC.time}}</text>
            <text  style="flex: 1;text-align: center;color: #60B584;" v-if="itemC.isBuyerMaker">{{$t("transaction.buy")}}</text>
            <text  style="flex: 1;text-align: center;color: #DE4a56" v-else>{{$t("transaction.sell")}}</text>
            <text  style="flex: 1;text-align: center;">{{Number(itemC.price).toFixed(2)}}</text>
            <text  style="flex: 1;text-align: right;">{{itemC.qty}}</text>
          </view>
        </view>



      </view>

    </view>


    <!-- 币币 -->
    <block>
      <view class="footer font-size-28"  style="background: #1b1b1b;">

        <view class="btn btn1 connect_btn" style="border-radius: 26px;font-size: 16px;height: 40px;margin:10px;background: #ffffff;color: #000;font-weight: 600;"
              @click="$utils.jump(`/pages/transaction/currency?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <text class="d-block" style="color: #000000;">{{ $t("nav[2]") }}</text>
        </view>

        <view style="display: flex;flex-direction: column;"
              @click="$utils.jump(`/pages/transaction/options?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <view style="justify-content: center;align-items: center;display: flex;text-align: center">
            <image src="/static/uzx/icon_type_u.png" style="width: 20px;height: 20px;text-align: center;"></image>
          </view>
          <view style="color: #939393;text-align: center;font-size: 13px;margin-top: 3px;">
            {{$t("fund.second")}}
          </view>
        </view>

        <view style="display: flex;flex-direction: column;" @click="$utils.jump(`/pages/usdtcontract?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <view style="justify-content: center;align-items: center;display: flex;text-align: center">
            <image src="/static/uzx/icon_type_b.png" style="width: 20px;height: 20px;"></image>
          </view>
          <view style="color: #939393;text-align: center;font-size: 13px;margin-top: 3px;">
            {{$t("fund.usdtm")}}
          </view>
        </view>

        <view style="display: flex;flex-direction: column;margin-right: 20px;"  @click="$utils.jump('/pages/setting/preferencesetting')">
          <view style="justify-content: center;align-items: center;display: flex;text-align: center">
            <image src="/static/uzx/icon_type_more.png" style="width: 20px;height: 20px;"></image>
          </view>
          <view style="color: #939393;text-align: center;font-size: 13px;margin-top: 3px;">
            {{$t("common.more")}}
          </view>
        </view>

      </view>
    </block>


  </view>
</template>
<script>
export default {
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
      lang:localStorage.getItem("lang")||"en",
      cnyusdt:7.21,
      mx: 30,
      tradeList:[],
      currentTab: 0,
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
    this.currency_name = currency_name || "BTC"
    this.legal_name = legal_name || "USDT"
    this.currency_id = currency_id || 32;

    // uni.request({
    //   url: url,
    //   method: "GET",
    //   dataType: "json",  //指定服务器返回的数据类型
    //   //jsonpCallback: "showData",  //指定回调函数名称
    //   success: function (response) {
    //
    //     this.cnyusdt=Number(response.data.message);
    //
    //   }
    // });

    this.getMarketDepthData();
    /**
     * LSH/USDT==>LTC   ID:94
     * WWZ/USDT==> BCH   ID :91
     * LZBF/USDT   AAVE   ID  61
     * XGFC/USDT  DASH    900
     * PMBM/USDT   SOL    901
     * @type {default}
     */

    let that = this;
    let tmp=that.currency_name;
    if (tmp=="LSH"){
      tmp="LTC";
    }
    if (tmp=="WWZ"){
      tmp="BCH";
    }
    if (tmp=="LZBF"){
      tmp="AAVE";
    }
    if (tmp=="XGFC"){
      tmp="DASH";
    }
    if (tmp=="PMBM"){
      tmp="SOL";
    }


    uni.request({
      url: "http://h5.ymkuzhan.com/market/binance/spot/trades?symbol="+tmp+"USDT&limit=20",
      type: "GET",
      dataType: "json",
      success: function (response) {
        that.tradeList = JSON.parse(response.data.data);
        console.log("tradeList==>"+that.tradeList);
        for (let po of that.tradeList){
          //console.log("time===>"+JSON.stringify(po));
          let timestamp=po.time;
          let dateObj = new Date(timestamp);

          let hours = dateObj.getHours(); // 小时
          let minutes = dateObj.getMinutes(); // 分钟
          let seconds = dateObj.getSeconds(); // 秒钟

          po.time=hours+":"+minutes+":"+seconds;

        }

        console.log("成交===>"+that.tradeList.length);
      }
    });

    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("home.market")
    });

    this.getLeverDeal(this.currency_id, 23);

  },
  onShow() {
    uni.hideTabBar()
    this.showNav = false
    setTimeout(() => {
      this.showNav = true
    }, 100)

    //获取秒合约的秒数
    //this.getSecondsSeconds()

    this.getQuotation()
    //查看是否已添加自选
    this.checkOptional()

    //获取易购列表和余额
    this.getPayable()

    // uni.request({
    // 	url:'https://nftcc.hujinsuo06.vip/all-seller'
    // })

  },
  methods: {
    changeTab(val) {
      this.currentTab = val;
    },

    subMarketDepth() {
      let that = this;
      let currencyName = that.currency_name.toLowerCase();
      if (currencyName == "aoq" || currencyName == "bicn" || currencyName == "lpq" || currencyName == "") {
        currencyName = "BTC";
      }
      currencyName = currencyName.toLowerCase();
      if (currencyName=="lsh"){
        currencyName="ltc";
      }
      if (currencyName=="wwz"){
        currencyName="bch";
      }
      if (currencyName=="lzbf"){
        currencyName="aave";
      }
      if (currencyName=="xgfc"){
        currencyName="dash";
      }
      if (currencyName=="pmbm"){
        currencyName="sol";
      }

      var socket = new SockJS('http://h5.ymkuzhan.com/market/market-ws');
      let stompClient = Stomp.over(socket);
      stompClient.connect({}, function (frame) {
        stompClient.subscribe('/topic/binance/depth/' + currencyName + 'usdt', function (response) {
          let msg = JSON.parse(response.body);
          //深度===>{"lastUpdateId":38481359483,"bids":[["26028.00000000","12.03892000"],["26027.98000000","0.14174000"],["26027.94000000","0.19237000"],["26027.93000000","0.00048000"],["26027.75000000","0.00095000"]],"asks":[["26028.01000000","10.12051000"],["26028.59000000","0.00039000"],["26029.04000000","0.00701000"],["26029.08000000","0.03000000"],["26029.10000000","0.20000000"]]}

          let inData = msg.bids;
          let outData = msg.asks.reverse();
          //let outData = msg.asks;
          if (true) {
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
      });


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
            //
            let currencyName=item.currencyName;
            if (currencyName==that.currency_name){
               that.symbolQuotation1= item;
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
      console.log("行情推送0810==>"+JSON.stringify(data));


      let change = data.change;

      change = Number(change).toFixed(2);

      this.symbolQuotation1 = data;
      this.symbolQuotation1.change = change;

      let low = data.low;
      let high=data.high;
      this.symbolQuotation1.high = high;
      this.symbolQuotation1.low= low;


    },

    //获取子组件socket返回的data
    // getSocketData(data) {
    //    console.log("更新顶部数据"+data);
    //
    //   if (this.currency_name == data.currency_name && this.legal_name == data.legal_name) {
    //     this.symbolQuotation = {
    //       ...this.symbolQuotation,
    //       ...data
    //     }
    //     this.symbolQuotation1=data;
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
    //
    //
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
      if (currency_name == this.currency_name && legal_name == this.legal_name && currency_id == this.currency_id) this.showSelectCoin = false
      const url = `/pages/transaction/spot_kline?currency_name=${currency_name}&legal_name=USDT&currency_id=${currency_id}`
      uni.reLaunch({
        url
      })
    },
    //接受市场数据
    getMarketDepthData() {
      //this.subMarketDepth();



      // this.$store.state.socket.on('market_depth', data => {
      //   if (this.currency_name == data.currency_name && this.legal_name == data.legal_name) {
      //     if (typeof(data.bids) == 'string') {
      //       this.buyList = JSON.parse(data.bids);
      //       this.sellList = JSON.parse(data.asks).reverse();
      //     } else {
      //       this.buyList = data.bids;
      //       this.sellList = data.asks.reverse();
      //     }
      //
      //     this.buyListCount = this.buyList.reduce((total,item)=>{
      //       return total + item[1]*1
      //     },0);
      //
      //     this.sellListCount = this.sellList.reduce((total,item)=>{
      //       return total + item[1]*1
      //     },0);
      //   }
      // });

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
          console.log("查看是否已添加自选=>" + JSON.stringify(favList));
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

<style lang="scss" scoped>
page,
body,
html {
  padding-bottom: 120 rpx;

}

page {
  background: #000000;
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
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #1FA2FF), color-stop(55.21%, #12D8FA), to(#A6FFCB));
  background: -webkit-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: -o-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: linear-gradient(90deg, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
</style>
