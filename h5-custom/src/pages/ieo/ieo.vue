<template>
	<view class="pb-50">
		<navbar2024 :title="'IEO'+i18n.subscribe" showback="true" :custom-back="backFn">
      <image src="/static/icon_to_all.png" style="width: 20px; height: 20px;"  @click="$utils.jump('/pages/ieo/order')"  slot="right"></image>
    </navbar2024>

		<view class="m-30">
			<view class="p-30 box-shadow border-radius-20 mb-20 bg-black text-white" v-for="item in list">
				<text class="d-block font-size-30" style="color: #ffffff;">{{item.projectName}}</text>
				<view class="d-flex-between-center mt-20">
					<view class="d-flex align-items-baseline">
						<text class="opacity-50 font-size-24"  style="color: #ffffff;">{{i18n.lockPeriod}}:</text>
						<text class="font-weight-bold font-weight-bold ml-12"  style="color: #ffffff;">{{item.day + i18n.day}}</text>
					</view>

          <text class="tag tag-success" v-if="item.timeStatus === 2"
                style="background: #25A750;border-radius: 12px;width: auto;text-align: center;">&nbsp;{{i18n.ing}}&nbsp;</text>

					<text class="tag tag-error" v-else-if="item.timeStatus === 3"   style="background: #ca3f64;border-radius: 12px;width: 50px;text-align: center;">{{i18n.done}}</text>
				</view>
				<view class="d-grid-columns-2 mt-20">
					<view class="d-flex align-items-baseline">
						<text class="opacity-50 font-size-24"  style="color: #ffffff;">{{i18n.subscribed}}({{item.currencyName}}):</text>
						<text class="font-weight-bold font-weight-bold ml-12"  style="color: #ffffff;">{{parseFloat(item.totalSell)}}</text>
					</view>
					<view class="d-flex align-items-baseline">
						<text class="opacity-50 font-size-24"  style="color: #ffffff;">{{i18n.total}}({{item.currency_name}}):</text>
						<text class="font-weight-bold font-weight-bold ml-12"  style="color: #ffffff;">{{parseFloat(item.amount)}}</text>
					</view>
				</view>
				<view class="d-grid align-items-baseline" style="grid-template-columns:2fr 1fr">


<!--          <u-line-progress   :show-percent="true" :percent="Number(item.percentage2)" class="mt-20" v-if="item.surplus2 > 0"-->
<!--                             active-color="#25A750"></u-line-progress>-->
<!--					<u-line-progress   :percent="0" class="mt-20" v-else></u-line-progress>-->


          <el-progress :percentage="Number(item.percentage2)"  class="mt-20" text-color="#ffffff"  color="#25A750"></el-progress>


					<view class="d-flex align-items-baseline justify-content-end">
						<text class="opacity-50 font-size-24"  style="color: #ffffff;">{{i18n.remaining}}:</text>
						<text class="font-weight-bold font-weight-bold ml-12"  style="color: #ffffff;">{{parseFloat(item.surplus2)}}%</text>
					</view>
				</view>
				<button class="warning-button mt-20 font-size-24 py-0 connect_btn" v-if="item.timeStatus === 2"  style="color: #000;font-weight: 700;"
                @click="$utils.jump('/pages/ieo/subscribe?project_id=' + item.id)">{{i18n.applySubscription}}</button>
			</view>
		</view>
	</view>
</template>

<script>
  import navbar2024 from "@/components/navbar2024.vue";
	export default {
    components:{
      navbar2024
    },
		data() {
			return {
				page:1,
				canGet:true,
				limit:10,
				list:[],
        lang:uni.getStorageSync('lang') || 'en'
			};
		},
		onShow() {
			this.page = 1
			this.canGet = true
			this.list = []
			this.getIEOProject();
      this.lang= uni.getStorageSync('lang') || 'en';
		},
		methods:{
      backFn(){
        uni.switchTab({
          url: '/pages/index/index'
        })
      },
			getIEOProject(){
        const data = {pageNo:this.page,pageSize:this.limit,step:0};
        this.$https.initData({
          url: 'uc/v2/ieo/page-query',
          data,
          type: 'GET'
        }, (res, msg) => {


          const list = res.data;
          console.log("IEO==>"+JSON.stringify(res.data));

					if(list.length){
						this.list = list;
						//this.page++
					}else{
						this.canGet = false
					}
				})
			},
		},
		computed:{
			i18n(){
				return this.$t("ieo")
			}
		},
		onReachBottom() {
			this.getIEOProject()
		}
	}
</script>

<style lang="scss">
page{
  background: #000000;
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
  //text-align: center;
}
</style>
