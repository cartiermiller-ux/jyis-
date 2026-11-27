<template>
  <view class=""  style="overflow-x: hidden;background: #000000;">
    <u-navbar :title="$t('fund.record2')" showback="true"
    ></u-navbar>


    <div
        v-if="lang == 'zh' "
        style="display: flex;width:80%;margin: 10px;padding-bottom: 8px;justify-content: space-around;background: #000000;">
      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeTab(1)">
        <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('follow.currentPositions') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeTab(0)">
        <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ $t('transaction.currentEntrust') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeTab(4)">
        <span :class="currentTab==4 ?'activeTab':'normalTab' ">{{ $t('transaction.historyEntrust') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;background: #000000;"
           @click="changeTab(3)">
        <span :class="currentTab==3 ?'activeTab':'normalTab' ">{{ $t('transaction.coverAll') }}</span>
      </div>

    </div>

    <div  v-else
        style="display: flex;width:100%;margin: 10px;padding-bottom: 8px;justify-content: space-around;background: #000000;">
      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #ffffff;"
           @click="changeTab(1)">
        <span :class="currentTab==1 ?'activeTab':'normalTab' ">{{ $t('follow.currentPositions') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;background: #ffffff;"
           @click="changeTab(0)">
        <span :class="currentTab==0 ?'activeTab':'normalTab' ">{{ $t('transaction.currentEntrust') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;background: #ffffff;"
           @click="changeTab(4)">
        <span :class="currentTab==4 ?'activeTab':'normalTab' ">{{ $t('transaction.historyEntrust') }}</span>
      </div>
      <div style="flex: 1;font-size: 14px;color: #bbbbbb;font-family:'NotoSansSC-Bold';cursor: pointer;background: #ffffff;"
           @click="changeTab(3)">
        <span :class="currentTab==3 ?'activeTab':'normalTab' ">{{ $t('transaction.coverAll') }}</span>
      </div>

    </div>



		<view class="list" style="background: #000000">
      <view v-if="positionList.length >0 &&currentTab==1 " class="p-2 border-bottom text-black"
            style="margin-left: 10px;margin-right: 10px;"
            v-for="item in positionList">
        <view class="d-flex">
          <view class="d-flex align-items-center">
            <text class="tag py-0" :class="item.direction == 0 ? 'tag-success' : 'tag-error'">
              {{ item.direction == 0 ? i18n.buy : i18n.sell }}
            </text>
            <text class="ml-8" style="color: #fff;">{{ item.coinSymbol }}</text>
            <text class="ml-8" style="color: #fff;">x{{ item.principalAmount }}USDT</text>
            <text class="ml-8" style="color: #fff;">x{{ item.leverage + i18n.multiple }}</text>
          </view>
        </view>

        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.open }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.openPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.targetProfitPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.targetProfitPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #ffffff;text-align: right;">
              {{ i18n.updatePrice }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(symbolQuotation.now_price).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.stopLossPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
              {{ Number(item.stopLossPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.margin }}(USDT)</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ffffff;">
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
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ $t('invest.estimatedIncome') }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" :style="{color:$utils.getColor(item.profitAndLoss)}"
                  style="color: #fff;">{{ Number(item.profitAndLoss).toFixed(4) }}
            </text>
          </view>


        </view>


        <view class="d-flex align-items-center mt-20" style="flex-direction: row-reverse;"
              v-if="item.status == 3 ">
          <button class="error-button font-size-22 py-0 px-70 mx-0"
                  @click="cover(item.id)"
                  style="color: #000;background: #c5ff30;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.cover }}
          </button>
          <button class="warning-button font-size-22 py-0 px-70 mx-0" v-if="false"
                  @click="selfHold(item.id)"
                  style="color: #ffffff;background: #ffffff;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.transSelfHold }}
          </button>
          <button class="primary-button font-size-22 py-0 px-70 mr-0 mr-20" @click="editFunc(item)"
                  style="color: #ffffff;background: #000000;border: 1px solid #c5ff30;
                    border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.setProfitLossV2 }}
          </button>
        </view>


      </view>
      <default-page  v-if="positionList.length == 0 &&currentTab==1 " style="background: #ffffff;"></default-page>

      <view v-if="entrustList.length >0 &&currentTab==0 " class="p-2 border-bottom text-black"
            style="margin-left: 10px;margin-right: 10px;"
            v-for="item in entrustList">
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
          <view class="my-8" v-if="item.status == 1">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ $t('invest.estimatedIncome') }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" :style="{color:$utils.getColor(item.profits)}"
                  style="color: #fff;">{{ Number(item.profits).toFixed(4) }}
            </text>
          </view>
          <view class="my-8" v-if="item.status == 3">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.totalPandL }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" :style="{color:$utils.getColor(item.profits)}"
                  style="color: #fff;">{{ Number(item.profits).toFixed(4) }}
            </text>
          </view>

        </view>

        <view class="d-flex align-items-center mt-0" style="flex-direction: row-reverse;" v-if="item.status == 0 ">
          <button class="error-button font-size-22 py-0 px-70 mx-0"
                  @click="cancelEntrust(item.id)"
                  style="color: #ffffff;background: #3348f6;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;margin-top: -90px;">
            {{ $t("lever.cancel") }}
          </button>
          <button class="warning-button font-size-22 py-0 px-70 mx-0" v-if="false"
                  @click="selfHold(item.id)"
                  style="color: #000000;background: #f7f7f7;border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;">
            {{ i18n.transSelfHold }}
          </button>
          <button class="primary-button font-size-22 py-0 px-70 mr-0 mr-20" @click="editFunc(item)"
                  style="color: #3348f6;background: #ffffff;border: 1px solid #3348f6;
                    border-radius: 20px;opacity: 1;font-size: 16px;font-weight: 700;margin-top: -90px;">
            {{ i18n.setProfitLossV2 }}
          </button>
        </view>
      </view>
      <default-page v-if="entrustList.length == 0 &&currentTab== 0 "  style="background: #ffffff;"></default-page>


      <!-- 历史委托 -->
      <view v-if="historyEntrustList.length >0 &&currentTab==4 " class="p-2 border-bottom text-black"
            style="margin-left: 10px;margin-right: 10px;"
            v-for="item in historyEntrustList">
        <view class="d-flex">
          <view class="d-flex align-items-center">
            <text class="tag py-0" :class="item.direction == 0 ? 'tag-success' : 'tag-error'">
              {{ item.direction == 0 ? i18n.buy : i18n.sell }}
            </text>
            <text class="ml-8" style="color: #fff;">{{ item.coinSymbol }}</text>
            <text class="ml-8" style="color: #fff;">x{{ item.principalAmount }}USDT</text>
            <text class="ml-8" style="color: #fff;">x{{ item.leverage + i18n.multiple }}</text>
          </view>
        </view>

        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ $t("delegate_price") }}</text>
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
            <text class="ml-8" style="color: #fff;">{{ item.coinSymbol }}</text>
            <text class="ml-8" style="color: #fff;">x{{ item.principalAmount }}USDT</text>
            <text class="ml-8" style="color: #fff;">x{{ item.leverage + i18n.multiple }}</text>
          </view>
        </view>

        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ $t("delegate_price") }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(item.openPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.targetProfitPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(item.targetProfitPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;text-align: right;">
              {{ i18n.updatePrice }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(symbolQuotation.now_price).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.stopLossPrice }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(item.stopLossPrice).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.margin }}(USDT)</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(item.principalAmount).toFixed(4) }}
            </text>
          </view>
          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.overnightMoney }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(item.overnightMoney).toFixed(4) }}
            </text>
          </view>

        </view>
        <view class="d-grid-columns-3" style="justify-content: space-between;display: flex;">

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.handlingFee }}</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #fff;">
              {{ Number(item.openFee).toFixed(4) }}
            </text>
          </view>

          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;">{{ i18n.pl }}(USDT)</text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #25A750;" v-if="item.profitAndLoss>=0">
              +{{ Number(item.profitAndLoss).toFixed(4) }}
            </text>
            <text class="d-block font-size-30 font-weight-bold mt-8" style="color: #ca3f64;" v-else>
              {{ Number(item.profitAndLoss).toFixed(4) }}
            </text>
          </view>


          <view class="my-8">
            <text class="d-block font-size-22 opacity-50" style="color: #fff;text-align: right;">{{ i18n.openTime }}
            </text>
            <view class="d-block font-size-26 font-weight-bold mt-8  opacity-90">
              <text class="d-block" style="color: #fff;">{{ item.createD }}</text>
              <text class="d-block" style="color: #fff;text-align: right;">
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

		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
        lang:uni.getStorageSync("lang")||"en",
        currentTab:1,
        symbolQuotation: {now_price: 0, close: 0, change: 0},
        positionList: [],
        entrustList: [],
        closedList:[],
        historyEntrustList: [],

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
				status:1
			};
		},
		onLoad(options) {
			const {
        currency_name,
        contractCoinId,
				from
			} = options
			if(!currency_name || !contractCoinId){
				this.$utils.showToast(this.$t("common.paramsWrong"))
				setTimeout(()=>{
					uni.switchTab({
						url:'/pages/trade/trade'
					})
				},1200)
				return
			}
			this.currency_name = currency_name || 'BTC'
			this.contractCoinId = contractCoinId || 1
			this.from = from || 0

			this.startSocket()
		},
		onShow() {
			this.canGet = true
			this.page = 1
			this.list = []
			this.getPositionListFn();
      let coin= this.currency_name;
      coin= coin.toLowerCase();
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
      changeTab(val) {
        this.status=val;
        this.currentTab = val;
        this.list=[];
        if (val==1) {
          this.getPositionListFn();
        }
        if (val==0){
          this.getEntrustListFn();
        }
        if (val==4){
          this.getHistoryEntrustListFn();
        }
        if (val==3){
          this.getClosedList();
        }
      },

      backFn(){
        this.$utils.jump('/pages/contract')
      },

      getPositionListFn() {//当前持仓
        this.positionList = [];
        this.$https.initDataToken({
          url: 'tx/order/getPositionList?contractCoinId='+this.contractCoinId+'&pageNo=1&pageSize=100',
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

      getEntrustListFn() {
        this.entrustList = [];
        this.$https.initDataToken({
          url: 'tx/order/getCurrentEntrustList?contractCoinId='+this.contractCoinId+'&pageNo=1&pageSize=100',
          type: 'GET'
        }, (res, msg) => {
          let order = res.data
          order=order.data;
          this.entrustList = order;
          for (let item of this.entrustList){
            let completeAt= item.createTime;
            item.createD = this.$u.timeFormat(completeAt, 'yyyy-mm-dd');
            item.createT = this.$u.timeFormat(completeAt, 'hh:MM:ss');
          }
        })
      },

      getHistoryEntrustListFn() {
        this.historyEntrustList = [];
        this.$https.initDataToken({
          url: 'tx/order/history?contractCoinId='+this.contractCoinId+'&pageNo=1&pageSize=100',
          type: 'GET'
        }, (res, msg) => {
          let order = res.data
          order=order.data;
          this.historyEntrustList = order;
          for (let item of this.historyEntrustList){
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
          this.getEntrustListFn();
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
            that.getEntrustListFn();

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

}

.normalTab {
  width: 28px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #939393;
  font-weight: 600;
}
.tag-success {
  background: #25A750;
}

.tag-error {
  background: #ca3f64;
}
</style>

