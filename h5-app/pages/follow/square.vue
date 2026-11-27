<template>
  <view class="home" style="background: #000000;overflow-x: hidden;">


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





          <image src="/static/hc/close.png" mode="" @click="homeFn"
                 style="width: 23px;height: 23px;position: fixed;top: 13px;right:20px;z-index: 9999;"></image>

          <!--        <view style="width: 62px;height: 24px;position: fixed;top: 13px;right:5px;z-index: 9999;font-size: 12px;background: #242424;padding-top: 5px;padding-left: 7px;padding-right: 2px;border-radius: 2px;">-->
          <!--          {{showWalletAddress}}-->
          <!--        </view>-->

    </view>

    <view v-else
          style="margin-top:0px;display: flex;background: #000000;
          position: fixed;z-index: 9998;width: 100%;height: 50px;">

      <view class="d-flex-between-center" style="background: #000000;">
        <div style="display: flex;width:100%;margin: 10px;background: #000000;">
          <div style="font-size: 14px;font-family:'NotoSansSC-Bold';cursor: pointer;"
               @click="changeTab(0)">
            <span :class="currentTab==0 ?'activeTab':'normalTab' "  v-if="lang === 'zh' " style="width: 150px;">{{ $t('assets.overview') }}*</span>
            <span :class="currentTab==0 ?'activeTab':'normalTab' "  style="width: 100px;" v-else>{{ $t('assets.overview') }}</span>
          </div>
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


    <view class="position-relative" style="z-index: 1;margin: 0;padding: 0;margin-top:20px;padding: 13px;">
      <view style="margin:0px;display: flex;flex-direction: column;width: 100%">
        <!-- 轮播图 -->
        <view class="m-10" v-if="swiper.length" style="margin-top:0px;width: 100%;height:130px;display: flex;justify-content: center;align-items: center">
          <swiper :indicator-dots="false" :autoplay="true" :interval="4000" style="height:130px;margin-top:0px;width: 100%;">
            <swiper-item v-for="item in swiper" style="width: 1000px;height: 130px;justify-content: center;text-align: center">
              <image :src="item.image" style="width: 100%;height: 130px;"></image>
            </swiper-item>
          </swiper>
        </view>
        <!-- 公告 -->
        <view class="mt-20"
              style="position: relative;top:-33px;z-index: 9999999;left: 5px;width: 100%;height: 50px;display: flex;">

          <u-notice-bar mode="vertical" :list="news" bg-color="transparent" color="#fff" border-radius="0"
                        :duration="3000" style="font-family:'googlesmall';background: transparent;font-size: 12px;flex: 1;"
                        @click="clickNoticeBar">
          </u-notice-bar>
          <view @click="$utils.jump('/pages/common/NoticeList')">
            <image src="/static/follow/more.png" class="text-white font-size-30"
                   style="width:17px;height: 17px;z-index: 9999;margin: 10px;"></view>
        </view>

      </view>

      <!-- 轮播图 -->
      <view class="mt-0" style="margin: 20px;display: flex;margin-top:0px;">
        <view @click="$utils.jump('/pages/follow/landing')"
            style="flex: 1;display: flex;flex-direction: column;justify-content: space-between;background: #242424;height: 150px;border-radius: 10px;">
          <view>

            <view style="color: #000000;font-size: 15px;margin-top: 15px;display: flex;justify-content: center;align-items: center">
                  <image src="/static/follow/daren.png" style="width: 50px;height: 50px;"></image>
            </view>
            <view style="display: flex;margin-top: 5px;text-align: center;justify-content: center;align-items: center;color: #ffffff;font-size: 20px;font-weight: 500;">
                     {{$t("becomemaster")}}
            </view>
            <view style="display: flex;color: #5c5f69;justify-content: center;align-items: center;">
              {{$t("enjoyinstantprofit")}}
            </view>
          </view>

        </view>
        <view style="width: 20px;height: 100%;">

        </view>
        <view @click="$utils.jump('/pages/follow/ctorders')"
            style="flex: 1;display: flex;flex-direction: column;justify-content: space-between;background: #242424;height: 150px;border-radius: 10px;">
          <view>

            <view style="color: #ffffff;font-size: 15px;margin-top: 15px;display: flex;justify-content: center;align-items: center">
              <image src="/static/follow/gendan.png" style="width: 50px;height: 50px;"></image>
            </view>
            <view style="display: flex;margin-top: 5px;text-align: center;justify-content: center;align-items: center;color: #ffffff;font-size: 20px;font-weight: 500;">
              {{$t("myorderrecord")}}
            </view>
            <view style="display: flex;color: #5c5f69;justify-content: center;align-items: center;">
              {{$t("viewearnings")}}
            </view>
          </view>

        </view>


      </view>



    </view>


    <view class="mt-0 px-30" style="background: #000000;border-top: 0px solid #242424;">
      <view style="color: #ffffff;font-weight: 700;font-size: 18px;text-align: left;margin-left: 10px;">{{$t("futures_elite_trader")}}</view>
      <view class="mt-0 high-quality-project">
        <swiper style="height: 310rpx;" :acceleration="true" :display-multiple-items="1" :indicator-dots="false"
                @change="gupiaoSwiperChange" indicator-color="rgba(255, 255, 255, 0.6)"
                indicator-active-color="rgba(7, 193, 96, 0.7)" :autoplay="false" :circular="false">
          <swiper-item v-for="(item,index) in futureTraderList" class="swiper-item8"
                       style="display: flex;justify-content: center;border-radius: 10px;">


            <view
                class="high-quality-project-item text-center overflow-hidden w-100 pt-40 swiper-item8"
                style="box-sizing: border-box;height: 500rpx;" open-type="reLaunch"
                >


              <view style="background: #f7f7f7;margin:0px;margin-right: 10px;border-radius: 10px;margin-left: 8px;height: 500rpx;">
                <view class="text-left pl-10 text-white" style="margin-top: -30rpx;">
                  <view style="display: flex;justify-content: space-between;">

                    <view  style="display: flex;">

                      <view>
                        <image :src="item.avatar"
                               style="width: 40px;height: 40px;border-radius: 20px;margin: 10px;"></image>
                      </view>

                      <view style="display: flex;flex-direction: column;">
                        <text class="font-size-26 d-block "
                              style="flex: 1;height: 20px;line-height: 20px;color: #000000;font-weight: 700;margin-top:12px;margin-left:0px;">{{item.nickname}}
                        </text>

                        <view style="display: flex;">
                          <view class="font-size-26 d-block "
                                style="flex: 1;height:14px;width: 14px;margin-left:0px;margin-top:-12px;display: flex">
                            <image src="/static/follow/gendan_u.png"  style="height:14px;width: 14px;margin-top: -14px;"></image>
                          </view>
                          <view class="font-size-26 d-block "
                                style="flex: 1;height:14px;width: 14px;margin-left:0px;margin-top:-12px;display: flex">
                            <view style="height:14px;width: 14px;margin-top: -14px;color: #000000;">3/500</view>
                          </view>

                        </view>



                      </view>


                    </view>

                    <view>
                      <view style="background: #3348F6;border-radius: 12px;margin: 8px;font-size: 14px;
                      padding-top: 2px;padding-bottom: 2px;
                      padding-left: 10px;padding-right: 10px;"   @click="followFn(item.id)">{{$t("follow.followbtn")}}</view>
                    </view>




                  </view>


                  <text class="d-block font-size-44 font-weight-bold mt-16 "
                        style="margin-left: 4px;color: #25A750;">
                    {{item.winRate}}%
                  </text>
                </view>

                <view style="border-top: 10px;background: #eaeaea;width: 100%;height: 1rpx;margin-top: 5px;"></view>

                <view  style="display: flex;justify-content: space-around;margin-top: 10px;">
                  <view style="display: flex;flex-direction: column;flex: 1;">
                    <view style="color: #ffffff;font-size: 15px;">+{{item.earningRate}}%</view>
                    <view style="color: #8B909C;font-size: 14px;">{{$t("follow.d_roi_30")}}</view>
                  </view>
                  <view style="display: flex;flex-direction: column;flex: 1;">
                    <view style="color: #ffffff;font-size: 15px;">+{{item.totalRate}}%</view>
                    <view style="color: #8B909C;font-size: 14px;">{{$t("follow.roi")}}</view>
                  </view>
                  <view style="display: flex;flex-direction: column;flex: 1;">
                    <view  style="color: #ffffff;font-size: 15px;" v-if="item.income > 0">+{{item.income}}</view>
                    <view  style="color: #ffffff;font-size: 15px;" v-else>{{item.income}}</view>
                    <view style="color: #8B909C;font-size: 14px;">{{$t("follow.totalReturn")}}</view>
                  </view>
                </view>
                <view style="width: 100%;height: 30px;">

                </view>


              </view>
            </view>


          </swiper-item>
        </swiper>

      </view>
    </view>

    <view class="mt-40 px-30" style="background: #000000;border-top: 0px solid #242424;">
      <view style="color: #ffffff;font-weight: 700;font-size: 18px;text-align: left;margin-left: 10px;">{{$t("derivatives_elite_trader")}}</view>
      <view class="mt-0 high-quality-project">
        <swiper style="height: 310rpx;" :acceleration="true" :display-multiple-items="1" :indicator-dots="false"
                @change="gupiaoSwiperChange" indicator-color="rgba(255, 255, 255, 0.6)"
                indicator-active-color="rgba(7, 193, 96, 0.7)" :autoplay="false" :circular="false">
          <swiper-item v-for="(item,index) in forexTraderList" class="swiper-item8"
                       style="display: flex;justify-content: center;border-radius: 10px;">


            <navigator
                class="high-quality-project-item text-center overflow-hidden w-100 pt-40 swiper-item8"
                style="box-sizing: border-box;height: 500rpx;" open-type="reLaunch"
                :url="`/pages/forex?currency_name=${item.code}`">


              <view style="background: #f7f7f7;margin:0px;margin-right: 10px;border-radius: 10px;margin-left: 8px;height: 500rpx;">
                <view class="text-left pl-10 text-white" style="margin-top: -30rpx;">
                  <view style="display: flex;justify-content: space-between;">

                    <view  style="display: flex;">

                      <view>
                        <image src="/static/follow/avatar.jpg"
                               style="width: 40px;height: 40px;border-radius: 20px;margin: 10px;"></image>
                      </view>

                      <view style="display: flex;flex-direction: column;">
                        <text class="font-size-26 d-block "
                              style="flex: 1;height: 20px;line-height: 20px;color: #ffffff;font-weight: 700;margin-top:12px;margin-left:0px;">Tungpham
                        </text>

                        <view style="display: flex;">
                          <view class="font-size-26 d-block "
                                style="flex: 1;height:14px;width: 14px;margin-left:0px;margin-top:-12px;display: flex">
                            <image src="/static/follow/gendan_u.png"  style="height:14px;width: 14px;margin-top: -14px;"></image>
                          </view>
                          <view class="font-size-26 d-block "
                                style="flex: 1;height:14px;width: 14px;margin-left:0px;margin-top:-12px;display: flex">
                            <view style="height:14px;width: 14px;margin-top: -14px;color: #ffffff;">3/500</view>
                          </view>

                        </view>



                      </view>


                    </view>

                    <view>
                      <view style="background: #3348F6;border-radius: 12px;margin: 8px;font-size: 14px;
                      padding-top: 2px;padding-bottom: 2px;
                      padding-left: 10px;padding-right: 10px;">{{$t("follow.followbtn")}}</view>
                    </view>




                  </view>


                  <text class="d-block font-size-44 font-weight-bold mt-16 "
                        style="margin-left: 4px;color: #25A750;">
                    13.44%
                  </text>
                </view>

                <view style="border-top: 10px;background: #eaeaea;width: 100%;height: 1rpx;margin-top: 5px;"></view>

                <view  style="display: flex;justify-content: space-around;margin-top: 10px;">
                  <view style="display: flex;flex-direction: column;flex: 1;">
                    <view style="color: #ffffff;font-size: 15px;">+9.48%</view>
                    <view style="color: #8B909C;font-size: 14px;">{{$t("follow.d_roi_30")}}</view>
                  </view>
                  <view style="display: flex;flex-direction: column;flex: 1;">
                    <view style="color: #ffffff;font-size: 15px;">+3.74%</view>
                    <view style="color: #8B909C;font-size: 14px;">{{$t("follow.roi")}}</view>
                  </view>
                  <view style="display: flex;flex-direction: column;flex: 1;">
                    <view  style="color: #ffffff;font-size: 15px;">+408.51</view>
                    <view style="color: #8B909C;font-size: 14px;">{{$t("follow.totalReturn")}}</view>
                  </view>
                </view>
                <view style="width: 100%;height: 30px;">

                </view>


              </view>
            </navigator>


          </swiper-item>
        </swiper>

      </view>
    </view>

    <el-dialog
        :title="title"
        :visible.sync="showModel"
        width="80%"
        top="320px"
        style="border-radius: 8px;"
        >
      <span>{{content}}</span>
      <span slot="footer" style="display: flex;justify-content: right;">


    <view @click="showModel = false"  style="background: #242424;color: #ffffff;width: 60px;height: 30px;margin: 5px;
    text-align: center;line-height: 30px;border-radius: 16px;">{{$t("follow.thinkagain")}}</view>


    <view type="primary" @click="copyTradeFn"
               style="background: #c5ff30;color: #000000;width: 60px;height: 30px;margin: 5px;text-align: center;
               line-height: 30px;border-radius: 16px;">{{$t("follow.confirm1")}}</view>


  </span>
    </el-dialog>

    <!-- 自定义tabbar -->
    <followTabbar :current-page="0" style="margin-bottom:0px;" v-if="isios"/>
    <followTabbar :current-page="0" v-else/>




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
import followTabbar from "@/components/common/tabbar/followTabbar.vue"
import Image from "../component/image/image.vue";


export default {
  data() {
    return {
      traderId:"",
      showModel:false,
      title:this.$t("follow.followreminder"),
      content:this.$t("follow.followreminderContent"),
      currentNav:0,
      isSwap:true,
      isios: false,
      showWalletAddress: "",
      homeStockForexList: [],
      futureTraderList:[],
      forexTraderList: [],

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
      currentTab: 0,
      lang: '',
      swiper: [
        {image: "http://h5.ymkuzhan.com/follow/zh.jpg"},
      ],
      swiperList: [
        {img: "http://h5.ymkuzhan.com/4e/1.png"},
        {img: "http://h5.ymkuzhan.com/4e/2.png"},
        {img: "http://h5.ymkuzhan.com/4e/3.png"},
        {img: "http://h5.ymkuzhan.com/4e/4.png"},
        {img: "http://h5.ymkuzhan.com/4e/5.png"}
      ],
      activeHighQualityProject: 0,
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
      getQuotationInterval: null,

      showUpdate: false,
      downProgress: 0,
      tempFilePath: null,
      downType: 'wgt',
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
    followTabbar,
  },

  onLoad() {
    uni.setNavigationBarTitle({
      title: this.$store.state.site_name
    })
    uni.hideLoading();
    this.getFutureTraderList();
    this.getForexTraderList();
    this.getNews();

  },
  onShow() {
    this.isios = this.isiOSFn();
    uni.hideLoading();

    this.lang = uni.getStorageSync("lang")||"en";

    this.token = uni.getStorageSync("token");
    if (!this.token || this.token.length < 10) {
      this.iURL = "/pages/common/login"
    } else {
      this.iURL = "/pages/setting/left_menu"
    }

    let token = uni.getStorageSync("token");


    this.setDefaultLang();
    this.changeTab(1);


    if (localStorage.getItem("walletAddress")) {
      this.showWalletAddress = localStorage.getItem("walletAddress");
    }


    if (this.lang.value=="en"||this.lang=="en") {
      this.swiper = [
        {image: "http://h5.ymkuzhan.com/follow/en.jpg"},
      ]
    }


  },
  methods: {
    followFn(id){
      this.traderId= id;
       this.showModel = true;
    },
    copyTradeFn(){
      this.showModel= false;
      this.$utils.jump("/pages/follow/follow?traderId="+this.traderId);
    },
    isiOSFn() {
      let userAgent = navigator.userAgent;
      console.log("userAgent==>" + userAgent);
      return /iPad|iPhone|iPod/.test(userAgent);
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
      console.log("返回首页....");
      uni.switchTab({
        url: '/pages/index/index'
      })
    },

    financialFn() {
      uni.switchTab({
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

    contactUsFn() {
      window.open(this.service_url);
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

    changeTab(itemId) {
      this.currentTab = itemId;

    },

    //获取个人信息
    getUserInfo() {
      this.$u.api.setting.getUserInfo().then(res => {
        this.$store.commit('refreshUser', res.message)
      })
    },



    // 获取首页公告
    getNews() {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.news=[];
      that.$https.initData({
        url: 'uc/announcement/page?pageNo=1&pageSize=8&lang='+lang,
        type: 'POST'
      }, (res, msg) => {
        let newsList = res.data;
        for (let item  of newsList){
          let title= item.title;
          that.news.push(title);
        }
        console.log("新闻==>"+JSON.stringify(that.news));
      })
    },
    getForexTraderList() {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.news=[];
      that.$https.initData({
        url: 'uc/getForexTraderList',
        type: 'GET'
      }, (res, msg) => {
        that.forexTraderList = res.data;

        console.log("futureTraderList==>"+JSON.stringify(that.futureTraderList));
      })
    },

    getFutureTraderList() {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.news=[];
      that.$https.initData({
        url: 'uc/getFutureTraderList',
        type: 'GET'
      }, (res, msg) => {
        that.futureTraderList = res.data;

        console.log("futureTraderList==>"+JSON.stringify(that.futureTraderList));
      })
    },

    gupiaoSwiperChange(e) {
      this.activeGupiaoDot = e.detail.current;
    },
    changeNavSort(opt, index, listName) {
      let data = JSON.parse(JSON.stringify(this[opt]))
      //先将其所有的都置为none
      data.forEach((el, ii) => {
        if (ii != index) el.sort = 'none'
      })
      if (data[index].sort == 'none') {
        data[index].sort = 'up'
      } else if (data[index].sort == 'up') {
        data[index].sort = 'down'
      } else if (data[index].sort == 'down') {
        data[index].sort = 'none'
      }
      this[opt] = data
      this.sort(listName)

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
    //根据数字政府判断颜色
    num2Color(num) {
      num = num + ''
      if (num.includes("%")) {
        num = num.slice(0, num.length - 1)
      }
      num = +num
      if (num >= 0) {
        return '#15be97'
      } else {
        return '#ff415b'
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
  background: #ffffff;
}

// .home {
// 	background-image: url('./../../static/image/icon/home-bg.png');
// 	background-repeat: no-repeat;
// 	background-size: 100% 375rpx;
// 	padding-bottom: 50rpx;
// 	width: 100vw;
// 	overflow: hidden;
// 	padding-top: var(--status-bar-height);
// }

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


//.high-quality-project {
//	.high-quality-project-item {
//		//border-radius: 20rpx;
//		width: 96%;
//		text-align: center;
//		padding-top: 40rpx;
//		height: 390rpx;
//		//background-color: $uni-color-black;
//		color: white;
//
//		.hige-quality-project-sskc {
//			@extend .linear-gradient-green;
//			font-size: 24rpx;
//			color: #fff;
//			height: 40rpx;
//			line-height: 40rpx;
//			padding: 0 18rpx;
//			border-radius: 10rpx 0 10rpx 0;
//			display: block;
//			position: absolute;
//			left: 0;
//			top: 0;
//		}
//	}
//}


.high-quality-project2 {
  .high-quality-project-item {
    border-radius: 20rpx;
    width: 96%;
    text-align: center;
    padding-top: 40rpx;
    height: 290rpx;
    background-color: #FFFFFF;
    color: white;
    border-radius: 10px;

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
      height: 50rpx;
      line-height: 50rpx;
      text-align: center;
      border-radius: 10rpx;
      background-color: #15be97;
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
  padding: 15px;

  .popup-list-item {
    height: 40px;
    line-height: 40px;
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
      background-color: #ffffff;
    }

    &.active {
      background-color: #ffffff;

      &:after {
        content: "";
        width: 40rpx;
        height: 40rpx;
        background-image: url('../../static/uzx/icon_coin_select_yes.png');
        background-size: cover;
        position: absolute;
        right: 80rpx;
        top: 50%;
        margin-top: -20rpx;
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
  width: 90px;
  border-width: 12px;
  padding-bottom: 8px;
  //border-bottom: 2px solid #ffffff;
}

.normalTab {
  width: 90px;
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
  border: 1px solid #c0dd2b;
  border-radius: 20px;
  text-align: center;
}

.bib {

  background-clip: text;
  text-fill-color: transparent;
  text-align: center;
}

.currentTab {
  background: #ffffff;
  padding-left: 5px;
  padding-right: 5px;
  padding-top: 5px;
  padding-bottom: 5px;
  width: 100%;
  color: #000000;
  width: auto;


}


.currentTabLine {
  background: #ffffff;
  padding-top: 4px;
  height: 3px;
  line-height: 3px;
  color: #000000;
  width: 20px;
  border-bottom: 2px solid #000000;
  padding-bottom: 3px;
  border-bottom-width: 3px;

}

.normalTab2024 {
  background: #ffffff;
  color: #8B909C;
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
  background: #242424;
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
  color: #909090;
  font-size: 16px;
  font-weight: 700;
}

.uni-swiper-item-in-active {
  background: transparent;
}
</style>
