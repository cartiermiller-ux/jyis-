<template>
	<view class="text-white">
		<u-navbar :title="i18n.authentication" showback="true"></u-navbar>
		<view class="p-30" style="color: #ffffff;">
			<text class="d-block font-weight-bold font-size-32">{{i18n.authentication_text_1}}</text>
			<text class="d-block font-size-28 opacity-60 mt-20">{{i18n.authentication_text_2}}</text>
			<view class="mt-26">
				<text class="d-block font-size-28 opacity-60">{{i18n.authentication_text_3}}</text>
				<text class="d-block font-size-28 opacity-60 pl-48">{{i18n.authentication_text_4}}</text>
				<text class="d-block font-size-28 opacity-60 pl-48">{{i18n.authentication_text_5}}</text>
			</view>
			<view class="mt-26">
				<text class="d-block font-size-28 opacity-60">{{i18n.authentication_text_6}}</text>
				<text class="d-block font-size-28 opacity-60 pl-48">{{i18n.authentication_text_7}}</text>
				<text class="d-block font-size-28 opacity-60 pl-48">{{i18n.authentication_text_8}}</text>
			</view>
		</view>
		<view class="p-30" style="color: #ffffff;">
			<text class="d-block font-size-28 opacity-60">{{i18n.authentication_text_9}}</text>
		</view>
		<view class="m-30" style="color: #ffffff;">
			<text class="d-block font-size-32 opacity-60 mb-20">{{i18n.authentication1}}</text>
			<!-- 未认证 -->

			<!-- 待审核 -->
      <view v-if="review_status == 1"><span style="text-align: center;font-weight: 700;width: 100%">{{i18n.auditing}}...</span></view>
			<!-- 审核成功 -->
			<view v-else-if="review_status == 2" style="color: #25A750;font-weight: 700;font-size: 19px;">{{i18n.hasaudit}}</view>

      <view v-else-if="review_status == 3"  style="color: #FF5c51;font-weight: 700;font-size: 19px;">{{i18n.hasauditFailf}}</view>

		</view>
		<view class="m-30" style="color: #ffffff;">

			<!-- 未认证 -->
			<button class="success-button connect_btn" v-if="review_status ==3 "  @click="$utils.jump('/pages/setting/real')" >{{i18n.goAudit}}</button>

			<button class="success-button connect_btn" v-else-if="review_status == 0 "  style="color: #000000;"
              @click="$utils.jump('/pages/setting/real')">{{i18n.goAudit}}</button>


<!--			&lt;!&ndash; 待审核 &ndash;&gt;-->
<!--			<button class="primary-button" v-else-if="advanced_review_status == 1">{{i18n.auditing}}</button>-->
<!--			&lt;!&ndash; 审核成功 &ndash;&gt;-->
<!--			<button class="success-button" v-else-if="advanced_review_status == 2">{{i18n.hasaudit}}</button>-->
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				review_status:0,//基础认证，
				advanced_review_status:0,//高级认证
			};
		},
		onShow() {
			//检查认证状态
			this.getUserRealState()
		},
		methods:{
      getUserRealState() {
        this.$https.initDataToken({
          url: 'uc/approve/real/detail',
          type: 'POST',
        }, (res, msg) => {
          console.log(JSON.stringify(res));
          let data= res.data;
          data=data.data;
          let id= data.id;
          if (id>0){
            this.review_status  = data.auditStatus;
            if (this.review_status==2){

            }
            if (this.review_status==1){
              //this.$utils.showToast("Real name authentication review in progress");
              // setTimeout(() => {
              //   uni.navigateBack({
              //     delta: 1
              //   })
              // }, 1200)
            }

          }


        })
      },
			// getUserRealState(){
      //   this.$https.initDataToken({
      //     url: 'user/real/state',
      //     type: 'GET'
      //   }, (res, msg) => {
			// 		const {review_status,advanced_review_status} = res
			// 		this.review_status = review_status
			// 		this.advanced_review_status = advanced_review_status
			// 	})
			// },
		},
		computed:{
			i18n(){
				return this.$t("setting")
			}
		}
	}
</script>

<style lang="scss">
page{
  background: #000000;
}
.connect_btn{
  color: #000000;
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #c5ff30), color-stop(55.21%, #c5ff30), to(#c5ff30));
  background: -webkit-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: -o-linear-gradient(left, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  background: linear-gradient(90deg, #c5ff30 10%, #c5ff30 55.21%, #c5ff30 100%);
  border-radius: 26px;
}
</style>
