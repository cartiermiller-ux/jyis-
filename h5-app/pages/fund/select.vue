<template>
  <view class="" style="overflow-x: hidden;">


    <u-navbar :title="$t('home.recharge')"  showback="true" :custom-back="back">
      <navigator url="/pages/fund/recharge_logs" slot="right" style="color: #2A64FB;">
        <image src="/static/icon_to_all.png" style="width: 42rpx; height: 42rpx;"></image>
      </navigator>
    </u-navbar>


    <view class="px-36 py-30">
      <u-search placeholder="" input-align="left" :show-action="false" @change="search"

                v-model="keyword"></u-search>
    </view>
    <view class="mx-36">



      <view class="item"  style="border-bottom: none;"
            v-for="item in coinList" :key="Math.random()" :class="{'cannot':!item.status}" @click="jump(item)">
        <view class="d-flex text-white align-items-center">
          <image :src="'http://h5.ymkuzhan.com'+item.logo" style="width: 58rpx; height: 58rpx;"></image>
          <text class="font-size-32 ml-18" style="color: #ffffff;">{{item.name}}</text>
        </view>
        <view class="type">
            <image src="/static/jt.png" style="width: 20px;height: 20px;"></image>
        </view>
      </view>


      <view class="item"  style="border-bottom: none;"  v-if="false"
            @click="jump({type:'BankCard'})">
        <view class="d-flex text-white align-items-center">
          <image src="/static/image/icon/buycoin1.png" style="width: 58rpx; height: 58rpx;"></image>

          <text class="font-size-32 ml-18" style="color: #ffffff;">{{$t('c2c.bankcard')}}</text>

        </view>
        <text class="type" v-if="false"></text>
      </view>







      <view style="color:#ff8a00;margin-top: 20px;background-color: rgba(255, 138, 0, 0.08);padding: 10px;border-radius: 8px;"  v-if="false">
        {{$t('cz_tipA')}}
      </view>
    </view>


  </view>


</template>

<script>
	// 选择币种
	import Value from "../../uni_modules/uview-ui/components/u-text/value";
  import Image from "../component/image/image.vue";

  export default {
    components: {Image, Value},
		data() {
			return {
        cs:"",//客服地址
        lang:'',
				url:'',
				keyword:'',
				coinList:[]
			};
		},
		onLoad(options) {
			this.url = options.url;
			//this.coinList=this.$store.state.coins;
      this.lang = uni.getStorageSync('lang') || 'en';

		},
    onShow() {
      let token = uni.getStorageSync("token");
      //判断是否登录是否过期
      this.$https.initDataToken({
        url: 'uc/checkLogin',
        type: 'POST'
      }, (res, msg) => {
        console.log("判断是否登录是否过期===>" + JSON.stringify(res));
        let data = res.data;
        data= data.data;

        if (data == false || token === null || token.length < 10) {
          uni.redirectTo({
            url: '/pages/common/login'
          })
        }
      })
      //
      this.$https.initData({
        url: 'uc/api/home/findAllWallets',
        type: 'POST',
      }, (res, msg) => {
        this.coinList= res.data;
        for (let item of this.coinList){
          if (item.name=='USDT'){
            item.image=require('static/image/icon/icon-USDT.png');
          }
          if (item.name=='ETH'){
            item.image=require('static/image/icon/icon-ETH.png')
          }
          if (item.name=='BTC'){
            item.image=require('static/image/icon/icon-BTC.png')
          }
        }
      })

      this.$https.initData({
        url: 'uc/getCS',
        type: 'GET',
      }, (res, msg) => {
        this.cs= res.data;
      })
    },
		methods:{

      back() {
        uni.switchTab({
          url: '/pages/index/index'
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
          window.location.href = this.cs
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
page{
  background: #000000;
}
.item{
	@extend .d-flex,.align-items-center,.justify-content-between,.py-20;
	border-bottom: 1px solid $uni-color-black;
	&:last-child{
		border-bottom: none;
	}

	.type{
		//background-color: $uni-color-success;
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
