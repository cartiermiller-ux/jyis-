<template>
  <view>
    <view class="options">
      <view class="item">
        <scroll-view :scroll-x="true" style="width: 500px;">
          <text class="mx-6" v-for="(item,index) in intervals2"
                :class=" index == currentIntervalIndex ? 'text-primary font-weight-bold connect_btn' : 'normal_k' "
                style="font-size: 24rpx;"
                @click="changeInterval(index)">{{item.name}}</text>
        </scroll-view>
      </view>
      <!--     <view class="item overflow-hidden">-->
      <!--        <scroll-view :scroll-x="true" style="white-space: nowrap;">-->
      <!--          <text class="mx-10" v-for="(item,index) in chartTypes" :class=" index == currentChartTypeIndex ? 'text-primary font-weight-bold' : '' " @click="changeChartType(index)">-->
      <!--            {{item.name}}</text>-->
      <!--        </scroll-view>-->
      <!--      </view>-->
      <!-- <view class="item overflow-hidden">
        <scroll-view :scroll-x="true" style="white-space: nowrap;">
          <text class="mx-10" v-for="(item,index) in shapes" @click="createShape(item.value)">{{item.name}}</text>
        </scroll-view>
      </view> -->
    </view>

    <view id="renderKlinechart" :prop="chartData" :change:prop="renderKlinechart.getData" class="content">

    </view>

    <!-- 币币 -->
    <block v-if="false">
      <view class="footer font-size-28"  style="background: #f1f1f1;display: flex">

        <view class="btn btn1 connect_btn" style="border-radius: 26px;font-size: 16px;height: 40px;margin:10px;background: #25A750;"
              @click="$utils.jump(`/pages/stock/forex_options?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <text class="d-block" style="color: #ffffff;">{{ $t("transaction.long") }}</text>
        </view>

        <view class="btn btn1 connect_btn" style="border-radius: 26px;font-size: 16px;height: 40px;margin:10px;background: #``````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````ca3f64``````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````````;"
              @click="$utils.jump(`/pages/stock/forex_options?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}&buy_direction=0`,'reLaunch')">
          <text class="d-block" style="color: #ffffff;">{{ $t("transaction.short") }}</text>
        </view>



      </view>
    </block>

  </view>
</template>

<script>
import {intervals,chartTypes,shapes} from './params'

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
  data(){
    return {
      intervals2: [{
        name: this.$t("fenshi"),
        value: '1min',
        time: 1 //天
      },
        {
          name: '1'+this.$t("min"),
          value: '1min',
          time: 1
        },
        {
          name: '5'+this.$t("min"),
          value: '5min',
          time: 5
        },
        {
          name: '30'+this.$t("min"),
          value: '30min',
          time: 30
        },
        {
          name: '1'+this.$t("h"),
          value: '60min',
          time: 60
        },
        {
          name: '1'+this.$t("day"),
          value: '1D',
          time: 360
        },
        {
          name: '1'+this.$t("week"),
          value: '1W',
          time: 1800
        },
        {
          name: '1'+this.$t("mon"),
          value: '1M',
          time: 10800
        },
      ],
      //分时
      intervals,
      currentIntervalIndex:1,
      //图标类型
      chartTypes,
      currentChartTypeIndex:0,
      //画图的类型
      shapes,
      //传输给renderjs的数据
      chartData:{
        precision:4,
        historyData:[],//历史数据
        updateData:{},//更新的实时数据
        chartType:null,//更新图表类型
        createShapeName:null
      },
      period:'',
      dataList:new Array(200),
      pushUUID: "",
      intervalId: null,
    }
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
    console.log("当前币种1219==>" + this.currency_name);

    this.legal_name = legal_name || "USDT"
    this.currency_id = currency_id || 32


    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("home.market")
    });






  },
  onShow() {
    let that = this;
    //console.log("closeVal线接收数据===>"+JSON.stringify(that.closeVal));

  },
  mounted() {
    //获取历史数据列表
    console.log("mounted.currency_name==>" + this.currency_name)
    let that = this;

    console.log("当前币种0122==>" + that.currency_name);

    that.getHistoryDataV2();
    that.subMarket();
    that.changeInterval(1);

    if (!this.intervalId||this.intervalId==null) {
      if (this.intervalId) {
        clearInterval(this.intervalId);
      }
      this.intervalId = setInterval(() => {

        const now = new Date();
        if(now.getSeconds() === 0){
          console.log("当前时间是每分钟第0秒");
          that.getHistoryDataV2();
        }


      }, 1000);
    }


  },
  methods:{
    subMarket() {

      let that = this;
      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      that.pushUUID = pushUUID;
      let userId = that.pushUUID;
      let url = 'ws://h5.ymkuzhan.com/market/websocket2/' + userId;
      //console.log("URL==>" + url);

      let currencyNameStr = this.currency_name.toLowerCase();

      uni.connectSocket({
        url: url
      });
      uni.onSocketOpen(function (res) {
        //console.log('Klinechart.WebSocket连接已打开！');
        that.socketOpen = true;
        //that.sendSocketMessage();

      });
      uni.onSocketError(function (res) {
        //console.log('WebSocket连接打开失败，请检查！');
      });
      uni.onSocketMessage(function (res) {
        try {
          let data = res.data;
          //console.log('Klinechart-->>股票外汇收到服务器内容==>' + JSON.stringify(data));
          data = JSON.parse(data);
          //
          let coin = data.coin;
          if (coin != null) {
            coin = coin.toLowerCase();
          }

          let cmd = data.cmd;

          if (cmd == "finance_kline") {

            let msgTxt = data.msgTxt;
            msgTxt = JSON.parse(msgTxt);
            msgTxt = msgTxt.data;

            let symbol = msgTxt.code;
            let newPrice = msgTxt.price;

            const lastData = that.dataList[that.dataList.length - 1];

            let close = msgTxt.price;
            let open = lastData.close_price;
            let low_price = lastData.low_price;
            let high_price = lastData.high_price;


            if (symbol.toUpperCase() == currencyNameStr.toUpperCase()) {
              newPrice = Number(newPrice).toFixed(2);

              console.log("更新外汇价格===>" + newPrice);

              let tick_time = msgTxt.tick_time;
              let newTime = tick_time + "000";
              const data = {
                id: Number(newTime),
                timestamp: Number(newTime),
                open: Number(open),
                high: Number(high_price),
                low: Number(low_price),
                close: Number(msgTxt.price),
                volume: Number(msgTxt.volume),
              }

              that.$emit('getSocketData', data);
              //that.chartData.updateData.close=data.close;
              if (lastData != null && (data.id > lastData.id)) {
                that.dataList = that.dataList.sort((a, b) => a.id - b.id);
                that.dataList[that.dataList.length - 1] = data;

                that.chartData.updateData = data;
              } else {
                that.chartData.updateData = data;
              }
              that.dataList = that.dataList.sort((b, a) => a.id - b.id);


            }


          }

          if (cmd === "depth_forex") {
            let msgTxt = data.msgTxt;

            //msgTxt = JSON.parse(msgTxt);

            let bids = msgTxt.bids;

            let asks = msgTxt.asks;//卖出价


            if (bids == null) {
              bids = [];
            }
            let inData = bids;//买进价
            if (asks == null) {
              asks = [];
            }
            let outData = asks.reverse();
            let [inlist, outList] = [inData, outData];


            let inPrice = 0;
            let inNumber = 0;
            if (inData && inData.length > 0) {
              inPrice = inlist[0].price;
              inNumber = inlist[0].volume;
            }
            let outPrice = 0;
            let outNumber = 0;
            if (outList && outList.length > 0) {
              outPrice = outList[0].price;
              outNumber = outList[0].volume;
            }
            //
            let code = currencyNameStr;
            code = code.toLowerCase();

            if (coin == code) {
              let digits = 5;
              if (code.startsWith("jpy")||code.endsWith("jpy")){
                digits = 3;
              }
              let bidPrice=0;
              if (inPrice > 0) {
                bidPrice = inPrice;
                bidPrice = Number(bidPrice).toFixed(digits);
                bidPrice = Number(bidPrice);
                if (digits && digits > 0 && bidPrice) {
                  bidPrice = bidPrice.toFixed(digits);
                }
              }
              let askPrice=0;
              if (outPrice > 0) {
                askPrice = outPrice;//卖价
                askPrice = Number(askPrice).toFixed(digits);
                askPrice = Number(askPrice)
              }
              that.$emit('getSocketData',{bidPrice:bidPrice,askPrice:askPrice});



            }



          }


        } catch (e) {
          console.log(e);
        }


      });

    },

    updateKlineData(data){
      let that = this;
      //console.log("父组件数据==>"+JSON.stringify(data));

      const lastData = that.dataList[that.dataList - 1];
      //klinechart.vue:110 that.chartData.updateData=>{"id":1692568800000,"timestamp":1692568800000,"open":26176.85,"high":26225.19,"low":26176.85,"close":26211.83,"volume":405.30378,"change":"0.13"}
      //spot_kline.vue:259 change更新顶部数据0.13362952379680215
      that.$emit('getSocketData', data);
      //that.chartData.updateData.close=data.close;
      if (lastData != null && (data.id > lastData.id)) {
        that.dataList = that.dataList.sort((a, b) => a.id - b.id);
        that.dataList[that.dataList - 1] = data;
        that.chartData.updateData = data;
      } else {
        that.chartData.updateData = data;
      }
      that.dataList = that.dataList.sort((a, b) => a.id - b.id);


    },



    getHistoryDataV2(){
      let {currentIntervalIndex,intervals,row,symbol} = this
      //获取历史K线数据中的，开始时间时间戳，秒级
      const from = Date.parse(new Date()) / 1000 - intervals[currentIntervalIndex].time * 24 * 60 * 60
      //获取历史K线数据中的，结束时间时间戳，秒级
      const to = Date.parse(new Date()) / 1000
      //当前显示的时间的事件名称
      let period = intervals[currentIntervalIndex].value
      this.period = period
      //uni.showLoading()
      //请求接口获取数据 from=>1687100791  to=>1689692791  symbol=>BTC/USDT period=>30min

      let that=this;
      if (symbol==null||symbol=="null"){
        symbol="AAPL";
      }
      symbol=symbol.replace("/","");


      //if (symbol == "teslausdt"||symbol == "lpqusdt"||symbol == "xrpusdt"||symbol == "ltcusdt") {

      let symbolStr=symbol;

      console.log("stock.时间间隔==>"+period);
      if (period=="60min"){
        period="1h";
      }
      if (period=="1D"){
        period="1day";
      }
      if (period=="1W"){
        period="1week";
      }
      if (period=="1M"){
        period="1month";
      }

      // Supports: 1min, 5min, 15min, 30min, 45min, 1h, 2h, 4h, 1day, 1week, 1month

      let url="http://h5.ymkuzhan.com/uc/market/forex/v3/kline?symbol="+symbolStr+"&interval="+period;
      let data = [];
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",  //指定服务器返回的数据类型
        //jsonpCallback: "showData",  //指定回调函数名称
        success: function (response) {
          data = response.data;
          data=data.data;
          console.log("行情数据==>"+JSON.stringify(data));
          //let message=data.message;
          //data=message.values;

          data = data.sort((b, a) => a.timestamp - b.timestamp);
          if (data && data.length > 0) {
            data.forEach((item, i) => {
              let timestamp = item.timestamp+"000";
              item.id = parseInt(timestamp);
              item.timestamp = parseInt(timestamp);
              item.open = Number(item.open_price)
              item.close = Number(item.close_price)
              item.high = Number(item.high_price)
              item.low = Number(item.low_price)
              item.volume = Number(item.volume)
            })
          }

          data=data.reverse();

          setTimeout(() => {
            that.chartData.historyData = data
            that.chartData.precision = that.precision
            uni.hideLoading()
          }, 200)

          that.dataList = data;
          that.chartData.historyData = data


          const lastData = that.dataList[that.dataList.length - 1];
          that.$emit('getSocketData', lastData);

          that.chartData.updateData = lastData;


        }
      });







    },





    startSocket(){
      const { currency_name, legal_name, period ,currentIntervalIndex,intervals} = this
      //新增下一时间段的数据
      this.$store.state.socket.on('kline', res => {
        if (res.currency_name == currency_name && res.legal_name == legal_name && res.period == period ) {
          const data = {
            timestamp: Number(res.time),
            open: Number(res.open),
            high:Number(res.high),
            low: Number(res.low),
            close: Number(res.close),
            volume:Number(res.volume),
          }
          const lastData = this.dataList[this.dataList.length - 1];
          //console.log("lastData=>"+JSON.stringify(lastData));

          if(data.timestamp > lastData.timestamp){
            this.dataList.push(data)
            this.chartData.updateData = lastData
          }
        }
      });

      //更新实时数据
      this.$store.state.socket.on('daymarket', res => {
        this.$emit('getSokcetData',res)
        if (res.currency_name == currency_name && res.legal_name == legal_name ) {
          let lastData = this.dataList[this.dataList.length - 1]
          lastData.close = Number(res.now_price)
          this.chartData.updateData = lastData
        }
      });
    },
    //切换时间
    changeInterval(index){
      //停止监听
      if (index===0){
        this.chartData.chartType="area";
      }else{
        this.chartData.chartType="candle_solid";
      }
      this.currentIntervalIndex = index
      this.getHistoryDataV2()
    },
    //修改图标类型
    changeChartType(index){
      //this.chartData.chartType = this.chartTypes[index].value
      this.chartData.chartType = "area";
      this.currentChartTypeIndex = index

    },
    //创建图形
    createShape(shape){
      this.chartData.createShapeName = shape
    }
  },
  computed: {
    symbol() {
      return this.currency_name
    }
  },
}
</script>
<script module="renderKlinechart" lang="renderjs">
import {init,dispose} from './klinecharts.min.js'
import theme from './theme.js'
import {rect,circle} from './params'
export default {
  data(){
    return{
      chart:null,
      macd:null
    }
  },
  mounted(){
    this.initChart()
  },
  methods:{
    //初始化图表
    initChart(){
      dispose('renderKlinechart')
      this.chart = init('renderKlinechart')
      //设置黑色主题
      this.chart.setStyleOptions(theme('dark'))
      //修改时区为伦敦
      this.chart.setTimezone("America/New_York")
      //在主图上显示MA折线
      this.chart.createTechnicalIndicator({
        name: 'MA',
        calcParams:[5, 10,30],
      }, false, {
        id: 'candle_pane'
      })
      //显示总量图
      this.chart.createTechnicalIndicator({
        name: 'VOL',
        calcParams:[20, 30],
      }, false, {
        height: 100,
        dragEnabled: false
      })
      //显示MACD图
      this.macd = this.chart.createTechnicalIndicator('MACD', false, {
        height: 100,
        dragEnabled: false
      })
       this.chart.overrideTechnicalIndicator({
        name:'MACD',
      })

    },
    getData(newValue, oldValue){

      //设置历史数据
      if(newValue.historyData){
        if(this.chart!=null){
          this.chart.clearData()
        }
        if(this.chart!=null){
          this.chart.applyNewData(newValue.historyData)
        }
      }
      //更新实时数据
      if(newValue.updateData){
        if(this.chart!=null){
          this.chart.updateData(newValue.updateData)
        }
      }
      //修改图表类型
      if(newValue.chartType){
        this.chart.setStyleOptions({
          candle: {
            type:newValue.chartType
          }
        })
      }
      //设置精度
      newValue.precision=4;
      if(this.chart){
        this.chart.setPriceVolumePrecision(newValue.precision,newValue.precision)
      }
    }
  },
  beforeDestroy() {
    // if(this.chart){

    // 	dispose('renderKlinechart')
    // }
  }


}
</script>


<style lang="scss">
.content {
  height: 1100rpx;
}

body {
  margin: 0;
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  background-color: #F2F3F5;
}

div,
p {
  box-sizing: border-box;
}

p {
  margin: 0;
}

.app {
  display: flex;
  flex-direction: row;
  justify-content: center;
  flex-wrap: wrap;
  padding: 15px;
}

.k-line-chart-container {
  display: flex;
  flex-direction: column;
  margin: 15px;
  border-radius: 2px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, .3);
  background-color: #FFFFFF;
  width: 620px;
  height: 440px;
  padding: 16px 6px 16px 16px;
}

.k-line-chart-title {
  margin: 0;
  color: #252525;
  padding-bottom: 10px;
}

.k-line-chart {
  display: flex;
  flex: 1;
}

.k-line-chart-menu-container {
  display: flex;
  flex-direction: row;
  align-items: center;
  margin-top: 10px;
  font-size: 12px;
  color: #606060;
}

.k-line-chart-menu-container button {
  cursor: pointer;
  background-color: red;
  border-radius: 2px;
  margin-right: 8px;
  height: 24px;
  line-height: 26px;
  padding: 0 6px;
  font-size: 12px;
  color: #fff;
  border: none;
  outline: none;
}

.options{
  border-top: 0rpx solid #333;
  border-bottom: 1rpx solid #242424;
  display: grid;
  grid-template-columns:repeat(2,1fr);
  color: #999;
  .item{
    position: relative;
    padding:16rpx 0;
    line-height: 40rpx;
    &::after{
      display: block;
      content: "";
      position: absolute;
      right: 0;
      top: 0;
      bottom: 0;
      width: 1rpx;
      background: #ededed;
    }

  }
}

.text-primary{
  background: #333;
  color: #ffffff;
  padding: 2px;
  border-radius: 4px;

  //border-bottom: 2px solid $uni-color-primary;//时间段选择 黄鼠狼
}
.connect_btn{
  background: #242424;
  color: #ffffff;
  padding: 2px;
  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
.normal_k{
  color: #939393;
}

.footer {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  z-index: 20;
  border-radius: 20rpx 20rpx 0 0;
  padding: 20rpx 30rpx;
  color: rgba(255, 255, 255, .5);
  display: flex;
  align-items: center;
  justify-content: space-between;

  .btn {
    color: rgba(255, 255, 255, .9);
    text-align: center;
    width: 49.8%;
    background-size: 100% 100%;
    height: 80rpx;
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
</style>
