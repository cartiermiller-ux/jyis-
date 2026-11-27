<template>
  <view class="text-black" style="background: #000000">

    <u-navbar :title="i18n.entrust" :customBack="backTo" showback="true"></u-navbar>




      <view v-for="item in spotAssetsList">
        <view class="p-0 mb-0 text-white"
              style="display: flex;flex-direction: column;">

          <view style="margin: 5px;">
            <view style="display: flex;flex-direction: row;">
              <image src="http://h5.ymkuzhan.com/coin/icon-USDT.png" style="width: 32px;height: 32px;margin-left: -2px;"
                     v-if="item.coinname =='USDT' "></image>
              <image :src="'http://h5.ymkuzhan.com/'+item.coin.logo" style="width: 32px;height: 32px;margin-left: -2px;"
                     v-else></image>
              <view style="color: #ffffff;line-height: 32px;height: 32px;margin-left: 8px;font-weight: 500;font-size: 15px">
                {{ item.coinname }}
              </view>
            </view>

            <view style="display: flex;flex-direction: row;justify-content: space-between;margin-top: 10px;">

              <view style="color: #ffffff;font-weight: 500;font-size: 13px;color: #939393;">
                账户权益
              </view>

              <view style="color: #ffffff;font-weight: 500;font-size: 13px;color: #939393;">
                冻结
              </view>

              <view style="color: #ffffff;font-weight: 500;font-size: 13px;color: #939393;">
                待释放
              </view>
            </view>
            <view style="display: flex;flex-direction: row;justify-content: space-between;border-bottom: 1px solid #121212;padding-bottom: 14px;padding-top:3px;">

              <view style="color: #ffffff;font-weight: 500;font-size: 15px;">
                {{ item.balance }}
              </view>

              <view style="color: #ffffff;font-weight: 500;font-size: 15px;">
                {{ item.frozenBalance }}
              </view>

              <view style="color: #ffffff;font-weight: 500;font-size: 15px;">
                {{ item.toReleased }}
              </view>
            </view>
          </view>








        </view>




      </view>




  </view>
</template>

<script>
import * as echarts from "echarts";
import timeKline from "./timeKline.vue"
import Klinechart from "../../components/klinechart/klinechart.vue";
export default {
  data() {
    return {
      showLimitMarketPopUp:false,
      showKlineChart:false,






      showMoreBottomMenu:false,
      btnStrA0: '',
      btnStrA1: '',
      lang: '',
      load_type: 1,
      tabACount: 0,
      spotAssetsList: [],
      originalList: {},
      convert: 0,


      timer: '',
      currency_name: 'BTC',
      legal_name: 'USDT',
      currency_id: 32,
      symbolQuotation1:{now_price:0,close:0,change:0},
      symbolQuotation: {now_price:0,close:0,change:0},
      // 交易数据
      buyList: [],
      sellList: [],
      buyListCount: 0,
      sellListCount: 0,
      optionalId: 0,
      showSelectCoin: false,
      //行情
      originalQuotation: [],
      quotation: [],
      buyDirection: -1, //0买入，1卖出
      number: null, //交易手数,
      buyType: 1, //0市价，1限价,
      multiple: 100, //倍数
      margin: 0, //保证金
      handlingFee: 0, //手续费,
      user_lever: 0, // 个人的资金
      showConfirmPop: false,
      price: '',
      balance: {
        change_balance: 0,
        btc_change_balance: 0
      }, //余额
      percent: 0, // 百分比,
      coinTradeList: [],
      platform: '',
      pageVisible: false,
      socketOpen: false,
      pushUUID: "",
    };
  },
  onLoad(options) {

    let {
      currency_name,
      legal_name,
      currency_id,
      buy_direction
    } = options
    this.currency_name = currency_name || 'BTC';
    this.legal_name = legal_name || 'USDT';
    this.currency_id = currency_id || 32;

    buy_direction = buy_direction || 0
    this.buyDirection = Number(buy_direction)

    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("transaction.coins")
    });
    if (options.buy_direction === 1) {
      if (options.currency_id === 1 || !options.currency_id) {
        setTimeout(this.getWalletDetail(32), 3000)
      } else {
        setTimeout(this.getWalletDetail(options.currency_id), 3000);
      }


    } else {
      if (options.currency_id === 1 || !options.currency_id) {
        setTimeout(this.getWalletDetail(32), 3000)
      } else {
        setTimeout(this.getWalletDetail(options.currency_id), 3000)
      }
    }

    this.getCoinTradeList(32, 23, 1);


    ////////////
    //this.subMarket();
    let url = "http://h5.ymkuzhan.com/market/binance/history/kline?period=1D" + "&coin=" +"btcusdt";
    let data = [];
    uni.request({
      url: url,
      method: "GET",
      dataType: "json",  //指定服务器返回的数据类型
      //jsonpCallback: "showData",  //指定回调函数名称
      success: function (response) {
        data = response.data;
        data = JSON.parse(data.data);
        data = data.sort((a, b) => a[0] - b[0]);
        if (data && data.length > 0) {
          data.forEach((item, i) => {
            let time = item[0];
            item.id = parseInt(time);
            item.timestamp = parseInt(time);
            item.open = Number(item[1])
            item.close = Number(item[4])
            item.high = Number(item[2])
            item.low = Number(item[3])
            item.volume = Number(item[5])
          })
        }
      }
    });



    ////

  },
  onShow() {

    let token=uni.getStorageSync("token");
    if (token==null||token.length<10){
      uni.redirectTo({
        url:'/pages/common/login'
      })
    }else {

      this.getSpotWalletList();

      this.lang = this.$store.state.lang || 'en';
      if (this.lang === "vi") {
        this.btnStrA0 = this.i18n.buy;
        this.btnStrA1 = this.i18n.sell;
      } else {

        this.btnStrA0 = this.i18n.buy+"（"+this.currency_name+"）";
        this.btnStrA1 = this.i18n.sell+"（"+this.currency_name+"）";
      }
      let url = "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotation?coin=" + this.currency_name.toLowerCase();
      let data = [];
      let that = this;
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",  //指定服务器返回的数据类型
        //jsonpCallback: "showData",  //指定回调函数名称
        success: function (response) {
          data = response.data;

          data = data.data;
          let close = data.close;


          that.symbolQuotation.now_price = close;
          that.symbolQuotation.close = close;
          if (that.price==null||that.price==0){
            that.price=Number(close);
          }



        }
      });

      //查看是否已添加自选
      this.checkOptional()

      this.getQuotation();
      this.getDepthFn();
      this.subMarketDepth();
      //
      let token=uni.getStorageSync("token");
      if (token&&token.length>10) {

      }

    }


  },
  beforeDestroy() {
    clearTimeout(this.timer);
  },
  components: {
    Klinechart,
    timeKline
  },
  methods: {
    reduceFn(){
      this.price=Number(this.price)-0.01;
      this.price=Number(this.price).toFixed(2);
    },
    addFn(){
      this.price=Number(this.price)+0.01;
      this.price=Number(this.price).toFixed(2);
    },
    closeTopKlineFn(){
      this.showKlineChart=false;
    },

    ///////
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
    getDepthFn() {
      let that = this;
      let url = "http://h5.ymkuzhan.com/market/binance/spot/depth2?symbol=BTCUSDT";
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
          that.buyList = inlist.slice(0, 8);

          for (let i in outList) {
            outList[i].price = outList[i][0];
            outList[i].number = outList[i][1];
            max1 = outList[i].number > max1 ? outList[i].number : max;
            that.sellMaxValue = outList[i].number;
            //outList[i].all = that.getRandom;
          }
          that.sellMaxValue = max1;
          that.sellList = outList.slice(0, 8);

          that.buyListCount = that.buyList.reduce((total, item) => {
            return total + item[1] * 1
          }, 0);

          that.sellListCount = that.sellList.reduce((total, item) => {
            return total + item[1] * 1
          }, 0);


        }
      });
    },

    subMarketDepth() {
      let that = this;
      let currency_nameStr=that.currency_name;
      currency_nameStr=currency_nameStr.toLowerCase();
      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      that.pushUUID = pushUUID;
      let userId = that.pushUUID;
      let url = 'wss://api.192.168.78.100/market/websocket2/' + userId;
      console.log("URL==>" + url);

      let currencyNameStr=this.currency_name.toLowerCase();

      uni.connectSocket({
        url: url
      });
      uni.onSocketOpen(function (res) {
        console.log('subMarketDepth.WebSocket连接已打开！');
        that.socketOpen = true;
        //that.sendSocketMessage();

      });
      uni.onSocketError(function (res) {
        console.log('WebSocket连接打开失败，请检查！');
      });
      uni.onSocketMessage(function (res) {
        try {
          let data = res.data;
          //console.log('subMarketDepth-->>深度0101收到服务器内容==>' + JSON.stringify(data));
          data = JSON.parse(data);

          let coin = data.coin;
          coin=coin.toLowerCase();
          //
          let cmd = data.cmd;

          //console.log("cmd====>" + cmd)
          if (cmd === "depth"&&currency_nameStr===coin) {
            let msgTxt = data.msgTxt;

            msgTxt = JSON.parse(msgTxt);
            //console.log('msgTxt2-->>深度0101收到服务器内容==>' + JSON.stringify(msgTxt));
            let bids = msgTxt.bids;
            if (bids) {
              //console.log('bids-->>深度0101收到服务器内容==>' + JSON.stringify(bids));
              //bids=JSON.parse(bids);
              //console.log('bids-->>深度0101收到服务器内容==>' + JSON.stringify(bids));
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
              that.buyList = inlist.slice(0, 8);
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
              that.sellList = outList.slice(0, 8);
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
              that.symbolQuotation.now_price=close;
              if (that.price==null||that.price==0){
                that.price=close;
              }

              that.symbolQuotation.close=close;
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


            }




          }


          //////


        } catch (e) {
          console.log(e);
        }


      });

    },

    getSpotWalletList() {


      let lang=uni.getStorageSync("lang")||"en";
      this.$https.initDataToken({
        url: 'uc/asset/wallet?lang='+lang+'&show0=',
        type: 'POST'
      }, (res, msg) => {
        let data=res.data;
        data=data.data;
        console.log("资产==》"+JSON.stringify(data));

        this.originalList = data;
        const convert = 0;

        let change_walletUSDT = 0;



        this.convert = convert.toFixed(4)
        this.setShowList()
      })
    },
    setShowList() {
      this.spotAssetsList = this.originalList;
      //this.currentAssetsType = this.$store.state.assetsType[1];
    },
    load(val) {
      this.load_type = val;
      this.getSpotWalletList();
    },

    subMarket() {
      let that = this;
      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      this.pushUUID = pushUUID;
      let url = 'ws://h5.ymkuzhan.com/market/websocket2/' + this.pushUUID;
      console.log("this.currency_name.toLowerCase()==>" + this.currency_name.toLowerCase());
      let currencyNameStr=this.currency_name.toLowerCase();
      uni.connectSocket({
        url: url
      });
      uni.onSocketOpen(function (res) {
        console.log('WebSocket连接已打开！');
        that.socketOpen = true;
        //that.sendSocketMessage();

      });
      uni.onSocketError(function (res) {
        console.log('WebSocket连接打开失败，请检查！');
      });
      uni.onSocketMessage(function (res) {
        try {
          let data = res.data;
          //console.log('收到服务器内容kline==>' + JSON.stringify(data));
          data = JSON.parse(data);
          let coin = data.coin;
          coin=coin.toLowerCase();
          let msgTxt = data.msgTxt;

          msgTxt = JSON.parse(msgTxt);
          let e = msgTxt.e;
          if (e === "kline") {
            let k = msgTxt.k;
            //console.log('收到服务器内容data00000==>' + JSON.stringify(k));
            let symbol = currencyNameStr;
            //console.log("当前币种===>"+currencyNameStr);
            symbol = symbol.toLowerCase();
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
              that.symbolQuotation.now_price=close;
              that.symbolQuotation.close=close;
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


            }




          }
        }catch (e){
          console.log(e);
        }



      });


    },
    startTimer() {
      this.timer = setTimeout(this.sendMsg_GetAddressList, 1000);
    },
    sendMsg_GetAddressList() {
      alert("延时1秒后执行的");
    },


    // 获取所有行情
    getQuotation() {
      let url = "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotations";
      let data = [];
      let that = this;
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",  //指定服务器返回的数据类型
        //jsonpCallback: "showData",  //指定回调函数名称
        success: function (response) {
          data = response.data;


          that.quotation = data.data;


        }
      });

      // this.$u.api.index.getQuotation().then(res => {
      // 	this.originalQuotation = res.message[0].quotation.map(item=>{
      // 		item.precision_length = this.$utils.getPrecisionLength(item.now_price)
      // 		return item
      // 	})
      // 	this.quotation = this.originalQuotation
      //
      // 	const has = this.originalQuotation.find(item => item.currency_id == this.currency_id)
      // 	if (has) {
      // 		this.symbolQuotation = has
      // 		this.price = parseFloat(has.now_price)
      // 		//获取交易列表
      // 		this.getCoinTradeList(this.symbolQuotation.currency_id,this.symbolQuotation.legal_id)
      // 		//获取余额等
      // 		this.getWalletDetail(this.buyDirection == 1 ? has.currency_id : has.legal_id)
      // 	}
      // })
    },
    //获取余额等
    getWalletDetail(currency_id) {

      let data = {currency: currency_id, type: "change"};
      this.$https.initDataToken({
        url: 'wallet/detail',
        type: 'POST',
        data
      }, (res, msg) => {
        this.balance = res;
        //alert("查询余额===>"+this.balance.btc_change_balance);
        this.balance.btc_change_balance = Number(this.balance.change_balance);
      })
    },
    startSocket() {
      const _this = this
      const {
        currency_id,
      } = this

      this.$store.state.socket.on('daymarket', res => {
        let data = res
        const has = this.originalQuotation.findIndex(item => item.currency_name == data
            .currency_name && item
            .legal_name == data.legal_name)
        if (has > -1) {
          let obj = {
            ...this.originalQuotation[has],
            ...data,
          }
          this.originalQuotation.splice(has, 1, obj)
        }

        if (this.currency_name == res.currency_name && this.legal_name == res.legal_name) {
          this.symbolQuotation = {
            ...this.symbolQuotation,
            ...res
          }
        }
      });
      this.$store.state.socket.on('market_depth', res => {
        this.getMarketDepthData(res)
      });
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
    //接受市场数据
    getMarketDepthData(data) {
      if (this.currency_name === data.currency_name && this.legal_name === data.legal_name) {
        if (typeof (data.bids) === 'string') {
          this.buyList = JSON.parse(data.bids);
          this.sellList = JSON.parse(data.asks).reverse();
        } else {
          this.buyList = data.bids;
          this.sellList = data.asks.reverse();
        }

        this.buyListCount = this.buyList.reduce((total, item) => {
          return total + item[1] * 1
        }, 0);

        this.sellListCount = this.sellList.reduce((total, item) => {
          return total + item[1] * 1
        }, 0);
      }
    },


    //查看是否已添加自选
    async checkOptional() {
      this.$https.initDataToken({
        url: 'tx/favor/findV2024',
        type: 'POST',

      }, (res, msg) => {
        let data=res.data;
        if (data){
          let favList=data.data;
          const item = favList.find(item => item.symbol === this.currency_name + '/USDT')
          if (item) {
            this.optionalId = 9999999;
          }
          console.log("查看是否已添加自选=>"+JSON.stringify(favList));
        }

      })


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
          this.optionalId = 9999999;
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

        let symbolStr=this.currency_name + '/USDT';
        this.$https.initDataToken({
          url: 'tx/favor/delete?symbol='+symbolStr,
          type: 'POST'
        }, (res, msg) => {
          this.optionalId = 0
          this.$utils.showToast(i18n.delOptionalSuccess)
        })
      }, 1200)
    },



    // 跳转
    jump(currency_name, legal_name, currency_id) {
      if (currency_name === this.currency_name && currency_id === this
          .currency_id) this.showSelectCoin = false
      const url =
          //`pages/transaction/currency?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}`;
          `/pages/transaction/currency?currency_name=${currency_name}&legal_name=USDT&currency_id=${currency_id}`

      uni.reLaunch({
        url
      })
      // location.href = "/mobile/#" + url;
    },
    //提交
    confirm() {
      this.$u.throttle(async () => {
        const {
          buyDirection,
          buyType,
          price,
          number,
          symbolQuotation,
          i18n
        } = this
        if (!number || !this.$u.test.amount(number)) {
          return this.$utils.showToast(i18n.p_jine)
        }
        //如果是限价，则判断价格

        let str = ''
        let buyDirectionName = buyDirection === 0 ? i18n.buy : i18n.sell;
        let submitPrice = "";
        if (buyType === 0) {//市价
          str = i18n.p_confirm_sj;
          submitPrice = symbolQuotation.now_price;
        } else {
          str = `${i18n.p_confirm_xj_1 + price}`;
          submitPrice = this.price;
          if (this.price === "") {
            return this.$utils.showToast(i18n.p_price)
          }
        }
        str = str + buyDirectionName + i18n.p_confirm_ma

        const ret = await this.$utils.showModal(this.$t("common.hint"), str)
        if (!ret) return

        const amount = number
        //const type = buyDirection == 0 ? 1 : 2;
        if (buyDirection === 0) {
          let data = {price: submitPrice, num: amount, legal_id: 23, currency_id: this.currency_id, password: ""};
          this.$https.initDataToken({
            url: 'transaction/in',
            type: 'POST',
            data
          }, (res, msg) => {
            this.number = 0
            this.$utils.showToast(this.$t("common.success"))
            this.getCoinTradeList()
            const iddd = this.buyDirection === 1 ? this.currency_id : 23
            this.getWalletDetail(iddd)
          })
        } else {
          let data = {price: submitPrice, num: amount, legal_id: 23, currency_id: this.currency_id, password: ""};
          this.$https.initDataToken({
            url: 'transaction/out',
            type: 'POST',
            data
          }, (res, msg) => {
            this.number = 0
            this.$utils.showToast(this.$t("common.success"))
            this.getCoinTradeList()

            const iddd = this.buyDirection === 1 ? this.currency_id : 23
            this.getWalletDetail(iddd)
          })
        }


      }, 1200)

    },

    //输入的数量变化
    changeNumber(e) {
      let number = Number(e.detail.value)
      const balance = Number(this.balance.change_balance)
      const {buyDirection, symbolQuotation} = this
      //如果buyDirection是买入，则将输入的数字乘以当前价格，与余额做比较
      //如果是卖出，这直接比较余额
      if (buyDirection === 0) {
        //买入
        const totalPrice = number * symbolQuotation.now_price
        if (totalPrice > balance) {
          number = (balance / symbolQuotation.now_price).toFixed(4)
        }
      } else if (buyDirection === 1) {
        //卖出
        if (number > balance) {
          number = balance.toFixed(4)
        }
      }

      if (number < 0) {
        number = 0
      }
      this.number = number
      this.percent = number / balance * 100
    },
    //获取交易列表
    getCoinTradeList(currency_id, legal_id) {
      let data = {
        currency_id: currency_id,
        legal_id: legal_id,
        page: 1,
        limit: 10
      };
      this.$https.initDataToken({
        url: 'transaction_in',
        type: 'POST',
        data
      }, (res, msg) => {

        this.coinTradeList = res.list || [];

      })
    },
    setPercent(percent) {
      const {buyDirection, symbolQuotation, bal, buyType, price} = this
      let balance = Number(this.balance.change_balance)
      if (this.buyDirection === 1) {
        balance = Number(this.balance.btc_change_balance)
      }

      let number = 0
      if (buyDirection === 0) {
        if (buyType === 0) {
          number = balance * percent / 100 / symbolQuotation.now_price
        } else if (buyType === 1) {
          number = balance * percent / 100 / price
        }

      } else if (buyDirection === 1) {
        number = balance * percent / 100
      }
      this.number = Number(number.toFixed(4))
    }
  },
  computed: {
    i18n() {
      return this.$t("transaction")
    },
    symbol() {
      return this.currency_name + '/' + this.legal_name
    },
    quotationNav() {
      const i18n = this.$t("transaction")
      return [{
        name: i18n.tradingPair,
        align: ''
      },
        {
          name: i18n.lastPrice + "/" + i18n.todayChange,
          align: 'justify-content-center'
        },
        // {
        // 	name: i18n.todayChange,
        // 	align: 'justify-content-end'
        // }
      ]
    },
    jiaoyie() {
      //that.symbolQuotation.close=close;
      let {number, symbolQuotation, buyType, price} = this
      number = Number(number)
      if (number <= 0 || !number) number = 0;

      //买入
      let ret = 0
      if (buyType === 0) {
        ret = (number * symbolQuotation.close).toFixed(2) + 'USDT'
      } else {
        ret = (number * price).toFixed(2) + 'USDT'
      }
      return ret
    }
  },
  watch: {
    buyDirection(val) {
      //如果是0，则是买入，获取currency_id
      //如果是1，则是卖出，获取legal_id
      if (this.symbolQuotation.currency_id || this.symbolQuotation.legal_id) {
        const id = val === 1 ? this.symbolQuotation.currency_id : this.symbolQuotation.legal_id
        this.getWalletDetail(id)
      }

    },

  },
  onHide() {

  },
  onUnload() {

  }
}
</script>

<style lang="scss" scoped>
page{
  background: #000000;
}
.market {
  color: rgba(255, 255, 255, .7);

  .search {
    border-bottom: 0 rpx solid rgba(255, 255, 255, .1);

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
    padding: 7px;
    padding-left: 0px;
    border-top: 2 rpx solid rgba(255, 255, 255, .1);
    align-items: center;
    display: grid;
    grid-template-columns: 1.1fr 1fr 1fr;

    .right {
      margin-left: auto;
      width: 80 rpx;
      height: 50 rpx;
      line-height: 50 rpx;
      text-align: center;
      border-radius: 18 rpx;
      background-color: #15be97;
      color: #fff;
      font-size: 24 rpx;
    }
  }
}

.btn {
  height: 30px;
  text-align: center;

  background-size: 100% 100%;
  color: rgba(255, 255, 255, .9);
  border-radius: 8 rpx;

  &.btn1 {
    background-image: url('../../static/image/icon/k-icon-1-none.png');

    &.active {
      background-image: url('../../static/image/icon/k-icon-1.png');
    }
  }

  &.btn2 {
    background-image: url('../../static/image/icon/k-icon-2-none.png');

    &.active {
      background-image: url('../../static/image/icon/k-icon-2.png');
    }
  }
}

.buy-type {
  .item {
    &::after {
      display: block;
      content: "";
      width: 70%;
      background-color: $uni-color-333;
      margin: 0 auto;
      height: 4 rpx;
      border-radius: 6 rpx;
      margin-top: 4 rpx;
      transition: all .3s ease 0s;
      border-bottom: none;
    }

    &.active {
      &::after {
        background-color: #ffffff;
        //border-bottom: 2px solid #ffffff;
      }
    }
  }
}

.slide-button {
  width: 33 rpx;
  height: 46 rpx;
  border: 2 rpx solid rgba(51, 51, 51, .2);
  background-color: #fff;
  border-radius: 6 rpx;
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 20;

  text {
    display: block;
    width: 2 rpx;
    height: 60%;
    margin: 0 2 rpx;
    background-color: rgba(51, 51, 51, .2);
  }
}

.trade-input {
  border: 2 rpx solid #eee;
  border-radius: 10 rpx;
  display: block;
  padding: 10 rpx 20 rpx;
  font-weight: bold;

  .input-placeholder {
    color: rgba(51, 51, 51, 0.4);
    font-weight: normal;
  }
}

.border-white {
  border: 0 rpx solid #999;
}

.activeTab {
  color: #ffffff;
  font-weight: 700;
  border-bottom: 2px solid #ffffff;
}

.inActiveTab {
  color: #939393;
  border-bottom:none;
}

.activeTab1 {
  color: #2A64FB;
}

.inActiveTab1 {
  color: #000;
  border-bottom:none;
}

.inblock1 {
  margin: 4px;

  span.active1 {
    font-weight: 700;
    color: #ffffff;
    font-size: 16px;
    //border-bottom: 1px solid #2A64FB;
    padding-bottom: 6px;
    border-bottom-width: 2px;

    border-bottom: 2px solid #ffffff;padding-bottom: 11px;padding-top:4px;
  }
}

.inblock1 {
  span.inactive1 {
    font-size: 16px;
    color: #939393;
    font-weight: 350;
  }
}
</style>
