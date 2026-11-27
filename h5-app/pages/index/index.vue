<template>
  <view class="home" style="background: #000000;overflow-x: hidden;">
    <view v-if="showDownloadBar" class="download-bar">
      <image src="/static/hc/logo.jpg"
             style="width: 20px;height: 20px;
             border-radius: 10px;"></image>
      <text style="color: #000000;">{{$t("homeD")}}</text>
      <button @click="downloadApp" style="width: 100px;">{{$t("home.download")}}</button>
      <view class="close-btn" @click="closeBar">×</view>
    </view>

    <view v-if="hasChange == true" style="margin-top:0px;display: flex;
          background: #ffffff;
          position: fixed;z-index: 9998;width: 100%;height: 50px;border-bottom: 0px solid #F7F7F7;opacity: 1;">

      <image src="/static/logo/logo.png"
             style="width: 40px;height: 40px;position: fixed;left: 13px;top: 5px;z-index: 9999;border-radius: 20px;"></image>


      <view
          style="background: #f1f1f1;width: 180px;height:30px;border-radius: 14px;position: fixed;left: 60px;top: 10px;display: flex;"
          @click="$utils.jump('/pages/index/home_search')">
        <image src="/static/bib/icon_common_search.png"
               style="width: 15px;height: 15px;margin-left: 10px;margin-top: 7.5px;">
        </image>

        <view style="color: #aaaaaa;height: 18px;margin-top: 6px;margin-left: 4px;line-height: 18px;">EURUSD</view>

      </view>


      <image src="/static/hc/cs.png" class="text-white"
             @click="contactUsFn"
             style="width:25px;height: 25px;position: fixed;top: 13px;right: 110px;z-index: 9999;">


        <image src="/static/e4/msg.svg" class="text-white"
               @click="$utils.jump('/pages/common/msg')"
               style="width: 23px;height: 23px;position: fixed;top: 15px;right: 60px;z-index: 9999;">


          <image src="/static/e4/lang.png" mode="" @click="homeFn"
                 style="width: 23px;height: 23px;position: fixed;top: 13px;right:20px;z-index: 9999;"></image>


    </view>

    <view v-else
          style="margin-top:0px;display: flex;background: #000000;
          position: fixed;z-index: 9998;width: 100%;height: 50px;">


      <image src="/static/hc/logo.jpg" @click="$utils.jump('/pages/setting/i')"
             style="width: 30px;height: 30px;position: fixed;left: 10px;top: 10px;z-index: 9999;border-radius: 20px;">

      </image>


      <view
          style="background: #242424;width:180px;height:30px;border-radius: 14px;position: fixed;left: 60px;top: 10px;display: flex;"

          @click="$utils.jump('/pages/index/home_search')">
        <image src="/static/bib/icon_common_search.png"
               style="width: 15px;height: 15px;margin-left: 10px;margin-top: 7.5px;">
        </image>
        <view style="color: #aaaaaa;height: 18px;margin-top: 6px;margin-left: 4px;">BTC</view>

      </view>


      <image src="/static/hc/cs.png" class="text-white"
             @click="contactUsFn"
             style="width:25px;height: 25px;position: fixed;top: 13px;right: 110px;z-index: 9999;">


        <image src="/static/hc/msg.png" class="text-white"

               @click="$utils.jump('/pages/common/msg')"
               style="width: 25px;height: 25px;position: fixed;top: 15px;right: 60px;z-index: 9999;">


          <image src="/static/hc/lang.png" mode="" @click="homeFn"
                 style="width: 20px;height: 20px;position: fixed;top: 16px;right:20px;z-index: 9999;"></image>


    </view>


    <view class="position-relative" style="z-index: 1;margin: 0;padding: 0;margin-top:50px">
      <view v-if="allUsdt > 0" style="margin: 20px;">
        <view style="display: flex;">
          <view style="color: #ffffff;">{{$t("est_total_value")}}</view>
          <view style="color: #ffffff;">
            <image :src="eyeImg" @click="showEstFn"
                   style="width: 16px;height:16px;margin-top: 4px;margin-left: 5px;"></image>
          </view>
        </view>
        <view style="display: flex;">
          <view style="color: #ffffff;font-size: 24px;font-weight: 700;" v-if="showEst">{{Number(allUsdt).toFixed(2)}}</view>
          <view style="color: #ffffff;font-size: 24px;font-weight: 700;margin-top: 8px;" v-else>******</view>
          <view style="color: #ffffff;margin-top: 8px;margin-left: 5px;">
            USDT
          </view>
        </view>
      </view>

      <view style="margin: 20px;display: flex;flex-direction: column;" v-else>
        <view style="display: flex;">
          <view style="color: #ffffff;font-size: 29rpx">{{$t("new_User_Benefits")}}</view>
          <view style="margin-left: 5px;margin-top: 3px;">
            <svg data-v-724e9a14="" xmlns="http://www.w3.org/2000/svg" width="12" height="10" viewBox="0 0 12 10"
                 fill="none">
              <rect x="0.285706" y="3.17212" width="10.7143" height="1.07143" rx="0.535714" fill="#ffffff"></rect>
              <rect y="3.63641" width="4.28571" height="1.07143" rx="0.535714" transform="rotate(-45 0 3.63641)"
                    fill="#ffffff"></rect>
              <rect x="11.2142" y="6.36359" width="4.28571" height="1.07143" rx="0.535714"
                    transform="rotate(135 11.2142 6.36359)" fill="#ffffff"></rect>
              <rect x="0.285706" y="5.82788" width="10.7143" height="1.07143" rx="0.535714" fill="#ffffff"></rect>
            </svg>
          </view>
        </view>

        <view style="display: flex;justify-content: space-between;">
          <view style="display: flex;flex-direction: column">

            <view style="display: flex;margin-top: 15px;">
              <view style="color: #ffffff;font-size: 34rpx">{{$t("first_deposit")}}</view>
            </view>

            <view style="display: flex;">
              <view style="margin-top: 5px;">
                <svg data-v-724e9a14="" width="16" height="16" viewBox="0 0 16 16" fill="none"
                     xmlns="http://www.w3.org/2000/svg">
                  <rect x="0.65" y="3.77744" width="14.6332" height="8.56658" fill="white" stroke="black"
                        stroke-width="0.3"></rect>
                  <path
                      d="M15.3164 12.2C15.3164 12.5283 15.1395 12.859 14.7801 13.1776C14.4209 13.4961 13.8926 13.7898 13.2268 14.0394C11.8964 14.5383 10.0484 14.85 7.99979 14.85C5.95118 14.85 4.10318 14.5383 2.77279 14.0394C2.10703 13.7898 1.57869 13.4961 1.21948 13.1776C0.86009 12.859 0.683203 12.5283 0.683203 12.2C0.683203 11.8717 0.86009 11.541 1.21948 11.2224C1.57869 10.9039 2.10703 10.6102 2.77279 10.3606C4.10318 9.86167 5.95118 9.55002 7.99979 9.55002C10.0484 9.55002 11.8964 9.86167 13.2268 10.3606C13.8926 10.6102 14.4209 10.9039 14.7801 11.2224C15.1395 11.541 15.3164 11.8717 15.3164 12.2Z"
                      fill="white" stroke="black" stroke-width="0.3"></path>
                  <path
                      d="M15.3164 9.39989C15.3164 9.72818 15.1395 10.0589 14.7801 10.3775C14.4209 10.696 13.8926 10.9897 13.2268 11.2393C11.8964 11.7382 10.0484 12.0499 7.99979 12.0499C5.95118 12.0499 4.10318 11.7382 2.77279 11.2393C2.10703 10.9897 1.57869 10.696 1.21948 10.3775C0.86009 10.0589 0.683203 9.72818 0.683203 9.39989C0.683203 9.07159 0.86009 8.74088 1.21948 8.42225C1.57869 8.10377 2.10703 7.81011 2.77279 7.56046C4.10318 7.06156 5.95118 6.74991 7.99979 6.74991C10.0484 6.74991 11.8964 7.06156 13.2268 7.56046C13.8926 7.81011 14.4209 8.10377 14.7801 8.42225C15.1395 8.74088 15.3164 9.07159 15.3164 9.39989Z"
                      fill="#3348F6" stroke="black" stroke-width="0.3"></path>
                  <path
                      d="M15.3164 6.59978C15.3164 6.92807 15.1395 7.25878 14.7801 7.57741C14.4209 7.89589 13.8926 8.18955 13.2268 8.43921C11.8964 8.9381 10.0484 9.24975 7.99979 9.24975C5.95118 9.24975 4.10318 8.9381 2.77279 8.43921C2.10703 8.18955 1.57869 7.89589 1.21948 7.57741C0.86009 7.25878 0.683203 6.92807 0.683203 6.59978C0.683203 6.27148 0.86009 5.94077 1.21948 5.62214C1.57869 5.30366 2.10703 5.01 2.77279 4.76035C4.10318 4.26145 5.95118 3.9498 7.99979 3.9498C10.0484 3.9498 11.8964 4.26145 13.2268 4.76035C13.8926 5.01 14.4209 5.30366 14.7801 5.62214C15.1395 5.94077 15.3164 6.27148 15.3164 6.59978Z"
                      fill="white" stroke="black" stroke-width="0.3"></path>
                  <path
                      d="M15.3164 3.79997C15.3164 4.12826 15.1395 4.45898 14.7801 4.77761C14.4209 5.09608 13.8926 5.38974 13.2268 5.6394C11.8964 6.1383 10.0484 6.44994 7.99979 6.44994C5.95118 6.44994 4.10318 6.1383 2.77279 5.6394C2.10703 5.38974 1.57869 5.09608 1.21948 4.77761C0.86009 4.45898 0.683203 4.12826 0.683203 3.79997C0.683203 3.47168 0.86009 3.14097 1.21948 2.82234C1.57869 2.50386 2.10703 2.2102 2.77279 1.96054C4.10318 1.46164 5.95118 1.15 7.99979 1.15C10.0484 1.15 11.8964 1.46164 13.2268 1.96054C13.8926 2.2102 14.4209 2.50386 14.7801 2.82234C15.1395 3.14097 15.3164 3.47168 15.3164 3.79997Z"
                      fill="white" stroke="black" stroke-width="0.3"></path>
                </svg>
              </view>
              <view style="margin-left: 5px;margin-top: 3px;color: #ffffff;font-size: 13px;">
                {{$t("award_points")}}
              </view>
            </view>

          </view>

          <view style="display: flex;justify-content: center;align-items: center;text-align: center;">
            <view style="color: #000000;width: 70px;height: 30px;padding: 0;border-radius: 16px;vertical-align: top;
            background: #c5ff30;font-size: 15px;text-align: center;line-height: 30px;font-weight: 550;" v-if="lang=='zh' "
                  @click="$utils.jump('/pages/fund/select?url=receive')">{{$t("to_complete")}}
            </view>
            <view style="color: #000000;width: 96px;height: 30px;padding: 0;border-radius: 16px;vertical-align: top;
            background: #c5ff30;font-size: 15px;text-align: center;line-height: 30px;font-weight: 550;" v-else
                  @click="$utils.jump('/pages/fund/select?url=receive')">{{$t("to_complete")}}
            </view>
          </view>

        </view>
      </view>

      <!-- 轮播图 -->
      <view class="mt-2" style="margin: 20px;display: flex;">
        <view style="flex: 1;">
          <swiper :indicator-dots="true" :autoplay="true" :interval="4000" style="height: 400rpx;margin-top:0px;">
            <swiper-item v-for="item in swiperList">
              <image :src="item.img" style="width: 100%;height: 400rpx;border-radius: 8px;" mode="aspectFill"></image>
            </swiper-item>
          </swiper>
        </view>
        <view style="width: 20px;height: 100%;">

        </view>
        <view  @click="$utils.jump('/pages/financial/index')"
            style="flex: 1;border: 1px solid #242424;display: flex;flex-direction: column;justify-content: space-between;">
          <view>
            <view style="color: #ffffff;font-size: 12px;margin-left: 5px;margin-top: 5px;">
              {{$t("popular_events")}}
            </view>
            <view style="color: #ffffff;font-size: 15px;margin-left: 5px;margin-top: 15px;">
              {{$t("bountyTournament")}}
            </view>
            <view style="display: flex;margin-top: 5px;margin-left: 5px;">
              <view>
                <svg data-v-cb04e564="" width="17" height="16" viewBox="0 0 17 16" fill="none"
                     xmlns="http://www.w3.org/2000/svg">
                  <circle cx="8.5" cy="8" r="7.35" fill="white" stroke="black" stroke-width="0.3"></circle>
                  <circle cx="8.5" cy="8" r="6.35" fill="white" stroke="black" stroke-width="0.3"></circle>
                  <rect x="8" y="3.5" width="1" height="5" rx="0.5" fill="black"></rect>
                  <rect x="12.7974" y="11" width="1" height="5" rx="0.5" transform="rotate(127.009 12.7974 11)"
                        fill="black"></rect>
                  <circle cx="8.5" cy="8" r="1.35" fill="#465AFF" stroke="black" stroke-width="0.3"></circle>
                </svg>
              </view>
              <view style="color: #ffffff;">
                01.29-12.29
              </view>
            </view>
          </view>
          <view style="display: flex;justify-content: space-between;">
            <view>
              <view style="margin-left: 5px;margin-top: 29px;">
                <svg data-v-cb04e564="" width="19" height="19" viewBox="0 0 19 19" fill="none"
                     xmlns="http://www.w3.org/2000/svg">
                  <g clip-path="url(#clip0_4207_61001)">
                    <path d="M15 5.75L18.0952 9.73378C18.1711 9.83141 18.1029 9.97373 17.9793 9.97579L1.5 10.25"
                          stroke="#5C5F69" stroke-width="1.5" stroke-linecap="round"></path>
                  </g>
                  <defs>
                    <clipPath id="clip0_4207_61001">
                      <rect width="18.2501" height="18.2501" fill="white"
                            transform="translate(0.5 19) rotate(-90)"></rect>
                    </clipPath>
                  </defs>
                </svg>
              </view>

            </view>
            <view>
              <image src="/static/e4/finacial.png" style="width: 78px;height: 53px;"></image>
            </view>
          </view>
        </view>


      </view>


      <view style="display: flex;width: 100%;height: 70px;flex-direction: row;margin-top: 20px;">

        <view style="width: 100%;flex: 1;display: flex;flex-direction: column;"
              @click="$utils.jump('/pages/fund/select?url=receive')">
          <view style="width: 100%;display: flex;justify-content: center;align-items: center;text-align: center;">
            <image src="/static/svg/assets/recharge.svg"
                   class="d-block mx-auto"
                   style="width: 70rpx;height: 70rpx;margin-top: 0px;background: #242424;padding: 10px;border-radius:35rpx;"
                   mode=""></image>
          </view>
          <text class="d-block font-size-22 mt-16"
                style="font-family:'googlesmall';color: #ffffff;display: flex;justify-content: center;align-items: center;text-align: center;">
            {{$t("home.recharge")}}
          </text>


        </view>

        <view  @click="$utils.jump('/pages/fund/withdraw')"
            style="width: 100%;flex: 1;display: flex;flex-direction: column;">
          <view style="width: 100%;display: flex;justify-content: center;align-items: center;text-align: center;">
            <image src="/static/svg/assets/withdraw.svg"
                   class="d-block mx-auto"
                   style="width: 70rpx;height: 70rpx;margin-top: 0px;background: #242424;padding: 10px;border-radius:35rpx;"
                   mode=""></image>
          </view>
          <text class="d-block font-size-22 mt-16"
                style="font-family:'googlesmall';color: #ffffff;display: flex;justify-content: center;align-items: center;text-align: center;">
            {{$t("home.withdraw")}}
          </text>


        </view>

        <view style="width: 100%;flex: 1;display: flex;flex-direction: column;"  @click="$utils.jump('/pages/follow/square')">
          <view style="width: 100%;display: flex;justify-content: center;align-items: center;text-align: center;">
            <image src="/static/hc/copy_order.png"
                   class="d-block mx-auto"
                   style="width: 70rpx;height: 70rpx;margin-top: 0px;background: #242424;padding: 10px;border-radius:35rpx;"
                   mode=""></image>
          </view>
          <text class="d-block font-size-22 mt-16"
                style="font-family:'googlesmall';color: #ffffff;display: flex;justify-content: center;align-items: center;text-align: center;">
            {{$t("stock.copy_trading")}}
          </text>


        </view>

        <view style="width: 100%;flex: 1;display: flex;flex-direction: column;"
              @click="$utils.jump('/pages/c2c/c2c_home')">
          <view style="width: 100%;display: flex;justify-content: center;align-items: center;text-align: center;">
            <image src="/static/hc/c2c.png"
                   class="d-block mx-auto"
                   style="width: 70rpx;height: 70rpx;margin-top: 0px;background: #242424;padding: 10px;border-radius:35rpx;"
                   mode=""></image>
          </view>
          <text class="d-block font-size-22 mt-16"
                style="font-family:'googlesmall';color: #ffffff;display: flex;justify-content: center;align-items: center;text-align: center;">
            {{ $t("c2c.c2c") }}
          </text>


        </view>

      </view>


    </view>


    <view class="mt-0 px-14" style="background: #000000;border-top: 0px solid #f1f1f1;">

      <view class="mt-0 high-quality-project">
        <swiper style="height: 250rpx;" :acceleration="true" :display-multiple-items="3" :indicator-dots="false"
                @change="gupiaoSwiperChange" indicator-color="rgba(255, 255, 255, 0.6)"
                indicator-active-color="rgba(7, 193, 96, 0.7)" :autoplay="false" :circular="false">
          <swiper-item v-for="(item,index) in forexList" class="swiper-item8"
                       style="display: flex;justify-content: center">


            <navigator
                class="high-quality-project-item text-center overflow-hidden w-100 pt-40 swiper-item8"
                style="box-sizing: border-box;" open-type="reLaunch"
                :url="`/pages/usdforex?from=market&currency_name=${item.code}&legal_name=USD&currency_id=${item.id}`">
              <view style="background: #242424;margin:0px;margin-right: 10px;border-radius: 10px;margin-left: 8px;">
                <view class="text-left pl-10 text-white" style="margin-top: -30rpx;">
                  <view style="display: flex;">
                    <text class="font-size-26 d-block "
                          style="flex: 1;height: 20px;line-height: 20px;color: #ffffff;font-weight: 700;margin-top: 4px;margin-left: 4px;">
                      {{ item.code }}
                    </text>

                  </view>


                  <text class="d-block font-size-44 font-weight-bold mt-16 "
                        :style="{color:$utils.getColor(item.change)}" style="margin-left: 4px;">
                    {{ Number(item.close).toFixed(2) }}
                  </text>
                </view>


                <view style="display: flex;margin-top: 10px">
                  <text class="d-block mt-16"
                        style="color: #ca3f64;font-size: 20px;font-weight: 400;flex: 1;text-align: left;margin: 8px;"
                        v-if="item.change < 0 ">{{ Number(item.change).toFixed(2) }}%
                  </text>
                  <text class="d-block mt-16"
                        style="color: #25A750;font-size: 20px;font-weight: 400;flex: 1;text-align: left;margin: 8px;"
                        v-else>{{ Number(item.change).toFixed(2) }}%
                  </text>

                  <view class="number-info-arrow mt-16" v-if="item.change <= 0 " style="margin: 8px;">
                    <img src="@/static/home/down_arrow.72e387a2.svg" alt=""
                         style="opacity: .8;background: #ca3f64;border-radius: 22px;">
                  </view>

                  <view class="number-info-arrow m-16"
                        style="width:22px;height:22px;background: hsla(0,0%,100%,.1);border-radius: 22px;display: flex;margin: 8px;"
                        v-else>
                    <img src="@/static/home/up_arrow05a4c908.svg" alt=""
                         style="opacity: .8;text-align: center;justify-content: center;align-items: center;background: #25A750;border-radius: 22px;">
                  </view>

                </view>


              </view>
            </navigator>


          </swiper-item>
        </swiper>

      </view>
    </view>


    <!-- tab切换行情 -->
    <view class="mt-20 market " style="border-top: 0px solid #f7f7f7;">
      <view class="d-flex justify-content-between align-items-center  px-36" style="margin-top: 10px;"
            v-if="false">
        <view class="d-flex align-items-center ">
          <text class="font-size-32 d-block mr-20 text-warning" style="color: #000;">{{ i18n.market }}</text>
        </view>
        <view class="d-flex align-items-center">
          <text class="font-size-32" style="color: #999999;">{{ i18n.more }}</text>
          <text class="iconfont icon-gengduo1 ml-10" @click="$utils.jump('/pages/market/market','switchTab')"
                style="color: #999;position: relative;top: .5px;"></text>
        </view>
      </view>

      <div>
        <swiper style="height:50px;" :acceleration="true" :display-multiple-items="6" :indicator-dots="false"
                @change="gupiaoSwiperChange" indicator-color="rgba(255, 255, 255, 0.6)"
                indicator-active-color="rgba(7, 193, 96, 0.7)" :autoplay="false" :circular="false">
          <swiper-item v-for="(item,index) in tabList" class="swiper-item8">

            <view class="text-left pl-10 text-white"
                  style="margin-top:30rpx;background: #000000;display: flex;flex-direction: column;"
                  @click="changeTab(item.id)">

              <view style="display: flex;flex-direction: column;"
                    :class=" currentTab == item.id ? 'currentTab':'normalTab2024' ">
                <view>
                  <text class="font-size-24 d-block "
                        style="flex: 1;height: 20px;line-height: 20px;font-weight: 600;text-align: center;">
                    {{ item.name }}
                  </text>
                </view>
                <view v-if=" currentTab == item.id"
                      style="display: flex;justify-content: center;align-items: center;height: 2px;text-align: center;margin: auto;line-height: 2px;width: 24px;background: #ffffff;">

                </view>

              </view>



            </view>


          </swiper-item>
        </swiper>
        <view  v-if="currentTab==1"  style="display: flex;margin-left: 26px;">

          <view style="font-size: 14px;margin: 2px;"   @click="isSwap=true"
                :class=" isSwap ? 'currentActiveBtn':'normalBtn' ">{{$t("assets.futures")}}</view>

          <view  style="font-size: 14px;margin: 2px;margin-left: 8px;"  @click="isSwap=false"
                 :class=" !isSwap ? 'currentActiveBtn':'normalBtn' ">{{$t("assets.spot")}}</view>
        </view>


      </div>


      <view class="px-30 mt-10 border-radius-10 p-20 mt-2 text-white" style="margin-top:0px;">
        <view class="title d-grid justify-content-between font-size-22"
              style="grid-template-columns:1.2fr 1.2fr .8fr"  v-if="currentTab == 1">
          <view class="d-flex align-items-center">
            <text style="color: #939393;">{{ i18n.tradingPair }}</text>
          </view>
          <view class="d-flex align-items-center justify-content-center">

          </view>
          <view class="d-flex align-items-center justify-content-end">
            <text style="color: #939393;">{{ i18n.lastPrice }}/{{ i18n.todayChange }}</text>
          </view>
        </view>
        <view class="title d-grid justify-content-between font-size-22"
              style="grid-template-columns:1.2fr 1.2fr .8fr" v-else>
          <view class="d-flex align-items-center">
            <text style="color: #939393;">{{ i18n.tradingPair }}</text>
          </view>
          <view class="d-flex align-items-center justify-content-center">
            <text style="color: #939393;">{{ i18n.lastPrice }}</text>
          </view>
          <view class="d-flex align-items-center justify-content-end">
            <text style="color: #939393;">{{ i18n.todayChange }}</text>
          </view>
        </view>







        <view v-if="currentTab == 2">
          <navigator class="market-item" v-for="item in goldList" open-type="reLaunch"
                     style="border-bottom: none;height: 50px;"
                     :url="`/pages/usdgold?from=index&currency_name=${item.code}&legal_name=USDT&currency_id=${item.id}`">


            <view class="left" style="display: flex;">
              <!--
              <img style="width: 24px;height: 24px;margin-top:7px;" src="http://h5.ymkuzhan.com/coin/uni.png"
                   v-if="item.currencyName == 'UNI' "/>

              <img style="width: 24px;height: 24px;margin-top:7px;border-radius: 12px;"
                   :src="'http://h5.ymkuzhan.com/'+item.logo" v-else/>
                   -->
              <view style="margin-left: 2px;">
                <text class="d-block">
                  <text class="font-size-28 font-weight-bold"
                        style="color: #ffffff;">{{ item.code }}
                  </text>
                  <text class="font-size-22 opacity-50" style="color: #fffff"></text>
                </text>
                <text class="d-block font-size-22" style="color: #666;margin-top: 3px;">
                  24H:{{ (item.volume * 1.0).toFixed(2) }}
                </text>
              </view>


            </view>

            <view class="center">
              <text class="d-block font-size-28 font-weight-bold"
                    :style="{color:$utils.getColor(item.change)}">{{ item.close }}
              </text>
              <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                {{ (item.now_price * $store.state.fiat.rate).toFixed(2) }}
                {{ $store.state.fiat.currency_code }}
              </text>

            </view>
            <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}"
                  style="height: 25px;line-height: 25px;border-radius: 4px;">
              {{ Number(item.change).toFixed(2) + '%' }}
            </view>


          </navigator>
        </view>
        <view v-else-if="currentTab == 3">
          <navigator class="market-item" v-for="item in forexList" open-type="reLaunch"
                     style="border-bottom: none;height: 50px;"
                     :url="`/pages/usdforex?from=index&currency_name=${item.code}&legal_name=USDT&currency_id=${item.id}`">


            <view class="left" style="display: flex;">
              <img style="width: 24px;height: 24px;margin-top:7px;" src="http://h5.ymkuzhan.com/coin_forex/USDCAD.png"
                   v-if="item.code == 'USDCAD' "/>
              <img style="width: 24px;height: 24px;margin-top:7px;border-radius: 12px;"
                   src="http://h5.ymkuzhan.com/coin_forex/AUDJPY.png"  v-if="item.code == 'AUDJPY' "/>
              <img style="width: 24px;height: 24px;margin-top:7px;border-radius: 12px;"
                   src="http://h5.ymkuzhan.com/coin_forex/EURCHF.png"  v-if="item.code == 'EURCHF' "/>
              <img style="width: 24px;height: 24px;margin-top:7px;border-radius: 12px;"
                   src="http://h5.ymkuzhan.com/coin_forex/EURAUD.png"  v-if="item.code == 'EURAUD' "/>



              <view style="margin-left: 2px;">
                <text class="d-block">
                  <text class="font-size-28 font-weight-bold"
                        style="color: #ffffff;">{{ item.code }}
                  </text>
                  <text class="font-size-22 opacity-50" style="color: #fffff"></text>
                </text>
                <text class="d-block font-size-22" style="color: #666;margin-top: 3px;">
                  24H:{{ (item.volume * 1.0).toFixed(2) }}
                </text>
              </view>


            </view>

            <view class="center">
              <text class="d-block font-size-28 font-weight-bold"
                    :style="{color:$utils.getColor(item.change)}">{{ item.close }}
              </text>
              <text class="d-block font-size-22" v-if="$store.state.fiat.currency_code != 'USD'">
                {{ (item.now_price * $store.state.fiat.rate).toFixed(2) }}
                {{ $store.state.fiat.currency_code }}
              </text>

            </view>
            <view class="right" :style="{backgroundColor:$utils.getColor(item.change)}"
                  style="height: 25px;line-height: 25px;border-radius: 4px;">
              {{ Number(item.change).toFixed(2) + '%' }}
            </view>


          </navigator>
        </view>
        <view v-else>
          <navigator class="market-item" v-for="(item,idx) in quotationTabList" open-type="reLaunch"
                     style="border-bottom: none;height: 50px;"
                     :url="`${tabURL}?from=index&currency_name=${item.currencyName}&legal_name=USDT&currency_id=${item.id}`">


            <view class="left" style="display: flex;">

              <img style="width: 24px;height: 24px;margin-top:5px;" src="http://h5.ymkuzhan.com/coin/uni.png"
                   v-if="item.currencyName == 'UNI' "/>

              <img style="width: 24px;height: 24px;margin-top:5px;border-radius: 12px;" src="http://h5.ymkuzhan.com/coin/rusk.jpg"
                   v-else-if="item.currencyName == 'AGLD' "/>

              <img style="width: 24px;height: 24px;margin-top:5px;border-radius: 12px;" src="http://h5.ymkuzhan.com/coin/trump.png"
                   v-else-if="item.currencyName == 'TRUMP' "/>

              <img style="width: 24px;height: 24px;margin-top:5px;border-radius: 12px;"
                   :src="'http://h5.ymkuzhan.com/'+item.logo" v-else/>
              <view style="margin-left: 4px;">
                <text class="d-block">
                  <text class="font-size-28 font-weight-bold"
                        style="color: #ffffff;"  v-if="item.currencyName == 'AGLD' ">HC
                  </text>
                  <text class="font-size-28 font-weight-bold"
                        style="color: #ffffff;" v-else>{{ item.currencyName }}
                  </text>
                  <text class="font-size-22 opacity-70" style="color: #fffff">/USDT</text>
                </text>
                <text class="d-block font-size-18" style="color: #666;margin-top: 3px;">
                  24H:{{ (item.volume * 1.0).toFixed(2) }}
                </text>
              </view>


            </view>

            <view class="center">
               <image src="/static/kline/a.png" style="width: 100px;height: 50px;" v-if="idx==0&&item.change >= 0"></image>
              <image src="/static/kline/a1.png" style="width: 100px;height: 50px;" v-if="idx==0&&item.change < 0"></image>

              <image src="/static/kline/b.png" style="width: 100px;height: 50px;" v-if="idx==1&&item.change >= 0"></image>
              <image src="/static/kline/b1.png" style="width: 100px;height: 50px;" v-if="idx==1&&item.change < 0"></image>

              <image src="/static/kline/c.png" style="width: 100px;height: 50px;" v-if="idx==2&&item.change >= 0"></image>
              <image src="/static/kline/c1.png" style="width: 100px;height: 50px;" v-if="idx==2&&item.change < 0"></image>


              <image src="/static/kline/d.png" style="width: 100px;height: 50px;" v-if="idx==3&&item.change >= 0"></image>
              <image src="/static/kline/d1.png" style="width: 100px;height: 50px;" v-if="idx==3&&item.change < 0"></image>

              <image src="/static/kline/e.png" style="width: 100px;height: 50px;" v-if="idx==4&&item.change >= 0"></image>
              <image src="/static/kline/e1.png" style="width: 100px;height: 50px;" v-if="idx==4&&item.change < 0"></image>


              <image src="/static/kline/f.png" style="width: 100px;height: 50px;" v-if="idx==5&&item.change >= 0"></image>
              <image src="/static/kline/f1.png" style="width: 100px;height: 50px;" v-if="idx==5&&item.change < 0"></image>


              <image src="/static/kline/d.png" style="width: 100px;height: 50px;" v-if="idx==6&&item.change >= 0"></image>
              <image src="/static/kline/d1.png" style="width: 100px;height: 50px;" v-if="idx==6&&item.change < 0"></image>
            </view>

            <view>
              <text class="right d-block font-size-28 font-weight-bold"
                    :style="{color:$utils.getColor(item.change)}">{{ Number(item.close).toFixed(3) }}
              </text>
              <view class="right" :style="{color:$utils.getColor(item.change)}"
                    style="height: 25px;line-height: 25px;border-radius: 4px;font-size: 12px;">
                {{ Number(item.change).toFixed(2) + '%' }}
              </view>
            </view>



          </navigator>
        </view>


      </view>
    </view>

    <view style="height: 1px;width: 100%;background: #242424;"></view>
    <view style="margin: 20px;display: flex;">
      <view style="flex: 2;">
        <view style="color: #ffffff;font-weight: 700;font-size: 20px;margin-top: 0px;">{{ $t("earn") }}</view>
        <view style="color: #848484;margin-top: 5px;">{{ $t("home_earn1") }}</view>
        <view style="color: #848484;">{{ $t("home_earn2") }}</view>
        <view style="margin-top: 14px;">
          <div class="tran_btn"
               @click="financialFn"
               style="width: 44%;margin-right: 20px;margin-left: 0px;
                 color: #ffffff;line-height: 30px;font-size: 16;font-weight: 500;height: 30px;">
            <text class="bib">
              {{ $t("home_earn3") }}
            </text>

          </div>
        </view>
      </view>
      <view style="flex: 1;">
        <image src="/static/ucoin/image_finances_save_coin.png" style="width: 129px;height: 107px;"></image>
      </view>

    </view>

    <view style="margin: 20px;display: flex;margin-bottom: 150px;flex-direction: column;margin-top:30px;">


      <view style="color: #ffffff;font-weight: 700;font-size: 20px;margin-top: 0px;">{{ $t("home_announcement") }}
      </view>

      <view v-for="item in news">
        <view @click="clickNoticeBar(item)">
          <view style="color: #ffffff;margin-top: 5px;font-size: 16px;margin-top: 14px;">{{ item.title }}</view>
          <view style="color: #909090;font-size: 12px;margin-top: 4px;">{{ item.createTime }}</view>
        </view>
      </view>


    </view>

    <u-popup v-model="showLanguage" mode="bottom" length="80%" :title="$t('setting.selectLang')">
      <view class="popup-list">
        <view class="popup-list-item" v-for="item in langs" :key="item.value" :class="{active : item.selected}"
              @click="setLang(item)">
          <text style="color: #000;">{{ item.name }}</text>
        </view>
      </view>
    </u-popup>

    <TabBar :current-page="0" style="margin-bottom:0px;" v-if="isios"/>
    <TabBar :current-page="0" v-else/>





  </view>
</template>

<script>
import {
  currencys
} from "./../setting/data.js"
import {langs} from "./lang_data.js"
import {
  gupiao,
  coinCurrencyMarket
} from './data.js'
import TabBar from "@/components/common/tabbar/tabbar.vue"
import Image from "../component/image/image.vue";


export default {
  data() {
    return {
      showDownload:true,
      hasClickDown:false,//是否已经点击过下载


      isH5: true,
      showBar: true,
      showDownloadBar: false,


      eyeImg:"/static/4e/eye_open2.png",
      showEst:true,
      allUsdt:0,
      isSwap:false,
      isios: false,

      forexList: [],
      goldList:[],
      favorList: [],
      chartData: {},

      componentsName: ['TabBar'],
      tabList: [{name: this.$t("tabA0"), id: 0},
        {name: this.$t("tabA1"), id: 1},
        {name: this.$t("tabA2"), id: 2},
        {name: this.$t("tabA3"), id: 3},
        {name: this.$t("tabA4"), id: 4},
        {name: this.$t("tabA5"), id: 5}
      ],
      iURL: '',
      token: "",
      service_url: '',
      app_download_url: '',
      hasChange: false,
      currentTab: 1,
      lang: '',
      swiper: [],
      swiperList: [
        {img: "http://h5.ymkuzhan.com/4e/1.jpg"},
        {img: "http://h5.ymkuzhan.com/4e/2.jpg"},
        {img: "http://h5.ymkuzhan.com/4e/3.jpg"},
        {img: "http://h5.ymkuzhan.com/4e/4.jpg"},
        {img: "http://h5.ymkuzhan.com/4e/5.jpg"}
      ],

      gupiao,
      activeGupiaoDot: 0,
      coinCurrencyMarket,
      quotationNav: [{
        name: this.$t("home.tradingPair"),
        sort: 'none',
        align: 'text-left'
      },
        {
          name: this.$t("home.lastPrice"),
          sort: 'none',
          align: 'justify-content-center',
        },
        {
          name: this.$t("home.todayChange"),
          sort: 'none',
          align: 'justify-content-end'
        }
      ],
      quotation: [],
      quotationTabList: [],

      quotationDotList: [],
      quotationOriginal: [],
      langs: null,
      showLanguage: false,
      originalNew: [],
      news: [],

      homeNav: [],


      scrollTop: 0,
      pushUUID: "",
      old: {
        scrollTop: 0
      }
    };
  },
  components: {
    Image,
    TabBar
  },

  onLoad() {
    const isHidden = uni.getStorageSync('showDownloadBar')
    if (!isHidden) {
      this.showDownloadBar = false
    }

    uni.setNavigationBarTitle({
      title: this.$store.state.site_name
    })
    uni.hideLoading();
    this.lazyFn();
    this.getNews();



  },
  onShow() {
    this.isios = this.isiOSFn();
    uni.hideLoading();

    this.lang = this.$store.state.lang || 'en';
    let pushUUID = uni.getStorageSync("pushUUID");
    if (pushUUID == null || pushUUID.length < 10) {
      pushUUID = this.uuid();

      uni.setStorageSync('pushUUID', pushUUID)
    }
    this.pushUUID = pushUUID;

    this.okxWS();
    this.token = uni.getStorageSync("token");
    if (!this.token || this.token.length < 10) {
      this.iURL = "/pages/common/login"
    } else {
      this.iURL = "/pages/setting/i"
    }

    let token = uni.getStorageSync("token");
    console.log("token==>"+token)
    if (token && token.length > 10) {
      this.getWalletList();
    }

    this.setDefaultLang();
    this.changeTab(1);
    this.getForexList();
    //
    this.getUserInfo();

    this.$https.initData({
      url: 'uc/getCS',
      type: 'GET',
    }, (res, msg) => {
      this.service_url= res.data;
    })




  },
  methods: {
    downloadApp() {
      window.location.href = 'http://h5.ymkuzhan.com/rce0416.apk'
    },
    closeBar() {
      this.showDownloadBar = false
      uni.setStorageSync('showDownloadBar', true)
    },
    getUserInfo(){
      this.$https.initDataToken({
        url: 'uc/getUserInfo',
        type: 'GET',
      }, (res, msg) => {
        let data= res.data;
        data= data.data;
        let c2cMerchant= data.c2cMerchant;
        uni.setStorageSync("c2cMerchant",c2cMerchant);


        console.log("用户信息c2cMerchant===>"+c2cMerchant);

      })
    },
    showEstFn(){
      this.showEst = ! this.showEst;
      if (this.showEst){
        this.eyeImg="/static/4e/eye_open2.png"
      }else {
        this.eyeImg="/static/4e/eye_close.png"
      }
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
    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>" + userAgent);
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


    getForexList() {
      let urlStr = "http://h5.ymkuzhan.com/market/getForexList";
      let that = this;
      that.forexList = [];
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
          that.forexList = data;
          console.log("股票response==>" + JSON.stringify(that.forexList));
        }

      });

    },

    setLang(item) {
      let langs = this.langs.map(el => {
        el.selected = false
        if (el.value === item.value) el.selected = true
        return el
      })
      this.langs = langs
      this._i18n.locale = item.value
      this.lang = item
      uni.setStorageSync('lang', item.value)
      this.$store.commit('setLang', item.value)
      setTimeout(() => {
        this.showLanguage = false;
        uni.reLaunch({
          url: "/pages/index/index"
        })
      }, 200)
    },
    setDefaultLang() {
      let langsData = langs.map(el => {
        el.selected = false
        return el
      })
      const lang = uni.getStorageSync('lang') || 'en'
      const has = langsData.findIndex(item => item.value == lang)
      this.lang = langsData[has]

      langsData[has].selected = true
      this.langs = langsData
    },
    homeFn() {
      this.showLanguage = true;
    },

    financialFn() {
      uni.navigateTo({
        url: "/pages/financial/index"
      })
    },
    c2cFn() {
      this.token = uni.getStorageSync("token");
      if (!this.token || this.token.length < 10) {
        uni.redirectTo({
          url: '/pages/index/index'
        })
      } else {
        this.$utils.jump('/pages/c2c/c2c_home')
      }
    },
    upper: function (e) {
      console.log(e)
    },
    lower: function (e) {
      console.log(e)
    },
    scroll: function (e) {
      console.log(e)
      this.old.scrollTop = e.detail.scrollTop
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
    contactUsFn() {
      window.open(this.service_url);
    },
    lazyFn() {
      this.getQuotation();//获取首页行情
    },
    okxWS() {
      let that = this;
      let userId = that.pushUUID;
      let url = 'ws://h5.ymkuzhan.com/market/websocket2/' + userId;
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
          let cmd = data.cmd;

          let coin = data.coin;

          let msgTxt = data.msgTxt;

          //msgTxt = JSON.parse(msgTxt);
          //let e = msgTxt.e;

          if (cmd === "kline") {
            msgTxt=JSON.parse(msgTxt)
            let k = msgTxt.k;
            //console.log("msgTxt==>"+JSON.stringify(msgTxt));
            let change = data.change;//0619修改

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

                //console.log("虚拟币推送symbol==>"+symbol+"   coin==>"+coin);
                if (symbol == coin) {
                  close = Number(close).toFixed(2);
                  jo.price = close;


                  jo.close = close;
                  jo.high = high;
                  jo.low = low;
                  jo.volume = vol;
                  jo.usdRate = close;

                  jo.change = Number(change).toFixed(2);//0619修改


                }


              }
            }
          }

          /////
          if (cmd == "finance_kline") {
            let msgTxt = data.msgTxt;
            msgTxt = JSON.parse(msgTxt);
            let dataJO = msgTxt.data;
            let symbol = dataJO.code;
            let newPrice = dataJO.price;

            //console.log('股票*外汇==>' + JSON.stringify(msgTxt));
            if (that.goldList != null && that.goldList.length > 0) {
              for (let i = 0; i < that.goldList.length; i++) {
                let jo = that.goldList[i];
                let code = jo.code;
                code = code.toUpperCase();
                let close = jo.price;
                let open = jo.open;
                //console.log('黄金symbol==>' + symbol+" code==>"+code);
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

          /////

        } catch (e) {
          console.log(e);
        }


      });

    },
    handleScroll() {
      //获取当前页面的滚动条纵坐标位置      网页被卷去的高
      const top = document.documentElement.scrollTop || document.body.scrollTop
      if (top > 60) {

        this.hasChange = true;
      } else {
        this.hasChange = false;
      }

    },

    favListFn() {
      let that = this;
      that.token = uni.getStorageSync("token");
      if (!that.token || that.token.length < 10) {
        uni.redirectTo({
          url: '/pages/index/index'
        })
      } else {


        that.favorList = [];
        that.$https.initDataToken({
          url: 'tx/favor/findV2024',
          type: 'POST',
        }, (res, msg) => {
          let favList = res.data;
          favList = favList.data;

          if (favList && favList.length > 0) {

            favList.forEach(item => {
              const has = that.quotationOriginal.find(el => item.symbol == el.currencyName + "/USDT")
              if (has) that.favorList.push(has);
            })
          }
          that.quotationTabList = that.favorList;


          console.log("自选列表=>" + JSON.stringify(that.favList));


        })

      }
    },
    changeTab(itemId) {
      this.currentTab = itemId;
      this.quotationTabList = [];
      if (itemId == 0) {
        this.favListFn();
      }
      console.log("当前Tab==>" + itemId);
      if (itemId == 1) {
        for (let i = 0; i < this.quotationOriginal.length; i++) {
          let po = this.quotationOriginal[i];
          if (true) {
            this.quotationTabList.push(po);
          }
        }
      }
      //
      if (itemId == 2) {
        this.getGoldListFn();
      }
      if (itemId == 3) {
        for (let i = 0; i < this.quotationOriginal.length; i++) {
          let po = this.quotationOriginal[i];
          if (true) {
            this.quotationTabList.push(po);
          }
        }
      }
      if (itemId == 4) {
        for (let i = 0; i < this.quotationOriginal.length; i++) {
          let po = this.quotationOriginal[i];
          if (i >= 10 && i < 12) {
            this.quotationTabList.push(po);
          }
        }
      }
      if (itemId == 5) {
        for (let i = 0; i < this.quotationOriginal.length; i++) {
          let po = this.quotationOriginal[i];
          if (i >= 9 && i < 11) {
            this.quotationTabList.push(po);
          }
        }
      }


      //

    },
    myformatdate(inputTime) {
      if (!inputTime && typeof inputTime !== 'number') {
        return '';
      }
      var localTime = '';
      inputTime = new Date(inputTime).getTime();
      const offset = (new Date()).getTimezoneOffset();
      localTime = (new Date(inputTime - offset * 60000)).toISOString();
      localTime = localTime.substr(0, localTime.lastIndexOf('.'));
      localTime = localTime.replace('T', ' ');
      return localTime;
    },



    // 获取首页公告
    getNews() {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.$https.initData({
        url: 'uc/announcement/page?catId=0&pageNo=1&pageSize=8&lang='+lang,
        type: 'POST'
      }, (res, msg) => {
        //console.log("新闻==>"+JSON.stringify(res.data));
        that.news = res.data;
        that.news.forEach((item) => {
          item.createTime = this.myformatdate(item.createTime);
        });
      })
    },

    getQuotation() {
      let that = this;
      uni.request({
        url: "http://h5.ymkuzhan.com/market/binance/redis/getHomeQuotations",
        type: "GET",
        dataType: "json",
        success: function (response) {

          let quotationList = response.data.data;
          that.quotationOriginal = quotationList;
          //quotationList=quotationList.slice(0,6);
          that.quotation = quotationList;

          for (let i = 0; i < that.quotation.length; i++) {
            let currencyName = that.quotation[i].currencyName;
            currencyName = currencyName.toLowerCase();


            if (i < 7) {
              that.quotationTabList.push(that.quotation[i]);
            }

          }

          // for (let i = 0; i < quotationList.length; i++) {
          //   that.quotationDotList.push({});
          // }


        }
      });
    },


    gupiaoSwiperChange(e) {
      this.activeGupiaoDot = e.detail.current;
    },

    sort(listName) {
      const navName = `${listName}Nav`
      const nav = this[navName]

      const originalName = `${listName}Original`
      const original = this[originalName]

      let sort, index = -1
      //查询nav中是否有排序
      nav.forEach((item, ind) => {
        if (item.sort != 'none') {
          sort = item.sort
          index = ind
        }
      })

      let sortMethod = null
      if (index == -1) {
        this[listName] = original
      } else if (index == 0) {
        //对交易对做排序
        if (sort == 'up') {
          sortMethod = (a, b) => (a.currencyName + '').localeCompare(b.currencyName + '')
        } else {
          sortMethod = (a, b) => (b.currencyName + '').localeCompare(a.currencyName + '')
        }
        this[listName] = this[listName].sort(sortMethod)
      } else if (index == 1) {
        if (sort == 'up') {
          sortMethod = (a, b) => Number(a.now_price) - Number(b.now_price)
        } else {
          sortMethod = (a, b) => Number(b.now_price) - Number(a.now_price)
        }
        this[listName] = this[listName].sort(sortMethod)
      } else if (index == 2) {

        if (sort == 'up') {
          sortMethod = (a, b) => Number(a.change) - Number(b.change)
        } else {
          sortMethod = (a, b) => Number(b.change) - Number(a.change)
        }
        this[listName] = this[listName].sort(sortMethod)
      }

    },



    //点击公告
    clickNoticeBar(item) {

      uni.navigateTo({
        url: '/pages/common/article?id=' + item.id
      })
    },
  },
  computed: {
    tabURL(){
      if (this.currentTab==1){
        if (this.isSwap){
          return  "/pages/contract";
        }else {
          return  "/pages/spot";
        }
      }
    },
    i18n() {
      return this.$t("home")
    },

    gupiaoNums() {
      return gupiao.length - 2
    },
    hqNums() {

      return this.quotation.length - 2
    }
  },
  watch: {
    //当语言发生变化时
    '$store.state.lang'(val) {
      const {
        i18n
      } = this

      this.$utils.setTabbar(this)


      this.homeNav.forEach(item => {
        item.name = i18n[item.title]
      })
    }
  },
  filters: {
    sort2Icon(sort) {
      switch (sort) {
        case 'none':
          return require('static/image/icon/sort.png');
          break;
        case 'up':
          return require('static/image/icon/sort-up.png');
          break;
        case 'down':
          return require('static/image/icon/sort-down.png');
          break;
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
  background: #000000;
}


.download-bar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 50px;
  background-color: #c5ff30;
  color: white;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 0px;
  z-index: 9999;
  box-shadow: 0 2px 5px rgba(0,0,0,0.1);
}

.download-bar button {
  background-color: white;
  color: #000;
  border: none;
  padding: 5px 8px;
  border-radius: 4px;
  font-size: 14px;
  margin: 2px;
  font-weight: 700;
}

.close-btn {
  font-size: 20px;
  margin-left: 10px;
  margin-right: 10px;
  cursor: pointer;
}

.content {
  margin-top: 50px; /* 为下载条留出空间 */
}

.home {
  overflow: hidden;
  padding-top: var(--status-bar-height);
  position: relative;
  background: #ffffff;
  background-repeat: no-repeat;
  background-size: 100% 530rpx;
  background-position: left top;
  padding-bottom: 180rpx;
}

.home-nav {
  border-radius: 20rpx;
  box-shadow: 0px 0px 20px 0px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.home-title-item {
  font-size: 16px;
  margin-right: 40rpx;

  &::after {
    display: block;
    content: '';
    width: 50%;
    //background-color: #fff;
    height: 6rpx;
    border-radius: 10rpx;
    margin: 0 auto;
    margin-top: 8rpx;
    overflow: hidden;
    transition: all .3s ease 0s;
  }

}

.linear-gradient-green {
  background-image: linear-gradient(to right, #00d789, #00e1cc);
}



.high-quality-project2 {
  .high-quality-project-item {
    border-radius: 20rpx;
    width: 96%;
    text-align: center;
    padding-top: 40rpx;
    height: 390rpx;
    background-color: #FFFFFF;
    color: white;

    .hige-quality-project-sskc {
      @extend .linear-gradient-green;
      font-size: 24rpx;
      color: #fff;
      height: 40rpx;
      line-height: 40rpx;
      padding: 0 18rpx;
      border-radius: 10rpx 0 10rpx 0;
      display: block;
      position: absolute;
      left: 0;
      top: 0;
    }
  }
}


.swiper-container {
  overflow: visible;
}

.swiper-wrapper {
  /* 通过改变animation-timing-function 制作弹性切换效果 */
  transition: .2s cubic-bezier(0.68, -0.2, 0.27, 1.34) .05s;
}

// 股票
.gupiao-item {
  background-color: #95e2d0;
  border-radius: 8rpx;
  overflow: hidden;
  width: 214rpx;
  padding: 24rpx 0 20rpx;
  text-align: center;

  .code {
    font-size: 10px;
    color: white;
    border-radius: 4rpx;
    background-color: #80AEFB;
    margin-right: 7rpx;
    padding: 0 4rpx;
  }

  &.up {
    background-color: #95e2d0;

    .color {
      color: $uni-color-success;
    }
  }

  &.down {
    background-color: #fbe7eb;

    .color {
      color: $uni-color-error;
    }
  }
}

.gupiao-swiper-dots {
  margin-top: 0px;
  display: flex;
  justify-content: center;

  .gupiao-swiper-dot {
    width: 36rpx;
    height: 10rpx;
    background-color: #999999;
    opacity: .5;
    border-radius: 5px;
    margin-right: 4rpx;

    &.active {
      opacity: 1;
      background-color: #2A64FB;
    }
  }
}

.market {
  .market-item:hover {

    background: #ffffff;
  }

  .market-item {
    overflow: hidden;
    padding: 20rpx 0;
    border-bottom: 1px solid rgba(0, 0, 0, .05);
    align-items: center;
    display: grid;
    grid-template-columns: 1.2fr 1.2fr .8fr;

    .left {
      overflow: hidden;
    }

    .center {
      flex: 1;
      text-align: center;
    }

    .right {
      width: 100%;
      height: 30rpx;
      line-height: 30rpx;
      text-align: right;
      //border-radius: 10rpx;
      //background-color: #15be97;
      color: #fff;
    }
  }
}

.jshd {
  .jshd-btn {
    display: flex;
    align-items: center;
    justify-content: center;
    height: 56rpx;
    background-image: linear-gradient(to right, rgba(237, 241, 250, 0), rgba(237, 241, 250, 1));
    border-radius: 27.5rpx;
    padding-right: 24rpx;
    margin-right: 30rpx;

    .num {
      background-image: url('./../../static/image/icon/home-icon-4.png');
      background-size: cover;
      width: 38rpx;
      height: 38rpx;
      border-radius: 50%;
      color: #fff;
      text-align: center;
      line-height: 38rpx;
      font-size: 28rpx;
    }

    .text {
      font-size: 28rpx;
      margin-left: 16rpx;
    }
  }

  .jshd-table {

    image,
    img {
      width: 50rpx;
      height: 50rpx;
    }

    .jshd-table-td {
      padding: 14rpx 0;
    }

  }
}

.w-26 {
  width: 26%;
}

.w-18_5 {
  width: 18.5%;
}

// 弹出层列表
.popup-list {
  .popup-list-item {
    height: 96 rpx;
    line-height: 96 rpx;
    padding: 0 30 rpx;
    font-size: 32 rpx;
    position: relative;
    display: flex;
    align-items: center;

    &:before {
      content: "";
      position: absolute;
      left: 30 rpx;
      right: 30 rpx;
      bottom: 0;
      height: 2 rpx;
      background-color: #efefef;
    }

    &.active {
      background-color: #f2f6ff;
      color: #000;
      &:after {
        content: "";
        width: 36 rpx;
        height: 20 rpx;
        background-image: url('/static/image/icon/setting-icon-20.png');
        background-size: cover;
        position: absolute;
        right: 80 rpx;
        top: 50%;
        margin-top: -10rpx;
      }
    }
  }
}

.notice {
  background: #4D4D4D;
  color: #fff;
  border-radius: 20px;

  .heading {
    background: url('../../static/image/icon/bg-notice-heading.png') center no-repeat;
    background-size: 155px 60px;
    height: 60px;
    line-height: 60px;
  }
}

.notice-close {
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  bottom: -80px;
  text-align: center;
}

.uni-scroll-view {
  overflow: inherit !important;
}

.update {
  padding-bottom: 200rpx;

  .update-bg {
    height: 96rpx;
    background-image: url('./../../static/image/icon/update-bg.png');
    background-repeat: no-repeat;
    background-size: cover;
  }

  .buttons {
    position: absolute;
    left: 40rpx;
    right: 40rpx;
    bottom: 46rpx;

    .btn {
      width: 47%;
      height: 60rpx;
      line-height: 60rpx;
      font-size: 26rpx;
      border: 2rpx solid #ef324c;
      margin: 0;

      &.btn2 {
        background-color: #ef324c;
        color: #fff;
      }
    }
  }

}

.index-download {
  background-color: $uni-color-black;
  position: fixed;
  left: 0;
  right: 0;
  bottom: 96rpx;
  padding: 30rpx;
  z-index: 10;
  color: #fff;
  display: flex;
  align-items: center;

}

.kefu {
  /* #ifdef APP-PLUS */
  bottom: 60rpx;
  /* #endif */
  /* #ifdef H5 */
  bottom: 260rpx;
  /* #endif */
}

.noticeContainer {
  .bdb_blue3 {
  }

  .noticeview {
    .Icon {
      //background: url(data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACAAAAAgCAYAAABzenr0AAABUklEQVRYR+2WPUsDQRCG38ldICfYpUovYhdRwVJBVFD0LwTBq+SCzQWstr1U5qJNDiz8CcbCD5C0EUwqEbGPjRZ2ETc3NioIe+VwV9z+gNlnn519dwgpL0p5f+QA2TKwdxBULKJNJtgSvUEMPWG+OjtpjH7r/zOw7wVDAFWJzf9qEgZRq7FgBqg3u2DelgWgi6jl7xoBVpSyZz5KswVdFLmCOP7SL4/j515PaSOA6MkTimfrFeQGUjfguqoMZ2o1jmWCqMDQY9Z356dH7wlB1LwHeEnWBPWj0F9OArgFeE0SgEA3ndDfMALUaqpkTzvVAlkyQcQT7cAZttveZx5EuYFsGlBK2aO30tyEWOQVWEy6Uh4/KZXwHbv14JIZW8I50O2E/o7xClwvGDAwLwkA0EMU+otGgJ+hdJ2EhlJmaLKK153jw9dsNqGsenP1fCRL3cA3mR1nITzTiCoAAAAASUVORK5CYII=) no-repeat;
      background-image: url(../../static/more.png);
      background-size: 100% 100%;
      width: 32upx;
      height: 32upx;
      display: inline-block;
      vertical-align: middle;
      margin-right: 16px;
    }

    .noticeIcon {
      width: 56upx;
      height: 26upx;
      display: inline-block;
      margin-left: 0px;
      background-size: 100% 100%;
      text-align: center;
      margin-top: 3px;
      border-radius: 2px;
      font-weight: 200;


    }
  }
}

.activeTab {
  color: #ffffff;
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  border-bottom: 2px solid #ffffff;
}

.normalTab {
  width: 30px;
  border-width: 12px;
  padding-bottom: 8px;
  color: #939393;
  //border-bottom: 2px solid #07c67b;
}

.swiper-item8:hover {
  background: transparent;
}

.connect_btn {
  border: 1px solid #c0dd2b;
}

.tran_btn {
  border: 1px solid #c5ff30;
  border-radius: 20px;
  text-align: center;
}

.bib {

  background-clip: text;
  text-fill-color: transparent;
  text-align: center;
}

.currentTab {
  background: #000000;
  padding-left: 5px;
  padding-right: 5px;
  padding-top: 5px;
  padding-bottom: 5px;
  width: 100%;
  color: #ffffff;
  width: auto;


}


.currentTabLine {
  background: #000000;
  padding-top: 4px;
  height: 3px;
  line-height: 3px;
  color: #ffffff;
  width: 20px;
  border-bottom: 2px solid #ffffff;
  padding-bottom: 3px;
  border-bottom-width: 3px;

}

.normalTab2024 {
  background: #000000;
  color: #909090;
  padding-left: 5px;
  padding-right: 5px;
  padding-top: 5px;
  padding-bottom: 5px;
  border-radius: 16px;
}

.charts-box {
  width: 80%;
  height: 80px;
}

.popup-list {
  .popup-list-item {
    height: 96rpx;
    line-height: 96rpx;
    padding: 0 30rpx;
    font-size: 32rpx;
    position: relative;
    display: flex;
    align-items: center;

    &:before {
      content: "";
      position: absolute;
      left: 30rpx;
      right: 30rpx;
      bottom: 0;
      height: 1rpx;

      //background-color: #2f2f2f;
    }

    &.active {
      background-color: #ffffff;

      &:after {
        content: "";
        width: 40rpx;
        height: 40rpx;
        //background-image: url('/static/e4/yes.png');
        background-image: url('../../static/image/icon/active1124.png');
        background-size: cover;
        position: absolute;
        right: 80rpx;
        top: 50%;
        margin-top: -20rpx;
      }
    }
  }
}

.currentActiveBtn{
  background: #000000;
  color: #ffffff;
  padding: 2px;
  padding-left: 4px;
  padding-right: 4px;
  border-radius: 4px;
  font-weight: 550;
}
.normalBtn{
  background: #000000;
  color: #666;
  padding: 2px;
  padding-left: 4px;
  padding-right: 4px;
}

</style>
