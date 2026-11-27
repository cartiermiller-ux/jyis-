<template>
  <view class="wrapper" style="background: #000000;">
    <view style="background: #000000;display: flex;flex-direction: column;">
      <view class="status_bar" style="background: #000000;"></view>


      <view style="position: fixed;top: 0;left: 0;background: #000000;width: 100%;height:40px;z-index: 99999;"  v-if="lang=='zh' ">
        <view class="d-flex-between-center" style="background: #000000;">
          <view style="display: flex;width:80%;margin: 10px;background: #000000;">
            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
                  @click="changeTab(0)">
              <text :class="currentNav==0 ?'activeTab':'normalTab' "  v-if="lang === 'zh' ">{{ $t('market.favorites') }}</text>
              <text :class="currentNav==0 ?'activeTab':'normalTab' "  style="width: 100px;" v-else>{{ $t('market.favorites') }}</text>
            </view>
            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                  @click="changeTab(1)">
              <text :class="currentNav==1 ?'activeTab':'normalTab' ">{{ $t('tabA1') }}</text>
            </view>
            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                  @click="changeTab(2)">
              <text :class="currentNav==2 ?'activeTab':'normalTab' ">{{ $t('tabA2') }}</text>
            </view>

            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                  @click="changeTab(3)">
              <text :class="currentNav==3 ?'activeTab':'normalTab' ">{{ $t('market.tabA3') }}</text>
            </view>
            <!--            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"-->
            <!--                 @click="changeTab(4)">-->
            <!--              <span :class="currentNav==4 ?'activeTab':'normalTab' ">{{ $t('market.tabA4') }}</span>-->
            <!--            </view>-->




          </view>
          <!--          <image src="/static/icon_search_white_26.png" style="width: 30px;height: 30px;margin: 10px;" @click="$utils.jump('/pages/market/search')"></image>-->
        </view>
        <view  v-if="currentNav== 1" style="display: flex;">
          <view class="text-left pl-0 text-white" style="margin-top:10rpx;background: #000000;display: flex;flex-direction: column;"  @click="changeTabFn(0)">
            <view style="display: flex;" :class=" currentTab == 0 ? 'currentTab':'normalTab2024' ">
              <text class="font-size-26 d-block "
                    style="flex: 1;height: 20px;line-height: 20px;font-weight: 700;text-align: center;">
                {{ $t("market.tabA1")}}
              </text>
            </view>
            <view :class=" currentTab == 0 ? 'currentTabLine':'' "
                  style="display: flex;justify-content: center;align-items: center;height: 3px;text-align: center;margin: auto">
            </view>
          </view>
          <view class="text-left pl-4 text-white" style="margin-top:10rpx;background: #000000;display: flex;flex-direction: column;"  @click="changeTabFn(1)">
            <view style="display: flex;" :class=" currentTab == 1 ? 'currentTab':'normalTab2024' ">
              <text class="font-size-26 d-block "
                    style="flex: 1;height: 20px;line-height: 20px;font-weight: 700;text-align: center;">
                {{ $t("market.tabA2")}}
              </text>
            </view>
            <view :class=" currentTab == 1 ? 'currentTabLine':'' "
                  style="display: flex;justify-content: center;align-items: center;height: 3px;text-align: center;margin: auto">
            </view>
          </view>
        </view>

      </view>
      <view style="position: fixed;top: 0;left: 0;background: #000000;width: 100%;height:40px;z-index: 99999;"  v-else>
        <view class="d-flex-between-center" style="background: #000000;">
          <view style="display: flex;width:100%;margin: 10px;background: #000000;">
            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
                  @click="changeTab(0)">
              <text   :class="currentNav==0 ?'activeTab2':'normalTab2' " style="width:40px;">{{ $t('market.favorites') }}</text>
            </view>
            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                  @click="changeTab(1)">
              <text :class="currentNav==1 ?'activeTab2':'normalTab2' "  style="width:40px;">{{ $t('tabA1') }}</text>
            </view>
            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                  @click="changeTab(2)">
              <text :class="currentNav==2 ?'activeTab2':'normalTab2' "  style="width:40px;">{{ $t('tabA2') }}</text>
            </view>

            <view style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                  @click="changeTab(3)">
              <text :class="currentNav==3 ?'activeTab2':'normalTab2' "  style="width:40px;">{{ $t('market.tabA3') }}</text>
            </view>





          </view>

        </view>
        <view  v-if="currentNav== 1" style="display: flex;">
          <view class="text-left pl-0 text-white" style="margin-top:10rpx;background: #000000;display: flex;flex-direction: column;"  @click="changeTabFn(0)">
            <view style="display: flex;" :class=" currentTab == 0 ? 'currentTab':'normalTab2024' ">
              <text class="font-size-26 d-block "
                    style="flex: 1;height: 20px;line-height: 20px;font-weight: 700;text-align: center;">
                {{ $t("market.tabA1")}}
              </text>
            </view>
            <view :class=" currentTab == 0 ? 'currentTabLine':'' "
                  style="display: flex;justify-content: center;align-items: center;height: 3px;text-align: center;margin: auto">
            </view>
          </view>
          <view class="text-left pl-4 text-white" style="margin-top:10rpx;background: #000000;display: flex;flex-direction: column;"  @click="changeTabFn(1)">
            <view style="display: flex;" :class=" currentTab == 1 ? 'currentTab':'normalTab2024' ">
              <text class="font-size-26 d-block "
                    style="flex: 1;height: 20px;line-height: 20px;font-weight: 700;text-align: center;">
                {{ $t("market.tabA2")}}
              </text>
            </view>
            <view :class=" currentTab == 1 ? 'currentTabLine':'' "
                  style="display: flex;justify-content: center;align-items: center;height: 3px;text-align: center;margin: auto">
            </view>
          </view>
        </view>

      </view>




      <view class="m-30 market text-white" style="background: #000000;margin-top:0px;">





        <view class="mt-22" v-show="currentNav == 0"  style="background: #000000;padding-bottom: 80px;">

          <view class="title d-grid" style="grid-template-columns:1.1fr 1fr 1fr;display: flex;margin-top: 40px;">



            <text style="color: #929292;font-weight: 300;font-size: 12px;text-align: left;flex: 3;"
            >{{quotationNav[0].name}}</text>

            <text style="color: #929292;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[1].name}}</text>

            <text style="color: #929292;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[2].name}}</text>





          </view>
          <view v-for="item in favorList">
            <navigator class="market-item"
                       style="display: flex;"
                       open-type="reLaunch"
                       v-if="item.currencyName!='SHIB'&&item.currencyName!='BICN'&&item.currencyName!='LPQ'&&item.currencyName!='AOQ' "
                       :url="`/pages/spot?from=market&currency_name=${item.currencyName}&legal_name=USDT&currency_id=${item.id}`">
              <view class="left"  style="flex: 3;">
                <text class="d-block">
                  <text class="font-size-32 font-weight-bold" style="color: #000000;">{{item.currencyName}}</text>
                  <text class="font-size-32" style="color: #666">/USDT</text>
                </text>
                <text class="d-block font-size-22" style="color: #939393">24H: {{Number(item.volume) | setPrecision(item.precision_length)}}</text>
              </view>
              <view class="text-center" style="flex: 2;justify-content: right;text-align: right;">
                <text class="d-block font-size-32 font-weight-bold"
                      :style="{color:$utils.getColor(item.change)}">{{Number(item.close)  | setPrecision(item.precision_length)}}</text>
                <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                  {{(item.now_price * $store.state.fiat.rate)  | setPrecision(item.precision_length) }} {{$store.state.fiat.currency_code}}
                </text>
              </view>
              <view class=""  style="flex: 2;">
                <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}">
                  <span style="color: #000000;" v-if="item.change>0">+</span>{{Number(item.change).toFixed(2)}}%
                </view>
              </view>



            </navigator>
          </view>



        </view>



        <view class="mt-22" v-show="currentNav == 1 && currentTab == 0"  style="background: #000000;padding-bottom: 80px;"><!--现货-->
          <view class="title d-grid" style="grid-template-columns:1.1fr 1fr 1fr;display: flex;margin-top: 70px;">



            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: left;flex: 3;"
            >{{quotationNav[0].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[1].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[2].name}}</text>





          </view>
          <view  v-for="item in spotList">
            <navigator class="market-item"
                       open-type="reLaunch"
                       style="display: flex;"
                       v-if="item.currencyName!='SHIB'&&item.currencyName!='BICN'&&item.currencyName!='LPQ'&&item.currencyName!='AOQ' "
                       :url="`/pages/spot?from=market&currency_name=${item.currencyName}&legal_name=USDT&currency_id=${item.id}`">
              <view class="left" style="flex: 3;">
                <view class="d-block" style="display: flex;flex-direction: row;width:160px;">

                  <text class="font-size-32 font-weight-bold" style="color: #ffffff;" v-if="item.currencyName=='AGLD' ">HCUSDT</text>
                  <text class="font-size-32 font-weight-bold" style="color: #ffffff;" v-else>{{item.currencyName}}USDT</text>

                  <view style="background:transparent;width: 30px;height: 20px;margin-left: 3px;border-radius: 2px;">
                    <text style="color: #ffffff;font-size: 10px;text-align: center;margin-left: 3px;"></text>
                  </view>
                </view>
                <text class="d-block font-size-22 opacity-50" style="color: #000;">24H: {{Number(item.volume) | setPrecision(6)}}</text>
              </view>
              <view class="text-center" style="flex: 2;justify-content: right;text-align: right;">

                <text class="d-block font-size-32 font-weight-bold" v-if="Number(item.close) > 1000"
                      :style="{color:$utils.getColor(item.change)}">{{Number(item.close)  | setPrecision(6)}}</text>
                <text class="d-block font-size-32 font-weight-bold" v-else
                      :style="{color:$utils.getColor(item.change)}">{{Number(item.close)  | setPrecision(8)}}</text>

                <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                  {{(item.now_price * $store.state.fiat.rate)  | setPrecision(item.precision_length) }} {{$store.state.fiat.currency_code}}
                </text>
              </view>
              <view class="" style="flex: 2;">
                <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}">
                  <span style="color: #fff;" v-if="item.change>0">+</span>{{Number(item.change).toFixed(2)}}%
                </view>
              </view>
            </navigator>
          </view>
        </view>
        <view class="mt-22" v-show="currentNav == 1 && currentTab == 1 "  style="background: #000000;padding-bottom: 80px;"><!--合约-->
          <view class="title d-grid" style="grid-template-columns:1.1fr 1fr 1fr;display: flex;margin-top: 70px;">



            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: left;flex: 3;"
            >{{quotationNav[0].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[1].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[2].name}}</text>





          </view>
          <view  v-for="item in swapList">
            <navigator class="market-item"
                       open-type="reLaunch"
                       style="display: flex;"
                       v-if="item.currencyName!='SHIB'&&item.currencyName!='BICN'&&item.currencyName!='LPQ'&&item.currencyName!='AOQ' "
                       :url="`/pages/contract?from=market&currency_name=${item.currencyName}&legal_name=USDT&currency_id=${item.id}`">
              <view class="left" style="flex: 3;">
                <view class="d-block" style="display: flex;flex-direction: row;width:160px;">
                  <text class="font-size-32 font-weight-bold" style="color: #ffffff;">{{item.currencyName}}USDT</text>
                  <view style="background:transparent;width: 30px;height: 20px;margin-left: 3px;border-radius: 2px;">
                    <text style="color: #ffffff;font-size: 10px;text-align: center;margin-left: 3px;">{{$t('perp')}}</text>
                  </view>
                </view>
                <text class="d-block font-size-22 opacity-50" style="color: #000;">24H: {{Number(item.volume) | setPrecision(6)}}</text>
              </view>
              <view class="text-center" style="flex: 2;justify-content: right;text-align: right;">


                <text class="d-block font-size-32 font-weight-bold" v-if="Number(item.close) > 1000"
                      :style="{color:$utils.getColor(item.change)}">{{Number(item.close)  | setPrecision(6)}}</text>
                <text class="d-block font-size-32 font-weight-bold"  v-else
                      :style="{color:$utils.getColor(item.change)}">{{Number(item.close)  | setPrecision(8)}}</text>


                <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                  {{(item.now_price * $store.state.fiat.rate)  | setPrecision(item.precision_length) }} {{$store.state.fiat.currency_code}}
                </text>
              </view>
              <view class="" style="flex: 2;">
                <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}">
                  <span style="color: #000000;" v-if="item.change>0">+</span>{{Number(item.change).toFixed(2)}}%
                </view>
              </view>
            </navigator>
          </view>
        </view>




        <view class="mt-2" v-show="currentNav == 2"  style="background: #000000;"><!--贵金属-->

          <view class="title d-grid" style="grid-template-columns:1.1fr 1fr 1fr;display: flex;margin-top: 37px;">



            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: left;flex: 3;"
            >{{quotationNav[0].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[1].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[2].name}}</text>





          </view>

          <view  v-for="item in goldList">
            <navigator class="market-item"
                       open-type="reLaunch"
                       style="display: flex;"
                       :url="`/pages/usdgold?from=market&currency_name=${item.code}&legal_name=${item.code}&currency_id=${item.id}`">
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
                  <span style="color: #000000;" v-if="item.chg>0"></span>{{Number(item.chg).toFixed(2)}}%
                </view>
              </view>
            </navigator>
          </view>



        </view>

        <view class="mt-2" v-show="currentNav == 3"  style="background: #000000;padding-bottom: 80px;"><!--外汇-->

          <view class="title d-grid" style="grid-template-columns:1.1fr 1fr 1fr;display: flex;margin-top: 37px;">



            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: left;flex: 3;"
            >{{quotationNav[0].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[1].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[2].name}}</text>





          </view>

          <view  v-for="item in forexList">
            <navigator class="market-item"
                       open-type="reLaunch"
                       style="display: flex;"
                       :url="`/pages/usdforex?from=market&currency_name=${item.code}&legal_name=${item.code}&currency_id=${item.id}`">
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
                  <span style="color: #000000;" v-if="item.chg>0"></span>{{Number(item.chg).toFixed(2)}}%
                </view>
              </view>
            </navigator>
          </view>



        </view>



        <view class="mt-2" v-show="currentNav == 4"  style="background: #000000;"><!--股票-->
          <view class="title d-grid" style="grid-template-columns:1.1fr 1fr 1fr;display: flex;margin-top: 37px;">



            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: left;flex: 3;"
            >{{quotationNav[0].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[1].name}}</text>

            <text style="color: #848484;font-weight: 300;font-size: 12px;text-align: right;flex: 2;justify-content: right;"
            >{{quotationNav[2].name}}</text>





          </view>

          <view  v-for="item in stockList">
            <navigator class="market-item"
                       open-type="reLaunch"
                       style="display: flex;"
                       :url="`/pages/stock/stock_kline?from=market&currency_name=${item.code}&legal_name=${item.code}&currency_id=${item.id}`">
              <view class="left" style="flex: 3;">
                <view class="d-block" style="display: flex;flex-direction: row;width:160px;">
                  <text class="font-size-32 font-weight-bold" style="color: #000000;">{{item.code}}</text>
                  <view style="background:transparent;width: 30px;height: 20px;margin-left: 3px;border-radius: 2px;">
                    <text style="color: #000000;font-size: 10px;text-align: center;margin-left: 3px;"></text>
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
                  <span style="color: #000000;"></span>{{Number(item.chg).toFixed(2)}}%
                </view>
              </view>
            </navigator>
          </view>



        </view>









      </view>
    </view>


    <!-- 自定义tabbar -->
    <TabBar :current-page="1" style="margin-bottom:0px;"  v-if="isios"/>
    <TabBar :current-page="1" v-else/>

  </view>
</template>

<script>
import io from '@/js_sdk/hyoga-uni-socket_io/uni-socket.io.js';

export default {
  data() {
    return {
      lang: uni.getStorageSync('lang')||'en',
      isios:false,
      //currentNav: uni.getStorageSync("currentNav")||1,
      currentNav:1,
      stockList:[],
      forexList:[],
      goldList:[],
      favorList:[],
      swapList:[],
      spotList:[],
      currentTab: 0,

      tabParentList:[
        {name:this.$t('market.favorites'),id:0},
        {name:this.$t('market.tabA1'),id:1},
        {name:this.$t('market.tabA2'),id:2},
        {name:this.$t('market.tabA3'),id:3},
        {name:this.$t('market.tabA4'),id:4},

      ],

      quotation: [],
      quotationOriginal: [],
      socket: null,
      optionalList:[],//添加自选
      pushUUID: "",
      tabList:[
        {name:this.$t('market.all'),id:0},
        {name:this.$t('market.top'),id:1},
        {name:'Meme',id:2},
        {name:'PoW',id:3},
        {name:this.$t('market.hk'),id:4},
        {name:'GameFi',id:5},

        {name:'layer 1',id:6},
        {name:'layer 2',id:7},
        {name:'PoS',id:9},
        {name:'Defi',id:10},
        {name:this.$t('market.fan_tokens'),id:11},
        {name:this.$t('market.nft'),id:12},

        {name:'SocialFi',id:13},
        {name:'AI',id:14},
        {name:this.$t('market.meta_verse'),id:15},
        {name:'Web3',id:16},
        {name:'DAO',id:17},
        {name:this.$t('market.stablecoins'),id:18},





      ]
    };
  },
  onLoad() {
    const _this = this
    uni.setNavigationBarTitle({
      title:_this.$t("home.market")
    });

    //this.spotListFn();
    //

  },
  onShow() {
    this.isios =  this.isiOSFn();

    let token = uni.getStorageSync("token");
    //判断是否登录是否过期
    this.$https.initDataToken({
      url: 'uc/checkLogin',
      type: 'POST'
    }, (res, msg) => {
      console.log("判断是否登录是否过期===>" + JSON.stringify(res));
      let data = res.data;
      data= data.data;

      if (data == "notLogin" || token === null || token.length < 10) {
        uni.redirectTo({
          url: '/pages/common/login'
        })
      }
    })

    if (token==null||token.length<10){
      uni.redirectTo({
        url:'/pages/common/login'
      })
    }else {
      //uni.showTabBar()
      this.lang = this.$store.state.lang || 'en'

      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      this.pushUUID = pushUUID;

      this.okxWS();

      let token=uni.getStorageSync("token");
      if (token&&token.length>10) {

      }
    }
    console.log("每次都显示=======>>>");
    this.getQuotation();
    //this.changeTab(1)
    this.changeTabFn(0);

  },
  methods: {
    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>"+userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
    },
    getGoldListFn() {
      let urlStr = "http://h5.ymkuzhan.com/market/getGoldList";
      let that = this;
      that.goldList = [];
      uni.request({
        url: urlStr,
        type: "GET",
        dataType: "json",
        success: function (response) {
          let data = response.data;
          data = data.data;
          for (let i = 0; i < data.length; i++) {
            let po = data[i];
            let close = Number(po.close);
            let open = Number(po.open);
            if (po.open == 0) {
              po.change = 0.00;
            } else {
              po.change = 100 * (close - open) / po.open;
              po.change = Number(po.change).toFixed(3);
              console.log("chg===>" + po.change);
            }
          }
          that.goldList = data;
          console.log("黄金贵金属==>" + JSON.stringify(that.goldList = data));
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
          that.stockList=data;
        }

      });

    },
    forexListFn() {
      let urlStr="http://h5.ymkuzhan.com/market/market/stock/getInitForexListData";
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
          that.forexList=data;
        }

      });

    },

    favorListFn() {
      let that = this;
      that.favorList=[];
      that.$https.initDataToken({
        url: 'tx/favor/findV2024',
        type: 'POST',
      }, (res, msg) => {
        let _favList=res.data;
        _favList=_favList.data;

        if (_favList&&_favList.length>0) {
          _favList.forEach(item => {

            const has = that.quotation.find(el => item.symbol == el.currencyName||item.symbol == el.currencyName+"/USDT")
            if (has) that.favorList.push(has);

          })
        }





        console.log("自选列表0=>"+JSON.stringify(that.favorList));


      })
    },
    swapListFn() {
      let that = this;
      that.swapList=[];
      that.$https.initDataToken({
        url: 'tx/coin/symbol-thumb-v2',
        type: 'POST',
      }, (res, msg) => {
        let swapList=res.data;
        swapList=swapList.data;

        if (swapList&&swapList.length>0) {
          swapList.forEach(item => {
            const has = that.quotation.find(el => item.coinSymbol == el.currencyName||item.symbol == el.currencyName+"/USDT")
            if (has) that.swapList.push(has);

          })
        }





        console.log("自选列表0=>"+JSON.stringify(that.favorList));


      })
    },

    spotListFn() {
      let that = this;
      that.spotList=[];
      that.$https.initDataToken({
        url: 'tx/spot/symbol-thumb-v2',
        type: 'POST',
      }, (res, msg) => {
        let spotList=res.data;
        spotList=spotList.data;

        if (spotList&&spotList.length>0) {
          spotList.forEach(item => {
            const has = that.quotationOriginal.find(el => item.symbol == el.currencyName+"/USDT")
            if (has) that.spotList.push(has);

          })
        }



      })
    },



    changeTabFn(itemId){
      this.currentTab = itemId;
      if (itemId==1){
        this.swapListFn();
      }else {
        this.spotListFn();
      }


    },
    uuid() {
      var s = [];
      var hexDigits = "0123456789abcdef";
      for (var i = 0; i < 36; i++) {
        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1);
      }
      s[14] = "4";
      s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1); // bits 6-7 of the clock_seq_hi_and_reserved to 01
      s[8] = s[13] = s[18] = s[23] = "-";

      var uuid = s.join("");
      return uuid;
    },

    okxWS() {
      let that = this;
      let userId = that.pushUUID;
      let url = 'ws://h5.ymkuzhan.com/market/websocket2/' + userId;
      console.log("URL==>" + url);
      uni.connectSocket({
        url: url
      });
      uni.onSocketOpen(function (res) {
        console.log('WebSocket连接已打开！');
        that.socketOpen = true;


      });
      uni.onSocketError(function (res) {
        console.log('WebSocket连接打开失败，请检查！');
      });
      uni.onSocketMessage(function (res) {
        try {
          let data = res.data;


          data = JSON.parse(data);
          let cmd=data.cmd;
          //console.log("cmd==>"+cmd);

          if (cmd=="finance_kline"){
            let msgTxt = data.msgTxt;
            msgTxt=JSON.parse(msgTxt);
            let dataJO=msgTxt.data;
            let symbol=dataJO.code;
            let newPrice=dataJO.price;

            //console.log('股票*外汇==>' + JSON.stringify(msgTxt));
            if (that.stockList != null && that.stockList.length > 0) {
              for (let i = 0; i < that.stockList.length; i++) {
                let jo = that.stockList[i];
                let code = jo.code;
                code = code.toUpperCase();
                let close = jo.price;
                let open = jo.open;
                //console.log('股票symbol==>' + symbol+" code==>"+code);
                if (symbol == code) {
                  close = Number(close).toFixed(2);
                  jo.price = newPrice;
                  jo.close = newPrice;
                  //console.log("更新苹果价格===>"+newPrice);

                  let chg = (newPrice - open) / open;
                  let chg100 = chg * 100;
                  chg100 = parseFloat(chg100);
                  jo.change = chg100;

                  if (chg100 < 0) {
                    let chg100B = -chg100;
                    jo.change = -chg100B.toFixed(2);
                  } else {
                    jo.change = chg100.toFixed(2);
                  }


                }


              }
            }

            if (that.forexList != null && that.forexList.length > 0) {
              for (let i = 0; i < that.forexList.length; i++) {
                let jo = that.forexList[i];
                let code = jo.code;
                code = code.toUpperCase();
                let close = jo.price;
                let open = jo.open;
                //console.log('外汇symbol==>' + symbol+" code==>"+code);
                if (symbol == code) {
                  close = Number(close).toFixed(2);
                  jo.price = newPrice;
                  jo.close = newPrice;
                  //console.log("更新外汇价格===>"+newPrice);

                  let chg = (newPrice - open) / open;
                  let chg100 = chg * 100;
                  chg100 = parseFloat(chg100);
                  jo.change = chg100;

                  if (chg100 < 0) {
                    let chg100B = -chg100;
                    jo.change = -chg100B.toFixed(2);
                  } else {
                    jo.change = chg100.toFixed(2);
                  }


                }


              }
            }



          }



          let coin = data.coin;

          let msgTxt = data.msgTxt;

          msgTxt = JSON.parse(msgTxt);
          //let e = msgTxt.e;
          if (cmd === "kline") {
            let k = msgTxt.k;
            let change = data.change;//0619修改
            let heighV2= data.heighV2;
            let lowV2= data.lowV2;
            if (that.quotation != null && that.quotation.length > 0) {
              for (let i = 0; i < that.quotation.length; i++) {
                let jo = that.quotation[i];
                let symbol = jo.currencyName;

                symbol = symbol.toLowerCase();
                let close = k.c;
                let high = k.h;
                let vol = k.v;
                let low = k.l;
                let open = k.o;


                let symbolStr = symbol + "USDT";

                if (symbol == coin) {
                  close = Number(close).toFixed(8);
                  jo.price = close;


                  jo.close = close;
                  jo.high = high;
                  jo.low = low;
                  jo.volume = vol;
                  jo.usdRate = close;


                  if (change ==0.0){
                    change=100*(close - open)/open
                  }


                  jo.change = change.toFixed(2);//0619修改



                }


              }
            }
          }
        }catch (e){
          console.log(e);
        }



      });

    },
    changeTab(tab) {
      this.currentNav=tab;
      if (tab==0){
        this.favorListFn();
      }
      if (tab==1){
        this.spotListFn();
      }
      if (tab===2){
        this.getGoldListFn();
      }

      if (tab===3){
        this.forexListFn();
      }
      if (tab==4){
        this.stockListFn();
      }
      localStorage.setItem("currentNav",tab);
      console.log("currentNav==>"+tab);




    },
    navChangeFunc(val) {
      this.currentNav = val
    },

    getQuotation() {
      let that = this;

      that.quotationOriginal=[];
      that.optionalList = [];
      that.quotation=[];

      const optionalList = [];

      uni.request({
        url: "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotations",
        type: "GET",
        dataType: "json",
        success: function (response) {

          let quotationList = response.data.data;
          that.quotationOriginal=quotationList;
          for(let item of that.quotationOriginal){
            // if (item.currencyName =="AGLD"){
            //   item.currencyName="HC";
            // }
            let close=item.close;
            let open= item.open;
            let change= item.change;
            if (change ==0.0){
              change=100*(close - open)/open
            }
            item.change= change;

          }


          if (optionalList&&optionalList.length>0) {
            let optional = []
            optionalList.forEach(item => {
              const has = that.quotationOriginal.find(el => item.id == el.currency_id)
              if (has) optional.push(has)
            })
            that.optionalList = optional
          } else {
            that.currentNav = 1;
            that.optionalList = []
          }

          //对quotation进行排序检测
          //this.quotation = this.quotationOriginal;

          that.setData(that.quotationOriginal);

          uni.setStorageSync('quotation', this.quotation);





        }

      });

    },

    setData(list){
      this.quotation=[];
      this.quotation = list;

    },


    sort(index = 0) {
      const {quotationNav} = this
      let navItem = quotationNav[index]
      let sort
      if(navItem.sort == 'none'){
        sort = 'up'
        navItem.sort  = 'up'
      }else if(navItem.sort == 'up'){
        sort = 'down'
        navItem.sort  = 'down'
      }else{
        sort = 'none'
        navItem.sort  = 'none'
      }
      this.quotationNav.splice(index,1,navItem)

      let sortMethod = null
      if (sort == 'none') {
        this.quotation = this.quotationOriginal
      }else{
        if (index == 0) {
          //对交易对做排序
          if (sort == 'up') {
            sortMethod = (a, b) => (a.currency_name + '').localeCompare(b.currency_name + '')
          } else {
            sortMethod = (a, b) => (b.currency_name + '').localeCompare(a.currency_name + '')
          }
        } else if (index == 1) {
          if (sort == 'up') {
            sortMethod = (a, b) => Number(a.now_price) - Number(b.now_price)
          } else {
            sortMethod = (a, b) => Number(b.now_price) - Number(a.now_price)
          }
        } else if (index == 2) {
          if (sort == 'up') {
            sortMethod = (a, b) => Number(a.change) - Number(b.change)
          } else {
            sortMethod = (a, b) => Number(b.change) - Number(a.change)
          }
        }
        this.quotation = this.quotation.sort(sortMethod)
      }
    },


  },
  computed: {
    i18n() {
      return this.$t("transaction")
    },
    navs: [],
    navs(){
      const i18n = this.$t("transaction")
      return [{
        name: i18n.favorites
      }, {
        name: "USDT"
      }]
    },
    quotationNav(){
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
  onHide(){

  },
  onUnload() {

  }

}
</script>

<style lang="scss">
page{
  background: #000000;
}
.wrapper{
  position: relative;
  z-index: 10;
  &::after{
    content: "";
    position: absolute;
    left: 0;
    right: 0;
    top: 0;
    bottom:0;
    background: #000000;
    background-size: contain;
    background-position:center 30vh;
    background-repeat: no-repeat;
    background-attachment: fixed;
    z-index: -1;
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
.activeTab {
  color: #ffffff;
  width: 100px;
  border-width: 12px;
  padding-bottom: 8px;
  font-size: 16px;
  font-weight: 700;
}

.normalTab {
  width: 100px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #848484;
  font-size: 16px;
  font-weight: 700;
}

.swiper-container {
  overflow: visible;
}

.swiper-wrapper {
  /* 通过改变animation-timing-function 制作弹性切换效果 */
  transition: .2s cubic-bezier(0.68, -0.2, 0.27, 1.34) .05s;
}
.swiper-item8:hover {
  background: transparent;
}
.currentTab{
  //width: 100px;
  background: #000000;
  padding-left: 13px;
  padding-right: 13px;
  padding-top: 5px;
  padding-bottom: 2px;

  color: #ffffff;

}
.normalTab2024{
  //width: 100px;
  background: #000000;
  color: #848484;
  padding-left: 13px;
  padding-right: 13px;
  padding-top: 5px;
  padding-bottom: 2px;
  border-radius: 16px;
}
.currentTabLine {
  background: #000000;

  padding-top: 0px;

  color: #ffffff;
  width: 20px;
  border-bottom: 4px solid #ffffff;
  padding-bottom: 3px;
  border-bottom-width: 3px;

}



.activeTab2 {
  color: #ffffff;
  width: 40px;
  border-width: 12px;
  padding-bottom: 8px;
  font-size: 16px;
  font-weight: 700;
}

.normalTab2 {
  width: 40px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #909090;
  font-size: 16px;
  font-weight: 700;
}
</style>
