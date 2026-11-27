<template>
  <view style="background: #ffffff;padding-bottom: 600px;overflow-x: hidden;">

    <view style="position: fixed;top: 0;left: 0;background: #ffffff;width: 100%;height:40px;opacity: 1;z-index: 99999;">
      <view class="d-flex-between-center" style="background: #ffffff;">
        <div style="display: flex;width:100%;margin: 10px;background: #ffffff;">

          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left:10px;"
               @click="changeTab(0)">
            <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{$t("leftmenu.spot")}}</span>
          </div>

          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left:10px;"
               @click="changeTab(1)">
            <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t("leftmenu.usdtM") }}</span>
          </div>



          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 10px;"
               @click="changeTab(2)">
            <span :class="currentTab==2 ?'activeTab':'normalTab' ">{{ $t('tabA2') }}</span>
          </div>
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 10px;"
               @click="changeTab(3)">
            <span :class="currentTab==3 ?'activeTab':'normalTab' ">{{ $t('market.tabA3') }}</span>
          </div>
        </div>

      </view>

    </view>

    <view
        style="background: #ffffff;margin-left: 10px;margin-right: 8px;padding-bottom: 100px;margin-top: 20px;height: 20px;">
      <view style="background: #FFFFFF;" height="60">
        <view style="display: flex;flex-direction: column;margin-top:0px;">


          <view style="display: flex;margin-top:20px;width: 100%;height: 50px;">
            <view style="width: 50px;height: 40px;">
              <!--              <image src="/static/toobit/back2025.png" style="width: 20px;height: 20px;margin: 10px;"></image>-->
            </view>
            <view style="flex: 1;">
              <u-subsection :list="nav" :current="current" @change="changeNav" bg-color="#f7f7f7"
                            style="width: 100%;"></u-subsection>
            </view>
            <view style="width: 50px;height: 40px;">

            </view>

          </view>


          <view class="d-flex font-weight-bold"
                style="text-align: left;margin-top: 10px;">

            <view @click="showSelectCoin=true"  style="flex: 1;display: flex;">
              <image src="/static/e4/letft2025.png" style="width:30px;height:30px;margin-left:10px;"></image>
              <text class="font-size-36 mx-10" style="color: #000000;height:30px;line-height: 30px;margin-top:0px">{{ currency_name }}</text>
            </view>


            <view
                style="background:transparent;display: flex;border-radius: 4px;margin-left: 10px;border: 1px solid #f1f1f1;width: 60px;background: #fafafa;"
                @click="showLeverPopFn">
              <view style="color: #000000;margin: 5px;font-weight: 500;margin-left: 8px;">{{ leverNumber }}X</view>
              <view style="margin: 2px;width: 14px;height:auto">
                <image src="/static/icon_triangle_down_white_16.png"
                       style="width: 10px;height:10px;margin: 0px;margin-top:7px;margin-right: 2px;"></image>
              </view>
            </view>

          </view>


          <image src="/static/icon_my_home_paper_trade.png" slot="right" size="42" style="width: 20px;height: 20px;"
                 @click="$utils.jump(`/pages/transaction/contract_kline?currency_name=${currency_name}&currency_id=${currency_id}&legal_name=USDT`)"></image>



          <image src="/static/icon_trade_more.png" slot="right" size="42" @click="showMoreBottomMenu=true"
                 style="width: 20px;height:20px;margin-left: 20px;margin-right: 10px;"></image>
        </view>

      </view>

      <ForexTransaction :currency_name="currency_name"  :value1="value1"  ref="childRef"
                        v-if="current==0"></ForexTransaction>
      <ForexKline  :currency_name="currency_name"  v-if="current==1"></ForexKline>

      <u-popup v-model="showSelectCoin" mode="bottom" length="760" contentBackgroundColor="transparent"
               :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">

        <view class="px-30 market" style="background: #ffffff;margin-top:0px;padding-top: 8px;">

          <view class="search d-flex align-items-center py-20"
                style="background: #f1f1f1;height: 32px;border-radius: 12px;line-height: 32px;">
            <image src="/static/bib/icon_common_search.png"
                   style="width: 15px;height: 15px;margin-left: 10px;margin-top:2px;">
              <input type="text" class="input" :placeholder="$t('common.search')" confirm-type="search"
                     placeholder-style="font-size:13px;color:#939393;" style="background: transparent;color: #000000;"
                     @input="filterQuotation">
          </view>

          <view class="d-grid py-20" style="grid-template-columns:1.1fr 1fr 1fr;">
            <view class="d-flex align-items-center font-size-22 opacity-50" v-for="(item,index) in quotationNav"
                  :class="item.align">
              <text style="color: #939393;">{{ item.name }}</text>
            </view>
          </view>
          <scroll-view scroll-y="true" style="height: 600rpx;">
            <view class="market-item" v-for="item in quotationList"
                  @click="jump(item.code,32,item.id)">
              <view class="left">
                <text class="d-block">
                  <text class="font-size-28 font-weight-bold" style="color: #000000;">{{ item.code }}</text>
                  <text class="font-size-22 opacity-50"></text>
                </text>
                <!--                  <text class="d-block font-size-22 opacity-50">24H:{{ Number(item.volume) | setPrecision(2) }}-->
                <!--                  </text>-->
              </view>
              <view class="text-center">
                <text class="d-block font-size-30 font-weight-bold" style="color: #000000;">
                  {{ item.close | setPrecision(2) }}
                </text>
              </view>
              <view class="">
                <view class="right" :style="{backgroundColor:$utils.getColor(item.chg)}"
                      style="border-radius:4px;width: 60px;font-size: 13px;height: 20px;line-height: 20px;">
                  {{ Number(item.chg).toFixed(2) + '%' }}
                </view>
              </view>
            </view>
          </scroll-view>

        </view>
      </u-popup>

      <u-popup v-model="showMoreBottomMenu" mode="bottom" length="240" contentBackgroundColor="transparent"
               :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">

        <view class="px-30 market" style="background: #ffffff;margin-top:0px;padding-top: 10px;">
          <view style="text-align: center;margin-top: -18px;">
            <image src="/static/icon_slide_handle.png"
                   style="width:30px;height:4px;margin-top: 0px;padding-top: 0px;"></image>
          </view>

          <view
              style="height: 360px;width: 100%;display: flex;margin-top: 20px;background: transparent;justify-content:center;text-align: center;">

            <view
                style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">
              <image src="/static/bib/icon_my_home_novice_community.png"
                     style="width: 22px;height: 22px;text-align: center;align-items: center;"
                     @click="delOptional"></image>

              <text style="text-align: center;color: #ffffff;width: 100%;">Learn</text>
            </view>

            <view
                style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">
              <image src="/static/icon_operate_rate.png"
                     style="width: 22px;height: 22px;text-align: center;align-items: center;"
                     @click="delOptional"></image>

              <text style="text-align: center;color: #ffffff;width: 100%;">Trading Fee</text>
            </view>

            <view
                style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">

              <image src="/static/icon_collect_yes.png"
                     style="width: 22px;height: 22px;text-align: center;align-items: center;" v-if="optionalId>0"
                     @click="delOptional"></image>
              <image src="/static/icon_collect_no.png" v-else @click="addOptional"
                     style="width: 20px;height: 20px;text-align: center;align-items: center;"></image>

              <text style="text-align: center;color: #ffffff;width: 100%;">Add to Favorities</text>
            </view>


          </view>


        </view>
      </u-popup>

      <!-- 弹出杠杆倍数滑杆2023-08-28  -->
      <el-drawer
          direction="btt"
          :visible.sync="showLeverPop"
          :with-header="false"
          size='25%'
      >
        <view class="p-30" style="background: #ffffff;border-top: 1px solid #f1f1f1;">
          <text class="d-block font-size-30 font-weight-bold" style="color: #000000;text-align: center">
            {{ $t('lever00') }}
          </text>


          <div class="flex btn-wrap" style="display: flex;margin-top: 16px;" v-if="false">

            <div style="background:transparent;width: 40px;height: 40px;" @click="reducePopFn">
              <u-image src="/static/icon_sum.png"
                       style="width: 20px;height: 20px;margin: 10px;background: #ffffff;"/>
            </div>
            <div style="flex: 1;height: 40px;line-height: 40px;margin-left: 5px;">
              <input
                  disabled
                  type="text"
                  readonly="readonly"
                  :placeholder='$t("lever.pprice")'
                  style="width:100%;color:#000000;background: #f1f1f1;
                  border-bottom: none;
                  flex: 1;
                  line-height: 40px;
                  margin-top: 0px;
                  height: 40px;text-align: center;"
                  :value="value2">

            </div>
            <div style="background:transparent;width: 40px;height: 40px;margin-left: 5px;" @click="addPopFn"
            >
              <u-image src="/static/icon_add.png"
                       style="width: 20px;height: 20px;margin: 10px;background: transparent"/>
            </div>

          </div>


          <!--            <u-slider v-model="value1" :min="1" :max="125" class="mt-32"-->
          <!--                      :use-slot="true"></u-slider>-->

          <view style="margin-left:4px;margin-right: 4px;margin-top: 30px;">
            <el-slider
                :max="400"
                v-model="value1"
                :show-tooltip="false"
                :step="100"
                :marks="marks1">
            </el-slider>
          </view>

          <view class="d-flex-between-center mt-60">

            <button class="font-size-28 py-0  connect_btn"
                    style="width: 100%;margin: 5px;border-radius: 18px;color: #ffffff;font-weight: 500;background: #3348f6;"
                    @click="confirmLeverFn" :class="buyDirection ? 'error-button' : 'success-button'">
              {{ $t("common.confirm") }}
            </button>
          </view>

        </view>
      </el-drawer>


    </view>
    <TabBarBig :current-page="2"/>

  </view>
</template>

<script>


import timeKline from "./forex/ftimeKline.vue";
import Image from "./component/image/image.vue";


import ForexTransaction from "./forex_transaction.vue";
import ForexKline from "./stock/forex_kline_big/forex_kline_big.vue";



export default {
  components: {ForexKline, ForexTransaction, Image, timeKline},

  data() {
    return {
      currentTab:3,
      bidPrice:"",
      askPrice:"",

      current: 0,
      isios: false,
      orignalCurrency: "",//平台币
      number: 0,
      sliderNumber: 0,
      value: [0, 100],
      marks: {
        0: '0%',
        25: '25%',
        50: '50%',
        75: '75%',
        100: '100%',
      },
      marks1: {
        0: '1',
        100: '100',
        200: '200',
        300: '300',
        400: '400',
      },

      balanceVal: 0,
      user_lever: 0,
      coinBalance: 0,
      shareNumber: 0,
      contractCoinId: 0,
      quotationList: [],
      openClose: 0,
      swapAssetsList: [],
      showLimitMarketPopUp: false,
      showKlineChart: true,
      showMoreBottomMenu: false,

      btnStrA0: '',
      btnStrA1: '',

      showWarehousePop: false,
      warehouseText: this.$t('isolated'),
      warehouse: 0,// 0:逐仓 1：全仓
      value1: 100,
      leverNumber: 100,
      showLeverPop: false,//杠杆倍数
      target_profit_price: "",//止盈
      stop_loss_price: "",//止损
      lang: 'en',
      zyzs: true,
      zyzsIv: "/static/uzx/icon_coin_select_yes.png",
      expectedProfit: "",
      expectedLoss: "",

      currentItem: {},
      showEdit: false,
      editId: 0,
      profitPrice: 0,//设置的止盈价
      lossPrice: 0,//设置的止损价

      tabACount: 0,
      tabBCount: 0,
      tabCCount: 0,
      tabDCount: 0,

      page: 1,
      load_type: 0,
      contract_fee: 0,
      currency_name: 'EURUSD',
      legal_name: 'USDT',
      currency_id: 32,
      symbolQuotation: {now_price: 0, close: 0, change: 0},
      symbolQuotation1: {now_price: 0, close: 0, change: 0},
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
      buyDirection: 0, //0买入，1卖出
      //number: 1, //交易手数,
      buyType: 0, //0市价，1限价,
      multiple: 1, //倍数
      usdtBalance: 0,//余额
      margin: 0,//保证金
      handlingFee: 0,//手续费,

      showConfirmPop: false,
      price: '',
      positionList: [],
      entrustList: [],
      muit: [100, 150, 200], //倍数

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
    this.currency_name = currency_name || 'EURUSD';


    this.legal_name = ''
    this.currency_id = currency_id || 32
    buy_direction = buy_direction || 0
    this.buyDirection = Number(buy_direction)

    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("home.futures")
    });


    this.getSymbolInfo();


  },
  onShow() {
    this.isios = this.isiOSFn();
    let token = uni.getStorageSync("token");
    if (token == null || token.length < 10) {
      uni.redirectTo({
        url: '/pages/common/login'
      })
    } else {
      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      this.pushUUID = pushUUID;

      this.lang = this.$store.state.lang || 'en';
      if (this.lang === "vi") {
        this.btnStrA0 = this.$t("kaicang");
        this.btnStrA1 = this.$t("pingcang");
      } else {
        this.btnStrA0 = this.i18n.buy + '/' + this.i18n.long;
        this.btnStrA1 = this.i18n.sell + '/' + this.i18n.short;

      }
      let cloneCurrency = this.currency_name.toLowerCase();
      if (cloneCurrency == "lsh") {
        cloneCurrency = "ltc";
      }
      //
      if (cloneCurrency == "wwz") {
        cloneCurrency = "bch";
      }
      if (cloneCurrency == "lzbf") {
        cloneCurrency = "etc";
      }
      if (cloneCurrency == "xgfc") {
        cloneCurrency = "dash";
      }
      if (cloneCurrency == "pmbm") {
        cloneCurrency = "sol";
      }


      let url = "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotation?coin=" + cloneCurrency;
      let data = [];
      let that = this;
      uni.request({
        url: url,
        method: "GET",
        dataType: "json",
        success: function (response) {
          data = response.data;

          data = data.data;
          let close = data.close;
          let open = data.open;
          let currency_id = data.id;

          that.symbolQuotation.now_price = close;
          that.symbolQuotation.close = close;
          that.symbolQuotation.currency_id = currency_id;
          that.symbolQuotation.legal_id = 23;

          that.symbolQuotation.change = (close - open) / open;

          if (that.price == null || that.price == 0) {
            that.price = Number(close);
          }


        }
      });
      uni.showTabBar()
      //this.startSocket()
      //查看是否已添加自选
      that.checkOptional()
      that.getQuotation();


      that.lang = this.$store.state.lang || 'en'


      let token = uni.getStorageSync("token");

      that.walletDetailFn();
      that.load(0);


    }
  },
  mounted() {
    this.symbolThumbV2Fn();
  },
  methods: {
    changeTab(val){
      this.currentTab= val;
      if (val==0){
        this.$utils.jump("/pages/spot");
      }
      if (val==1){
        this.$utils.jump("/pages/contract?from=market&currency_name=GOLD&legal_name=GOLD&currency_id=410");
      }
      if (val==2){
        this.$utils.jump("/pages/usdgold?from=market&currency_name=AUDUSD&legal_name=GOLD&currency_id=39");
      }
    },
    changeNav(val){
      console.log("当前Tab===>"+val);
      this.current= val;
    },
    txFn() {
      this.$utils.jump("/pages/market/market","switchTab");
    },
    reducePopFn() {
      if (this.value1 <= 1) {
        this.value1 = 1;
      }
      //let num = Math.ceil(this.value1 * 1);


      this.value1 = Number(this.value1) - 100;
      this.value1 = Number(this.value1).toFixed(2);

      if (this.value1 <= 0) {
        this.value1 = 100;
      }

    },
    addPopFn() {
      this.value1 = Number(this.value1) + 100;
      this.value1 = Number(this.value1).toFixed(2);
      if (this.value1 >= 400) {
        this.value1 = 400;
      }
    },


    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>" + userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
    },
    onInputAmountFn() {
      // let val= Number(this.sliderNumber)*Number(this.balanceVal)*0.01;
      // this.number= Number(val).toFixed(2);
      //
      this.sliderNumber = Number(100 * this.number / this.balanceVal).toFixed(0);
      console.log("this.sliderNumber==>" + this.sliderNumber);
      //
      //this.calc()
    },

    symbolThumbV2Fn() {
      const optionalList = [];
      let that = this;
      uni.request({
        url: "http://h5.ymkuzhan.com/market/market/stock/getInitForexListData",
        type: "GET",
        dataType: "json",
        success: function (response) {

          let data = response.data.data;
          //
          for (let i=0;i<data.length;i++){
            let po=data[i];
            let close=Number(po.close);
            let open=Number(po.open);
            if (open==0){
              po.chg=0.00;
            }else {
              po.chg = 100 * (close - open) / po.open;
              console.log("chg===>" + po.chg);
            }
          }

          that.quotationList = data;




          that.originalQuotation = data;






        }

      });
    },

    onChange(value) {
      this.$toast('当前值：' + value);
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

    getSocketData(data) {
      console.log("外汇推送==>"+JSON.stringify(data));
      this.bidPrice= data.bidPrice;
      this.askPrice= data.askPrice;



      let change = 100 * (data.close - data.open) / data.open;

      change = Number(change).toFixed(2);
      this.symbolQuotation.now_price = data.close;
      //this.symbolQuotation1 = data;
      //this.symbolQuotation1.change = change;

      if (this.positionList && this.positionList.length > 0) {
        for (let po of this.positionList) {
          let openPrice = po.openPrice;
          let type = po.type; //== 1

          let cha = data.close / openPrice - 1;
          cha = Number(cha);
          let leverage = po.leverage;
          leverage = Number(leverage);
          let principalAmount = po.principalAmount;
          principalAmount = Number(principalAmount);
          let profitAndLoss = cha * leverage * principalAmount;
          po.profitAndLoss = profitAndLoss;


        }


      }
    },

    closeTopKlineFn() {
      this.showKlineChart = false;
    },
    getDepthFn() {
      let that = this;
      let currencyNameStr = that.currency_name;
      currencyNameStr = currencyNameStr.toUpperCase();


      if (currencyNameStr == "LSH") {
        currencyNameStr = "LTC";
      }
      //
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


    confirmMarginFn() {
      if (this.warehouse === 0) {
        this.warehouseText = this.$t("isolated");
      } else {
        this.warehouseText = this.$t("cross");
      }
      this.showWarehousePop = false;
    },
    confirmLeverFn() {
      let str = this.value2 + "";
      str = str.replace("x", "")
      this.leverNumber = Number(str);
      this.showLeverPop = false;
      console.log("杠杆倍数===>"+this.leverNumber);
      ``
      this.$refs.childRef.childMethod(this.leverNumber);

    },


    reduceFn() {
      this.price = Number(this.price) - 0.01;
      this.price = Number(this.price).toFixed(2);
    },
    addFn() {
      this.price = Number(this.price) + 0.01;
      this.price = Number(this.price).toFixed(2);
    },
    showLeverPopFn() {
      this.showLeverPop = true;
    },
    showWarehousePopFn() {
      this.showLeverPop = true;
    },

    rememberPasswordFunc() {

      this.zyzs = !this.zyzs;
      if (this.zyzs) {
        this.zyzsIv = "/static/uzx/icon_coin_select_yes.png";
      } else {
        this.zyzsIv = "/static/uzx/icon_coin_select_no.png";
      }

    },
    checkboxChange: function (e) {

    },
    getRealCoin(po) {
      let symbol = po.symbol;

      for (let i = 0; i < this.originalQuotation.length; i++) {
        let vo = this.originalQuotation[i];
        let currencyName = vo.currencyName;
        let currencyNameStr = currencyName + "/USDT";

        if (symbol == currencyNameStr) {
          return vo;
        }


      }
    },


    //获取交易手续费
    getSymbolInfo() {
      let that = this;
      that.quotationList = [];
      let symbolStr = this.currency_name + "/USDT";
      this.$https.initDataToken({
        url: 'swap/symbol-info?symbol=' + symbolStr,

        type: 'POST'
      }, (res, msg) => {

        let symbolInfo = res.data;
        that.shareNumber = symbolInfo.shareNumber;

        that.contractCoinId = symbolInfo.id;
        console.log("合约面值===>" + that.shareNumber);
        that.contract_fee = symbolInfo.feePercent;

        that.getEntrustListFn();

      });
    },
    //设置止盈止损
    editFunc(item) {
      this.currentItem = item
      this.editId = item.id
      //设置止盈和预期盈利
      this.profitPrice = item.target_profit_price > 0 ? Number(item.target_profit_price) : Number(item.update_price);

      //设置止损和预期亏损
      this.lossPrice = item.stop_loss_price > 0 ? Number(item.stop_loss_price) : Number(item.update_price);

      this.showEdit = true
    },
    //查询更多订单
    moreOrderFn() {
      this.$utils.jump("pages/transaction/contract_order?contractCoinId=" + this.contractCoinId, "navigateTo");
    },
    //订单栏目 切换
    load(val) {
      this.load_type = val;
      this.positionList = [];
      this.entrustList = [];

      if (val == 1) {//当前委托


        this.getEntrustListFn();
      } else if (val == 0) {//当前委托
        this.getPositionListFn();
      } else {
        this.getContractWalletList();
      }

    },
    getPositionListFn() {//当前持仓
      this.positionList = [];
      this.$https.initDataToken({
        url: 'swap/order/getPositionList?contractCoinId=' + this.contractCoinId + '&pageNo=1&pageSize=100',
        type: 'GET'
      }, (res, msg) => {
        let order = res.data
        order = order.data;
        this.positionList = order;
        console.log("当前当前委托订单==>" + JSON.stringify(order));
        for (let item of this.positionList) {
          let completeAt = item.createTime;
          item.createD = this.$u.timeFormat(completeAt, 'yyyy-mm-dd');
          item.createT = this.$u.timeFormat(completeAt, 'hh:MM:ss');
        }
      })
    },


    getEntrustListFn() {//当前委托
      this.entrustList = [];
      this.$https.initDataToken({
        url: 'swap/order/current?contractCoinId=' + this.contractCoinId + '&pageNo=1&pageSize=100',
        type: 'GET'
      }, (res, msg) => {
        let order = res.data
        order = order.data;
        this.entrustList = order;
        console.log("当前当前委托订单==>" + JSON.stringify(order));
        for (let item of this.entrustList) {
          let completeAt = item.createTime;
          item.createD = this.$u.timeFormat(completeAt, 'yyyy-mm-dd');
          item.createT = this.$u.timeFormat(completeAt, 'hh:MM:ss');
        }
      })
    },

    getContractWalletList() {
      let lang = uni.getStorageSync("lang") || "en";
      this.$https.initDataToken({
        url: 'swap/wallet/list',
        type: 'POST'
      }, (res, msg) => {
        this.swapAssetsList = res.data.data;
        console.log("this.swapAssetsList==>" + JSON.stringify(this.swapAssetsList));
        const convert = 0;

        let change_walletUSDT = 0;
        this.convert = convert.toFixed(4)

      })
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

        success: function (response) {
          data = response.data;
          that.quotation = data.data;
          that.originalQuotation = data.data;
          that.symbolThumbV2Fn();


        }
      });

    },
    //获取杠杆的一些信息和持仓列表
    getLeverDeal() {
      let data = {
        currency_id: this.currency_id,
        legal_id: 23,
        page: this.page,
        status: this.load_type
      };
      this.$https.initDataToken({
        url: 'lever/my_trade',
        type: 'POST',
        data
      }, (res, msg) => {
        let order = res.data
        this.info = res.rate_profits_total
        //this.info.profits_all = this.info.profits_total
        if (order.length) {
          this.positionList = order;
          if (this.load_type === 1) {
            this.tabACount = this.positionList.length;
          }
          if (this.load_type === 0) {
            this.tabBCount = this.positionList.length;
          }
          if (this.load_type === 3) {
            this.tabCCount = this.positionList.length;
          }
          if (this.load_type === 4) {
            this.tabDCount = this.positionList.length;
          }

        } else {
          this.canGet = false
        }
      })
    },
    getClosedOrderList() {
      //this.$u.api.market.getleverTrade(this.currency_id,23,this.page,3).then(res=>{
      let data = {
        currency_id: this.currency_id,
        legal_id: 23,
        page: this.page,
        status: 3
      };
      this.$https.initDataToken({
        url: 'lever/my_trade',
        type: 'POST',
        data
      }, (res, msg) => {
        let order = res.data
        if (order.length) {
          this.tabCCount = order.length;
        }

      })
    },

    filterQuotation(e) {
      let val = e.detail.value
      if (!val) {
        this.quotation = this.originalQuotation
      } else {
        this.quotation = this.originalQuotation.filter(el => {
          val = val.toLowerCase()
          let currency_name = el.currencyName.toLowerCase()
          //let legal_name = el.legal_name.toLowerCase()
          if (currency_name.indexOf(val) > -1) {
            return el
          }
        })
      }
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
          //console.log("查看是否已添加自选=>" + JSON.stringify(favList));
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
        let data = {symbol: currency_name};
        let symbol = currency_name;
        this.$https.initDataToken({
          url: 'tx/favor/add?symbol=' + symbol,
          type: 'POST',
          //data
        }, (res, msg) => {
          this.optionalId = 99999;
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

        let symbolStr = this.currency_name;
        this.$https.initDataToken({
          url: 'tx/favor/delete?symbol=' + symbolStr,
          type: 'POST'
        }, (res, msg) => {
          this.optionalId = 0
          this.$utils.showToast(i18n.delOptionalSuccess)
        })
      }, 1200)
    },
    // 跳转
    jump(currency_name, legal_name, currency_id) {
      if (currency_name === this.currency_name && legal_name === this.legal_name && currency_id === this
          .currency_id) this.showSelectCoin = false
      const url =
          `/pages/forex?currency_name=${currency_name}&legal_name=${legal_name}&currency_id=${currency_id}`
      uni.reLaunch({
        url,
      })
    },
    //提交修改止盈止损
    setStopFn() {
      let that = this;
      const {currentItem, profitPrice, lossPrice} = that;
      //that.$u.api.market.setStop(currentItem.id,profitPrice,lossPrice).then(res=>{
      //setStop: (id,target_profit_price,stop_loss_price) => vm.$u.post("/lever/setstop",{id,target_profit_price,stop_loss_price}),
      let data = {
        id: currentItem.id,
        target_profit_price: profitPrice,
        stop_loss_price: lossPrice
      };

      this.$https.initDataToken({
        url: 'lever/setstop',
        type: 'POST',
        data
      }, (res, msg) => {
        that.showEdit = false;

        that.$utils.showToast(res);

        that.getLeverDeal(this.symbolQuotation.currency_id, this.symbolQuotation.legal_id);

        // const has = that.list.findIndex(item => item.id == currentItem.id)
        // let item = that.list[has]
        // item.target_profit_price = profitPrice
        // item.stop_loss_price = lossPrice
        // that.list.splice(has,1,item)

      })
    },


    confirm() {
      this.$u.throttle(() => {
        const {number, multiple, symbolQuotation, buyDirection, buyType, i18n} = this
        const {currency_id, legal_id} = symbolQuotation
        let price = this.price
        if (buyType === 0) {
          price = '999'
        }
        if ((!price || !this.$u.test.amount(price)) && buyType === 1) {

          this.$utils.showToast(i18n.plsIptCrtPrice)
          return false
        }
        if (this.openClose == 0) {//开仓
          let triggerPrice = 0;
          if (buyType == 2) {//2：计划委托

          }
          let entrustPrice = 0;
          if (buyType == 1) {//1：限价
            entrustPrice = price;
          }

          //let val4Sheet= this.shareNumber*Number(this.symbolQuotation.now_price).toFixed(2);//一张面值多少U
          //let sheetAmount=number/val4Sheet;
          // if (sheetAmount<1){
          //   return  this.$utils.showToast("最少"+val4Sheet+"USDT", 'error');
          // }else {


          let data = {
            volume: number,// 委托数量（张）
            leverage: multiple,//杠杆倍数
            contractCoinId: this.contractCoinId,
            direction: buyDirection === 0 ? 0 : 1,// 1：买（平空）  2：卖（平多）
            type: buyType,//// 0：市价 1：限价 2：计划委托
            triggerPrice: triggerPrice,//计划触发价
            entrustPrice: entrustPrice,
            target_profit_price: this.target_profit_price,
            stop_loss_price: this.stop_loss_price,
          };
          let direction = buyDirection === 0 ? 0 : 1;
          console.log(JSON.stringify(data));
          //sheetAmount=Number(sheetAmount).toFixed(0);
          this.$https.initDataToken({
            url: 'swap/uorder/open?targetProfitPrice=' + this.target_profit_price + '&stopLossPrice=' + this.stop_loss_price + '&contractCoinId=' + this.contractCoinId + '&category=0&currency_name=' + this.currency_name + '&contractCoinId=' + this.contractCoinId + '&volume=' + this.number + '&leverage=' + this.leverNumber + '&direction=' + direction + '&type=' + buyType + '&triggerPrice=' + triggerPrice + '&entrustPrice=' + entrustPrice,
            type: 'POST'
          }, (res, msg) => {

            console.log("提交订单返回===>" + JSON.stringify(res));

            this.showConfirmPop = false
            this.$utils.showToast(res, 'success')
            //this.getLeverDeal(this.symbolQuotation.currency_id, this.symbolQuotation.legal_id)

          })
        }


      }, 1200)
    },
    //平仓
    cover(orderId) {
      let that = this;
      that.$u.throttle(async () => {
        const {i18n} = that
        const ret = await that.$utils.showModal(that.$t("common.hint"), i18n.confirmCover)
        if (!ret) return
        let data = {orderId: orderId}
        this.$https.initDataToken({
          url: 'swap/uCloseOrder/close?orderId=' + orderId,
          type: 'POST',
          data
        }, (res, msg) => {
          console.log("平仓返回==>" + JSON.stringify(res));
          that.$utils.showToast("Success")
          that.load(0);


          //that.getLeverDeal(that.symbolQuotation.currency_id, that.symbolQuotation.legal_id);
          that.tabACount = that.tabACount - 1;
          if (that.tabACount < 0) {
            that.tabACount = 0;
          }

          that.tabCCount = this.tabCCount + 1;
        })
      }, 1200)
    },
    //转自持
    selfHold(id) {
      this.$u.throttle(async () => {
        const {i18n} = this
        const ret = await this.$utils.showModal(this.$t("common.hint"), i18n.confirmSelfHold)
        if (!ret) return

        let data = {transaction_id: id};
        this.$https.initDataToken({
          url: 'follow/selfHolding',
          type: 'POST',
          data
        }, (res, msg) => {
          this.$utils.showToast(res)
          this.getLeverDeal(this.symbolQuotation.currency_id, this.symbolQuotation.legal_id)
        })
      }, 1200)
    },
    //计算保证金手续费
    calc() {
      this.multiple = this.value1;

      console.log("输入框.number==>" + this.number);

      const {symbolQuotation, buyDirection, multiple, number} = this
      let spread = Number(symbolQuotation.spread);
      spread = 0;
      let lever_share_num = Number(symbolQuotation.lever_share_num);
      lever_share_num = 1;

      const lever_trade_fee = Number(symbolQuotation.lever_trade_fee)
      const prices = Number(symbolQuotation.now_price);


      try {
        if (!isNaN(symbolQuotation.now_price) && prices > 0) {

          let spreadPrices = parseFloat((prices * spread) / 100);

          let pricesTotal = 0;
          if (buyDirection === 0) {
            // 如果方向是买
            pricesTotal = parseFloat(symbolQuotation.now_price);
          } else {
            pricesTotal = parseFloat(symbolQuotation.now_price);
          }

          // let amount=(100000*this.number)/pricesTotal;
          // console.log("amount1==>"+amount);
          // amount=(pricesTotal*amount)/100000;
          // console.log("amount2==>"+amount);
          // amount=parseInt(amount);
          // console.log("amount3==>"+amount);

          //let totalPrice = parseFloat(pricesTotal * lever_share_num * number);
          this.margin = (this.number / multiple).toFixed(4);
          //this.margin = this.margin * Number(this.shareNumber);
          this.margin = Number(this.margin).toFixed(2);

          //this.handlingFee = parseFloat((totalPrice * lever_trade_fee) / 100).toFixed(4);
          this.handlingFee = parseFloat((this.margin * this.contract_fee)).toFixed(2);//2023-05-15 19:57修改

        }
      } catch (e) {
        console.log(e);
      }


    },
  },
  computed: {
    nav() {
      return [{
        name: this.$t("topTab")[0]
      }, {
        name: this.$t("topTab")[1]
      }]
    },

    value2() {

      if (this.value1 === 0) {

        return "1x";
      }
      let num = Math.ceil(this.value1 * 1);

      return num + "x";

    },
    i18n() {
      return this.$t("transaction")
    },
    symbol() {
      return this.currency_name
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

  },
  watch: {
    number() {
      // let val= Number(this.sliderNumber)*Number(this.balanceVal)*0.01;
      // this.number= Number(val).toFixed(2);
      //
      //this.sliderNumber= Number(100*this.number/this.balanceVal).toFixed(0);
      //console.log("this.sliderNumber==>"+this.sliderNumber);
      //
      //this.calc()

    },
    multiple() {
      this.calc()
    },
    sliderNumber() {
      //
      let val = Number(this.sliderNumber) * Number(this.balanceVal) * 0.01;
      this.number = Number(val).toFixed(2);
      //
      //this.calc();
    },
    'symbolQuotation.now_price'() {
      this.calc()
    }
  },
  onHide() {

  },
  onUnload() {

  }
}
</script>

<style lang="scss" scoped>
page {
  background: #ffffff;
}

.market {
  color: rgba(255, 255, 255, .7);

  .search {
    //border-bottom: 2rpx solid rgba(255, 255, 255, .1);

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
    padding: 13px;
    border-top: 2 rpx solid rgba(0, 0, 0, .04);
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

.btn {
  text-align: center;
  padding: 14 rpx 0;
  background-size: 100% 100%;
  color: rgba(255, 255, 255, .9);
  border-radius: 8 rpx;

  &.btn1 {
    background-image: url('../static/image/icon/k-icon-1-none.png');
    color: #000000;

    &.active {
      background: #31bd50;
      border-radius: 5px;
      margin: 4px;
      color: #ffffff;
    }
  }

  &.btn2 {
    background-image: url('../static/image/icon/k-icon-2-none.png');
    color: #000000;

    &.active {
      background: #f0551c;
      border-radius: 5px;
      margin: 4px;
      color: #ffffff;
    }
  }
}


.buy-type {
  .item {
    &::after {
      display: block;
      content: "";
      width: 70%;
      background-color: #ffffff;
      margin: 0 auto;
      height: 4 rpx;
      border-radius: 6 rpx;
      margin-top: 4 rpx;
      transition: all .3s ease 0s;

    }

    &.active {
      &::after {
        background-color: #000000;

      }
    }
  }
}

.slide-button {
  width: 40 rpx;
  height: 40 rpx;
  background-color: #60B584;
  border-radius: 20 rpx;
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 20;
  opacity: 1;

  text {
    display: block;
    width: 2 rpx;
    height: 60%;
    margin: 0 2 rpx;
    background-color: #60B584;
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

.activeTabC {
  color: #000000;
  font-weight: 700;
  border-bottom: 2px solid #000000;
}

.inActiveTabC {
  color: #848484;
  border-bottom: 0px solid #ffffff;
}

.inblock {
  margin: 4px;

  span.active {
    font-weight: 700;
    color: #000000;
    font-size: 16px;
    //border-bottom: 1px solid #2A64FB;
    padding-bottom: 6px;
    border-bottom-width: 2px;
  }
}

.inblock {
  span.inactive {
    font-size: 16px;
    color: #939393;
    font-weight: 700;
    border-bottom: none;
  }
}


.inActiveModel {
  background: transparent;
  color: #ffffff;
  border: 1px solid #333;
  border-radius: 8px;

}

.inActiveBtn {
  color: #ffffff;
  border-bottom: none;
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

.border_btn {
  border-color: -webkit-gradient(linear, left top, right top, color-stop(10%, #1FA2FF), color-stop(55.21%, #12D8FA), to(#A6FFCB));
  border-color: -webkit-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  border-color: -o-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  border-color: linear-gradient(90deg, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);

}

.box2024 {

  color: #ffffff;
  background: transparent;
  border: 1px solid;
  border-image: radial-gradient(#1FA2FF 40%, #12D8FA 55.21%, #A6FFCB 100%) 1;
  border-radius: 8px;

}

.uni-slider-thumb {

  width: 4vw;
  height: 4vw;
  background-image: linear-gradient(to right, #1FA2FF, #12D8FA 50%, #A6FFCB);
  border-radius: 50%;
  display: flex;
  justify-content: center;
  align-items: center;
}

.activeTab {
  color: #000000;
  width: 20px;
  font-size: 23;
  border-width: 12px;
  padding-bottom: 8px;
  //border-bottom: 2px solid #000000;
  font-weight: 900;
}

.normalTab {
  width: 20px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #848484;
  font-size: 23;
  font-weight: 900;

}

.target_profit_price:hover, .target_profit_price:focus {
  border: 1px solid #ffffff;
}

.stop_loss_price:hover, .stop_loss_price:focus {
  border: 1px solid #ffffff;
}

#amountID:hover, #amountID:focus {
  border: 1px solid #ffffff;
}

.error-button {
  background: #ca3f64;
  border-radius: 20px;
}

.success-button {
  background: #25A750;
  border-radius: 20px;
}

.tag-success {
  background: #25A750;
}

.tag-error {
  background: #ca3f64;
}

::v-deep .el-slider__runway { // 滑块的进度条颜色
  background-color: #999;
  height: 10 rpx;
  line-height: 10 rpx;
}

::v-deep .el-slider__stop { // 进度条上间断点的样式
  width: 5px;
  height: 5px;
  top: -2px;
  background: #3348f6;
  border: 5px dotted #3348f6;
  box-sizing: border-box;
}

::v-deep .el-slider__button { // 拖动的滑块的样式
  width: 13px;
  height: 13px;
  background-color: #3348f6;
  box-shadow: 0px 0px 4px 0px #ffffff;
  border: 2px solid #3348f6;
}

::v-deep .el-slider__runway { // 滑动到不同位置时添加不同的classname，来定义滑动过后的样式
  .el-slider__stop:first-child, .el-slider__stop:nth-child(2) {
    background-color: #4C66CE;
  }
}

::v-deep .el-slider__bar {
  background-color: #3348f6;
}

::v-deep .el-slider__stop:first-child, ::v-deep  .el-slider__stop:nth-child(2) {
  background-color: #4C66CE;
}
</style>
