<template>
  <view style="background: #ffffff;">


    <van-nav-bar
        :title="$t('home.recharge')"
        left-text="返回"
        right-text="记录"
        left-arrow
        @click-left="onClickLeft"
        @click-right="onClickRight"
    />



    <view class="px-36 py-30">
         <image src="/static/my/recharge_bg.png" style="width: 100%;height: 180px;"></image>
    </view>
    <view class="mx-36">



      <view class="item"  style="border-bottom: none;"
            v-for="item in coinList" :key="Math.random()" :class="{'cannot':!item.status}" @click="jump(item)">
        <view class="d-flex text-white align-items-center">
          <image :src="item.image" style="width: 58rpx; height: 58rpx;"></image>
          <text class="ml-18" style="color: #333333;font-size: 16px;">{{item.name}}</text>
        </view>
        <text class="type"><image src="/static/my/arrow0728.png" style="width: 38rpx; height: 38rpx;"></image></text>
      </view>


      <view class="item"  style="border-bottom: none;"
            @click="jump({type:'BankCard'})">
        <view class="d-flex text-white align-items-center">
          <image src="/static/image/icon/buycoin2.png" style="width: 58rpx; height: 58rpx;"></image>

          <text class="font-size-32 ml-18" style="color: #333333;">{{$t('c2c.bankcard')}}</text>

        </view>
        <text class="type" v-if="false"></text>
      </view>


    </view>


  </view>


</template>

<script>
// 选择币种
import Image from "../component/image/image.vue";

export default {
  components: {Image},
  data() {
    return {
      lang:'',
      url:'',
      keyword:'',
      coinList:[]
    };
  },
  onLoad(options) {
    this.url = options.url;
    this.coinList=[
      {
        name: 'USDT',
        subName: 'TRC20',
        type: "数字货币",
        status: 1,
        id: 23,
        address: "TXz8Tgid9zRKzNyxEnBggNGmzdEjCTuNU5",
        image: require('static/image/icon/icon-USDT.png')
      },
      {
        name: 'ETH',
        type: "数字货币",
        status: 1,
        id: 35,
        address: "0x29CAaD59b7A9cdBcA9905C850622EfAcbCB94Bc3",
        image: require('static/image/icon/icon-ETH.png')
      },
      {
        name: 'BTC',
        type: "数字货币",
        status: 1,
        id: 32,
        address: "33ie5hPoF4thkuk6YWZ9uMR8oiETXynaX9",
        image: require('static/image/icon/icon-BTC.png')
      },
      // {
      // 	name:lang.c2c.bankcard,
      // 	type: "BankCard",
      // 	status: 1,
      // 	id: 32,
      // 	address: "33ie5hPoF4thkuk6YWZ9uMR8oiETXynaX9",
      // 	image: require('static/image/icon/buycoin1.png')
      // }
    ],
    this.lang = uni.getStorageSync('lang') || 'en';

  },
  methods:{
    back() {
      uni.switchTab({
        url: '/pages/mine/index'
      });
    },
    onClickLeft() {
      //location.href='/pages/mine/index';
      window.history.back();
    },
    onClickRight() {
      //location.href="/pages/mine/rechargeRecord";
      uni.navigateTo({
        url: '/pages/mine/rechargeRecord'
      })
    },
    search(e){
      if(e===""){
        this.coinList=this.$store.state.coins;
      }else{
        this.coinList = this.coinList.filter(item => {
          if(item.name.indexOf(e) > -1) return item
        })
      }

    },
    jump(item){

      //充值点击====>{"name":"银行卡","type":"BankCard","status":1,"id":32,"address":"33ie5hPoF4thkuk6YWZ9uMR8oiETXynaX9","
      if (item.type==="BankCard"){
        uni.setStorageSync('selectCoin',item)
        let url = '/pages/dianhui/dianhui2';
        uni.navigateTo({
          url
        })
      }else {
        if (!item.status) return
        uni.setStorageSync('selectCoin', item)
        let url = `/pages/fund/${this.url}`
        uni.navigateTo({
          url
        })
      }
    }
  }

}
</script>

<style lang="scss" scoped>

page,body{
  background: #ffffff;
}
.item{
  background: #ffffff;
  @extend .d-flex,.align-items-center,.justify-content-between,.py-20;
  border-bottom: 1px solid $uni-color-black;
  &:last-child{
    border-bottom: none;
  }

  .type{

    border-radius: 22rpx;
    color: #fff;
    padding: 6rpx 18rpx;
    font-size: 20rpx;
  }
  &.cannot{
    view{
      opacity: .3;
    }
    .type{
      background-color: #d6d6d6;
    }
  }
}
</style>
