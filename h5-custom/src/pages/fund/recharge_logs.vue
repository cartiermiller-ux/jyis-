<template>
  <view>
    <u-navbar :title="$t('fund.recharge_log')" showback="true"></u-navbar>
    <view class="mx-36">

      <view style="margin: 0px;padding-bottom: 80px;" v-if="currentList.length>0">
        <view class="p-40 box-shadow border-radius-20 mb-20"  style="background: #242424;"
              v-for="item in currentList">

          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{ $t("fund.coinType") }}</text>
            <text class="font-weight-bold" style="color: #fff;"
            >{{item.currencyStr}}</text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{$t("recharge_amount")}}</text>
            <text class="font-weight-bold" style="color: #fff;">{{Number(item.money).toFixed(2)}}&nbsp;<span style="color:#3348f6;margin-left: 3px;">{{item.currencyCode}}</span></text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{$t("transaction.time")}}</text>
            <text class="font-weight-bold" style="color: #fff;">{{item.createdAt}}</text>
          </view>
          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{$t("fund.address")}}</text>
            <text class="font-weight-bold" style="color: #fff;">{{item.address}}</text>
          </view>

          <view class="d-flex-between-center py-10">
            <text class="opacity-50" style="color: #fff;">{{$t("transaction.status")}}</text>


            <text class="font-weight-bold font-size-30"  v-if="item.status==0||item.status==''||item.status==null"
                  style="color: #fff;">{{$t("wait4audit")}}</text>

            <text class="font-weight-bold font-size-30"  v-if="item.status==1"  style="color: #25A750;"
            >{{$t("auditsuccess")}}</text>


            <text class="font-weight-bold font-size-30"  v-if="item.status==-1"  style="color: #ca3f64;"
            >{{$t("auditfail")}}</text>

          </view>

        </view>
      </view>



      <view style="margin: 20px;" v-else>


        <view style="display: flex;justify-content: center;align-items: center;text-align: center;flex-direction: column;margin-top: 40px;">
          <view style="background: transparent;width: 90px;height: 90px;display: flex;justify-content: center;align-items: center;text-align: center">
            <img src="@/static/image/svg/empty.png" style="background: transparent;text-align: center;width:60px;height: 60px;">
          </view>
          <view  style="color: #ffffff;font-size: 20px;font-weight: 500;margin-top: 20px;">{{$t("oops")}}</view>

        </view>

      </view>





    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      data: [],
      page: 1,
      limit: 99999999,
      canGet: true,
      currentList:[],
    };
  },
  onLoad() {
    this.data = []
    this.getList()
  },
  methods: {
    async getList() {


      this.$https.initDataToken({
        url: 'uc/api/home/getRechargeOrderList',
        type: 'POST'
      }, (res, msg) => {
        let data= res.data;
        data= data.data;
        this.currentList=data;
        for (let item of this.currentList){
          let usdtType=item.usdtType;
          let cashtype=item.cashtype;

            item.currencyStr=usdtType+"("+cashtype+")";
            //item.currencyCode=currency;


          let address = item.address;
          if (address.length>16){
            let len= address.length;
            let first= address.slice(0,8);
            let last =address.slice(len-8);

            item.address= first+"..."+last;

          }


        }

      })






    },
    // getRechargeLog() {
    // 	const coins = this.$store.state.coins
    // 	if (!this.canGet) return
    // 	this.$u.api.wallet.getRechargeLog(this.page, this.limit).then(res => {
    // 		const data = res.message
    // 		if (data.total == this.data.length) {
    // 			this.canGet = false
    // 		} else {
    // 			let list = data.data.map(item => {
    // 				const obj = coins.find(el => item.currency_id == el.id)
    // 				item.amount = Number(item.amount).toFixed(2)
    // 				item.currency_image = obj.image,
    // 					item.type = 1
    // 				return item
    // 			})

    // 			this.data = this.data.concat(list)
    // 		}
    // 	})
    // },
    // getWithdrawList() {
    // 	const coins = this.$store.state.coins
    // 	if (!this.canGet) return
    // 	this.$u.api.wallet.getWithdrawList(this.page, this.limit).then(res => {
    // 		const data = res.message
    // 		if (data.total == this.data.length) {
    // 			this.canGet = false
    // 		} else {
    // 			let list = data.data.map(item => {
    // 				const obj = coins.find(el => item.currency_id == el.id)
    // 				item.amount = Number(item.amount).toFixed(2)
    // 				item.currency_image = obj.image,
    // 					item.type = 0
    // 				return item
    // 			})

    // 			this.withdrawList = this.withdrawList.concat(list)
    // 		}
    // 	})
    // },
  },
  onReachBottom() {
    //this.getRechargeLog()
  },
  filters: {

  }
}
</script>

<style lang="scss" scoped>
.bg-black{
  background-color: #f1f1f1 !important;
}
page{
  background: #000000;
}
.type {
  background-color: rgba(33, 193, 146, .2);
  border-radius: 18rpx;
  color: #028a62;
  font-size: 20rpx;
  height: 36rpx;
  line-height: 36rpx;
  padding: 0 24rpx;
}
</style>
