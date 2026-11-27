<template>
  <view style="background: #000000;padding-bottom: 200px;overflow-x: hidden;">
    <view class="status_bar"></view>
    <view class="mx-10 pt-10">
      <view class="d-flex-between-center">


      </view>

      <view class="d-flex-between-center mt-40 text-white ">

        <view class="d-flex align-items-center font-weight-bold" @click="showSelectCoin=true" style="text-align: left;">
          <image src="/static/sx2025.png" style="width:24px;height:24px;margin-left:10px;"></image>
          <text class="font-size-32" style="color: #ffffff;margin-left: 0px;text-align: left">
            {{ currency_name + '/' + legal_name }}
          </text>
          <!--          <text v-if="symbolQuotation1.change" class="tag"-->
          <!--                :class="symbolQuotation1.change > 0 ? 'tag-success' : 'tag-error'">{{ symbolQuotation1.change }}%-->
          <!--          </text>-->

        </view>
        <view class="d-flex align-items-center" style="width:80px;display: flex;">
          <view style="flex: 1;">
            <image src="/static/icon_to_all.png" style="width: 20px;height: 20px;"
                   @click="$utils.jump('/pages/transaction/seconds_order?match_id='+matchId+'&currency_id='+currency_id,'redirectTo')"></image>
          </view>


          <view style="flex: 1;">
            <image src="/static/icon_trade_more.png" @click="showMoreBottomMenu=true"
                   style="width: 20px;height: 20px;"></image>


          </view>


        </view>
      </view>
    </view>
    <!-- 所有行情列表 -->
    <u-popup v-model="showSelectCoin" mode="bottom" length="900" contentBackgroundColor="#000000"
             :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">
      <view class="px-30 market" style="background: #000000;margin-top:0px;padding-top: 10px;">
        <view class="search d-flex align-items-center py-20"
              style="background: #242424;height: 32px;border-radius: 12px;line-height: 32px;">
          <image src="/static/bib/icon_common_search.png"
                 style="width: 15px;height: 15px;margin-left: 10px;margin-top:2px;">
            <input type="text" class="input" :placeholder="$t('common.search')" confirm-type="search"
                   placeholder-style="font-size:13px;color:#939393;" style="background: transparent;color: #ffffff;"
                   @input="filterQuotation">
        </view>

        <div style="display: flex;width:80%;margin: 12px;"  v-if="false">

          <!--          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left:0px;"-->
          <!--               @click="changeBottomMenuTabFn(1)">-->
          <!--            <span :class="currentNavAll==1 ?'activeTab':'normalTab' ">{{ $t('market.tabA1') }}</span>-->
          <!--          </div>-->
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 0px;"
               @click="changeBottomMenuTabFn(2)">
            <span :class="currentNavAll==2 ?'activeTab':'normalTab' ">{{ $t('home.option') }}</span>
          </div>
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
               @click="changeBottomMenuTabFn(3)">
            <span :class="currentNavAll==3 ?'activeTab':'normalTab' ">{{ $t('market.tabA3') }}</span>
          </div>
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
               @click="changeBottomMenuTabFn(4)">
            <span :class="currentNavAll==4 ?'activeTab':'normalTab' ">{{ $t('market.tabA4') }}</span>
          </div>





        </div>

        <view class="d-grid py-20" style="grid-template-columns:1.1fr 1fr 1fr;">



          <view class="d-flex align-items-center font-size-22" v-for="(item,index) in quotationNav"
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

          <view class="market-item" v-for="item in quotation" v-if="currentNavAll==2"
                @click="jumpOptions(item.currencyName,'USDT',item.id)">
            <view class="left">
              <text class="d-block">
                <text class="font-size-28 font-weight-bold" style="color: #ffffff;">{{ item.currencyName }}</text>
                <text class="font-size-22 opacity-50">/USDT</text>
              </text>
              <text class="d-block font-size-22 opacity-50">24H:{{ Number(item.volume) | setPrecision(2) }}
              </text>
            </view>
            <view class="text-center">
              <text class="d-block font-size-30 font-weight-bold"  style="color: #000000;">
                {{ item.close | setPrecision(2) }}
              </text>
            </view>
            <view class="">
              <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}"
                    style="border-radius:4px;width: 60px;font-size: 12px;height: 20px;line-height: 20px;">
                {{ item.change + '%' }}
              </view>
            </view>
          </view>

          <!--

          <view class="market-item" v-for="item in forexList" v-if="currentNavAll==3"
                @click="jumpForex(item.code,32,item.id)">
            <view class="left">
              <text class="d-block">
                <text class="font-size-28 font-weight-bold" style="color: #000000;">{{ item.code }}</text>
                <text class="font-size-22 opacity-50"></text>
              </text>
              <text class="d-block font-size-22 opacity-50">24H:{{ Number(item.volume) | setPrecision(2) }}
              </text>
            </view>
            <view class="text-center">
              <text class="d-block font-size-30 font-weight-bold"  style="color: #000000;">
                {{ item.close | setPrecision(2) }}
              </text>
            </view>
            <view class="">
              <view class="right" :style="{backgroundColor:$utils.getColor(item.chg)}"
                    style="border-radius:4px;width: 60px;font-size: 12px;height: 20px;line-height: 20px;">
                {{ item.chg + '%' }}
              </view>
            </view>
          </view>

          <view class="market-item" v-for="item in stockList" v-if="currentNavAll==4"
                @click="jumpStock(item.code,32,item.id)">
            <view class="left">
              <text class="d-block">
                <text class="font-size-28 font-weight-bold" style="color: #ffffff;">{{ item.code }}</text>
                <text class="font-size-22 opacity-50"></text>
              </text>
              <text class="d-block font-size-22 opacity-50">{{item.title}}
              </text>
            </view>
            <view class="text-center">
              <text class="d-block font-size-30 font-weight-bold"  style="color: #000000;">
                {{ item.close | setPrecision(2) }}
              </text>
            </view>
            <view class="">
              <view class="right" :style="{backgroundColor:$utils.getColor(item.chg)}"
                    style="border-radius:4px;width: 60px;font-size: 12px;height: 20px;line-height: 20px;">
                {{ item.chg + '%' }}
              </view>
            </view>
          </view>
          -->


        </scroll-view>

      </view>
    </u-popup>

    <u-popup v-model="showMoreBottomMenu" mode="bottom" length="240" contentBackgroundColor="#000000"
             :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}" :border-radius="0">

      <view class="px-30 market" style="background: #121212;margin-top:0px;padding-top: 10px;">
        <view style="text-align: center;margin-top: -18px;">
          <image src="/static/icon_slide_handle.png"
                 style="width:30px;height:4px;margin-top: 0px;padding-top: 0px;"></image>
        </view>

        <view
            style="height: 360px;width: 100%;display: flex;margin-top: 20px;background: transparent;justify-content:center;text-align: center;">

          <view  v-if="false"
              style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">

            <svg width="19" height="24" viewBox="0 0 19 24" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path
                  d="M9.4987 20C13.871 20 17.4154 16.4183 17.4154 12C17.4154 7.5817 13.871 4 9.4987 4C5.12644 4 1.58203 7.5817 1.58203 12C1.58203 16.4183 5.12644 20 9.4987 20Z"
                  stroke="white" stroke-width="1.4" stroke-linejoin="round"/>
              <path
                  d="M9.5013 14C11.6874 14 13.4596 12.6568 13.4596 11C13.4596 9.34315 11.6874 8 9.5013 8C7.31519 8 5.54297 9.34315 5.54297 11C5.54297 12.6568 7.31519 14 9.5013 14Z"
                  stroke="white" stroke-width="1.4" stroke-linejoin="round"/>
              <path d="M9.5 8V4" stroke="white" stroke-width="1.4" stroke-linecap="round" stroke-linejoin="round"/>
              <path d="M12.668 9C12.668 9 13.707 7 15.4388 7" stroke="white" stroke-width="1.4" stroke-linecap="round"
                    stroke-linejoin="round"/>
              <path d="M6.33333 9C6.33333 9 5.54167 7 3.5625 7" stroke="white" stroke-width="1.4" stroke-linecap="round"
                    stroke-linejoin="round"/>
              <path d="M7.1263 13.5C7.1263 13.5 4.7513 14.5 4.35547 18" stroke="white" stroke-width="1.4"
                    stroke-linecap="round" stroke-linejoin="round"/>
              <path d="M11.875 13.5C11.875 13.5 14.4479 14.5 14.6458 18" stroke="white" stroke-width="1.4"
                    stroke-linecap="round" stroke-linejoin="round"/>
            </svg>

            <text style="text-align: center;color: #ffffff;width: 100%;">{{ $t("beginner_tutorial") }}</text>
          </view>


          <view
              style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;"
              @click="$utils.jump('/pages/fund/transfer2')">

            <image src="/static/4e/transfer2025.png"
                   style="width: 20px;height: 20px;text-align: center;align-items: center;"></image>

            <text style="text-align: center;color: #ffffff;width: 100%;margin-top: 3px;">{{ $t("fund.fundTransfer") }}
            </text>
          </view>

          <view
              style="flex: 1;margin-top: 0px;display: flex;flex-direction: column;text-align: center;align-items: center;">

            <image src="/static/icon_collect_yes.png"
                   style="width: 27px;height: 20px;text-align: center;align-items: center;" v-if="optionalId>0"
                   @click="delOptional"></image>
            <image src="/static/icon_collect_no.png" v-else @click="addOptional"
                   style="width: 20px;height: 20px;text-align: center;align-items: center;"></image>

            <text style="text-align: center;color: #ffffff;width: 100%;margin-top: 3px;">{{$t("add_favorities")}}</text>
          </view>


          <view
              style="flex: 1;margin-top:0px;display: flex;flex-direction: column;text-align: center;align-items: center;">

          </view>


        </view>


      </view>
    </u-popup>
    <!-- 一些数据 -->
    <view class="d-flex-between-center p-10" style="height: 152rpx;">
      <block v-if="symbolQuotation.close">
        <view class="">
          <text class="d-block font-size-40 font-weight-bold"
                :style="{color:$utils.getColor(symbolQuotation1.change)}">
            {{ Number(symbolQuotation1.close).toFixed(4) }}
          </text>
          <view class="d-flex align-items-baseline mt-10">
            <text class="font-size-22 opacity-50"  style="color: #ffffff;">
              {{ (symbolQuotation1.close * $store.state.fiat.rate).toFixed(2) }}{{ $store.state.fiat.currency_code }}
            </text>
            <text class="font-size-22 ml-12"
                  :style="{color:$utils.getColor(symbolQuotation1.change)}">{{ symbolQuotation1.change }}%
            </text>
          </view>
        </view>
        <view class="">
          <view class="d-flex">
            <text class="d-block opacity-60 font-size-22"  style="color: #ffffff;">{{ i18n.dayHigh }}</text>
            <text class="d-block font-size-22 ml-20" style="font-weight: 700;color: #ffffff;">{{
                symbolQuotation1.high
              }}
            </text>
          </view>
          <view class="d-flex mt-8">
            <text class="d-block opacity-60 font-size-22" style="color: #ffffff;">{{ i18n.dayLow }}</text>
            <text class="d-block font-size-22 ml-20" style="font-weight: 700;color: #ffffff;">{{
                symbolQuotation1.low
              }}
            </text>
          </view>
        </view>
      </block>
      <data-loading v-else></data-loading>
    </view>
    <!-- k线图 -->
    <optionsklinechart :currency_name="currency_name" :legal_name="legal_name" ref="child" style="margin: 0px;"
                       @getSocketData="getSocketData" @buyListFn="buyListFn" @sellListFn="sellListFn"
                       @buyListCountFn="buyListCountFn" @sellListCountFn="sellListCountFn"
                       :precision="symbolQuotation.precision_length">
    </optionsklinechart>

    <!-- 委托挂单 -->
    <!-- <u-gap height="20" bg-color="#333333"></u-gap> -->
    <div style="display: flex;width:100%;margin: 12px;padding-bottom: 8px;">

      <div style="font-size: 13px;font-family:'NotoSansSC-Bold';cursor: pointer;margin: 20px;margin-left: 10px;"
           @click="changeTab(0)">
        <span :class="currentTab==0 ?'activeTab':'normalTab' " style="white-space: nowrap;">{{ $t('nav[2]') }}</span>
      </div>

      <div
          style="font-size: 13px;font-family:'NotoSansSC-Bold';cursor: pointer;margin: 20px;width: auto;margin-left: 5px;"
          @click="changeTab(1)">
        <span :class="currentTab==1 ?'activeTab':'normalTab' "
              style="white-space: nowrap;">{{ $t('transaction.currentEntrust') }}</span>
      </div>

      <div
          style="font-size: 13px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;margin: 20px;width: auto;margin-left: 5px;"
          @click="changeTab(2)">
        <span :class="currentTab==2 ?'activeTab':'normalTab' "
              style="white-space: nowrap;">{{ $t('transaction.historyEntrust') }}</span>
      </div>
      <view style="flex: 1;">

      </view>

      <view
          style="justify-content: flex-end;align-items: flex-end;text-align: right;margin-right: 30px;margin-top: 17px;">
        <image src="/static/icon_to_all.png" style="width: 20px;height: 20px;"
               @click="$utils.jump('/pages/transaction/seconds_order?match_id='+matchId+'&currency_id='+currency_id,'redirectTo')"></image>
      </view>


    </div>


    <view class="p-30" v-if="currentTab==0">
      <view style="display: flex;">
        <view style="flex: 1;color: #939393;font-size:14px;justify-content: flex-start">
          {{ $t('current_price') }}
        </view>
        <view style="flex: 1;color: #f5f5f5;font-size:16px;justify-content: flex-end">
          <view style="text-align: right;color: #939393;font-size: 14px;">
            <!--            {{$t('market_fee')}}-->
          </view>
        </view>
      </view>
      <view style="display: flex;margin-top: 5px;">
        <view style="flex: 1;color: #1DAEFE;font-size:16px;justify-content: flex-start;font-weight:700;"  :style="{color:$utils.getColor(symbolQuotation1.change)}">
          {{ Number(symbolQuotation1.close).toFixed(4) }}
        </view>
        <view style="flex: 1;color: #1DAEFE;font-size:16px;justify-content: flex-end">
          <view style="text-align: right;">
            <!--            20%/00:00:37-->
          </view>
        </view>
      </view>


      <view class="d-flex-between-center py-40">
        <text style="font-weight: 700;color: #ffffff;">{{ $t('trading_crypto') }}</text>
        <!--        <text class="font-weight-bold">{{ currency_name + '/' + legal_name }}</text>-->
      </view>


      <view class="d-flex-between-center py-0" style="display: flex;margin-top: -20px;">
        <view :class="currentPayCoin==0 ?'tran_btn':'tran_btn_normal' " style="flex: 1;margin: 7px;"
              @click="currentPayCoin=0">
          <view
              style="font-weight: 700;font-size: 18px;margin-top: 6px;margin-bottom: 6px;margin-left: 12px;margin-right: 12px;">
            USDT
          </view>
        </view>
        <view style="flex: 1;margin: 7px;">
          <view
              style="font-weight: 700;font-size: 18px;margin-top: 6px;margin-bottom: 6px;margin-left: 12px;margin-right: 12px;">

          </view>
        </view>
        <view style="flex: 1;margin: 7px;">
          <view
              style="font-weight: 700;font-size: 18px;margin-top: 6px;margin-bottom: 6px;margin-left: 12px;margin-right: 12px;">

          </view>
        </view>
        <view style="flex: 1;margin: 7px;">
          <view
              style="font-weight: 700;font-size: 18px;margin-top: 6px;margin-bottom: 6px;margin-left: 12px;margin-right: 12px;">

          </view>
        </view>
      </view>

      <view class="d-flex-between-center py-10" style="display: flex;">
        <view :class="currentTime==0 ?'tran_btn':'tran_btn_normal' "
              style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(0,timeList[0].seconds)">

          <view
              style="font-weight: 700;font-size: 18px;margin-top: 3px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;">
            {{ timeList[0].seconds }}s
          </view>


          <view v-if="currentTime==0"
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #000000;">
            {{ Number(timeList[0].profitRatio).toFixed(0) }}%
          </view>
          <view v-else
                style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #eee;">
            {{ Number(timeList[0].profitRatio).toFixed(0) }}%
          </view>



        </view>
        <view :class="currentTime==1 ?'tran_btn':'tran_btn_normal' "
              style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(1,timeList[1].seconds)">

          <view
              style="font-weight: 700;font-size: 18px;margin-top: 3px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;">
            {{ timeList[1].seconds }}s
          </view>

          <view v-if="currentTime==1"
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #000000;">
            {{ Number(timeList[1].profitRatio).toFixed(0) }}%
          </view>
          <view v-else
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #eee;">
            {{ Number(timeList[1].profitRatio).toFixed(0) }}%
          </view>



        </view>
        <view :class="currentTime==2 ?'tran_btn':'tran_btn_normal' "
              style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(2,timeList[2].seconds)">

          <view
              style="font-weight: 700;font-size: 18px;margin-top: 3px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;">
            {{ timeList[2].seconds }}s
          </view>
          <view v-if="currentTime==2"
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #000000;">
            {{ Number(timeList[2].profitRatio).toFixed(0) }}%
          </view>
          <view v-else
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #eee;">
            {{ Number(timeList[2].profitRatio).toFixed(0) }}%
          </view>

        </view>
        <view :class="currentTime==3 ?'tran_btn':'tran_btn_normal' "
              style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(3,timeList[3].seconds)">

          <view
              style="font-weight: 700;font-size: 18px;margin-top: 3px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;">
            {{ timeList[3].seconds }}s
          </view>

          <view v-if="currentTime==3"
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #000000;">
            {{ Number(timeList[3].profitRatio).toFixed(0) }}%
          </view>
          <view v-else
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #eee;">
            {{ Number(timeList[3].profitRatio).toFixed(0) }}%
          </view>



        </view>
      </view>

      <view class="d-flex-between-center py-10" style="display: flex;">
        <view :class="currentTime==4 ?'tran_btn':'tran_btn_normal' "
              style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(4,timeList[4].seconds)">

          <view
              style="font-weight: 700;font-size: 18px;margin-top: 3px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;">
            {{ timeList[4].seconds }}s
          </view>
          <view v-if="currentTime==4"
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #000000;">
            {{ Number(timeList[4].profitRatio).toFixed(0) }}%
          </view>
          <view v-else
              style="font-weight: 700;font-size: 14px;margin-top: 0px;margin-bottom: 3px;margin-left: 12px;margin-right: 12px;color: #eee;">
            {{ Number(timeList[4].profitRatio).toFixed(0) }}%
          </view>

        </view>
        <view style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(1,timeList[1].seconds)">


        </view>
        <view style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(2,timeList[2].seconds)">


        </view>
        <view style="flex: 1;margin: 7px;display: flex;flex-direction: column;"
              @click="currentTimerFn(3,timeList[3].seconds)">


        </view>
      </view>


      <!--      <view class="d-flex-between-center border-bottom-white py-16">-->
      <!--        <text class="opacity-50">{{ i18n.direction }}</text>-->
      <!--        <text class="font-weight-bold" :class="buyDirection == 1 ? 'text-success' : 'text-error'">-->
      <!--          {{ buyDirection == 1 ? i18n.buyUp : i18n.buyDown }}-->
      <!--        </text>-->
      <!--      </view>-->
      <!--      <view class="d-flex-between-center border-bottom-white py-16">-->
      <!--        <text class="opacity-50">{{ i18n.currentPrice }}</text>-->
      <!--        <text class="font-weight-bold">{{ symbolQuotation1.close }}</text>-->
      <!--      </view>-->
      <!--      <view class="border-bottom-white py-16">-->
      <!--        <text class="opacity-50">{{ i18n.selectTime }}</text>-->

      <!--        <view class="d-flex-between-center mt-16" v-if="buyDirection == 1">-->

      <!--          <text v-for="item in timeList" class="tag w-20 text-center font-size-30 d-block"-->
      <!--                :class="currentTimer == item.seconds ? 'tag-success py-12' : 'tag-plain-success py-10'"-->

      <!--                @click="currentTimerFn(item.seconds)">{{ item.seconds }}s-->

      <!--            <span style="font-size: 16rpx">win{{ Number(item.profit_ratio).toFixed(0) }}%</span>-->

      <!--          </text>-->

      <!--        </view>-->


      <!--        <view class="d-flex-between-center mt-16" v-else-if="buyDirection == 2">-->
      <!--          <text v-for="item in timeList" class="tag w-20 text-center font-size-30 d-block"-->
      <!--                :class="currentTimer == item.seconds ? 'tag-error py-12' : 'tag-plain-error py-10'"-->
      <!--                @click="currentTimerFn(item.seconds)">{{ item.seconds }}s-->
      <!--            <span style="font-size: 16rpx">win{{ Number(item.profit_ratio).toFixed(0) }}%</span>-->


      <!--          </text>-->

      <!--        </view>-->
      <!--      </view>-->

      </br>

      <text class="py-16" style="width: 100px;color: #ffffff;">{{ $t("quantity") }}</text>

      <view class="tradeInputId py-10" style="margin-top: 8px;display: flex;border-radius: 8px;" >
        <input type="digit" inputmode="decimal" v-model="amountNum" class="trade-input mt-10 " :placeholder="amountTip"
               placeholder-style="color:#939393;"
               style="flex: 1;padding-left: 5px;color: #ffffff;">
      </view>
      <view style="display: flex;justify-content: space-between">
        <text class="d-block mt-18 font-size-24">
          <span style="color: #939393;"> {{ i18n.balance + ':'}}</span>
          <span style="margin-left: 5px;font-weight: 700;color: #ffffff;">{{ Number(microInsurance).toFixed(4) + 'USDT' }}</span>
        </text>

        <view style="text-align: right;justify-content: right;align-items: flex-end">
          <u-image src="/static/4e/transferv3.png" @click="$utils.jump('/pages/fund/transfer2')"
                   style="width: 20px;height: 20px;background: transparent;margin-right: 10px;margin-top: 10px;"/>

        </view>
      </view>


      <text class="d-block mt-12 font-size-24" style="color: #939393;">
        {{$t("actual_purchase")}}:<span style="color: #ffffff;margin-left: 5px;font-weight: 700;">{{amountNum==''?'0':amountNum}}&nbsp;USDT&nbsp;&nbsp;&nbsp;</span>
        <span style="color: #909090;margin-left: 5px;">{{$t("fee")}}</span>
        <span style="color: #ffffff;margin-left: 5px;font-weight: 700;">0.00&nbsp;USDT</span>
      </text>



    </view>

    <view class="p-30" v-if="currentTab==1">
      <view class="p-20 box-shadow border-radius-20 mb-20" style="background: #000000;"
            v-for="item in list">
        <view class="d-flex-between-center py-10 ">
          <text class="opacity-50" style="color: #fff;">{{ i18n.tradingPair }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ currency_name }}/USDT</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.direction }}</text>
          <text class="font-weight-bold"
                :class="item.type == 1 ? 'text-success' : 'text-error'">{{ item.type == 1 ? i18n.buyUp : i18n.buyDown }}
          </text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.buyPrice }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ Number(item.openPrice).toFixed(4) }}</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.number }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ Number(item.u) }}</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.orderTimes }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ Number(item.seconds) }}s</text>
        </view>
        <view class="d-flex-between-center py-10" v-if="currentNav == 1">
          <text class="opacity-50" style="color: #fff;">{{ i18n.sellTime }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ item.handledAt }}</text>
        </view>
        <view class="d-flex-between-center py-10" v-if="currentNav == 1">
          <text class="opacity-50" style="color: #fff;">{{ i18n.pl }}</text>

          <text class="font-weight-bold font-size-30" v-if="item.profitResult==1"
                :style="{color:$utils.getColor(item.factProfits)}">+{{ Number(item.factProfits) }}
          </text>

          <text class="font-weight-bold font-size-30" v-if="item.profitResult==-1"
                :style="{color:$utils.getColor(-item.factProfits)}">-{{ Number(item.factProfits) }}
          </text>
          <text class="font-weight-bold font-size-30" v-if="item.profitResult==11"  style="color: #939393;">0
          </text>

        </view>
      </view>
      <default-page :length="list.length" v-if="!list||list.length === 0"
                    :total="total"></default-page>
    </view>
    <view class="p-30" v-if="currentTab==2"  style="margin-top: -30px;">
      <view class="p-20 box-shadow border-radius-20 mb-20" style="background: #242424;"
            v-for="item in list">
        <view class="d-flex-between-center py-10 ">
          <text class="opacity-50" style="color: #fff;">{{ i18n.tradingPair }}</text>

          <text class="font-weight-bold" style="color: #fff;" v-if="item.orignalSymbol&&item.orignalSymbol.length>0">{{ item.orignalSymbol }}/USDT</text>
          <text class="font-weight-bold" style="color: #fff;" v-else>{{ item.coinId }}/USDT</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.direction }}</text>
          <text class="font-weight-bold"
                :class="item.type == 1 ? 'text-success' : 'text-error'">{{ item.type == 1 ? i18n.buyUp : i18n.buyDown }}
          </text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.buyPrice }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ Number(item.openPrice).toFixed(4) }}</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.number }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ Number(item.u) }}</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #fff;">{{ i18n.orderTimes }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ Number(item.seconds) }}s</text>
        </view>
        <view class="d-flex-between-center py-10" v-if="currentNav == 1">
          <text class="opacity-50" style="color: #fff;">{{ i18n.sellTime }}</text>
          <text class="font-weight-bold" style="color: #fff;">{{ item.completeAt }}</text>
        </view>
        <view class="d-flex-between-center py-10" v-if="currentNav == 1">
          <text class="opacity-50" style="color: #fff;">{{ i18n.pl }}</text>

          <text class="font-weight-bold font-size-40" v-if="item.profitResult==1"
                :style="{color:$utils.getColor(item.factProfits)}">+{{ Number(item.factProfits) }}
          </text>

          <text class="font-weight-bold" v-if="item.profitResult==-1"
                :style="{color:$utils.getColor(-item.factProfits)}">-{{ Number(item.factProfits) }}
          </text>
          <text class="font-weight-bold" v-if="item.profitResult==11"  style="color: #939393;">0
          </text>

        </view>
      </view>
      <default-page :length="list.length" v-if="list.length === 0"
                    :total="total"></default-page>
    </view>


    <!-- 秒合约 -->
    <block v-if="currentTab==0">
      <!-- 浮动的按钮工具 -->
      <view class="footer font-size-22" v-if="symbolQuotation1.close">

        <view class="btn btn1" @click="funA" :disabled="disabled"
              style="background: #01c698;margin: 20px;height: 40px;border-radius: 26px;">
          <!--          <text class="">{{ Number(symbolQuotation1.close).toFixed(4) }}</text>-->
          <text class="d-block" style="font-weight: 700;font-size: 18px;">{{ i18n.buyUp }}</text>
        </view>

        <view class="btn btn2" @click="funB" :disabled="disabled"
              style="background: #DE4a56;margin: 20px;height: 40px;border-radius: 26px;">
          <!--          <text class="">{{ Number(symbolQuotation1.close).toFixed(4) }}</text>-->
          <text class="d-block" style="font-weight: 700;font-size: 18px;">{{ i18n.buyDown }}</text>
        </view>

      </view>

      <!-- 弹出秒合约购买 -->
      <!--      <u-popup v-model="showBuyConfirm" mode="bottom" length="52%" contentBackgroundColor="rgba(255, 255, 255,1)"-->
      <!--               :border-radius="10">-->
      <!--        <view class="p-30">-->
      <!--          <view style="display: flex;">-->
      <!--            <text class="d-block font-size-30 font-weight-bold" style="flex: 1">{{ i18n.orderConfirm }}</text>-->
      <!--            <view>-->
      <!--              <view @click="showBuyConfirm = false">-->
      <!--                {{ $t("common.cancel") }}-->
      <!--              </view>-->
      <!--            </view>-->
      <!--          </view>-->


      <!--          <view class="d-flex-between-center border-bottom-white py-40">-->
      <!--            <text class="opacity-50">{{ i18n.tradingPair }}</text>-->
      <!--            <text class="font-weight-bold">{{ currency_name + '/' + legal_name }}</text>-->
      <!--          </view>-->
      <!--          <view class="d-flex-between-center border-bottom-white py-16">-->
      <!--            <text class="opacity-50">{{ i18n.direction }}</text>-->
      <!--            <text class="font-weight-bold" :class="buyDirection == 1 ? 'text-success' : 'text-error'">-->
      <!--              {{ buyDirection == 1 ? i18n.buyUp : i18n.buyDown }}-->
      <!--            </text>-->
      <!--          </view>-->
      <!--          <view class="d-flex-between-center border-bottom-white py-16">-->
      <!--            <text class="opacity-50">{{ i18n.currentPrice }}</text>-->
      <!--            <text class="font-weight-bold">{{ symbolQuotation1.close }}</text>-->
      <!--          </view>-->
      <!--          <view class="border-bottom-white py-16">-->
      <!--            <text class="opacity-50">{{ i18n.selectTime }}</text>-->

      <!--            <view class="d-flex-between-center mt-16" v-if="buyDirection == 1">-->

      <!--              <text v-for="item in timeList" class="tag w-20 text-center font-size-30 d-block"-->
      <!--                    :class="currentTimer == item.seconds ? 'tag-success py-12' : 'tag-plain-success py-10'"-->

      <!--                    @click="currentTimerFn(item.seconds)">{{ item.seconds }}s-->

      <!--                <span style="font-size: 16rpx">win{{ Number(item.profit_ratio).toFixed(0) }}%</span>-->

      <!--              </text>-->

      <!--            </view>-->


      <!--            <view class="d-flex-between-center mt-16" v-else-if="buyDirection == 2">-->
      <!--              <text v-for="item in timeList" class="tag w-20 text-center font-size-30 d-block"-->
      <!--                    :class="currentTimer == item.seconds ? 'tag-error py-12' : 'tag-plain-error py-10'"-->
      <!--                    @click="currentTimerFn(item.seconds)">{{ item.seconds }}s-->
      <!--                <span style="font-size: 16rpx">win{{ Number(item.profit_ratio).toFixed(0) }}%</span>-->


      <!--              </text>-->

      <!--            </view>-->
      <!--          </view>-->

      <!--          </br>-->

      <!--          <text class="opacity-50 py-16" style="width: 100px;">{{ i18n.number1 }}</text>-->

      <!--          <view class="py-16" style="border:1px solid #f1f1f1;margin-top: 5px;display: flex;">-->
      <!--            <input type="number" v-model="number" class="trade-input mt-10 " :placeholder="amountTip"-->
      <!--                   style="flex: 1;padding-left: 5px;">-->
      <!--          </view>-->

      <!--          <text class="d-block mt-8 font-size-24 opacity-75">-->
      <!--            {{ i18n.balance + ':' + Number(microInsurance).toFixed(4) + 'USDT' }}-->
      <!--          </text>-->

      <!--          <view class="d-flex-between-center mt-30">-->

      <!--            <button class="w-80 font-size-28 py-0" @click="submit" :disabled="disabled"-->
      <!--                    :class="buyDirection == 1 ? 'success-button' : 'error-button'">{{ $t("common.confirm") }}-->
      <!--            </button>-->
      <!--          </view>-->

      <!--        </view>-->
      <!--      </u-popup>-->

      <!-- 秒合约购买后的计时弹窗 -->
      <u-popup v-model="showCountDown" mode="bottom" length="49%" contentBackgroundColor="#000000"
               :mask-custom-style="{background: 'rgba(0, 0, 0, 0.6)'}"
               @close="showCountDown = false" :closeable="true" :closeOnClickOverlay="true"
               :border-radius="2" :mask-close-able="true">
        <view class="p-30" style="background: #000000;margin-top:0px;padding-top: 10px;">
          <view class="oisabbox" style="width: 300upx;margin: 0 auto;" v-if="countDownTime > 0">
            <!--            <u-circle-progress :percent="percent" :active-color="activeColor" bg-color="rgb(250, 250, 250)">-->
            <!--              <view class="u-progress-content">-->
            <!--                <text class='u-progress-info'>{{countDownTime}}</text>-->
            <!--&lt;!&ndash;                <view class="u-progress-dot">{{newprice}}</view>&ndash;&gt;-->
            <!--              </view>-->
            <!--            </u-circle-progress>-->
            <!-- <zby-countdown-timer :fontSize="44" ref="countDown" :second="secon"></zby-countdown-timer> -->
            <popup :second="countDownTime"></popup>
            <!--            <text class="oisab green">{{newPrice}}</text>-->
          </view>


          <!--          <view class="" v-if="actualPL==null">-->
          <!--            <text class="count-down bg-primary connect_btn">{{ countDownTime }}</text>-->
          <!--          </view>-->

          <view class="" v-else>
            <text class="actualPL bg-primary  connect_btn" :class="actualPL>0?'green':'red'">
              {{ actualPL > 0 ? '+' : '' }}{{ actualPL }}
            </text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16 mt-40">
            <text class="opacity-50" style="color: #000000;">{{ i18n.tradingPair }}</text>
            <text class="font-weight-bold" style="color: #000000;">{{ currency_name + '/' + legal_name }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50" style="color: #000000;">{{ i18n.direction }}</text>
            <text class="font-weight-bold" :class="buyInfo.type == 1 ? 'text-success' : 'text-error'">
              {{ buyInfo.type == 1 ? i18n.buyUp : i18n.buyDown }}
            </text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50" style="color: #000000;">{{ i18n.buyPrice }}</text>
            <text class="font-weight-bold" style="color: #000000;">{{ Number(buyInfo.openPrice).toFixed(4) }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16" v-if="showCurrentPrice == true">
            <text class="opacity-50" style="color: #000000;">{{ i18n.currentPrice }}</text>
            <text class="font-weight-bold" style="color: #000000;">{{ symbolQuotation1.close }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16">
            <text class="opacity-50" style="color: #000000;">{{ i18n.number }}</text>
            <text class="font-weight-bold" style="color: #000000;">{{ amountNum }}USDT</text>
          </view>

          <view class="d-flex-between-center border-bottom-white py-16 font-weight-bold" v-if="actualPL==null">
            <text class="opacity-50" style="color: #000000;">{{ i18n.expectedPL }}</text>
            <text :style="{color:$utils.getColor(expectedPL)}">{{ expectedPL }}</text>
          </view>
          <view class="d-flex-between-center border-bottom-white py-16 font-weight-bold" v-else>
            <text class="opacity-50" style="color: #000000;">{{ i18n.actualPL }}</text>
            <text :style="{color:$utils.getColor(actualPL)}">{{ actualPL }}</text>
          </view>

          <button class="mt-36 font-size-28 py-0 primary-button connect_btn" @click="continueTrade"
                  style="color: #000000;border-radius: 24px;">{{ i18n.continueTrade }}
          </button>
        </view>
      </u-popup>
      <!-- 如还有倒计时，则显示 -->
      <view class="fixed-count-down" v-if="countDownTime && !showCountDown"
            :style="{backgroundColor:$utils.getColor(expectedPL)}" @click="showCountDown=true">
        <text class="font-size-28">{{ countDownTime }}s</text>
        <text class="font-size-36">{{ expectedPL }}</text>
      </view>


      <u-popup v-model="showResult" mode="center" length="80%" contentBackgroundColor="transparent"
               :mask-custom-style="{background: 'rgba(0, 0, 0, 0.7)'}"
               @close="showResult = false" :closeable="true" :closeOnClickOverlay="true"
               :border-radius="2" :mask-close-able="true">
        <view class="p-30" style="background: #000000;margin-top:0px;padding-top: 10px;">

          <view
              style="display: flex;justify-content: center;align-items: center;flex-direction: column;margin-top: 10px;color: #fff;border-bottom: 1px solid #f1f1f1;padding-bottom: 15px;">
            {{currency_name}}/USDT
          </view>
          <view
              style="display: flex;justify-content: center;align-items: center;flex-direction: column;margin-top:20px;">
            <view class="">
              <text class="text-success" v-if="orderDetail.profitResult > 0"  style="font-weight: 700;">
                +{{orderDetail.factProfits}}USDT
              </text>
              <text class="text-error" v-else  style="font-weight: 700;">
                -{{orderDetail.factProfits}}USDT
              </text>
            </view>


            <view style="color: #999;" v-if="lang=='zh' ">
              到期结算已完成
            </view>
            <view style="color: #999;" v-else>
              Expiry settlement completed
            </view>
          </view>


          <view style="padding: 10px;background: #000000;border-radius: 6px;margin-top: 10px;">
            <view class="d-flex-between-center py-16 mt-10">
              <text class="opacity-50" style="color: #fff;">{{$t("transaction.direction")}}</text>
              <text class="font-weight-bold" style="color: #fff;"  v-if="orderDetail.type==1">
                  {{i18n.buyUp}}
              </text>
              <text class="font-weight-bold" style="color: #fff;"  v-if="orderDetail.type==1">
                {{i18n.buyDown}}
              </text>

            </view>
            <view class="d-flex-between-center py-16">
              <text class="opacity-50" style="color: #fff;">{{$t("transaction.number")}}</text>
              <text class="font-weight-bold" style="color: #fff;">
                {{orderDetail.u}}USDT
              </text>
            </view>

            <view class="d-flex-between-center py-16">
              <text class="opacity-50" style="color: #fff;">{{$t("common.close")}}</text>
              <text class="font-weight-bold" style="color: #fff;">
                {{orderDetail.endPrice}}USDT
              </text>
            </view>
          </view>

          <button class="mt-36 font-size-28 py-0 primary-button connect_btn"
                  @click="showResult = false"
                  style="color: #000000;border-radius: 24px;margin-left: 10px;margin-right: 10px;">{{
              i18n.continueTrade
            }}
          </button>

        </view>
      </u-popup>


    </block>

    <TabBar :current-page="3"  style="margin-bottom:0px;"  v-if="isios"/>
    <TabBar :current-page="3" v-else/>

  </view>
</template>
<script>
import popup from '@/components/popup.vue';
import Image from "../component/image/image.vue";

export default {
  components: {Image, popup},
  data() {
    return {
      lang: uni.getStorageSync("lang") || "en",
      isios:false,
      currentNavAll:2,
      stockList:[],
      originalStockList:[],

      forexList:[],
      originalForexList:[],



      orderDetail:{},
      orderID:0,//秒合约订单ID
      showResult: false,
      list: [],
      total: 0,
      currentTime: 0,
      currentPayCoin: 0,
      currentTab: 0,
      showMoreBottomMenu: false,
      disabled: false,
      oldPrice: 0,//下单那一刻价格
      tVal: 0,
      closeVal: 0,
      openVal: 0,

      currentVal: [],
      matchId: 32,
      timeList: [],
      amountTip: this.$t("amountTip"),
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
      amountNum: '', // 数量,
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
      currency_id
    } = options
    this.from = from || ''
    this.currency_name = currency_name || "BTC"
    this.legal_name = legal_name || "USDT"
    this.currency_id = currency_id || 32
    //this.getMarketDepthData()

    const _this = this
    uni.setNavigationBarTitle({
      title: _this.$t("home.market")
    });

    this.getLeverDeal(this.currency_id, 23);

    let url = "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotation?coin=" + this.currency_name.toLowerCase();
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
        that.symbolQuotation.close = close;
        that.symbolQuotation1.close = close;
        let currency_id = data.id;
        that.symbolQuotation.currency_id = currency_id;
        that.symbolQuotation.legal_id = 23;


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
    this.isios =  this.isiOSFn();
    //uni.showTabBar();
    //uni.hideTabBar()
    this.showNav = false
    setTimeout(() => {
      this.showNav = true
    }, 100)

    //获取秒合约的秒数
    this.getSecondsSeconds()

    this.getQuotation()
    //查看是否已添加自选
    this.checkOptional()


    //
    let token = uni.getStorageSync("token");

    //判断是否登录是否过期
    this.$https.initDataToken({
      url: 'uc/checkLogin',
      type: 'POST'
    }, (res, msg) => {
      console.log("判断是否登录是否过期===>" + JSON.stringify(res));
      let data = res.data;
      if (data == false || token === null || token.length < 10) {
        uni.redirectTo({
          url: '/pages/common/login'
        })
      }
    })

    this.checkOptional()

  },
  mounted() {

  },
  methods: {
    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>"+userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
    },
    jumpForex(currency_name, legal_name, currency_id) {
      console.log("股票代码==>"+currency_name);
      if (currency_name === this.currency_name  && currency_id === this.currency_id) this.showSelectCoin = false
      const url = "/pages/stock/forex_options?currency_name="+currency_name+"&legal_name=USDT&currency_id="+currency_id;
      uni.reLaunch({
        url
      })
    },

    jumpStock(currency_name, legal_name, currency_id) {
      console.log("股票代码==>"+currency_name);

      if (currency_name === this.currency_name  && currency_id === this.currency_id) this.showSelectCoin = false
      const url = "/pages/stock/stock_options?currency_name="+currency_name+"&legal_name=USDT&currency_id="+currency_id;
      uni.reLaunch({
        url
      })
    },
    changeBottomMenuTabFn(itemId) {

      this.currentNavAll = itemId;
      if (this.currentNavAll==4){
        this.stockListFn();
      }
      if (this.currentNavAll==3){
        this.forexListFn();
      }
      localStorage.setItem("currentNav",itemId);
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


          for (let i=0;i<data.length;i++){
            let po=data[i];
            let close=Number(po.close);
            let open=Number(po.open);
            po.chg=100*(close-open)/po.open;
            po.chg=Number(po.chg).toFixed(2);
            console.log("chg===>"+po.chg);
          }
          that.stockList=data;
          that.originalStockList=data;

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
            po.chg=100*(close-open)/po.open;
            po.chg=Number(po.chg).toFixed(2);
            console.log("chg===>"+po.chg);
          }
          that.forexList=data;
          that.originalForexList = data;

        }

      });

    },

    getSecondsListFn(inProgress) {
      this.list=[];
      this.$https.initDataToken({
        url: 'tx/v2/second_contract/optionOrderList?symbol='+this.currency_name+'&inProgress='+inProgress,
        type: 'POST',

      }, (res, msg) => {
        let data= res.data;
        data= data.data;
        console.log("秒合约订单==>"+JSON.stringify(data));


        for (let item of data){
          let coinId= item.coinId;
          let orignalSymbol= item.orignalSymbol;
          console.log(" orignalSymbol==>"+orignalSymbol);
          if (this.currency_name=="ETC"||this.currency_name=="BCH"||this.currency_name=="LTC"||this.currency_name=="SOL"||this.currency_name=="DASH"){
                console.log("---1----")
                if (orignalSymbol&&orignalSymbol.length>0){
                  console.log("---2----")
                }else{
                  console.log("---3----")
                   this.list.push(item);
                }
          }else{
            console.log("---4----")
            this.list.push(item);
          }


          let completeAt= item.completeAt;
          item.completeAt = this.$u.timeFormat(completeAt, 'yyyy-mm-dd hh:MM:ss');


        }


      })
    },
    changeTab(currentTab) {
      this.currentTab = currentTab;
      if (currentTab == 1) {
        this.status = 1;
        this.list = [];
        this.getSecondsListFn(1);
      }
      if (currentTab == 2) {
        this.status = 3;
        this.list = [];
        this.getSecondsListFn(-1);
      }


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



    funA() {
      //this.amountNum="";
      this.buyDirection = 1;
      //this.showBuyConfirm=true;
      this.getLeverDeal(this.currency_id, 23);
      this.submit();

    },
    funB() {
      //this.amountNum="";
      this.buyDirection = 2;
      //this.showBuyConfirm=true;
      this.getLeverDeal(this.currency_id, 23);
      this.submit();

    },
    currentTimerFn(pos, item) {
      this.currentTime = pos;
      localStorage.setItem("currentTimeBtn",pos);


      this.currentTimer = item;


      if (item === 30) {
        let po = this.timeList[0];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(0);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(0);
        this.amountTip = minAmount + "-" + maxAmount + "USDT";
      }
      if (item === 60) {
        let po = this.timeList[1];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(1);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(1);
        this.amountTip = minAmount + "-" + maxAmount + "USDT";
      }
      if (item === 120) {
        let po = this.timeList[2];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(2);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(2);
        this.amountTip = minAmount + "-" + maxAmount + "USDT";
      }
      if (item === 180) {
        let po = this.timeList[3];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(3);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(3);
        this.amountTip = minAmount + "-" + maxAmount + "USDT";
      }

    },
    //获取杠杆的一些信息和持仓列表
    getLeverDeal(currency_id, legal_id) {
      //getMicroDeal: (currency_id,legal_id) => vm.$u.post("/microtrade/micro_deal",{currency_id,legal_id}),
      //this.$u.api.market.getMicroDeal(currency_id, legal_id).then(res => {
      let data={currency_id:currency_id,legal_id:legal_id};
      this.$https.initDataToken({
        url: 'tx/second/wallet/getUSDTWallet',
        type: 'POST',
        data
      }, (res, msg) => {
        let data= res.data;
        data= data.data;
        console.log("秒合约余额====>"+JSON.stringify(data));
        let user_lever = data.balance || 0
        //this.user_lever = Number(user_lever).toFixed(4)
        this.microInsurance = Number(user_lever).toFixed(4);
        this.matchId=res.matchId;
      })
    },
    orderInfo(){
      this.$https.initDataToken({
        url: 'tx/v2/second_contract/getOrder?id='+this.orderID,
        type: 'GET'

      }, (res, msg) => {
        this.showResult=true;
        this.orderDetail= res.data;
        this.orderDetail= this.orderDetail.data;
        console.log("秒合约盈利结果==>"+JSON.stringify(this.orderDetail));
      })
    },

    //获取秒合约的秒数
    getSecondsSeconds() {
      let that = this;
      //getSecondsSeconds: () => vm.$u.get("/microtrade/seconds"),
      //that.$u.api.market.getSecondsSeconds().then(res => {
      this.$https.initDataToken({
        url: 'tx/v2/second_contract/seconds',
        type: 'GET'
      }, (res, msg) => {
        res=res.data;
        res=res.data;
        console.log("时间段====>"+JSON.stringify(res));

        that.timers = res.map(item => item.seconds)
        that.currentTimer = that.timers[0];

        that.timeList=res;
        let po=res[0];
        let minAmount=po.minAmount;
        minAmount=Number(minAmount).toFixed(0);
        let maxAmount=po.maxAmount;
        maxAmount=Number(maxAmount).toFixed(0);
        that.amountTip= minAmount+"-"+maxAmount+"USDT";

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


      let currencyNameStr = this.currency_name.toLowerCase();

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
          coin = coin.toLowerCase();
          //
          let cmd = data.cmd;

          if (cmd === "depth" && coin === currencyNameStr) {
            let msgTxt = data.msgTxt;

            msgTxt = JSON.parse(msgTxt);

            let bids = msgTxt.bids;
            if (bids) {

              //bids=JSON.parse(bids);

            }
            let asks = msgTxt.asks;
            if (asks) {
              //asks=JSON.parse(asks);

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

            let symbol = currencyNameStr;


            let close = k.c;
            let high = k.h;
            let vol = k.v;
            let low = k.l;
            let open = k.o;

            let symbolStr = currencyNameStr + "USDT";

            if (currencyNameStr == coin) {
              close = Number(close).toFixed(2);
              that.symbolQuotation1.now_price = close;
              that.symbolQuotation1.close = close;

              let chg = (close - open) / open;
              let chg100 = chg * 100;
              chg100 = parseFloat(chg100);
              //jo.change = chg100;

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
              that.tVal = Number(k.t);
              that.closeVal = Number(k.c);
              that.openVal = Number(k.o);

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
        url: "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotations",
        type: "GET",
        dataType: "json",
        success: function (response) {

          let quotationList = response.data.data;


          that.quotation = quotationList.map(item => {
            item.precision_length = 4;
            let change =0;
            if (item.open>0) {
              change = Number(100 * (item.close - item.open) / item.open);
            }
            change = change.toFixed(2);

            item.change = change;
            if (item.currencyName === "SHIB") {
              item.change = "0.52";
            }
            if (item.currencyName === "DOGE") {
              item.change = "-0.67";
            }
            if (item.currencyName === "TESLA") {
              item.change = "0.1";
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
      this.symbolQuotation1.change = change;

      let low = data.low;
      let high=data.high;
      this.symbolQuotation1.high = high;
      this.symbolQuotation1.low= low;


    },

    filterQuotation(e) {
      let val = e.detail.value;

      if (!val) {
        if (this.currentNavAll==2) {
          this.quotation = this.originalQuotation;
        }
        if (this.currentNavAll==3) {
          this.forexList = this.originalForexList;
        }
        if (this.currentNavAll==4) {
          this.stockList = this.originalStockList;
        }

      } else {

        if (this.currentNavAll==2) {
          this.quotation = this.quotation.filter(el => {
            val = val.toLowerCase()
            let currencyName = el.currencyName.toLowerCase()
            if (currencyName.indexOf(val) > -1) {
              return el
            }
          })
        }
        //
        if (this.currentNavAll==3) {
          this.forexList = this.forexList.filter(el => {
            val = val.toLowerCase()
            let currencyName = el.code.toLowerCase()
            if (currencyName.indexOf(val) > -1) {
              return el
            }
          })
        }

        if (this.currentNavAll==4) {
          this.stockList = this.stockList.filter(el => {
            val = val.toLowerCase()
            let currencyName = el.code.toLowerCase()
            if (currencyName.indexOf(val) > -1) {
              return el
            }
          })
        }



      }
    },
    // 跳转
    jumpOptions(currency_name, legal_name, currency_id) {
      if (currency_name === this.currency_name && currency_id === this.currency_id) this.showSelectCoin = false
      const url = `/pages/transaction/options?currency_name=${currency_name}&legal_name=USDT&currency_id=${currency_id}`
      uni.reLaunch({
        url
      })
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
        let data = {symbol: currency_name + '/USDT'};
        let symbol = currency_name + '/USDT';
        this.$https.initDataToken({
          url: 'tx/favor/add?symbol=' + symbol,
          type: 'POST',
          //data
        }, (res, msg) => {
          console.log("返回==>"+JSON.stringify(res));
          let data = res.data;
          data= data.data;
          this.optionalId = data.id;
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

    //提交购买
    async submit() {
      this.disabled = true;
      this.oldPrice = this.symbolQuotation1.close;
      this.actualPL = null;
      let amountTipStr = this.$t("amountTip");
      this.amountNum = Number(this.amountNum);
      if (this.amountNum == null || this.amountNum === "" || this.amountNum <= 0) {
        this.disabled = false;
        this.$utils.showToast(amountTipStr);
        return false;
      }

      if (this.currentTimer === 30) {
        this.disabled = false;
        let po = this.timeList[0];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(0);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(0);

        amountTipStr = amountTipStr + "[" + minAmount + "-" + maxAmount + "USDT]";
        if (this.amountNum < minAmount || this.amountNum > maxAmount) {
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      if (this.currentTimer === 60) {
        this.disabled = false;
        let po = this.timeList[1];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(1);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(1);
        amountTipStr = amountTipStr + "[" + minAmount + "-" + maxAmount + "USDT]";
        if (this.amountNum < minAmount || this.amountNum > maxAmount) {
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      if (this.currentTimer === 120) {
        this.disabled = false;
        let po = this.timeList[2];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(2);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(2);

        amountTipStr = amountTipStr + "[" + minAmount + "-" + maxAmount + "USDT]";
        if (this.amountNum < minAmount || this.amountNum > maxAmount) {
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      if (this.currentTimer === 180) {
        this.disabled = false;
        let po = this.timeList[3];
        let minAmount = po.minAmount;
        minAmount = Number(minAmount).toFixed(3);
        let maxAmount = po.maxAmount;
        maxAmount = Number(maxAmount).toFixed(3);

        amountTipStr = amountTipStr + "[" + minAmount + "-" + maxAmount + "USDT]";
        if (this.amountNum < minAmount || this.amountNum > maxAmount) {
          this.$utils.showToast(amountTipStr);
          return false;
        }
      }
      const ret = await this.$utils.showModal(this.$t("common.hint"), this.$t("confirm_place_order"))
      if (!ret) return;

      this.$u.throttle(() => {
        const {buyDirection, symbolQuotation, currentTimer, amountNum, i18n} = this
        // match_id,currency_id,type,seconds,amountNum
        const {id, legal_id} = symbolQuotation;
        if (!amountNum || !this.$u.test.amount(amountNum)) {
          this.disabled = false;
          this.$utils.showToast(i18n.plsIptCrtNumber)
          return false
        }
        let currencyName = this.currency_name;


        let data = {
          currencyName: currencyName,
          currency_id: symbolQuotation.currency_id,
          type: buyDirection,
          seconds: currentTimer,
          lang: uni.getStorageSync("lang") || "en",
          number: amountNum
        };
        let coinUnit= currencyName;
        coinUnit=coinUnit.toLowerCase();


        let lang=uni.getStorageSync("lang")||"en";
        this.$https.initDataToken({
          url: 'tx/v2/second_contract/submitV2?coinUnit='+coinUnit+'&category=0&currencyName='+currencyName+'&type='+buyDirection+'&seconds='+currentTimer+'&lang='+lang+'&amount='+amountNum+'&code='+currencyName,
          type: 'POST',
          data
        }, (res, msg) => {
          this.buyInfo = res.data;
          this.buyInfo = this.buyInfo.data;
          this.orderID= this.buyInfo.id;
          console.log("buyInfo==>"+JSON.stringify(this.buyInfo));
          this.openPrice=this.buyInfo.openPrice;
          //
          this.getLeverDeal(this.currency_id, 23);


          this.showBuyConfirm = false;

          this.showCountDown = true

          this.showCurrentPrice = false;

          this.countDownTime = Number(this.buyInfo.seconds);
          let allSeconds= Number(this.buyInfo.seconds);
          if (this.countDown) clearInterval(this.countDown);

          this.countDown = setInterval(() => {

            if (this.countDownTime >= 1) {
              this.countDownTime--;

              this.percent= (allSeconds- this.countDownTime)/allSeconds;
              this.percent=100*Number(this.percent)
              this.percent=Number(this.percent).toFixed(0);
            } else {

              console.log("获取结果==1023=》");

              this.countDownTime = 0;
              clearInterval(this.countDown)
              this.countDown = null
              // 獲取交易結果
              this.showCountDown = false;
              this.disabled = false;

              this.orderInfo();



              //this.$utils.showToast(this.$t("common.success"));



              //this.getLeverDeal(this.currency_id, 23);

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
      if (this.oldPrice > 0) {
        const open_price = buyInfo.openPrice ? Number(buyInfo.openPrice) : 0
        //如果countDownTime==0，就不用计算了
        //如果还没下单，也不用计算
        if (!countDownTime) return 0

        const newprice = Number(symbolQuotation1.close);//最新价

        const buyDirection = Number(buyInfo.type)

        // open_price == newprice ，盈亏为0
        if (this.oldPrice === newprice) return 0

        // 如果购买方向和当前涨跌情况相同,则计算结果为 (number * profit_ratio) / 100
        const amountNum = Number(this.amountNum);

        const profitRatio = Number(buyInfo.profitRatio);
        console.log("预测结果==> profit_ratio=>" + profitRatio + "  amountNum==>" + amountNum + " newprice=" + newprice + " oldPrice=" + this.oldPrice);
        if ((buyDirection === 1 && Number(newprice) > Number(this.oldPrice)) || (buyDirection === 2 && Number(this.oldPrice) > Number(newprice))) {
          return parseFloat(((amountNum * profitRatio) / 100).toFixed(4))
        } else {
          // 如果购买方向和当前涨跌情况相反,则计算结果为 - amountNum
          return parseFloat((amountNum * -1).toFixed(4))
        }
      } else {
        return 0;
      }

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
  background: #000000;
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
      color: #000000;

      .input-placeholder {
        color: #838383;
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

.footer {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 60px;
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
  border: 2 rpx solid #f1f1f1;
  border-radius: 10 rpx;
  display: block;
  padding: 14 rpx 20 rpx;
  font-weight: bold;
  color: #000000;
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
  font-size: 66 rpx;
  color: #000;
  font-weight: 700;
  border-radius: 50px;
}

.fixed-count-down {
  position: fixed;
  left: 30 rpx;
  width: 80px;
  height: 80px;
  border-radius: 60px;
  bottom: 30vh;
  z-index: 10;
  background-color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #000;
  font-weight: 700;
  flex-direction: column;
}

.activeTab {
  color: #ffffff;
  width: 20px;
  border-width: 12px;
  padding-bottom: 8px;
  border-bottom: 3px solid #000000;
  border-bottom-right-radius: 1 rpx;
  -webkit-border-bottom-right-radius: 1 rpx;

  border-bottom-left-radius: 1 rpx;
  -webkit-border-bottom-left-radius: 1 rpx;

  font-weight: 600;
}

.normalTab {
  width: auto;

  border-width: 12px;
  padding-bottom: 8px;
  color: #909090;
  font-weight: 600;
}

.tran_btn {
  background:#c5ff30;
  background-origin: border-box;
  background-clip: content-box, border-box;
  border-radius: 6px;
  text-align: center;
  color: #000000;



}

.tran_btn_normal {
  background: #242424;
  background-origin: border-box;
  background-clip: content-box, border-box;
  border-radius: 6px;
  text-align: center;
  color: #eee;


}

.connect_btn {
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #c5ff30), color-stop(55.21%, #c5ff30), to(#c5ff30));
  background: -webkit-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: -o-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: linear-gradient(90deg, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
}
.tradeInputId{
  background: #242424;
}
.tradeInputId:hover,.tradeInputId:focus{
  border: 1px solid #e1e1e1;
}
</style>

