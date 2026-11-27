<template>
	<view class="scroll-wrap" id="scrollWrap">
		<scroll-view 
			scroll-y="scrollX" 
			scroll-x="scrollY"
			:upper-threshold="upperThreshold"
			:lower-threshold="lowerThreshold"
			:scroll-into-view="scrollIntoView"
			:scroll-top="scrollTop"
			:scroll-left="scrollLeft"
			:style="{height: scrollHeight + 'px'}"
			@scrolltolower="scrolltolower"
			@scrolltoupper="scrolltoupper"
			@scroll="scroll"
			:class="{'scroll-transverse': scrollX}"
		>
			<slot></slot>
		</scroll-view>
	</view>
</template>

<script>
	import { selector } from '@/uni_modules/hbxw-utils/js_sdk/hbxw-utils.js'
	
	export default {
		name:"ScrollViewContainer",
		props: {
			scrollX: {
				type: Boolean,
				default: false
			},
			scrollY: {
				type: Boolean,
				default: false
			},
			// 距顶部/左边多远时（单位px），触发 scrolltoupper 事件
			upperThreshold: {
				type: [Number, String],
				default: 50
			},
			// 距底部/右边多远时（单位px），触发 scrolltolower 事件
			lowerThreshold: {
				type: [Number, String],
				default: 50
			},
			// 值应为某子元素id（id不能以数字开头）。设置哪个方向可滚动，则在哪个方向滚动到该元素
			scrollIntoView: {
				type: String,
				default: ''
			},
			// 设置竖向滚动条位置
			scrollTop: {
				type: [Number, String],
				default: undefined
			},
			// 设置横向滚动条位置
			scrollLeft: {
				type: [Number, String],
				default: undefined
			}
		},
		data() {
			return {
				scrollHeight: 0
			};
		},
		mounted() {
			this.init();
		},
		methods: {
			init() {
				selector('#scrollWrap', this).then((res) => {
					console.log('---- scrollWrap ----:', res);
					if (res) {
						this.scrollHeight = res.height;
					}
				})
			},
			// 滚动到底/右
			scrolltolower(e) {
				this.$emit('scrolltolower', e);
			},
			// 滚动到顶/左
			scrolltoupper(e) {
				this.$emit('scrolltoupper', e);
			},
			// 滚动时触发，event.detail = {scrollLeft, scrollTop, scrollHeight, scrollWidth, deltaX, deltaY}
			scroll(e) {
				this.$emit('scroll', e);
			}
		}
	}
</script>

<style>
	.scroll-wrap{
		width: 100%;
		flex: 1;
	}
	.scroll-transverse{
		white-space: nowrap;
	}
</style>