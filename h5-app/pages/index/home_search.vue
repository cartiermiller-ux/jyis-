<template>
  <view class="text-white">
    <view class="status_bar"></view>
    <view class="d-flex px-30 pt-30 align-items-center">

      <u-search :placeholder="i18n.searchPlaceholder" v-model="keyword" :show-action="false"
                @input="filterQuotation"
                @change="search"></u-search>
      <navigator open-type="navigateBack" :delta="1" style="color: #333;width: 50px;height: 100%;">
        <view style="margin: 5px;color: #939393;text-align: center">{{$t("c2c.cancel")}}</view>
      </navigator>

    </view>
    <view class="m-30 market text-white" style="background: #000;margin-top:0px;">
      <view style="color: #939393;font-weight: 600;">{{$t("transaction.hotSearch")}}</view>

      <view v-if="keyword&&keyword.length>0">
        <view v-for="item in quotationList"  style="border-bottom: none;height: 60px;">
          <!--          <view style="width:30px;padding-top: 10px;">-->
          <!--            <image src="/static/bib/no_favorite.png" @click="favFn(item.currency_id)"-->
          <!--                   style="width: 20px;height: 20px;"></image>-->
          <!--          </view>-->
          <navigator class="market-item"
                     open-type="reLaunch"
                     style="display: flex;"

                     :url="`/pages/contract?from=market&currency_name=${item.currencyName}&legal_name=USDT&currency_id=${item.id}`">
            <view class="left" style="flex: 3;">
              <view class="d-block" style="display: flex;flex-direction: row;width:160px;">
                <text class="font-size-32 font-weight-bold" style="color: #ffffff;">{{item.currencyName}}USDT</text>
                <view style="background:transparent;width: 30px;height: 20px;margin-left: 3px;border-radius: 2px;">
                  <text style="color: #939393;font-size: 10px;text-align: center;margin-left: 3px;">{{$t('perp')}}</text>
                </view>
              </view>
              <text class="d-block font-size-22 opacity-50">24H: {{Number(item.volume) | setPrecision(item.precision_length)}}</text>
            </view>
            <view class="text-center" style="flex: 2;justify-content: right;text-align: right;">
              <text class="d-block font-size-32 font-weight-bold"
                    :style="{color:$utils.getColor(item.change)}">{{Number(item.close)  | setPrecision(item.precision_length)}}</text>
              <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                {{(item.now_price * $store.state.fiat.rate)  | setPrecision(item.precision_length) }} {{$store.state.fiat.currency_code}}
              </text>
            </view>
            <view class="" style="flex: 2;">
              <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}">
                <span style="color: #ffffff;" v-if="item.change>0">+</span>{{Number(item.change).toFixed(2)}}%
              </view>
            </view>
          </navigator>

        </view>
      </view>

      <view v-if="keyword&&keyword.length>0">
        <view v-for="item in stockList"  style="border-bottom: none;height: 60px;">

          <navigator class="market-item"
                     open-type="reLaunch"
                     style="display: flex;"
                     :url="`/pages/stock/stock_kline?from=market&currency_name=${item.code}&legal_name=${item.code}&currency_id=${item.id}`">
            <view class="left" style="flex: 3;">
              <view class="d-block" style="display: flex;flex-direction: row;width:160px;">
                <text class="font-size-32 font-weight-bold" style="color: #fff;">{{item.code}}</text>
                <view style="background:transparent;width: 30px;height: 20px;margin-left: 3px;border-radius: 2px;">
                  <text style="color: #ffffff;font-size: 10px;text-align: center;margin-left: 3px;"></text>
                </view>
              </view>
              <text class="d-block font-size-22 opacity-50">24H: {{Number(item.volume) | setPrecision(item.precision_length)}}</text>
            </view>
            <view class="text-center" style="flex: 2;justify-content: right;text-align: right;">
              <text class="d-block font-size-32 font-weight-bold"
                    :style="{color:$utils.getColor(item.chg)}">{{Number(item.close)  | setPrecision(item.precision_length)}}</text>
              <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                {{(item.now_price * $store.state.fiat.rate)  | setPrecision(item.precision_length) }} {{$store.state.fiat.currency_code}}
              </text>
            </view>
            <view class="" style="flex: 2;">

              <view class="right" :style="{backgroundColor:$utils.getColor(item.chg)}">
                <span style="color: #ffffff;"></span>{{Number(item.chg).toFixed(2)}}%
              </view>
            </view>
          </navigator>

        </view>
      </view>

      <view v-if="keyword&&keyword.length>0">
        <view v-for="item in forexList"  style="border-bottom: none;height: 60px;">

          <navigator class="market-item"
                     open-type="reLaunch"
                     style="display: flex;"
                     :url="`/pages/forex?from=market&currency_name=${item.code}&legal_name=${item.code}&currency_id=${item.id}`">
            <view class="left" style="flex: 3;">
              <view class="d-block" style="display: flex;flex-direction: row;width:160px;">
                <text class="font-size-32 font-weight-bold" style="color: #ffffff;">{{item.code}}</text>
                <view style="background:transparent;width: 30px;height: 20px;margin-left: 3px;border-radius: 2px;">
                  <text style="color: #000000;font-size: 10px;text-align: center;margin-left: 3px;"></text>
                </view>
              </view>
              <text class="d-block font-size-22 opacity-50">24H: {{Number(item.volume) | setPrecision(item.precision_length)}}</text>
            </view>
            <view class="text-center" style="flex: 2;justify-content: right;text-align: right;">
              <text class="d-block font-size-32 font-weight-bold"
                    :style="{color:$utils.getColor(item.chg)}">{{Number(item.close).toFixed(3)}}</text>
              <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                {{(item.now_price * $store.state.fiat.rate)  | setPrecision(item.precision_length) }} {{$store.state.fiat.currency_code}}
              </text>
            </view>
            <view class="" style="flex: 2;">
              <view class="right" :style="{backgroundColor:$utils.getColor(item.chg)}">
                <span style="color: #ffffff;" v-if="item.chg>0"></span>{{Number(item.chg).toFixed(2)}}%
              </view>
            </view>
          </navigator>

        </view>
      </view>





    </view>
  </view>
</template>

<script>
import UImage from "../../uview-ui/components/u-image/u-image.vue";
export default {
  components: {UImage},
  data() {
    return {
      keyword:'',
      quotation:[],
      origin:[],
      quotationList:[],
      quotationOriginalList:[],

      stockList:[],
      stockOriginalList:[],

      forexList:[],
      forexOriginalList:[]

    };
  },
  onLoad() {
    let quotation = uni.getStorageSync('quotation') || []
    this.origin = quotation
    this.quotation = quotation
    this.getQuotation();
    this.stockListFn();
    this.forexListFn();

  },
  methods:{
    filterQuotation(e) {
      let val = this.keyword;
      console.log("输入val==>"+val);
      this.quotationList=[];

      this.quotationList = this.quotationOriginalList.filter(el => {
        val = val.toLowerCase()
        let currencyName = el.currencyName.toLowerCase();

        if (currencyName.indexOf(val) > -1) {
          console.log("选中币种==>"+currencyName);
          return el
        }
      })
      console.log("结果==>"+JSON.stringify(this.quotationList));

      //

      this.forexList = this.forexOriginalList.filter(el => {
        val = val.toLowerCase()
        let currencyName = el.code.toLowerCase()
        if (currencyName.indexOf(val) > -1) {
          return el
        }
      })



      this.stockList = this.stockOriginalList.filter(el => {
        val = val.toLowerCase()
        let currencyName = el.code.toLowerCase()
        if (currencyName.indexOf(val) > -1) {
          return el
        }
      })





    },
    favFn(idVal){
      let that= this;
      that.$u.throttle(()=>{
        that.$u.api.market.addOptional(idVal).then(res => {
          that.optionalId = res.message.id
          that.$utils.showToast(that.i18n.addOptionalSuccess)
        })
      },1200)
    },
    getQuotation() {
      let that = this;
      that.quotationList=[];
      uni.request({
        url: "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotations",
        type: "GET",
        dataType: "json",
        success: function (response) {
          let quotationList = response.data.data;
          that.quotationList = quotationList;
          that.quotationOriginalList= quotationList;
        }
      });
    },
    stockListFn(){
      let urlStr="http://h5.ymkuzhan.com/market/stock/getInitStockListData";
      const optionalList = [];
      let that = this;
      uni.request({
        url: urlStr,
        type: "GET",
        dataType: "json",
        success: function (response) {

          let data=response.data;

          data=data.data;

          console.log("股票response==>"+JSON.stringify(data));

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
          that.stockOriginalList=data;
        }

      });

    },

    forexListFn() {
      let urlStr="http://h5.ymkuzhan.com/uc/market/stock/getInitForexListData";
      const optionalList = [];
      let that = this;
      uni.request({
        url: urlStr,
        type: "GET",
        dataType: "json",
        success: function (response) {

          let data=response.data;
          //data=JSON.parse(data)
          data=data.data;

          console.log("股票response==>"+JSON.stringify(data));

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
          that.forexOriginalList=data;
        }

      });

    },





    search(e){
      this.quotation = this.origin.filter(item => {
        if(item.currency_name.indexOf(e) > -1) return item
      })
    }
  },
  computed:{
    i18n(){
      return this.$t("transaction")
    }
  }
}
</script>

<style lang="scss" scoped>
page{
  background: #000;
}
.hot-search{
  .item{
    display: block;
    font-size: 32rpx;
    padding: 4rpx 20rpx;
    color: rgba(0,0,0,.5);
    border-radius: 6rpx;
    background-color: #f2f2f2;
    margin: 20rpx 20rpx 0 0;
  }
}
.market {
  .market-item {
    overflow: hidden;
    padding: 32rpx 0;
    //border-bottom: 1px solid rgba(0,0,0,.022);
    align-items: center;
    display: grid;
    grid-template-columns:1.1fr 1fr 1fr;

    .right {
      margin-left: auto;
      width: 150rpx;
      height: 50rpx;
      line-height:50rpx;
      text-align: center;
      border-radius: 10rpx;
      background-color: #15be97;
      color: #fff;
      font-size: 30rpx;
    }
  }
}
</style>
