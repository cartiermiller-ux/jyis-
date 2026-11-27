<template>
  <view class=""  style="overflow-x: hidden;background: #000000;">
    <view v-if="hasChange == true" style="margin-top:0px;display: flex;
          background: #000000;
          position: fixed;z-index: 9998;width: 100%;height: 50px;border-bottom: 0px solid #F7F7F7;opacity: 1;">

      <view style="position: fixed;top: 0;left: 0;background: #ffffff;width: 100%;height:40px;">
        <view class="d-flex-between-center" style="background: #ffffff;">
          <div style="display: flex;width:80%;margin: 10px;background: #ffffff;">
            <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
                 @click="changeTab(0)">
              <span :class="currentTab==0 ?'activeTab':'normalTab' "  v-if="lang === 'zh' "  style="width: 100px;">{{ $t('market.favorites') }}</span>
              <span :class="currentTab==0 ?'activeTab':'normalTab' "  style="width: 100px;" v-else>{{ $t('market.favorites') }}</span>
            </div>
            <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                 @click="changeTab(1)">
              <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('tabA1') }}</span>
            </div>
            <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
                 @click="changeTab(2)">
              <span :class="currentTab==2 ?'activeTab':'normalTab' ">{{ $t('tabA2') }}</span>
            </div>





          </div>
          <!--          <image src="/static/icon_search_white_26.png" style="width: 30px;height: 30px;margin: 10px;" @click="$utils.jump('/pages/market/search')"></image>-->
        </view>


      </view>

      <image src="/static/follow/close.png" mode="" @click="homeFn"
             style="width: 23px;height: 23px;position: fixed;top: 13px;right:20px;z-index: 9999;"></image>


    </view>

    <view v-else
          style="margin-top:0px;display: flex;background: #000000;
          position: fixed;z-index: 9998;width: 100%;height: 50px;">

      <view class="d-flex-between-center" style="background: #000000;">
        <div style="display: flex;width:100%;margin: 10px;background: #000000;">
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
               @click="changeTab(1)">
            <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('assets.futures') }}</span>
          </div>
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;margin-left: 30px;"
               @click="changeTab(2)">
            <span :class="currentTab==2 ?'activeTab':'normalTab' ">{{ $t('assets.derivatives') }}</span>
          </div>





        </div>

      </view>






      <image src="/static/hc/close.png" mode="" @click="homeFn"
             style="width: 23px;height: 23px;position: fixed;top: 13px;right:20px;z-index: 9999;"></image>


    </view>

    <view
        style="background:#c5ff30;background-size:100% 100%;background-repeat: no-repeat;border-radius: 10px;margin: 10px;margin-top: 60px;">

      <view class="d-block font-size-22 mt-8" style="color: #000;margin-left: 20px;display: flex;">
        <view style="color: #000;line-height: 20px;margin-top: 10px;">全部保证金余额</view>
      </view>
      <view style="margin-top:10px;margin-left: 20px;">
        <view class="d-flex align-items-baseline">
          <text class="font-size-40 mr-20 font-weight-bold" style="color: #000;">{{allMargin}}</text>
          <text class="font-size-22" style="color: #909090;margin-left: 7px;">USDT</text>
        </view>
      </view>
      <view style="margin-top:0px;margin-left: 20px;">
        <view class="d-flex align-items-baseline">
          <text class="font-size-30 mr-20 font-weight-bold" style="color: #000;">≈{{allMargin}}</text>
          <text class="font-size-22" style="color: #909090">USD</text>
        </view>
      </view>




      <view class="d-grid-columns-5 pt-38 mb-40 mx-0" style="height: 86px;display: flex;justify-content: space-around;">

        <view class="text-center" style="flex: 1;">
          <text class="d-block font-size-22 mt-12 text-black">
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;text-align: left;width: 100%;">{{allUsdt}}</span>
          </text>
          <text class="d-block font-size-22 mt-12 text-black">
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;" v-if="lang=='zh' ">{{$t("total_wallet_assets")}}(USDT)</span>
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;" v-else>{{$t("total_wallet_assets")}}</br>(USDT)</span>

          </text>
        </view>

        <view class="text-center" style="flex: 1;">
          <text class="d-block font-size-22 mt-12 text-black">
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;text-align: left;width: 100%;">0.00</span>
          </text>
          <text class="d-block font-size-22 mt-12 text-black">
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;">累计收益(USDT)</span>
          </text>
        </view>

        <view class="text-center" style="flex: 1;">
          <text class="d-block font-size-22 mt-12 text-black">
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;text-align: left;width: 100%;">0.00</span>
          </text>
          <text class="d-block font-size-22 mt-12 text-black">
            <span style="color: #000;font-weight: 700;font-size: 12px;opacity: 1;">净收益</span>
          </text>
        </view>
      </view>
    </view>


    <div style="display: flex;width:80%;margin: 10px;padding-bottom: 9px;justify-content: space-around;background: #000000;border-bottom: 1px solid #242424;">
      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeStatus(0)">
        <span :class="status==0 ?'activeTab':'normalTab' ">{{ $t('follow.doing') }}</span>
      </div>

      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeStatus(1)">
        <span :class="status==1 ?'activeTab':'normalTab' ">{{ $t('follow.done') }}</span>
      </div>



      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeStatus(2)">
        <span :class="status==2 ?'activeTab':'normalTab' ">{{ $t('follow.history_order') }}</span>
      </div>
      <view style="flex: 1;">

      </view>


    </div>
    <view class="list" style="background: #ffffff">
      <view v-if="positionList.length >0 &&status==0 " class="p-2 border-bottom text-black"
            style="margin-left: 10px;margin-right: 10px;"
            v-for="item in positionList">
        <view class="d-flex">
          <view class="d-flex align-items-center">
            <text class="tag py-0" :class="item.direction == 0 ? 'tag-success' : 'tag-error'">
              {{ item.direction == 0 ? i18n.buy : i18n.sell }}
            </text>
            <text class="ml-8" style="color: #000;">{{ item.coinSymbol }}</text>
            <text class="ml-8" style="color: #000;">x{{ item.principalAmount }}USDT</text>
            <text class="ml-8" style="color: #000;">x{{ item.leverage + i18n.multiple }}</text>
          </view>
        </view>

        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.open }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.openPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.targetProfitPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.targetProfitPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;text-align: right;">
              {{ i18n.updatePrice }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(symbolQuotation.now_price).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.stopLossPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.stopLossPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.margin }}(USDT)</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.principalAmount).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.overnightMoney }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.overnightMoney).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.handlingFee }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.openFee).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;text-align: right;">{{ i18n.openTime }}
            </text>
            <view class="d-block font-size-26 font-weight-bold mt-8  opacity-90">
              <text class="d-block" style="color: #000000;">{{ item.createD }}</text>
              <text class="d-block" style="color: #000000;text-align: right;">
                {{ item.createT }}
              </text>
            </view>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ $t('invest.estimatedIncome') }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" :style="{color:$utils.getColor(item.profitAndLoss)}"
                  style="color: #000;">{{ Number(item.profitAndLoss).toFixed(4) }}
            </text>
          </view>


        </view>


        <view class="d-flex align-items-center mt-20" style="flex-direction: row-reverse;"
              v-if="item.status == 3 ">
          <button class="error-button font-size-22 py-0 px-70 mx-0"
                  @click="cover(item.id)"
                  style="color: #fff;background: #3348f6;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.cover }}
          </button>
          <button class="warning-button font-size-22 py-0 px-70 mx-0" v-if="false"
                  @click="selfHold(item.id)"
                  style="color: #000000;background: #ffffff;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.transSelfHold }}
          </button>
          <button class="primary-button font-size-22 py-0 px-70 mr-0 mr-20" @click="editFunc(item)"
                  style="color: #3348f6;background: #ffffff;border: 1px solid #3348f6;
                    border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.setProfitLossV2 }}
          </button>
        </view>


      </view>
      <default-page  v-if="positionList.length == 0 &&currentTab==1 " style="background: #ffffff;"></default-page>

<!--      <view v-if="entrustList.length >0 &&currentTab==0 " class="p-2 border-bottom text-black"-->
<!--            style="margin-left: 10px;margin-right: 10px;"-->
<!--            v-for="item in entrustList">-->
<!--        <view class="d-flex">-->
<!--          <view class="d-flex align-items-center">-->
<!--            <text class="tag py-0" :class="item.direction == 0 ? 'tag-success' : 'tag-error'">-->
<!--              {{ item.direction == 0 ? i18n.buy : i18n.sell }}-->
<!--            </text>-->
<!--            <text class="ml-8" style="color: #000;">{{ item.coinSymbol }}</text>-->
<!--            <text class="ml-8" style="color: #000;">x{{ item.principalAmount }}USDT</text>-->
<!--            <text class="ml-8" style="color: #000;">x{{ item.leverage + i18n.multiple }}</text>-->
<!--          </view>-->
<!--        </view>-->

<!--        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">-->
<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ $t("delegate_price") }}</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">-->
<!--              {{ Number(item.openPrice).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->
<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.targetProfitPrice }}</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">-->
<!--              {{ Number(item.targetProfitPrice).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->
<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #000;text-align: right;">-->
<!--              {{ i18n.updatePrice }}-->
<!--            </text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">-->
<!--              {{ Number(symbolQuotation.now_price).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->

<!--        </view>-->
<!--        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">-->

<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.stopLossPrice }}</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">-->
<!--              {{ Number(item.stopLossPrice).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->
<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.margin }}(USDT)</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">-->
<!--              {{ Number(item.principalAmount).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->
<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.overnightMoney }}</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">-->
<!--              {{ Number(item.overnightMoney).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->

<!--        </view>-->
<!--        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">-->

<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.handlingFee }}</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">-->
<!--              {{ Number(item.openFee).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->
<!--          <view class="my-8">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #fff;text-align: right;">{{ i18n.openTime }}-->
<!--            </text>-->
<!--            <view class="d-block font-size-26 font-weight-bold mt-8  opacity-90">-->
<!--              <text class="d-block" style="color: #ffffff;">{{ item.createD }}</text>-->
<!--              <text class="d-block" style="color: #ffffff;text-align: right;">-->
<!--                {{ item.createT }}-->
<!--              </text>-->
<!--            </view>-->
<!--          </view>-->
<!--          <view class="my-8" v-if="item.status == 1">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ $t('invest.estimatedIncome') }}-->
<!--            </text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" :style="{color:$utils.getColor(item.profits)}"-->
<!--                  style="color: #fff;">{{ Number(item.profits).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->
<!--          <view class="my-8" v-if="item.status == 3">-->
<!--            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.totalPandL }}</text>-->
<!--            <text class="d-block font-size-30 font-weight-bold mt-8" :style="{color:$utils.getColor(item.profits)}"-->
<!--                  style="color: #fff;">{{ Number(item.profits).toFixed(4) }}-->
<!--            </text>-->
<!--          </view>-->

<!--        </view>-->

<!--        <view class="d-flex align-items-center mt-0" style="flex-direction: row-reverse;" v-if="item.status == 0 ">-->
<!--          <button class="error-button font-size-22 py-0 px-70 mx-0"-->
<!--                  @click="cancelEntrust(item.id)"-->
<!--                  style="color: #ffffff;background: #3348f6;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;margin-top: -90px;">-->
<!--            {{ $t("lever.cancel") }}-->
<!--          </button>-->
<!--          <button class="warning-button font-size-22 py-0 px-70 mx-0" v-if="false"-->
<!--                  @click="selfHold(item.id)"-->
<!--                  style="color: #000000;background: #f7f7f7;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">-->
<!--            {{ i18n.transSelfHold }}-->
<!--          </button>-->
<!--          <button class="primary-button font-size-22 py-0 px-70 mr-0 mr-20" @click="editFunc(item)"-->
<!--                  style="color: #3348f6;background: #ffffff;border: 1px solid #3348f6;-->
<!--                    border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;margin-top: -90px;">-->
<!--            {{ i18n.setProfitLossV2 }}-->
<!--          </button>-->
<!--        </view>-->
<!--      </view>-->
<!--      <default-page v-if="entrustList.length == 0 &&currentTab== 0 "  style="background: #ffffff;"></default-page>-->


      <!-- 历史委托 -->
      <view v-if="closedList.length >0 &&status>0 " class="p-2 border-bottom text-black"
            style="margin-left: 10px;margin-right: 10px;"
            v-for="item in closedList">
        <view class="d-flex">
          <view class="d-flex align-items-center">
            <text class="tag py-0" :class="item.direction == 0 ? 'tag-success' : 'tag-error'">
              {{ item.direction == 0 ? i18n.buy : i18n.sell }}
            </text>
            <text class="ml-8" style="color: #000;">{{ item.coinSymbol }}</text>
            <text class="ml-8" style="color: #000;">x{{ item.principalAmount }}USDT</text>
            <text class="ml-8" style="color: #000;">x{{ item.leverage + i18n.multiple }}</text>
          </view>
        </view>

        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ $t("delegate_price") }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.openPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.targetProfitPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.targetProfitPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;text-align: right;">
              {{ i18n.updatePrice }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(symbolQuotation.now_price).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.stopLossPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.stopLossPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.margin }}(USDT)</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.principalAmount).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.overnightMoney }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.overnightMoney).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.handlingFee }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.openFee).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;text-align: right;">{{ i18n.openTime }}
            </text>
            <view class="d-block font-size-26 font-weight-bold mt-8  opacity-90">
              <text class="d-block" style="color: #ffffff;">{{ item.createD }}</text>
              <text class="d-block" style="color: #ffffff;text-align: right;">
                {{ item.createT }}
              </text>
            </view>
          </view>


        </view>


      </view>
      <default-page v-if="historyEntrustList.length == 0 &&currentTab== 4 "  style="background: #ffffff;"></default-page>

      <!-- 已经平仓订单 -->
      <view v-if="closedList.length >0 &&currentTab==3 " class="p-2 border-bottom text-black"
            style="margin-left: 10px;margin-right: 10px;"
            v-for="item in closedList">
        <view class="d-flex">
          <view class="d-flex align-items-center">
            <text class="tag py-0" :class="item.direction == 0 ? 'tag-success' : 'tag-error'">
              {{ item.direction == 0 ? i18n.buy : i18n.sell }}
            </text>
            <text class="ml-8" style="color: #000;">{{ item.coinSymbol }}</text>
            <text class="ml-8" style="color: #000;">x{{ item.principalAmount }}USDT</text>
            <text class="ml-8" style="color: #000;">x{{ item.leverage + i18n.multiple }}</text>
          </view>
        </view>

        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ $t("delegate_price") }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.openPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.targetProfitPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.targetProfitPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;text-align: right;">
              {{ i18n.updatePrice }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(symbolQuotation.now_price).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.stopLossPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.stopLossPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #000;">{{ i18n.margin }}(USDT)</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #000000;">
              {{ Number(item.principalAmount).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.overnightMoney }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.overnightMoney).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.handlingFee }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.openFee).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;text-align: right;">{{ i18n.openTime }}
            </text>
            <view class="d-block font-size-26 font-weight-bold mt-8  opacity-90">
              <text class="d-block" style="color: #ffffff;">{{ item.createD }}</text>
              <text class="d-block" style="color: #ffffff;text-align: right;">
                {{ item.createT }}
              </text>
            </view>
          </view>


        </view>


      </view>
      <default-page v-if="closedList.length == 0 &&currentTab== 3 "  style="background: #ffffff;"></default-page>

      <!-- 设置止盈止损 -->
      <u-popup v-model="showEdit" border-radius="10" length="90%">
        <view class="p-30">
          <text class="d-block text-center font-size-32"  style="color: #000;">{{i18n.setProfitLoss}}</text>
          <view class="d-flex-between-center mt-20">
            <text style="color: #000;">{{i18n.targetProfitPrice}}</text>
            <view class="">
              <u-number-box v-model="profitPrice" :positive-integer="false" input-width="140" size="22"></u-number-box>
              <text class="d-block font-size-22 mt-8 opacity-50" style="color: #000;">{{i18n.expectedProfit + ':' + expectedProfit}}</text>
            </view>

          </view>
          <view class="d-flex-between-center mt-20">
            <text>{{i18n.stopLossPrice}}</text>
            <view class="">
              <u-number-box v-model="lossPrice" :positive-integer="false" input-width="140" size="22"></u-number-box>
              <text class="d-block font-size-22 mt-8 opacity-50"  style="color: #ffffff;">{{i18n.expectedLoss + ':' + expectedLoss}}</text>
            </view>
          </view>
          <view class="d-flex-between-center mt-30">
            <button class="secondary-button font-size-24 w-48 py-0" @click="showEdit = false"  style="color: #ffffff;">{{$t("common.cancel")}}</button>
            <button class="w-48 primary-button font-size-24 py-0" @click="confirm"   style="color: #ffffff;">{{$t("common.confirm")}}</button>
          </view>
        </view>
      </u-popup>

      <!-- 一键平仓 -->
      <u-action-sheet :list="coverNav" v-model="showCoverAll" @click="coverAllFunc"></u-action-sheet>

      <followTabbar :current-page="1"/>

    </view>
  </view>
</template>

<script>
import Image from "../component/image/image.vue";

export default {
  components: {Image},
  data() {
    return {
      lang: uni.getStorageSync("lang") || "en",
      allUsdt:0.00,
      hasChange:false,
      allMargin:0.00,//跟单保证金总量
      allMarginBalance:0.00,//保证金余额
      currentTab:1,
      symbolQuotation: {now_price: 0, close: 0, change: 0},
      positionList: [],
      entrustList: [],
      closedList:[],
      historyEntrustList: [],
      myTraderList:[],//我的跟单交易员
      currency_id:0,
      legal_id:0,
      page:1,
      canGet:true,
      list:[],
      info:{
        hazard_rate:0,
        profits_all:0
      },
      editId:0,
      showEdit:false,
      currentItem:{},
      profitPrice:0,//设置的止盈价
      expectedProfit:0,//预期止盈价
      lossPrice:0,//设置的止损价
      expectedLoss:0,//预期亏损,
      showCoverAll:false,
      from:1, //1需要navigateback，0，需要redirect
      current:0,
      status:0,//默认进行中
    };
  },
  onLoad(options) {
    const {
      currency_name,
      contractCoinId,
      from
    } = options
    this.currency_name = currency_name || 'BTC'
    this.contractCoinId = contractCoinId || 1
    this.from = from || 0


  },
  onShow() {

    this.myTraderListFn();
    this.getWalletList();
    this.canGet = true
    this.page = 1
    this.list = []
    this.getPositionListFn();
    let coin= this.currency_name;
    coin= coin.toLowerCase();
    //
    this.subMarket();

    let url = "http://h5.ymkuzhan.com/market/binance/redis/getLatestQuotation?coin=" + coin;
    let data = [];
    let that = this;
    uni.request({
      url: url,
      method: "GET",
      dataType: "json",
      success: function (response) {
        data = response.data;
        data = data.data;
        console.log("data==>>>>"+JSON.stringify(data));
        let close = data.close;
        that.symbolQuotation.now_price = close;
      }
    });


  },
  methods:{
    getSocketData(data) {
      //console.log("订单盈亏==>开始..")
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
          console.log("订单盈亏==>"+po.profitAndLoss)


        }


      }
    },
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
        that.socketOpen = true;
      });
      uni.onSocketError(function (res) {

      });
      uni.onSocketMessage(function (res) {
        try {
          let data = res.data;

          data = JSON.parse(data);

          let coin = data.coin;
          let cmd = data.cmd;



          if (cmd === "kline") {
            let msgTxt = data.msgTxt;
            msgTxt = JSON.parse(msgTxt);
            let k = msgTxt.k;

            let change = data.change;//0619修改
            let heighV2= data.heighV2;
            let lowV2= data.lowV2;

            //console.log('收到服务器内容kline==>' + JSON.stringify(msgTxt));
            let symbol = currencyNameStr;
            //console.log("当前币种===>"+currencyNameStr);

            let close = k.c;
            let high = k.h;
            let vol = k.v;
            let low = k.l;
            let open = k.o;
            //console.log('收到服务器内容close1111==>' + close+" symbol="+symbol+"  coin="+coin);
            /**
             let symbolStr = currencyNameStr;
             if (currencyNameStr==="lsh"){
             currencyNameStr="ltc";
             }

             if (currencyNameStr=="wwz"){
             currencyNameStr="bch";
             }
             if (currencyNameStr=="lzbf"){
             currencyNameStr="etc";
             }
             if (currencyNameStr=="xgfc"){
             currencyNameStr="dash";
             }
             if (currencyNameStr=="pmbm"){
             currencyNameStr="sol";
             }

             console.log("深度 coin==>"+coin+"   currencyNameStr=>"+currencyNameStr);
             **/

            if (currencyNameStr === coin) {
              close = Number(close).toFixed(2);
              that.symbolQuotation.now_price = close;
              //console.log("symbolStr==>" + currencyNameStr + " 最新价=>" + close);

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

              const data = {
                id: Number(k.t),
                timestamp: Number(k.t),
                open: Number(k.o),
                high: Number(k.h),
                low: Number(k.l),
                close: Number(k.c),
                volume: Number(k.v),

              }

              //const lastData = that.dataList[that.dataList - 1];
              //klinechart.vue:110 that.chartData.updateData=>{"id":1692568800000,"timestamp":1692568800000,"open":26176.85,"high":26225.19,"low":26176.85,"close":26211.83,"volume":405.30378,"change":"0.13"}
              //spot_kline.vue:259 change更新顶部数据0.13362952379680215
              data.change = change.toFixed(2);//0619修改
              //
              const dataV2 = {
                id: Number(k.t),
                timestamp: Number(k.t),
                open: Number(k.o),

                close: Number(k.c),
                volume: Number(k.v),

                high: Number(heighV2),
                low: Number(lowV2),
                change:change
              }




              that.$emit('getSocketData', dataV2);
              //that.chartData.updateData.close=data.close;
              that.getSocketData(dataV2)



            }




          }


        } catch (e) {
          console.log(e);
        }


      });

    },
    getWalletList() {
      let data={lang:uni.getStorageSync("lang")||"en"};
      let token=uni.getStorageSync("token");
      if (token&&token.length > 20) {
        this.$https.initDataToken({
          url: 'uc/v2/asset/bigData',
          type: 'GET',
          data
        }, (res, msg) => {
          let result = res.data;
          let data = result.data;
          console.log("资产==>" + JSON.stringify(data));

          let change_walletUSDT = data.spotBalance;
          let lever_walletUSDT = data.swapBalance;
          let optionsBalance = data.optionsBalance;
          let micro_walletUSDT = Number(optionsBalance).toFixed(2);
          let legal_walletUSDT = data.fundBalance;

          let financialBalance = data.financialBalance;


          let allUsdt = Number(change_walletUSDT) + Number(lever_walletUSDT) + Number(micro_walletUSDT) + Number(legal_walletUSDT) + Number(financialBalance);
          this.allUsdt = allUsdt;
        })
      }



    },
    myTraderListFn() {
      this.myTraderList = [];
      this.$https.initDataToken({
        url: 'uc/myTraderList',
        type: 'POST'
      }, (res, msg) => {
        let myTraderList = res.data
        myTraderList=myTraderList.data;
        console.log("跟单保证金==>"+JSON.stringify(myTraderList));
        this.myTraderList = myTraderList;
        let allMargin=0;
        if(myTraderList&&myTraderList.length>0) {
          for (let item of myTraderList) {
            let allInvestAmount = item.allInvestAmount;
            allMargin = allMargin + allInvestAmount;
          }
          this.allMargin= allMargin;
          console.log("跟单保证金==>"+allMargin);
        }

      })
    },
    homeFn() {
      console.log("返回首页....");
      uni.switchTab({
        url: '/pages/index/index'
      })
    },
    changeTab(val) {
      this.currentTab = val;
    },
    changeStatus(val) {
      this.status=val;

      this.list=[];
      if (val==1) {
        this.getHistoryEntrustListFn();
      }
      if (val==0){
        this.getPositionListFn();
      }
      if (val==2){
        this.getHistoryEntrustListFn();
      }
    },

    backFn(){
      this.$utils.jump('/pages/contract')
    },

    getPositionListFn() {//普通用户的跟单订单列表
      this.positionList = [];
      this.$https.initDataToken({
        url: 'tx/ctorder/getPositionList?traderOrderType=2&pageNo=1&pageSize=100',
        type: 'GET'
      }, (res, msg) => {
        let order = res.data
        order=order.data;
        this.positionList = order;
        for (let item of this.positionList){
          let completeAt= item.createTime;
          item.createD = this.$u.timeFormat(completeAt, 'yyyy-mm-dd');
          item.createT = this.$u.timeFormat(completeAt, 'hh:MM:ss');
        }
      })
    },


    getHistoryEntrustListFn() {
      this.historyEntrustList = [];
      this.$https.initDataToken({
        url: 'tx/ctorder/history?traderOrderType=2&pageNo=1&pageSize=100',
        type: 'GET'
      }, (res, msg) => {
        let order = res.data
        order=order.data;
        this.closedList = order;
        for (let item of this.closedList){
          let completeAt= item.createTime;
          item.createD = this.$u.timeFormat(completeAt, 'yyyy-mm-dd');
          item.createT = this.$u.timeFormat(completeAt, 'hh:MM:ss');
        }
      })
    },

    getClosedList() {
      this.closedList = [];
      this.$https.initDataToken({
        url: 'tx/order/getClosedList?contractCoinId='+this.contractCoinId+'&pageNo=1&pageSize=100',
        type: 'GET'
      }, (res, msg) => {
        let order = res.data
        order=order.data;
        this.closedList = order;
        for (let item of this.closedList){
          let completeAt= item.createTime;
          item.createD = this.$u.timeFormat(completeAt, 'yyyy-mm-dd');
          item.createT = this.$u.timeFormat(completeAt, 'hh:MM:ss');
        }
      })
    },



    changeNav(e){
      this.current = e
      console.log("e==>"+e);
      if (e==0){
        this.getPositionListFn();
      }
      if (e==1){

      }
    },
    async startSocket(){
      const _this = this
      let ret = await this.$u.api.setting.getUserInfo()
      ret = ret.message

      this.$store.state.socket.emit('login', ret.id);
      this.$store.state.socket.on('lever_trade', res => {
        this.info = {
          ...this.info,
          ...res
        }
      });
      this.$store.state.socket.on('lever_closed', res => {
        const ids = res.id || []
        ids.forEach(item => {
          const has = this.list.findIndex(el => el.id == item)
          if(has > -1) this.list.splice(has,1)
        })
      });
      this.$store.state.socket.on('daymarket', data => {
        if (this.currency_id == data.currency_id && this.legal_id == data.legal_id) {
          this.list.forEach(item=>{
            item.update_price = data.now_price
          })
        }
      });
    },
    //平仓
    cover(orderId){
      let that = this;
      that.$u.throttle(async () => {
        const {i18n} = that
        const ret = await that.$utils.showModal(that.$t("common.hint"), i18n.confirmCover)
        if (!ret) return
        let data = {orderId: orderId}
        this.$https.initDataToken({
          url: 'tx/uCloseOrder/close?orderId=' + orderId,
          type: 'POST',
          data
        }, (res, msg) => {
          console.log("平仓返回==>" + JSON.stringify(res));


          that.$utils.showToast("Success")
          that.load(0);

          that.tabACount = that.tabACount - 1;
          if (that.tabACount < 0) {
            that.tabACount = 0;
          }

          that.tabCCount = this.tabCCount + 1;
        })
      }, 1200)
    },
    //撤销委托
    cancelEntrust(orderId) {
      let that = this;
      that.$u.throttle(async () => {
        const {i18n} = that
        const ret = await that.$utils.showModal(that.$t("common.hint"), i18n.confirmCover)
        if (!ret) return
        let data = {orderId: orderId}
        this.$https.initDataToken({
          url: 'tx/order/cancelEntrust?orderId=' + orderId,
          type: 'POST',
          data
        }, (res, msg) => {
          console.log("平仓返回==>" + JSON.stringify(res));

          //查询余额


          that.$utils.showToast("Success")
          that.load(0);

          that.tabACount = that.tabACount - 1;
          if (that.tabACount < 0) {
            that.tabACount = 0;
          }

          that.tabCCount = this.tabCCount + 1;
        })
      }, 1200)
    },

    //转自持
    selfHold(id){
      this.$u.throttle(async ()=>{
        const {i18n} = this
        const ret = await this.$utils.showModal(this.$t("common.hint"),i18n.confirmSelfHold)
        if(!ret) return
        let data={transaction_id:id};
        this.$https.initDataToken({
          url: 'follow/selfHolding',
          type: 'POST',
          data
        }, (res, msg) => {

          const has = this.list.findIndex(item => item.id === id)
          let item = this.list[has]
          item.order_type = 1
          this.list.splice(has,1,item)

          this.$utils.showToast(res)
        })
      },1200)
    },
    //设置止盈止损
    editFunc(item){
      this.currentItem = item
      this.editId = item.id
      //设置止盈和预期盈利
      this.profitPrice = item.target_profit_price > 0 ? Number(item.target_profit_price)  : Number(item.update_price);

      //设置止损和预期亏损
      this.lossPrice = item.stop_loss_price > 0 ? Number(item.stop_loss_price)  : Number(item.update_price);

      this.showEdit = true
    },
    //提交修改止盈止损
    confirm(){
      const {currentItem,profitPrice,lossPrice} = this
      //this.$u.api.market.setStop(currentItem.id,profitPrice,lossPrice).then(res=>{
      let data={id:currentItem.id,
        target_profit_price:profitPrice,
        stop_loss_price:lossPrice
      };
      this.$https.initDataToken({
        url: 'lever/setstop',
        type: 'POST',
        data
      }, (res, msg) => {
        this.$utils.showToast(res)
        const has = this.list.findIndex(item => item.id === currentItem.id)
        let item = this.list[has]
        item.target_profit_price = profitPrice
        item.stop_loss_price = lossPrice
        this.list.splice(has,1,item)
        this.showEdit = false
      })
    },
    //全部平仓
    coverAllFunc(type){
      this.$u.throttle(async ()=>{
        const {i18n} = this
        let str = this.$t("common.confirm") + i18n.coverAll + '?'
        if(type == 1){
          str = this.$t("common.confirm") + i18n.onlyCoverMany + '?'
        }else if(type == 2){
          str = this.$t("common.confirm") + i18n.onlyCoverEmpty + '?'
        }
        const ret = await this.$utils.showModal(this.$t("common.hint"),str)
        if(!ret) return

        let data={type:type};
        this.$https.initDataToken({
          url: 'lever/batch_close',
          type: 'POST',
          data
        }, (res, msg) => {
          this.$utils.showToast(res)
          this.list = []
          this.canGet = true
          this.page = 1
          this.getLeverDealByPage()
        })
      },1200)
    },
    backTo(){
      if(this.from == 1){
        uni.navigateBack({
          delta:1
        })
      }else{
        uni.switchTab({
          url:'/pages/transaction/index'
        })
      }
    }
  },
  computed:{
    i18n(){
      return this.$t("transaction")
    },
    coverNav(){
      return [{
        text:this.$t("transaction.coverAll")
      },{
        text:this.$t("transaction.onlyCoverMany")
      },{
        text:this.$t("transaction.onlyCoverEmpty")
      }]
    },
    nav(){
      return [{
        name:this.$t("transaction.position")
      },{
        name:this.$t("transaction.cover")
      }]
    }
  },
  onReachBottom() {
    this.getLeverDealByPage()
  },
  watch:{
    profitPrice(){
      let expectedProfit = 0
      const {currentItem,profitPrice} = this
      if(item.type == 1){
        if(profitPrice > item.price){
          expectedProfit = (profitPrice - item.price) * item.share;
        }else{
          expectedProfit = '0.00';
        }

      }else{
        if(item.price > profitPrice){
          expectedProfit = (item.price -profitPrice) * item.share;
        }else{
          expectedProfit ='0.00';
        }

      }
      this.profitPrice = profitPrice.toFixed(4)
    },
    lossPrice(){
      let expectedLoss = 0
      const {currentItem,lossPrice} = this

      if(currentItem.type == 1){
        if(currentItem.price > lossPrice){
          expectedLoss = (currentItem.price -lossPrice) * currentItem.share;
        }else{
          expectedLoss = '0.00';
        }

      }else{
        if(lossPrice > currentItem.price){
          expectedLoss = (lossPrice - currentItem.price) * currentItem.share;
        }else{
          expectedLoss = '0.00';
        }
      }
      this.expectedLoss = expectedLoss.toFixed(4)
    }
  },
  onHide(){

  },
  onUnload() {

  }
}
</script>

<style lang="scss">
page {
  background: #000000;
}
.activeTab {
  color: #ffffff;
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  font-weight: 600;

  border-bottom: 2px solid #ffffff;

}

.normalTab {
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #8B909C;
  //font-weight: 600;
}
.tag-success {
  background: #25A750;
}

.tag-error {
  background: #ca3f64;
}
</style>

