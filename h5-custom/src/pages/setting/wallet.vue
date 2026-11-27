<template>
	<view class="text-white">
		<u-navbar :title="$t('setting.wallet')" showback="true">
			<!-- <view slot="right" class="nav-right text-333" @click="showFilter=true">
				<text>全部</text>
				<text class="iconfont icon-shaixuan"></text>
			</view> -->
		</u-navbar>

		<view class="mx-30">
			<button class="add-new-account-btn connect_btn" @click="$utils.navigateTo('/pages/setting/addWallet')" style="color: #000000;">
				<text class="iconfont icon-jia1 mr-20"></text>
				<text style="font-weight: 600;">{{$t("setting.addNewAccount")}}</text>
			</button>

			<view class="list">
				<!-- <view class="d-flex opacity-50">
					<text class="font-size-32">{{$t("common.edit")}}</text>
					<text class="font-size-32 ml-30">{{$t("common.delete") | removeSpace}}</text>
				</view> -->
				<block v-if="list.length">
					<view class="item" v-for="item in list" :key="item.id">
						<view class="d-flex align-items-center">
							<image :src="item.uploadPic" class="image"></image>
							<view style="flex: 1;width: 500rpx;">
								<text class="font-size-32 font-weight-bold d-block mt-0" style="color: #ffffff;">{{$t('fund.coinType')}}: {{item.coin}}

                </text>

								<text class="font-size-28 text-error font-weight-bold d-block mt-12" style="word-wrap:break-word;color: #fff;">{{$t('fund.address')}}: {{item.addressA}}</text>
                <text class="font-size-28 text-error font-weight-bold d-block mt-12" style="word-wrap:break-word;color: #fff;">{{item.addressB}}</text>
							</view>
              <view>
                <image src="/static/edit.png" style="width: 30px;height: 30px;" @click="editFn(item.id)"></image>
              </view>
						</view>

						<view class="d-flex-between-center pt-20 mt-20 u-border-top" v-if="false">
							<view class="d-flex w-50">
								<text class="font-size-28 opacity-50 mr-28" style="color: #fff;">{{$t("setting.totayIncome")}}</text>
								<text class="font-size-28" style="color: #fff;"> </text>
							</view>
							<view class="d-flex w-50 text-right">
								<text class="font-size-28 opacity-50 mr-28" style="color: #fff;">{{$t("setting.totalIncome")}}</text>
								<text class="font-size-28" style="color: #fff;"> </text>
							</view>
						</view>


					</view>
				</block>
				<default-page v-else></default-page>
			</view>
		</view>

		<!-- <u-popup v-model="showFilter"  mode="right" length="86%" border-radius="0" :title="$t('common.filter')">
			<view class="mx-30 popup-filter">
				<view class="">
					<text class="d-block font-size-28 mb-20">币种选择</text>
					<view class="d-flex flex-wrap">
						<text class="item" :class="currentCurrency == 0 ? 'active' : ''" @click="selectCurrencyFunc({id:0,name:'全部'})">全部</text>
						<text class="item" v-for="item in currencyList" :class="currentCurrency == item.id ? 'active' : ''" @click="selectCurrencyFunc(item)">{{item.name}}</text>
					</view>
				</view>
			</view>
			<view class="popup-filter-btns">
				<button class="secondary-button btn">{{$t("common.reset")}}</button>
				<button class="error-button btn">{{$t("common.confirm")}}</button>
			</view>
		</u-popup> -->
	</view>
</template>

<script>
	export default {
		data() {
			return {
				showFilter:false,
				legal:[],
				list:[
					{
						id:1,
						coinType:"CNY",
						receiveType:"微信",
						username:"迷糊先生",
						account:"qlwelqje222",
						todayIncome:0,
						totalIncome:100.0
					}
				],
				showAdd:false,
				canGet:true,
				page:1,
				currencyList:[],
				currentCurrency:0,
				originalList:[],
			};
		},
		onShow() {
			this.list = []
			this.originalList = []
			this.canGet = true
			//获取币种列表
			this.getWalletAddressList()
			this.getCurrencyList()
		},

		methods:{
      editFn(id){
        this.$utils.jump("/pages/setting/editWallet?id="+id);
      },
			getCurrencyList(){
				this.$u.api.setting.getCurrencyList().then(res=>{
					this.currencyList = res.message.legal
				})
			},
			getWalletAddressList(){
				if(!this.canGet) return

        this.$https.initDataToken({
          url: 'uc/v2/withdrawWalletList',
          type: 'POST'
        }, (res, msg) => {
          this.originalList =res.data;
          this.originalList= this.originalList.data;
          console.log("钱包地址1023===>"+JSON.stringify(this.originalList));
					if(this.originalList.length == res.total){
						this.canGet = false
					}else{
						this.page++
					}
					if(this.currentCurrency == 0){
						this.list = this.originalList
					}
          if (this.list&&this.list.length>0){
             for (let  item  of  this.list){
                  let address= item.address;
               if (address&&address.length>0&&address.length <=19) {
                 item.addressA= address;
               }
                  if (address&&address.length>19){
                    let addressA=address.substring(0,18);
                    item.addressA= addressA;
                  }
                 if (address&&address.length>19){
                    let addressB=address.substring(18,address.length-1);
                    item.addressB= addressB;
                 }
             }
          }

				})
			},
			selectCurrencyFunc(item){
				this.$u.throttle(()=>{
					this.currentCurrency = item.id
					this.currentCurrencyName = item.name
					setTimeout(()=>{
						this.showFilter = false
					},300)
				},600)
			}
		},
		watch:{
			currentCurrency(val){
				if(val == 0){
					this.list = this.originalList
				}else{
					this.list = this.originalList.filter(item => item.currency == val)
				}

			}
		},
		onReachBottom() {
			this.getWalletAddressList()
		}
	}
</script>

<style lang="scss" scoped>
page{
  background: #000000;
}
.nav-right{
	display: flex;
	align-items: center;
	border-radius: 24rpx;
	background-color: #f2f2f9;
	height: 48rpx;
	line-height: 48rpx;
	font-size: 22rpx;
	padding: 0 20rpx;
	.iconfont{
		margin-left: 8rpx;
		font-weight: bold;
		font-size: 22rpx;
	}
}

.add-new-account-btn{
	font-size: 28rpx;
	display: flex;
	align-items: center;
	justify-content: center;
	height: 70rpx;
	line-height: 70rpx;
	background-color: #f2f2f9;
	margin: 0 56rpx;
	border-radius: 35rpx;
	margin-top: 30rpx;
	&::after{
		border: none;
	}
}

.list{
	margin-top: 40rpx;
	.item{
		margin-bottom: 12rpx;
		padding: 30rpx;
		border-radius:16rpx ;
		box-shadow: 0px 0px 8.9px 1.1px rgba(0, 0, 0, 0.05);
		background-color: #242424;
		.image{
			width: 120rpx;
			height: 120rpx;
			margin-right: 20rpx;
			border-radius: 10rpx;
			border: 2rpx solid $uni-color-secondary;
		}
	}
}

.popup-filter{
	.item{
		display: flex;
		align-items: center;
		font-size: 28rpx !important;
		background-color: #ffffff;
		height: 46rpx;
		line-height: 48rpx;
		border: 1px solid #f2f2fa;
		border-radius: 8rpx;
		margin-right: 18rpx;
		margin-bottom: 12rpx;
		padding: 0 12rpx;

		&.active{
			border-color: #c00028;
			color: #c00028;
			background-color: #fff;
		}

		.image{
			width: 28rpx;
			height: 28rpx;
			margin-right: 12rpx;
		}
	}
}

.popup-filter-btns{
	margin: 0 22rpx;
	display: flex;
	justify-content: space-between;
	margin-top: 50rpx;
	.btn{
		width: 47%;
		font-size: 24rpx;
	}
}

.connect_btn{
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #c5ff30), color-stop(55.21%, #c5ff30), to(#c5ff30));
  background: -webkit-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: -o-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: linear-gradient(90deg, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
</style>
