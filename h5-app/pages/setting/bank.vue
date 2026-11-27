<template>
	<view class="">
		<u-navbar :title="$t('c2c.shoukuan_info')" showback="true"></u-navbar>
		<view class="mx-30 mt-30 box-shadow p-30 border-radius-20 text-white" style="background: #242424;">
			<!-- 真实姓名 -->
      <view class="login-input-group" style="margin-top:0px;">
				<text class="label" style="color: #fff;">{{i18n.real_name}}</text>
				<input type="text" v-model="real_name" class="login-input" style="color: #fff;background: #000;margin-top:10px;border-radius: 4px;">
			</view>

			<!-- 银行名称 -->
      <view class="login-input-group" style="margin-top: 10px;">
				<text class="label" style="color: #fff;">{{i18n.bank_name}}</text>
				<input type="text" v-model="bank_name" class="login-input" style="color: #fff;background: #000;margin-top:10px;border-radius: 4px;">
			</view>

			<!-- 开户省市 -->
			<view class="login-input-group" style="margin-top: 10px;">
				<text class="label" style="color: #fff;">{{i18n.bank_dizhi}}</text>
				<input type="text" v-model="address" class="login-input" style="color: #fff;background: #000;margin-top: 8px;border-radius: 4px;">
			</view>

			<!-- 银行卡号 -->
      <view class="login-input-group" style="margin-top: 10px;">
				<text class="label" style="color: #fff;">{{i18n.bank_account}}</text>
				<input type="digit" v-model="bank_account" class="login-input"  style="color: #fff;background: #000;margin-top: 8px;border-radius: 4px;">
			</view>



			<!-- SWIFT -->
			<!-- <view class="login-input-group">
				<text class="label">{{i18n.alipay_account}}</text>
				<input type="text" v-model="alipay_account" class="login-input">
			</view> -->

			<!-- SWIFT -->
			<!-- <view class="login-input-group">
				<text class="label">{{i18n.wechat_nickname}}</text>
				<input type="text" v-model="wechat_nickname" class="login-input">
			</view> -->



			<!-- SWIFT -->
			<!-- <view class="login-input-group">
				<text class="label">{{i18n.wechat_account}}</text>
				<input type="text" v-model="wechat_account" class="login-input">
			</view> -->


		</view>
    <view class="mx-30 mt-30 box-shadow p-30 border-radius-20 text-white" style="background: #242424;">
      <view class="login-input-group">
        <text class="label"  style="color: #fff;">{{i18n.alipay_account}}</text>
        <input type="text" v-model="alipayAccount" class="login-input"   style="color: #fff;background: #000;margin-top: 8px;border-radius: 4px;">
      </view>

      <view class="login-input-group">
        <text class="label"  style="color: #fff;">{{i18n.wechat_nickname}}</text>
        <input type="text" v-model="wechatNickname" class="login-input"  style="color: #fff;background: #000;margin-top: 8px;border-radius: 4px;">
      </view>
      <view class="login-input-group">
        <text class="label"  style="color: #fff;">{{i18n.wechat_account}}</text>
        <input type="text" v-model="wechatAccount" class="login-input"  style="color: #fff;background: #000;margin-top: 8px;border-radius: 4px;">
      </view>



    </view>


		<view class="m-30">
			<button class="warning-button py-0 connect_btn"  style="color: #000;border-radius: 22px;"
              @click="submit" >{{$t("common.confirm")}}</button>
		</view>

	</view>
</template>

<script>
	export default {
		data() {
			return {
				real_name:'',
				bank_name:'',
				bank_account:'',
        address:'',
        alipayAccount:'',
        wechatNickname:'',
        wechatAccount:'',
			};
		},
		onShow() {
			this.getCard()
		},
		methods: {
			getCard(){
        this.$https.initDataToken({
          url: 'uc/bankcard/getBankcard',
          type: 'GET',

        }, (message, msg) => {
          let data=message.data;
          data=data.data;
          console.log("银行信心==>"+JSON.stringify(data))
          let bankcard= data.bankcard;

          if (bankcard) {
            this.real_name = bankcard.realName
            this.bank_name = bankcard.bankName
            this.bank_account = bankcard.bankAccount
            this.address = bankcard.address
            this.alipayAccount = bankcard.alipayAccount
            this.wechatAccount = bankcard.wechatAccount
            this.wechatNickname = bankcard.wechatNickname
          }
				})
			},
			submit() {
				let {
					i18n,real_name,bank_name,bank_account,address,alipayAccount,wechatAccount,wechatNickname
				} = this
				if(!real_name || !bank_name || !bank_account || !address){
					this.$utils.showToast(i18n.allNeed)
				}

				let data= {
          lang:uni.getStorageSync("lang")||"en",
          realName:real_name,
          bankName:bank_name,
          bankAccount:bank_account,
          address:address,
          alipayAccount:alipayAccount,
          wechatAccount:wechatAccount,
          wechatNickname:wechatNickname
        };
        this.$https.initDataToken({
          url: 'uc/bankcard/saveBankcard?realName='+real_name+"&bankName="+bank_name+"&bankAccount="+bank_account+"&address="+address+"&alipayAccount="+alipayAccount
          +"&wechatAccount="+wechatAccount+"&wechatNickname="+wechatNickname,
          type: 'POST',
          data
        }, (res, msg) => {
					this.$utils.showToast(res);
          setTimeout(() => {
            //this.$utils.jump('/pages/setting/setting');
            uni.navigateBack({  //uni.navigateTo跳转的返回，默认1为返回上一级
              delta: 1
            });

            }, 1000);


				})
			},

		},
		computed: {
			i18n() {
				return this.$t("setting")
			},
		}
	}
</script>

<style lang="scss" scoped>
page{
  background: #000000;
}
.login-input-group{

}
.connect_btn{
  background: #c5ff30;

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
</style>
