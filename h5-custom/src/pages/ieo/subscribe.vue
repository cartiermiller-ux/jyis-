<template>
	<view class="text-white">
		<u-navbar :title="i18n.applySubscription"  showback="true"></u-navbar>
		<view class="m-30">
			<view class="p-30 box-shadow border-radius-20 bg-black">
				<text class="d-block font-size-32 pb-20 u-border-bottom" style="color: #000000;">{{project.projectName}}</text>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-50 font-size-24"  style="color: #000000;">{{i18n.subscribeCurrency}}</text>
					<view class="d-flex align-items-center">
						<text
							class="font-weight-bold font-weight-bold mr-12"  style="color: #000000;">{{currencys[currentCurrencyIndex].name}}</text>
						<u-icon name="arrow-down"></u-icon>
					</view>
					<u-action-sheet :list="currencys" v-model="showSelectCurrency" @click="selectCurrency">
					</u-action-sheet>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-50 font-size-24"  style="color: #000000;">{{i18n.issuancePrice}}</text>
					<text class="font-weight-bold font-weight-bold"  style="color: #000000;">
						1 {{project.coin}} = {{issuancePrice + ' ' + currencys[currentCurrencyIndex].name}}
					</text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-50 font-size-24"  style="color: #000000;">{{i18n.totalIssuance}}</text>
					<text
						class="font-weight-bold font-weight-bold"   style="color: #000000;">{{project.allCount + ' ' + project.coin}}</text>
				</view>
				<view class="d-flex mt-20 justify-content-end">
					<navigator :url="`/pages/common/webView?url=${project.link}`" class="opacity-50 font-size-24">
						{{i18n.website}}</navigator>
					<navigator :url="`/pages/common/webView?url=${project.link}`" class="opacity-50 font-size-24 ml-20">
						{{i18n.whitePaper}}</navigator>
				</view>
			</view>
			<view class="p-30 box-shadow border-radius-20 mt-40  bg-black">
				<text class="d-block font-size-32 pb-20 u-border-bottom"  style="color: #000000;">{{i18n.subscriptionCycle}}</text>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-50 font-size-24"  style="color: #000000;">{{i18n.shengou}}</text>
					<text class="font-weight-bold font-weight-bold"  style="color: #000000;">{{project.startTime}}</text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-50 font-size-24"  style="color: #000000;">{{i18n.finish}}</text>
					<text class="font-weight-bold font-weight-bold"  style="color: #000000;">{{project.endTime}}</text>
				</view>
			</view>
			<view class="p-30 box-shadow border-radius-20 mt-40  bg-black">
				<text class="d-block font-size-32 pb-20 u-border-bottom"  style="color: #000000;">{{i18n.projectDetails}}</text>
				<view class="mt-20">
					<view class="" v-html="project.content"  style="color: #000000;"></view>
				</view>
			</view>
		</view>
		<view class="footer">
			<button class="warning-button font-size-28 connect_btn"
              @click="showSubscribe=true"  style="color: #ffffff;background: #3348f6">{{i18n.applySubscription}}</button>
		</view>

		<u-popup v-model="showSubscribe" mode="center" length="80%" :border-radius="20"
             contentBackgroundColor="transparent" :mask-custom-style="{background: 'rgba(0, 0, 0, 0.8)'}">
			<view class="p-30">
				<input type="digit" inputmode="decimal" v-model="amount" class="ieo-input" placeholder-style="color:#909090;"
               :placeholder="i18n.p_applicationsNumber" @input="input">

				<view class="d-flex-between-center mt-20">
					<text class="opacity-80 font-size-24"   style="color: #000000;">{{i18n.needToPay}}</text>
					<text class="font-weight-bold font-weight-bold"   style="color: #000000;">{{needPay}}<span style="color: #000000;font-weight: normal;margin-left: 3px;">USDT</span></text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-80 font-size-24"  style="color: #000000;">{{i18n.currentBalance}}</text>
					<text class="font-weight-bold font-weight-bold"  style="color: #000000;">{{project.userBalance}}<span style="color: #000000;font-weight: normal;margin-left: 3px;">USDT</span></text>
				</view>
				<view class="d-flex-between-center mt-20">
					<text class="opacity-80 font-size-24"   style="color: #000000;">{{i18n.issuancePrice}}</text>
					<text class="font-weight-bold font-weight-bold"  style="color: #000000;">
						1 {{project.coin}} = {{issuancePrice + ' ' + currencys[currentCurrencyIndex].name}}
					</text>
				</view>
				<button class="warning-button font-size-24 mt-30 connect_btn" @click="submit"
                style="color: #fff;">{{i18n.subscribe}}</button>
			</view>
		</u-popup>
	</view>
</template>

<script>
	export default {
		data() {
			return {
        lang:uni.getStorageSync('lang'),
				project_id: 0,
				project: {},
				currentCurrencyIndex: 0,
				currencys: [],
				showSelectCurrency: false,
				showSubscribe: false,
				balance: {},
				needPay:0,
				amount:null,
        coins: [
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
          }
        ],
			};
		},
		onLoad(options) {
			const {
				project_id
			} = options
			if (!project_id) {
				this.$utils.showToast(this.$t("common.paramsWrong"))
				setTimeout(() => {
					uni.navigateBack({
						delta: 1
					})
				}, 1000)
				return
			}
			this.project_id = project_id

			this.currencys = this.coins.filter(item => item.subName != "OMNI").map(el => {
				el.text = el.name
				return el
			})
		},
		onShow() {
			this.getProjectDetail()
			this.getWalletDetail()
		},
		methods: {
			getProjectDetail() {
        this.$https.initDataToken({
                url: 'uc/ieo/detail?id='+this.project_id,
                type: 'GET'
              }, (res, msg) => {

					    this.project = res.data.data;
          console.log(JSON.stringify(this.project));
				})
			},
			selectCurrency(index) {
				this.currentCurrencyIndex = index
				this.getWalletDetail()
			},
			getWalletDetail() {
				// const {
				// 	project,
				// 	currencys,
				// 	currentCurrencyIndex
				// } = this
				// const currency_id = currencys[currentCurrencyIndex].id
				// //this.$u.api.market.getWalletDetail(currency_id, 'change').then(res => {
        // let data={currency:currency_id,type:'change'};
        // this.$https.initDataToken({
        //   url: 'wallet/detail',
        //   type: 'POST',
        //   data
        // }, (res, msg) => {
				// 	this.balance = res
				// })
			},
			input(e){
				const val = Number(e.detail.value)
				this.needPay = parseFloat((val * this.issuancePrice).toFixed(8))
			},
			submit(){
				this.$u.throttle(()=>{
					const {amount,currencys,currentCurrencyIndex,needPay:price,project_id,balance,i18n} = this
					if(!amount || !this.$u.test.amount(amount)){
						return this.$utils.showToast(i18n.p_number)
					}
					if(price > Number(balance.earn_balance)){
						return this.$utils.showToast(i18n.insufficientBalance)
					}
					const pay_currency = currencys[currentCurrencyIndex].id
					//this.$u.api.ieo.subscribeIEO(project_id,amount,pay_currency,price).then(res=>{
           //let data={project_id:project_id,amount:amount,pay_currency:pay_currency,price:price,lang:uni.getStorageSync("lang")};
            this.$https.initDataToken({
              url: 'uc/ieo/submitOrder?project_id='+project_id+'&amount='+amount+'&lang='+this.lang,
              type: 'POST',
              //data
            }, (res, msg) => {
              let data=res.data;
              //data= data.data;

              console.log("订购返回==>"+JSON.stringify(res));
              let code=data.code;
              console.log("res.message==>"+data.message);
              if (code==0){
                this.$utils.showToast(data.message)
                this.showSubscribe = false;
                setTimeout(()=>{
                	uni.navigateBack({
                		delta:1
                	})
                },1200)
              }else{
                this.$utils.showToast(data.message);
                //this.showSubscribe = false;
              }
            console.log("订购返回==>"+JSON.stringify(res));

					})
				},1200)

			}
		},
		computed: {
			i18n() {
				return this.$t("ieo")
			},
			issuancePrice() {
				const {
					project,
					currencys,
					currentCurrencyIndex
				} = this
				switch (currencys[currentCurrencyIndex].name) {
					case 'USDT':
						return project.price;
					case 'BTC':
						return project.btc_price || 0;
					case 'ETH':
						return project.eth_price || 0;
				}
				return project.price;
			}
		},
	}
</script>

<style lang="scss" scoped>
	body,
	page,
	html {
    background: #ffffff;
		padding-bottom: 120rpx;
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

	.ieo-input {
    height: 40px;
    line-height: 40px;
		border: 2rpx solid #eee;
		border-radius: 10rpx;
		display: block;
		padding: 10rpx;
		font-weight: bold;
    color: #000000;
		.input-placeholder {
			font-size: 22rpx;
			color: rgba(51, 51, 51, 0.4);
			font-weight: normal;
		}
	}
  .connect_btn{
    background: -webkit-gradient(linear, left top, right top, color-stop(10%, #3348f6), color-stop(55.21%, #3348f6), to(#3348f6));
    background: -webkit-linear-gradient(left, #3348f6 10%, #3348f6 55.21%, #3348f6 100%);
    background: -o-linear-gradient(left, #3348f6 10%, #3348f6 55.21%, #3348f6 100%);
    background: linear-gradient(90deg, #3348f6 10%, #3348f6 55.21%, #3348f6 100%);
    border-radius: 20px;
  }
</style>
