<template>
	<view class="text-white">
		<u-navbar :title="$t('setting.xgdlmm')"  showback="true"></u-navbar>
		<view class="mx-30" style="color: #fff;">
			<view class="mt-36 input-item" >
				<text class="d-block font-size-28" style="color: #fff">{{i18n.email}}</text>
				<input type="text" class="input" disabled :value="loginAccount"  placeholder-style="solid #939393;"
               style="color: #fff;background: #242424;">
			</view>

      <view class="mt-36 input-item">
        <text class="d-block font-size-28" style="color: #fff">{{$t("setting.currentPassword")}}</text>
        <input type="password" class="input" v-if="!showText"  style="color: #fff;background: #242424;"
               v-model="oldpwd" :placeholder="$t('setting.currentPasswordPlaceholder')">
        <input type="text" class="input" v-else v-model="oldpwd" style="color: #fff;background: #242424;" placeholder-style="solid #939393;"
               :placeholder="$t('setting.currentPasswordPlaceholder')">
        <text class="iconfont font-size-40  eye" :class="showText ? 'icon-yanjing_yincang'
				: 'icon-yanjing_xianshi'" @click="changeShowText2(index)"  style="color: #939393;"></text>
      </view>

			<view class="mt-36 input-item" v-for="(item,index) in passwordItem" :key="item.name">
				<text class="d-block font-size-28" style="color: #fff">{{item.title}}</text>
				<input type="password" class="input" v-if="!item.showText"  style="color: #fff;background: #242424;"
               v-model="item.value" :placeholder="item.placeholder">
				<input type="text" class="input" v-else v-model="item.value" style="color: #fff;background: #242424;" placeholder-style="solid #939393;"
               :placeholder="item.placeholder">
				<text class="iconfont font-size-40  eye" :class="item.showText ? 'icon-yanjing_yincang'
				: 'icon-yanjing_xianshi'" @click="changeShowText(index)"  style="color: #939393;"></text>
			</view>
			<button class="mt-40 connect_btn" @click="submit" style="color: #000;">{{$t("common.confirm")}}</button>
		</view>

	</view>
</template>

<script>
	export default {
		data() {
			return {
        lang:uni.getStorageSync("lang"),
        loginAccount:uni.getStorageSync("loginAccount"),
        oldpwd:"",
        showText:false,
				passwordItem:null,
				hasSend:false,
				seconds:120,
				secondsInterval:null,
				code:''
			};
		},
		onShow() {
			const i18n = this.$t("setting")
			const passwordItem = [
				{
					name:'new_password',
					title:i18n.newPassword,
					placeholder:i18n.newPasswordPlaceholder,
					value:'',
					showText:false
				},
				{
					name:'new_password_confirm',
					title:i18n.confirmNewPassword,
					placeholder:i18n.confirmNewPasswordPlaceholder,
					value:'',
					showText:false
				}
			]
			this.passwordItem = passwordItem
		},
		methods:{
      changeShowText2(){
        let passwordItem = this.$u.deepClone(this.oldpwd)
        this.showText = !this.showText
        this.oldpwd = passwordItem
      },
			changeShowText(index){
				let passwordItem = this.$u.deepClone(this.passwordItem)
				const showText = passwordItem[index].showText
				passwordItem[index].showText = !showText
				this.passwordItem = passwordItem
			},
			//发送验证码
			getCode(){
				// 设置节流,防止频繁点击
				this.$u.throttle(()=>{
					const {hasSend,i18n} = this

					if(hasSend) return

					//发送接口
					this.$u.api.setting.sendEmailCode(this.$store.state.user.email).then(res => {
						this.$utils.showToast(res.message)
						//倒计时
						this.hasSend = true
						this.secondsInterval = setInterval(() => {
							this.seconds = this.seconds - 1
							if (this.seconds == 0) {
								clearInterval(this.secondsInterval)
								this.hasSend = false
								this.seconds = 120
							}
						}, 1000)
					})
				},1000)
			},
			async submit(){
				const {code,passwordItem} = this
				const password = passwordItem[0].value
				const repassword = passwordItem[1].value
				const i18n = this.$t("common")
				//判断验证码
				// if(code.length < 6){
				// 	this.$utils.showToast(i18n.plsInputCode)
				// 	return false
				// }
				//判断密码
				if(password.length < 6){
					this.$utils.showToast(i18n.pwdMoreThen6)
					return false
				}
				if(this.$utils.charTest(password)){
					this.$utils.showToast(i18n.specialChart)
					return false
				}
				//判断确认密码
				if(repassword.length < 6){
					this.$utils.showToast(i18n.rePwdMoreThen6)
					return false
				}
				if(this.$utils.charTest(repassword)){
					this.$utils.showToast(i18n.specialChart)
					return false
				}
				if(password != repassword){
					this.$utils.showToast(i18n.pwdInconsistent)
					return false
				}
				//先验证验证码
        this.$https.initDataToken({
          url: 'uc/updatePwd?newpwd='+password+'&oldpwd='+this.oldpwd+'&lang='+this.lang,
          type: 'POST',
        }, (res, msg) => {
          res= res.data;
          this.$utils.showToast(res.message)
          setTimeout(()=>{
            uni.navigateBack({
              delta:1
            })
          },1200)
        })

			}
		},
		computed:{
			i18n(){
				return this.$t("setting")
			},
		}
	}
</script>

<style lang="scss" scoped>
page{
  background: #000;
}
.button-base{
	height: 76rpx;
	line-height: 76rpx;
}

.input-item{

	.send-code-button{
		position: absolute;
		@extend .font-size-22;
		right: 30rpx;
		top: 78rpx;
		height: 50rpx;
		line-height: 50rpx;
		padding: 0 20rpx;
		background-color: #2A64FD;
		border-radius: 10rpx;
		color: #ffffff;
		&.send{
			background-color: #939393;
		}
	}
}
.input{
	background-color: $uni-color-black;
}
input::placeholder {
  color: #929292 !important; //修改placeholder颜色
}
.connect_btn{
  background: #c5ff30;
  border-radius: 22px;
  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
</style>
