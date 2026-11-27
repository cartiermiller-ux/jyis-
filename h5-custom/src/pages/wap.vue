<script>
export default {
  name: "wap"
}
</script>

<template>
  <view class="container"  style="overflow-x: hidden;">
    <div class="bg">
      <div class="pl40 ft18 pt20">Token pocket</div>
      <div class="tc ft28">Get Defi Wallet</div>
      <div class="tc pt20 pb20">The easuest and most secure crypto wallet</div>
      <div>
        <span class="pl10 pr10"><span>✓</span></span>
        Store all your crypto and NFTs in one place
      </div>
      <div class="mt20">
        <span class="pl10 pr10"><span>✓</span></span>
        Trade 500+ assets on DEXes and earn interest
      </div>
      <div class="mt20">
        <span class="pl10 pr10"><span>✓</span></span>
        No crypto account required
      </div>
      <div class="flex items-center jscenter pt10">
        <div style="width: 60%; height: 570px;">
          <img src="./img/image.png" style="width: 100%;height: 100%;">
        </div>
      </div>
      <div class="flex jscenter mt40">
        <div class="mr20 left" id="left" style="width: 30%; height: 100%;" @click="window.open('https://www.tokenpocket.pro/','_blank')">
          <img src="./img/image2.png" style="width: 100%;">
        </div>
        <div id="right" style="width: 30%; height: 100%;" @click="window.open('https://www.tokenpocket.pro/','_blank')">
          <img src="./img/image1.png" style="width: 100%;">
        </div>
      </div>
    </div>
  </view>

</template>

<style scoped lang="scss">
*{
  margin: 0;
  padding: 0;
}
.ft18{
  font-size: 40px;
}
.bg {
  min-height: 100vh;
  color: #fff;
  background-image: linear-gradient(180deg, #20c7f4, #1261fa);
}

.pt20 {
  padding-top: 44px;
}

.pl40 {
  padding-left: 90px;
}

.ft28 {
  font-size: 75px;
}

.tc {
  text-align: center;
}

.pb20 {
  padding-bottom: 44px;
}

.mt20 {
  margin-top: 44px;
}

.pr10 {
  padding-right: 22px;
}

.pl10 {
  padding-left: 22px;
}
.flex{
  display: flex;
}
.items-center{
  align-items: center;
}
.jscenter {
  justify-content: center;
}

.mt40 {
  margin-top: 80px;
}

.mr20 {
  margin-right: 40px;
}

.pt10 {
  margin-top: 30px;
}
</style>
