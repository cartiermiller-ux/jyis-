<template>
  <view>
    <u-navbar :title="$t('common.log')" showback="true"></u-navbar>

    <view style="margin: 30px;padding-bottom: 80px;" v-if="historyList.length>0 ">
      <view class="p-40 box-shadow border-radius-20 mb-20"  style="background: #f1f1f1;"
            v-for="item in historyList">
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #ffffff;">{{ $t("fund.coinType") }}</text>
          <text class="font-weight-bold" style="color: #ffffff;"
          >{{item.coinName}}</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #ffffff;">{{$t("fund.withdrawNumber")}}</text>
          <text class="font-weight-bold" style="color: #ffffff;">{{Number(item.totalAmount).toFixed(2)}}&nbsp;<span style="color:#3348f6;margin-left: 3px;">{{item.coinName}}</span></text>
        </view>

        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #ffffff;">{{$t("fund.canGetNumber")}}</text>
          <text class="font-weight-bold" style="color: #ffffff;">{{Number(item.arrivedAmount).toFixed(2)}}&nbsp;<span style="color:#3348f6;margin-left: 3px;">{{item.coinName}}</span></text>
        </view>


        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #ffffff;">{{$t("transaction.time")}}</text>
          <text class="font-weight-bold" style="color: #ffffff;">{{item.createTime}}</text>
        </view>
        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #ffffff;">{{$t("fund.address")}}</text>
          <text class="font-weight-bold" style="color: #ffffff;">{{item.address}}</text>
        </view>

        <view class="d-flex-between-center py-10">
          <text class="opacity-50" style="color: #ffffff;">{{$t("transaction.status")}}</text>


          <text class="font-weight-bold font-size-30"  v-if="item.status==0||item.status==''||item.status==null"
                style="color: #ffffff;">{{$t("wait4audit")}}</text>

          <text class="font-weight-bold font-size-30"  v-if="item.status==1"  style="color: #35AD7A;"
          >{{$t("auditsuccess")}}</text>


          <text class="font-weight-bold font-size-30"  v-if="item.status==-1"  style="color: #FF5c51;"
          >{{$t("auditfail")}}</text>

        </view>

      </view>
    </view>

    <view style="margin: 20px;" v-if="currentList.length==0&&historyList.length==0">


      <view style="display: flex;justify-content: center;align-items: center;text-align: center;flex-direction: column;margin-top: 90px;">
        <view style="background: #ffffff;width: 56px;height: 56px;border-radius: 28px;display: flex;justify-content: center;align-items: center;text-align: center">
          <img src="@/static/image/svg/empty.png" style="background: #000000;text-align: center;width: 115rpx;height: 126rpx;">
        </view>
        <view  style="color: #a6a6a6;;font-size: 14px;font-weight: 400;margin-top: 10px;">{{$t("common.hasNoData")}}</view>
      </view>

    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      list:[],
      currentList:[],
      historyList:[]
    };
  },
  onShow() {
    this.data = []
    this.getList()
  },
  methods: {
    async getList() {
      this.$https.initDataToken({
        url: 'uc/withdraw/record?page=1&pageSize=30',
        type: 'GET'
      }, (res, msg) => {
        console.log("提币记录==>"+JSON.stringify(res.data));
        let data= res.data;
        data= data.data;
        data = data.sort((b, a) => a.id - b.id);

        this.historyList=data;
        for (let item of this.historyList){
            let address= item.address;
            let len= address.length;
            if (len>12) {
              let pre = address.substring(0, 6);
              let last = address.substring(len - 6, len - 1);
              item.address=pre+"******"+last;
            }else {
              item.address= address;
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
