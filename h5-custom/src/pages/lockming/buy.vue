<template>
	<view class="pb-50 text-white">
		<u-navbar  :title="project.title" showback="true"></u-navbar>
		<view class="deposit mt-30 mx-30" style="background:#242424;">
			<view class="d-flex align-items-center">
				<text
					class="d-block font-size-40 mr-10" style="color: #fff;font-weight: 700">{{project.title}}</text>
			</view>
			<view class="mt-10">
				<view class="d-flex align-items-baseline">
					<text class="font-size-32 mr-20" style="color: #fff">{{i18n.get + project.toCoinName}}</text>
				</view>
			</view>
			<view class="earnings-wrap">
				<view class="earnings d-grid-columns-3">
					<view class="">
						<text class="d-block opacity-50"  style="color: #fff">{{i18n.minimumSingleTransaction}}</text>
						<text class="d-block mt-10" style="color: #fff">{{parseFloat(project.minMoney)}}USDT</text>
					</view>
					<view class="">
						<text class="d-block opacity-50"  style="color: #fff">{{i18n.dailyYield}}</text>
						<text class="d-block mt-10"  style="color: #fff">{{project.rate}}%-{{project.rate_max}}%</text>
					</view>
					<view class="">
						<text class="d-block opacity-50"  style="color: #fff">{{i18n.lockUpPeriod}}</text>
						<text class="d-block mt-10" style="color: #fff">{{project.day}}({{i18n.day}})</text>
					</view>
				</view>
			</view>
		</view>
		<view class="m-30">
			<view class="p-30 box-shadow border-radius-20" style="background: #242424;">
				<view class="d-flex-between-center">
					<text class="d-block opacity-50" style="color: #fff;">{{i18n.dividendTime}}</text>
					<text class="text-warning font-weight-bold"  style="color: #fff">{{i18n.daily}}</text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="d-block opacity-50" style="color: #fff;">{{i18n.escrowFunds}}</text>
					<text class="text-warning font-weight-bold"  style="color: #fff">{{i18n.returnOnExpiration}}</text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="d-block opacity-50" style="color: #fff;">{{i18n.redemptionInAdvance}}</text>
					<text class="text-warning font-weight-bold" style="color: #fff">{{project.adanceRedeemFalsify}}%</text>
				</view>
			</view>
			<view class="p-30 box-shadow border-radius-20 mt-30" style="background:#242424;">

        <view class="position-relative">
					<text class="d-block opacity-50" style="color: #fff;">{{i18n.numberOfCoinsDeposited}}(USDT)</text>


          <input type="digit" inputmode="decimal" v-model="amount" class="lockming-input mt-10" :placeholder="$t('ieo.p_number')"
                 style="color: #fff;background: #242424;height: 34px;line-height: 34px;">
					<text class="tag tag-warning position-absolute connect_btn" @click="setAll"
                style="right: 20rpx;bottom: 3px;color: #000;background: #c5ff30;height: 28px;line-height: 28px;vertical-align: center;
                padding-top: -10px;width: 60px;text-align: center;margin-top: -6px;border-radius: 6px;font-weight: 700;">{{i18n.all}}</text>


				</view>

				<view class="d-flex-between-center mt-20">
					<text class="d-block opacity-50" style="color: #fff;">{{i18n.estimatedIncome}}(USDT)</text>
					<text class="text-warning font-weight-bold"  style="color: #fff;">{{project.rate}}%-{{project.rate_max}}%</text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="d-block opacity-50"  style="color: #fff;">{{i18n.availableAssets}}(USDT)</text>
					<text class="text-warning font-weight-bold"  style="color: #fff">{{usdt}}</text>
				</view>
			</view>
		</view>
		<view class="footer">
			<button class="warning-button font-size-28 connect_btn"  style="color: #000;background: #c5ff30"
              @click="submit">{{i18n.subscribe}}</button>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
        usdt:0,
				balance: {},
				project: {},
				amount:null
			};
		},
		onShow() {
			const project = uni.getStorageSync('lockming') || {}
			// 清除storage
			uni.removeStorageSync('lockming')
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


			this.getWalletDetail()
		},
    onLoad(options){
       console.log("ID==>"+options.id);
      this.$https.initData({
        url: 'uc/v2024/lockMining/detail?id='+options.id,
        type: 'GET'
      }, (res, msg) => {
        console.log("产品详情====>"+JSON.stringify(res.data));
        //this.usdt = res.usdt
        this.project = res.data;
        this.project.toCoinName="USDT"
      })
    },
		methods: {
			getWalletDetail() {
				const {
					project,
				} = this;

				const id = project.id;
        this.$https.initDataToken({
              url: 'uc/v2024/lockMining/walletDetail',
              type: 'GET'
            }, (res, msg) => {
          console.log("walletDetail====>"+JSON.stringify(res.data));
					this.usdt = res.data.data;
          this.usdt=Number(this.usdt).toFixed(2);
				})
			},
			submit(){
				this.$u.throttle(()=>{
					const {amount,balance,project,i18n} = this
					if(!amount || !this.$u.test.amount(amount)){
						return this.$utils.showToast(i18n.p_number)
					}
					if(amount < Number(project.save_min)){
						return this.$utils.showToast(i18n.leastSingle + Number(project.save_min))
					}
					if(amount > Number(balance.change_balance)){
						return this.$utils.showToast(i18n.insufficientBalance)
					}

          let data={id:project.id,number:amount};
          const lang = uni.getStorageSync('lang') || 'en'
          this.$https.initDataToken({
            url: 'uc/v2024/lockMiningOrder/submitOrder?money='+amount+'&productId='+project.id+'&lang='+lang,
            type: 'POST',
            data
          }, (res, msg) => {
            let data= res.data;

            if (data.code==0){
                if (lang=="zh"||lang=="zh-CN"){
                  this.$utils.showToast(data.message);
                }else{
                  this.$utils.showToast("Congratulations, you have successfully purchased financial products!");
                }
            }
            setTimeout(()=>{
							uni.navigateBack({
								delta:1
							})
						},1200)


					})
				},1200)

			},
			setAll(){
				this.amount = this.usdt;
			}
		},
		computed: {
			i18n() {
				return this.$t("lockming")
			},
			estimatedIncome(){
				const {balance,project,i18n} = this
				const amount = this.amount ? Number(this.amount) : 0

				return amount * project.day * Number(project.interest_rate) / 100
			}
		}
	}
</script>

<style lang="scss" scoped>
   page{
     background: #000;
   }
	.lockming-input {
		border: 2rpx solid #eaeaea;
		border-radius: 10rpx;
		display: block;
		padding: 10rpx 20rpx;
		font-weight: bold;

		.input-placeholder {
			font-size: 22rpx;
			color: #939393;
			font-weight: normal;
		}
	}

	.footer {
		position: fixed;
		left: 0;
		right: 0;
		bottom: 0;
		@extend .box-shadow;
		padding: 30rpx;
		border-radius: 20rpx 20rpx 0 0;
	}
   .connect_btn{
     background: -webkit-gradient(linear, left top, right top, color-stop(10%, #c0dd2b), color-stop(55.21%, #c0dd2b), to(#c0dd2b));
     background: -webkit-linear-gradient(left, #c0dd2b 10%, #c0dd2b 55.21%, #c0dd2b 100%);
     background: -o-linear-gradient(left, #c0dd2b 10%, #c0dd2b 55.21%, #c0dd2b 100%);
     background: linear-gradient(90deg, #c0dd2b 10%, #c0dd2b 55.21%, #c0dd2b 100%);
     border-radius: 20px;

     //-webkit-background-clip: text;
     //-webkit-text-fill-color: transparent;
     //background-clip: text;
     //text-fill-color: transparent;
     text-align: center;
   }
   .lockming-input:hover,.lockming-input:focus{
     border: 1px solid #939393;
   }
</style>
