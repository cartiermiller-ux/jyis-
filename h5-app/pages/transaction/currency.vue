<template>
  <view class="text-black" style="background: #ffffff;padding:0px;overflow-x: hidden;">

    <view style="margin: 5px;background: #ffffff;">
      <u-navbar is-back="false" style="background: #ffffff;border-bottom: none;">
        <view class="d-flex font-weight-bold" @click="showSelectCoin=true"
              style="text-align: left;background: #ffffff;">

          <text class="font-size-36 mx-20" style="color: #000000;">{{ currency_name + '/' + legal_name }}</text>
          <image src="/static/icon_triangle_down_white_16.png"
                 style="width:26px;height:26px;margin-left:-10px;margin-top: 0px;"></image>
        </view>


        <image src="/static/icon_my_home_paper_trade.png" slot="right" size="42" style="width: 20px;height:20px;"
               @click="$utils.jump(`/pages/transaction/spot_kline?currency_name=${currency_name}&currency_id=${currency_id}&legal_name=USDT`)"></image>

        <image src="/static/icon_trade_more.png" slot="right" size="42" @click="showMoreBottomMenu=true"
               style="width: 20px;height:20px;margin-left: 20px;margin-right: 10px;"></image>


      </u-navbar>


      <view style="background: #ffffff;width: 100%;border: none;margin: 0;padding: 0;height: 200px;"
            v-if="showKlineChart">
        <topklinechart :currency_name="currency_name" :legal_name="legal_name"
                       @getSocketData="getSocketData" @buyListFn="buyListFn" @sellListFn="sellListFn"
                       @buyListCountFn="buyListCountFn" @sellListCountFn="sellListCountFn"
                       @closeTopKlineFn="closeTopKlineFn"
                       ref="child" style="margin-top:4px;width:100%;height: 200px;">
        </topklinechart>
      </view>

      <view class="px-10 py-10">
        <view class="d-flex-between-center" style="background: #ffffff;display: flex;flex-direction: row;"
              v-if="!showKlineChart">
          <view style="width:240px;">
            <timeKline :currency_name="currency_name" :legal_name="legal_name"
                       @getSocketData="getSocketData" @buyListFn="buyListFn" @sellListFn="sellListFn"
                       @buyListCountFn="buyListCountFn" @sellListCountFn="sellListCountFn"
                       ref="child" style="margin-top: -44px;width: 240px;">
            </timeKline>
          </view>
          <view style="color: #000000;text-align: left;margin-left: -40px;">
            {{ Number(symbolQuotation.now_price).toFixed(2) }}
          </view>
          <view style="flex:1;display: flex;">
          </view>
          <view style="display: flex;">
            <view
                style="justify-content: flex-end;align-items: flex-end;text-align: right;display: flex;flex-direction: row;"
                @click="showKlineChart=true;">
              <text style="color: #939393;font-size: 13px;line-height: 20px;height: 20px;">{{ $t("more") }}</text>
              <image src="/static/icon_arrow_down_16.png" style="width: 20px;height: 20px;z-index: 99999;"></image>
            </view>
          </view>
        </view>


        <u-popup v-model="showLimitMarketPopUp" mode="bottom" length="240" contentBackgroundColor="#ffffff"
                 :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">

          <view class="px-30 market" style="background: #ffffff;margin-top:0px;padding-top: 10px;">
            <view style="text-align: center;margin-top: -18px;">
              <image src="/static/icon_slide_handle.png"
                     style="width:30px;height:4px;margin-top: 0px;padding-top: 0px;"></image>
            </view>

            <view style="height: 20px;width: 100%;display: flex;flex-direction: column;
          margin-top: 10px;background: transparent;justify-content:center;text-align: center;">
              <view style="color: #000000;font-weight: 700;"
                    @click="buyType=0;showLimitMarketPopUp=false;number=0;"> {{ i18n.marketPrice }}
              </view>

            </view>

            <view style="height: 20px;width: 100%;display: flex;flex-direction: column;
          margin-top: 20px;background: transparent;justify-content:center;text-align: center;">

              <view style="color: #000000;font-weight: 700;"
                    @click="limitPriceFn">  {{ i18n.limitPrice }}
              </view>

            </view>

            <view style="height: 20px;width: 100%;display: flex;flex-direction: column;
          margin-top: 20px;background: transparent;justify-content:center;text-align: center;">

              <view style="color: #000000;font-weight: 700;"
                    @click="showLimitMarketPopUp=false;">{{$t('c2c.cancel')}}
              </view>
            </view>


          </view>
        </u-popup>


        <!-- 所有行情列表 -->
        <u-popup v-model="showSelectCoin" mode="bottom" length="760" contentBackgroundColor="#ffffff"
                 :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">

          <view class="px-30 market" style="background: #ffffff;margin-top:0px;padding-top: 10px;">
            <view class="search d-flex align-items-center py-20"
                  style="background: #f8f8f8;height: 32px;border-radius: 12px;line-height: 32px;">
              <image src="/static/bib/icon_common_search.png"
                     style="width: 15px;height: 15px;margin-left: 10px;margin-top:2px;">
                <input type="text" class="input" :placeholder="$t('common.search')"
                       confirm-type="search" placeholder-style="font-size:13px;"
                       @input="filterQuotation">
            </view>

            <view class="d-grid py-20" style="grid-template-columns:1.1fr 1fr 1fr;">
              <view class="d-flex align-items-center font-size-22 opacity-50" v-for="(item,index) in quotationNav"
                    :class="item.align">
                <text style="color: #000000;">{{ item.name }}</text>
              </view>
            </view>
            <scroll-view scroll-y="true" style="height: 600rpx;">
              <view class="market-item" v-for="item in quotation"
                    @click="jump(item.currencyName,32,item.id)">
                <view class="left">
                  <text class="d-block">
                    <text class="font-size-28 font-weight-bold" style="color: #000000;">{{ item.currencyName }}</text>
                    <text class="font-size-22 opacity-50">/USDT</text>
                  </text>
                  <text class="d-block font-size-22 opacity-50">24H:{{ Number(item.volume) | setPrecision(2) }}
                  </text>
                </view>
                <view class="text-center">
                  <text class="d-block font-size-30 font-weight-bold">
                    {{ item.close | setPrecision(2) }}
                  </text>
                </view>
                <view class="">
                  <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}"
                        style="border-radius:4px;width: 60px;font-size: 12px;height: 20px;line-height: 20px;">
                    {{ Number(item.change).toFixed(2) + '%' }}
                  </view>
                </view>
              </view>
            </scroll-view>

          </view>
        </u-popup>

        <u-popup v-model="showMoreBottomMenu" mode="bottom" length="240" contentBackgroundColor="#ffffff"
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

                <text style="text-align: center;color: #000000;width: 100%;">{{ $t("learn") }}</text>
              </view>

              <view
                  style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">
                <image src="/static/icon_operate_rate.png"
                       style="width: 22px;height: 22px;text-align: center;align-items: center;"
                       @click="delOptional"></image>

                <text style="text-align: center;color: #000000;width: 100%;">{{ $t("trading_Fee") }}</text>
              </view>

              <view
                  style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">

                <image src="/static/icon_collect_yes.png"
                       style="width: 22px;height: 22px;text-align: center;align-items: center;" v-if="optionalId>0"
                       @click="delOptional"></image>
                <image src="/static/icon_collect_no.png" v-else @click="addOptional"
                       style="width: 20px;height: 20px;text-align: center;align-items: center;"></image>

                <text style="text-align: center;color: #000000;width: 100%;">{{ $t('add_favorities') }}</text>
              </view>


            </view>


          </view>
        </u-popup>


        <view class="d-grid mt-0 align-items-center" style="grid-template-columns:1.2fr 2fr;padding-top: 10px;">
          <!-- 左侧交易行情 -->
          <view class="overflow-hidden" style="height: 690rpx;margin-top: -7px;" v-if="buyList.length">
            <view class="d-flex-between-center font-size-22 pb-10">
              <text style="color: #939393;">{{ i18n.price }}({{ currency_name }})</text>
              <text style="color: #939393;">{{ i18n.amount }}({{ legal_name }})</text>
            </view>
            <view class="">
              <view class="d-flex-between-center px-10 py-6 position-relative font-size-22"
                    v-for="item in buyList.slice(0,6)">

                  <text :style="{color:$downColor}" style="padding-top: 4px;">{{ Number(item[0]).toFixed(5) }}</text>
                  <text class="opacity-75" style="color: #000000;padding-top: 4px;">{{ Number(item[1]).toFixed(5) }}</text>

                  <view class="position-absolute opacity-20" style="top: 0;bottom: 0;right: 0;"
                        :style="{background:$downColor,width:(item[1]/buyListCount*100*10+'%')}"></view>

              </view>
            </view>
            <view style="text-align: center;font-weight: 700;margin: 5px;"
                  :style="{color:$utils.getColor(symbolQuotation.change)}">
              {{ Number(symbolQuotation.now_price).toFixed(2) }}
            </view>
            <view class="">
              <view class="d-flex-between-center px-10 py-6 position-relative font-size-22"
                    v-for="item in sellList.slice(0,6)">
                <text :style="{color:$upColor}"  style="padding-top: 4px;">{{ Number(item[0]).toFixed(5) }}</text>
                <text class="opacity-75" style="color: #000000;padding-top: 4px;">{{ Number(item[1]).toFixed(5) }}</text>
                <view class="position-absolute opacity-20" style="top: 0;bottom: 0;right: 0;"
                      :style="{background:$upColor,width:(item[1]/sellListCount*100*10+'%')}"></view>
              </view>
            </view>
          </view>
          <view v-else class="text-center w-100 d-flex align-items-center justify-content-center"
                style="height: 704rpx;">
            <u-loading class="mx-auto" mode="flower" color="rgba(255,255,255,.8)" size="50"></u-loading>
          </view>

          <!-- 右侧输入框 -->
          <view class="pl-20 position-relative" style="height: 690rpx;">


            <view class="d-grid-columns-2" style="margin-top: 7px;border: 1px solid #f1f1f1;">
              <view class="btn btn1" :class="buyDirection == 0 ? 'active' : 'inActiveBtn'"  style="height: 30px;line-height: 30px;"
                    @click="buyFn">
                <text class="d-block">{{ i18n.buy }}</text>
              </view>
              <view class="btn btn2" :class="buyDirection == 1 ? 'active' : 'inActiveBtn'"   style="height: 30px;line-height: 30px;"
                    @click="sellFn">
                <text class="d-block  opacity-0">{{ i18n.sell }}</text>
              </view>
            </view>



            <view class="d-flex mt-20 buy-type font-size-30 d-flex-between-center" @click="showLimitMarketPopUp=true;"
                  style="height: 32px;line-height: 32px;border-radius: 4px;background: #f8f8f8;">
              <text style="color: #000000;margin-left: 6px;" v-if="buyType===0">
                {{ i18n.marketPrice }}
              </text>
              <text style="color: #000000;margin-left: 6px;" v-else>
                {{ i18n.limitPrice }}
              </text>
              <view>
                <image src="/static/icon_arrow_down_16.png"
                       style="width: 20px;height: 20px;margin-right: 3px;margin-top: 10px;"></image>
              </view>
            </view>

            <view class="mt-20 " v-if="buyType==1"
                  style="background:#f8f8f8;height: 32px;border-radius: 4px;display: flex;">
              <div style="background:transparent;width: 32px;height: 32px;" @click="reduceFn">
                <u-image src="/static/icon_sum.png"
                         style="width: 20px;height: 20px;margin: 6px;"/>
              </div>
              <input type="digit" inputmode="decimal" v-model="price" class="trade-input" :placeholder="i18n.price"
                     placeholder-style="color:#939393"
                     style="color: #000000;background:transparent;height: 32px;padding-left: 3px;line-height: 32px;">

              <div style="background:transparent;width: 32px;height: 32px;margin-left: 5px;" @click="addFn"
              >
                <u-image src="/static/icon_add.png"
                         style="width: 20px;height: 20px;margin: 6px;background: transparent"/>
              </div>
            </view>

            <view class="mt-20 "
                  style="background: #f8f8f8;height: 32px;border-radius: 4px;display: flex;color: #000000;text-align: center;justify-content: center;align-items: center;"
                  v-else>
              {{ $t("transaction.coinBuyPrice") }}
            </view>


            <view class="mt-20 position-relative">
              <text class="d-block" style="color: #939393;" v-if="false">{{ i18n.jine }}</text>

              <input type="digit" inputmode="decimal" v-model="number" class="trade-input mt-10 " v-if="buyType===0"
                     :placeholder="i18n.jine" placeholder-style="color:#939393"
                     style="color: #000000;background:transparent;height: 32px;border-radius: 4px;padding-left: 3px;background: #f8f8f8;"
                     @input="changeNumber">

              <input type="digit" inputmode="decimal" v-model="number" class="trade-input mt-10 " v-if="buyType===1"
                     :placeholder="i18n.numbers" placeholder-style="color:#939393"
                     style="color: #000000;background: #f8f8f8;height: 32px;border-radius: 4px;padding-left: 3px;"
                     @input="changeNumber">


              <text class="position-absolute" v-if="buyType===0&&buyDirection==0"
                    style="bottom: 12rpx;right: 20rpx;color: #000000;">
                USDT
              </text>

              <text class="position-absolute" v-if="buyType===1||buyDirection==1"
                    style="bottom: 12rpx;right: 20rpx;color: #000000;">
                {{ currency_name }}
              </text>

            </view>
            <view class="mt-20 d-grid-columns-5 text-center grid-gap-10">
              <text v-for="item in [10,25,50,75,100]" class="border-white border-radius-10 font-size-22 py-6"
                    style="color: #000000;" @click="setPercent(item)">{{ item }}%
              </text>
            </view>

            <view class="mt-20 d-flex-between-center">
              <text class="d-block" style="color: #979797;font-size: 13px;">{{ i18n.balance }}</text>
              <text
                  class="font-weight-bold" style="color: #000000;font-size: 13px;" v-if="buyDirection==0">
                {{ Number(originalBalance).toFixed(2) }}USDT
              </text>
              <text
                  class="font-weight-bold" style="color: #000000;font-size: 13px;" v-if="buyDirection==1">
                {{ Number(balance).toFixed(4) }}({{ currency_name }})
              </text>
            </view>
            <!--可买入 可卖出-->
            <view class="mt-20 d-flex-between-center">
              <text class="d-block" style="color: #979797;font-size: 13px;">{{ i18n.canBuy }}</text>
              <text
                  class="font-weight-bold" style="color: #000000;font-size: 13px;" v-if="buyDirection==0">
                {{ Number(canBuyAmount).toFixed(4) }}{{ currency_name }}
              </text>
              <text
                  class="font-weight-bold" style="color: #000000;" v-if="buyDirection==1">
                {{ Number(balance).toFixed(4) }}({{ currency_name }})
              </text>
            </view>


            <view class="position-absolute" style="left: 20rpx;right: 0;bottom: 30px;">
              <text class="d-block mb-20" style="color: #939393;">{{ i18n.jye }}：{{ jiaoyie }}</text>

              <button class="success-button py-0 font-size-28" v-if="buyDirection == 0" @click="confirm"
                      style="height: 70rpx;line-height: 70rpx;background: #25A750;border-radius: 20px;"><span v-html="btnStrA0"></span>
              </button>
              <button class="error-button  py-0 font-size-28" v-else @click="confirm"
                      style="height: 70rpx;line-height: 70rpx;background: #ca3f64;border-radius: 20px;">{{ btnStrA1 }}
              </button>


            </view>
          </view>
        </view>

      </view>

      <!-- 持仓列表 -->
      <div class="inblock1"
           style="display: flex;margin-top: -10px;">

        <div style="margin-left: 15px;">
          <span @click="load(1)" :class="{'active1': load_type == 1,'inactive1': load_type != 1  }">{{
              $t("transaction.currentEntrust")
            }}</span>
        </div>

        <div style="margin-left: 15px;">
          <span @click="load(2)" :class="{'active1': load_type == 2,'inactive1': load_type != 2  }">{{
              $t("transaction.historyEntrust")
            }}</span>
        </div>

        <div style="margin-left: 20px;">
          <span @click="load(0)" :class="{'active1': load_type == 0,'inactive1': load_type != 0  }">{{
              $t("spont_assets")
            }}</span>
        </div>

        <div style="flex: 1;text-align: right;justify-content: right;margin-right:5px;">

          <image src="/static/icon_to_all.png"
                 @click="$utils.jump('/pages/transaction/currency_order?from=1')"
                 style="width: 20px;height:20px;text-align: right;"></image>
        </div>


      </div>


      <!--  当前持仓 -->
      <view class="mx-20" style="background: #ffffff" v-if="load_type == 1 ">
        <view class="d-grid py-20 font-size-22 opacity-50" style="grid-template-columns:.8fr 1fr 1.4fr 1.3fr .7fr;">
          <text class="d-block text-center" style="color: #fff;">{{ i18n.type }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.tradingPair }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.price }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.amount }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.time }}</text>

        </view>
        <block v-if="coinTradeList.length">
          <view class="d-grid py-20 text-center align-items-center border-bottom"
                style="grid-template-columns:.8fr 1fr 1.4fr 1.3fr .7fr;" v-for="item in coinTradeList">
            <text class="d-block text-center font-size-24"
                  :class="item.direction == 'BUY' ? 'text-success' : 'text-error'"  v-if=" item.direction == 'BUY' ">{{ i18n.buy }}
            </text>

            <text class="d-block text-center font-size-24"
                  :class="item.direction == 'BUY' ? 'text-success' : 'text-error'"  v-else>{{ i18n.sell }}
            </text>



            <text class="font-size-22 opacity-90" style="color: #fff;">{{ item.coinSymbol }}/USDT
            </text>

            <text class="opacity-90 font-size-22" style="color: #fff;" v-if="item.price<=0">{{ i18n.marketPrice }}</text>
            <text class="opacity-90 font-size-22" style="color: #fff;" v-else>{{ Number(item.price).toFixed(4) }}</text>

            <text class="font-size-22 opacity-90" style="color: #fff;">{{ Number(item.amount) }}</text>
            <view class="font-size-22">
              <text class="d-block" style="color: #fff;">{{ item.dayStr}}</text>
              <text class="d-block" style="color: #fff;">{{ item.timeStr }}</text>
            </view>


          </view>
        </block>
        <default-page v-else></default-page>
      </view>


      <!--  当前持仓 -->
      <view class="mx-20" style="background: #ffffff" v-if="load_type == 2 ">
        <view class="d-grid py-20 font-size-22 opacity-50" style="grid-template-columns:.8fr 1fr 1.4fr 1.3fr .7fr;">
          <text class="d-block text-center" style="color: #fff;">{{ i18n.type }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.tradingPair }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.price }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.amount }}</text>
          <text class="d-block text-center" style="color: #fff;">{{ i18n.time }}</text>

        </view>
        <block v-if="coinTradeHistoryList.length">
          <view class="d-grid py-20 text-center align-items-center border-bottom"
                style="grid-template-columns:.8fr 1fr 1.4fr 1.3fr .7fr;" v-for="item in coinTradeHistoryList">

            <text class="d-block text-center font-size-24"
                  :class="item.direction == 'BUY' ? 'text-success' : 'text-error'"  v-if=" item.direction == 'BUY' ">{{ i18n.buy }}
            </text>
            <text class="d-block text-center font-size-24"
                  :class="item.direction == 'BUY' ? 'text-success' : 'text-error'"  v-else>{{ i18n.sell }}
            </text>



            <text class="font-size-22 opacity-90" style="color: #fff;">{{ item.coinSymbol }}/USDT
            </text>

            <text class="opacity-90 font-size-22" style="color: #fff;" v-if="item.price<=0">{{ i18n.marketPrice }}</text>
            <text class="opacity-90 font-size-22" style="color: #fff;" v-else>{{ Number(item.price).toFixed(4) }}</text>

            <text class="font-size-22 opacity-90" style="color: #fff;">{{ Number(item.amount) }}</text>
            <view class="font-size-22">
              <text class="d-block" style="color: #fff;">{{ item.dayStr}}</text>
              <text class="d-block" style="color: #fff;">{{ item.timeStr }}</text>
            </view>


          </view>
        </block>
        <default-page v-else></default-page>
      </view>

      <!-- 资产列表 -->
      <view class="mx-20" style="background: #ffffff;margin-top:20px;padding-bottom:90px;" v-if="load_type == 0 ">
        <view v-for="item in spotAssetsList">
          <view class="p-0 mb-0 text-white"
                style="display: flex;flex-direction: column;">

            <view style="margin: 5px;">
              <view style="display: flex;flex-direction: row;">
                <image src="http://h5.ymkuzhan.com/coin/icon-USDT.png"
                       style="width: 32px;height: 32px;margin-left: -2px;"
                       v-if="item.coinname =='USDT' "></image>
                <image :src="'http://h5.ymkuzhan.com/'+item.coin.logo"
                       style="width: 32px;height: 32px;margin-left: -2px;"
                       v-else></image>
                <view
                    style="color: #ffffff;line-height: 32px;height: 32px;margin-left: 8px;font-weight: 500;font-size: 15px">
                  {{ item.coinname }}
                </view>
              </view>

              <view style="display: flex;flex-direction: row;justify-content: space-between;margin-top: 10px;">

                <view style="color: #ffffff;font-weight: 500;font-size: 13px;color: #939393;">
                  {{fund.balancd}}
                </view>

                <view style="color: #ffffff;font-weight: 500;font-size: 13px;color: #939393;">
                  {{fund.freeze}}
                </view>

                <view style="color: #ffffff;font-weight: 500;font-size: 13px;color: #939393;">
                  待释放
                </view>
              </view>
              <view
                  style="display: flex;flex-direction: row;justify-content: space-between;border-bottom: 1px solid #121212;padding-bottom: 14px;padding-top:3px;">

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

    </view>

    <TabBarBig :current-page="2"  style="margin-bottom:0px;"  v-if="isios"/>
    <TabBarBig :current-page="2"  v-else/>


  </view>
</template>

<script>
//import * as echarts from "echarts";
import timeKline from "./timeKline.vue"
import Klinechart from "../../components/klinechart/klinechart.vue";

export default {
  data() {
    return {
      isios:false,
      originalBalance:0,//原始金额
      canBuyAmount: 0,//可买入
      showLimitMarketPopUp: false,
      showKlineChart: false,
      showMoreBottomMenu: false,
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
      symbolQuotation1: {now_price: 0, close: 0, change: 0},
      symbolQuotation: {now_price: 0, close: 0, change: 0},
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
      number: 0, //交易手数,
      buyType: 0, //0市价，1限价,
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
      coinTradeList: [],//当前委托
      coinTradeHistoryList:[],//历史委托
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


    let url = "http://h5.ymkuzhan.com/market/binance/history/kline?period=1D" + "&coin=" + "btcusdt";
    let data = [];
    uni.request({
      url: url,
      method: "GET",
      dataType: "json",  //指定服务器返回的数据类型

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


  },
  onShow() {
    this.isios =  this.isiOSFn();
    let token = uni.getStorageSync("token");
    if (token == null || token.length < 10) {
      uni.redirectTo({
        url: '/pages/common/login'
      })
    } else {

      this.getSpotWalletList();

      this.lang = this.$store.state.lang || 'en';
      if (this.lang === "vi") {
        this.btnStrA0 = this.i18n.buy;
        this.btnStrA1 = this.i18n.sell;
      } else {

        this.btnStrA0 = this.i18n.buy + "（" + this.currency_name + "）";
        this.btnStrA1 = this.i18n.sell + "（" + this.currency_name + "）";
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
          if (that.price == null || that.price == 0) {
            that.price = Number(close);
          }
          //
          let priceVal=that.symbolQuotation.now_price;
          that.canBuyAmount = Number(that.balance) / Number(priceVal);
          console.log("可买入==>" + that.canBuyAmount);



        }
      });

      //查看是否已添加自选
      this.checkOptional()

      this.getQuotation();
      this.getDepthFn();
      //this.subMarketDepth();

      let token = uni.getStorageSync("token");
      if (token && token.length > 10) {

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
    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>"+userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
    },
    limitPriceFn(){//点击限价选项
      this.number =0;
      this.buyType=1;
      this.showLimitMarketPopUp=false;
      this.balance=this.originalBalance/this.symbolQuotation.now_price;
    },
    buyFn() {
      this.$u.throttle(() => {
        this.buyDirection = 0;
        this.number = 0;
        this.getWalletDetail();
      }, 500);
    },
    sellFn() {
      this.$u.throttle(() => {
        this.buyDirection = 1;
        this.number = 0;
        this.getWalletDetail();
      }, 500)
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
      let change = 100 * (data.close - data.open) / data.open;

      change = Number(change).toFixed(2);
      this.symbolQuotation.now_price = data.close;
      //this.symbolQuotation1 = data;
      //this.symbolQuotation1.change = change;


    },
    reduceFn() {
      this.price = Number(this.price) - 0.01;
      this.price = Number(this.price).toFixed(2);
    },
    addFn() {
      this.price = Number(this.price) + 0.01;
      this.price = Number(this.price).toFixed(2);
    },
    closeTopKlineFn() {
      this.showKlineChart = false;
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
      let currency_nameStr = that.currency_name;
      currency_nameStr = currency_nameStr.toLowerCase();
      let pushUUID = uni.getStorageSync("pushUUID");
      if (pushUUID == null || pushUUID.length < 10) {
        pushUUID = this.uuid();

        uni.setStorageSync('pushUUID', pushUUID)
      }
      that.pushUUID = pushUUID;
      let userId = that.pushUUID;
      let url = 'ws://h5.ymkuzhan.com/market/websocket2/' + userId;
      console.log("URL==>" + url);

      let currencyNameStr = this.currency_name.toLowerCase();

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
          console.log('subMarketDepth-->>深度0217==收到服务器内容==>' + JSON.stringify(data));
          data = JSON.parse(data);

          let coin = data.coin;
          coin = coin.toLowerCase();
          //
          let cmd = data.cmd;

          console.log("cmd====>" + cmd + "  currency_nameStr=>" + currency_nameStr + "  coin=>" + coin)
          if (cmd === "depth" && currency_nameStr === coin) {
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
              that.symbolQuotation.now_price = close;
              if (that.price == null || that.price == 0) {
                that.price = close;
              }

              that.symbolQuotation.close = close;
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
      let lang = uni.getStorageSync("lang") || "en";
      this.$https.initDataToken({
        url: 'uc/asset/wallet?lang=' + lang + '&show0=&coinname='+this.currency_name,
        type: 'POST'
      }, (res, msg) => {
        let data = res.data;
        data = data.data;
        console.log("资产==》" + JSON.stringify(data));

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
      if (val==2){
        this.getCoinTradeHistoryList();
      }

    },
    getCoinTradeHistoryList() {

      this.$https.initDataToken({
        url: 'exchange/order/personal/history?symbol='+this.currency_name+'/USDT&pageNo=1&pageSize=6',
        type: 'GET'
      }, (res, msg) => {
        let data= res.data.content;
        console.log("当前委托==>"+JSON.stringify(data));

        this.coinTradeHistoryList = data || [];
        for (let po of this.coinTradeHistoryList){
          let time=po.time;

          const date = new Date(time);
          let year = date.getFullYear();
          if (year == "2024"){
            year="24";
          }

          const month = String(date.getMonth() + 1).padStart(2, '0');
          const day = String(date.getDate()).padStart(2, '0');
          const hours = String(date.getHours()).padStart(2, '0');
          const minutes = String(date.getMinutes()).padStart(2, '0');
          const seconds = String(date.getSeconds()).padStart(2, '0');
          po.dayStr=year+'-'+month+'-'+day;
          po.timeStr=hours+":"+minutes+":"+seconds;


        }

      })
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
      let currencyNameStr = this.currency_name.toLowerCase();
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
          coin = coin.toLowerCase();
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
              that.symbolQuotation.now_price = close;
              that.symbolQuotation.close = close;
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
        } catch (e) {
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

          that.originalQuotation = data.data;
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

    //获取USDT余额等
    getWalletDetail() {
      let that = this;
      let urlStr = 'uc/asset/getSpotWalletList';
      // if (that.buyDirection == 1) {
      //   urlStr = 'uc/asset/wallet/' + that.currency_name;
      // }
      that.$https.initDataToken({
        url: urlStr,
        type: 'GET'
      }, (res, msg) => {
        let data = res.data.data;

        that.balance = data.balance;
        that.originalBalance= data.balance;
        console.log("USDT余额==>" + that.balance);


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
      let val = e.detail.value;
      console.log("输入的条件==>" + val);
      if (!val) {
        this.quotation = this.originalQuotation;
      } else {
        this.quotation = this.originalQuotation.filter(el => {
          val = val.toLowerCase();
          let currency_name = el.currencyName.toLowerCase();
          console.log("遍历==>" + currency_name);
          //let legal_name = el.legal_name.toLowerCase();
          if (currency_name.indexOf(val) > -1) {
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
          submitPrice ="0.0";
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
          let symbolStr=this.currency_name+"/USDT";
          let urlStr='tx/spot/add?type='+this.buyType+'&symbol='+symbolStr+'&direction=0&amount='+amount+'&price='+submitPrice;
          this.$https.initDataToken({
            url: urlStr,
            type: 'POST'
          }, (res, msg) => {
            this.number = 0
            this.$utils.showToast(this.$t("common.success"))

            const iddd = this.buyDirection === 1 ? this.currency_id : 23
            this.getWalletDetail(iddd);
            this.getCoinTradeList();
          })
        } else {
          let symbolStr=this.currency_name+"/USDT";
          let urlStr='exchange/order/add?type='+this.buyType+'&symbol='+symbolStr+'&direction=1&amount='+amount+'&price='+submitPrice;
          this.$https.initDataToken({
            url: urlStr,
            type: 'POST'
          }, (res, msg) => {
            this.number = 0
            this.$utils.showToast(this.$t("common.success"))


            const iddd = this.buyDirection === 1 ? this.currency_id : 23
            this.getWalletDetail(iddd);
            this.getCoinTradeList();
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
    //获取当前委托
    getCoinTradeList() {

      this.$https.initDataToken({
        url: 'exchange/order/personal/current?symbol='+this.currency_name+'/USDT&pageNo=1&pageSize=6',
        type: 'GET'
      }, (res, msg) => {
        let data= res.data.content;
        console.log("当前委托==>"+JSON.stringify(data));

        this.coinTradeList = data || [];
        for (let po of this.coinTradeList){
            let time=po.time;

          const date = new Date(time);
          let year = date.getFullYear();
          if (year == "2024"){
            year="24";
          }

          const month = String(date.getMonth() + 1).padStart(2, '0');
          const day = String(date.getDate()).padStart(2, '0');
          const hours = String(date.getHours()).padStart(2, '0');
          const minutes = String(date.getMinutes()).padStart(2, '0');
          const seconds = String(date.getSeconds()).padStart(2, '0');
          po.dayStr=year+'-'+month+'-'+day;
          po.timeStr=hours+":"+minutes+":"+seconds;


        }

      })
    },
    setPercent(percent) {
      if (this.buyDirection == 0){
        this.number= this.originalBalance*percent/100;
        if (this.buyType === 1) {
          this.number= this.originalBalance*percent/100/this.symbolQuotation.now_price;
          this.number=Number(this.number).toFixed(6);
        }

      }else {
        const {buyDirection, symbolQuotation, bal, buyType, price} = this
        let balance = Number(this.originalBalance)
        if (this.buyDirection === 1) {
          balance = Number(this.originalBalance)
        }

        let number = 0
        if (buyDirection === 0) {
          if (buyType === 0) {
            number = balance * percent / 100 / symbolQuotation.now_price
          } else if (buyType === 1) {
            number = balance * percent / 100 / symbolQuotation.now_price
          }

        } else if (buyDirection === 1) {
          number = balance * percent / 100
        }
        this.number = Number(number.toFixed(4))
      }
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
      if (this.buyDirection == 0){
        return this.number+"USDT";
      }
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
page {
  background: #ffffff;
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
  text-align: center;
  padding: 14 rpx 0;
  background-size: 100% 100%;
  color: rgba(255, 255, 255, .9);
  border-radius: 8 rpx;
  height: 30px;
  line-height: 30px;

  &.btn1 {
    background-image: url('/static/image/icon/k-icon-1-none.png');
    color: #000000;

    &.active {
      background: #31bd50;
      border-radius: 5px;
      margin: 4px;
      color: #ffffff;
    }
  }

  &.btn2 {
    background-image: url('/static/image/icon/k-icon-2-none.png');
    color: #000000;

    &.active {
      background: #ca3f64;
      border-radius: 5px;
      margin: 4px;
      color: #ffffff;
    }
  }
}
.inActiveBtn {
  color: #ffffff;
  border-bottom: none;
  height: 30px;
  line-height: 30px;
  margin: 4px;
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
  color: #000000;
  font-weight: 700;
  border-bottom: 2px solid #000000;
}

.inActiveTab {
  color: #939393;
  border-bottom: none;
}

.activeTab1 {
  color: #2A64FB;
}

.inActiveTab1 {
  color: #000;
  border-bottom: none;
}

.inblock1 {
  margin: 4px;

  span.active1 {
    font-weight: 700;
    color: #000000;
    font-size: 16px;
    //border-bottom: 1px solid #2A64FB;
    padding-bottom: 6px;
    border-bottom-width: 2px;

    border-bottom: 2px solid #000000;
    padding-bottom: 11px;
    padding-top: 4px;
  }
}

.inblock1 {
  span.inactive1 {
    font-weight: 600;
    font-size: 16px;
    color: #999;
  }
}
</style>
