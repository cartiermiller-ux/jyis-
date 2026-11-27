<template>
  <view class="tabbar-container">
    <block>
      <view class="tabbar-item" v-for="(item, index) in tabbarList" :key="index"
            :class="[item.centerItem ? ' center-item' : '']" @click="changeItem(item)">
        <view class="item-top">
          <image :src="currentItem == item.id ? item.selectIcon : item.icon"></image>
        </view>



        <view class="item-bottom" :class="[currentItem == item.id ? 'item-active' : 'item-normal']">
          <text style="font-size: 13px;">{{ item.text }}</text>
        </view>
      </view>
    </block>


  </view>
</template>

<script>
export default {
  props: {
    currentPage: {
      type: Number,
      default: 0
    }
  },
  data() {
    return {
      showMenu:false,
      currentItem: 0,
      tabbarList: [
        {
          id: 0,
          path: "/pages/follow/square",
          icon:       "/static/follow/square.png",
          selectIcon: "/static/follow/square_active.png",
          text:this.$t("follow.square"),
          centerItem: false
        },
        {
          id: 1,
          path: "/pages/follow/ctorders",
          icon: "/static/follow/o.png",
          selectIcon: "/static/follow/o_active.png",
          text:this.$t("follow.follow"),
          centerItem: false
        }
      ]

    };
  },
  mounted() {
    this.currentItem = this.currentPage;
    uni.hideTabBar();
  },
  methods: {
    jump(item){
      this.showMenu = false;
      uni.navigateTo({
        url: item.path
      })
    },
    changeItem(item) {


        uni.navigateTo({
          url: item.path
        });

    }
  }
}
</script>
<style>
view {
  padding: 0;
  margin: 0;
  box-sizing: border-box;
}

.tabbar-container {
  position: fixed;
  bottom: 0;
  left: 0;
  width: 100%;
  height: 100rpx;
  /* box-shadow: 0 0 5px #999;  */
  box-shadow: 0px 3px 20px rgba(0, 0, 0, 0.16);
  border-top: 1px;
  display: flex;
  align-items: center;
  /* padding: 5rpx 0; */
  color: #5c5f69;
  z-index: 200;
  background-color: #242424;
  /* padding-bottom: 20rpx; */
}

.tabbar-container .tabbar-item {
  padding-top: 16rpx;
  flex: 1;
  height: 100%;
  display: flex;
  flex-direction: column;
  /* justify-content: center; */
  align-items: center;
  text-align: center;
}

.tabbar-container .item-active {
  color: #ffffff;
}
.tabbar-container .item-normal {
  color: #909090;
}
.tabbar-container .center-item {
  display: block;
  position: relative;
}

.tabbar-container .tabbar-item .item-top {
  width: 36rpx;
  height: 36rpx;
  /* padding: 10rpx; */
}

.tabbar-container .center-item .item-top {
  flex-shrink: 0;
  width: 80rpx;
  height:80rpx;
  position: absolute;
  top: -20rpx;
  left: calc(50% - 40rpx);
  border-radius: 50%;
  box-shadow: 0px 3px 20px rgba(0, 0, 0, 0.16);
  /* box-shadow: 0 0 5px #999;  */

  background: url("/static/tabbar/tx.png") no-repeat;
  background-size: contain;
}

.tabbar-container .center-item .item-top_selected {
  flex-shrink: 0;
  width: 80rpx;
  height:80rpx;
  position: absolute;
  top: -20rpx;
  left: calc(50% - 40rpx);
  border-radius: 50%;
  box-shadow: 0px 3px 20px rgba(0, 0, 0, 0.16);
  /* box-shadow: 0 0 5px #999;  */

  background: url("/static/tabbar/tx.png") no-repeat;
  background-size: contain;
}





.tabbar-container .tabbar-item .item-top image {
  width: 36rpx;
  height: 36rpx;
}

tabbar-container .tabbar-item:nth-child(3) .item-top image {
  background: #121212;
}

.tabbar-container .tabbar-item .item-bottom {
  margin-top: 8rpx;
  font-size: 13px;
  width: 100%;
}

.tabbar-container .center-item .item-bottom {
  position: absolute;
  bottom: 5rpx;
}
</style>
