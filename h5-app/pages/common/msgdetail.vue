<template>
  <view>
    <u-navbar :title="$t('c2c.detail')" showback="true"></u-navbar>
    <view class="m-30" style="color: #000000;">
      <text class="d-block font-size-32 text-center" style="color: #000000">{{title}}</text>
      <view v-html="content" class="mt-20" style="color: #000000;">

      </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {

      title:"",
      content:""

    };
  },
  onLoad(options) {
    const {id} = options
    this.id = id;
    console.log("id====>"+id);
  },
  onShow() {
    this.getNewsDetail()
  },
  methods:{
    getNewsDetail(){
      let that = this;

      that.$https.initDataToken({
        url: 'uc/message/detail?id='+that.id,

        type: 'POST'
      }, (res, msg) => {
        console.log(JSON.stringify(res));
        let test = res.data;
        that.content=test.data.content;
        that.title=test.data.title;

        that.content=that.content.replaceAll("rgb(17, 17, 17)","#000000");
        that.content=that.content.replaceAll("rgb(51, 51, 51)","#000000");






      })
    }
  }
}
</script>

<style lang="scss">
page{
  background: #ffffff;
}
.content-box {
  padding: 2.66667vw 4vw;
  box-sizing: border-box;
}
.content-box .cont {
  word-break: break-all;
}
p {
  display: block;
  margin-block-start: 1em;
  margin-block-end: 1em;
  margin-inline-start: 0px;
  margin-inline-end: 0px;
  unicode-bidi: isolate;
}
h2 {
  display: block;
  font-size: 1.5em;
  margin-block-start: 0.83em;
  margin-block-end: 0.83em;
  margin-inline-start: 0px;
  margin-inline-end: 0px;
  font-weight: bold;
  unicode-bidi: isolate;
}
img {
  overflow-clip-margin: content-box;
  overflow: clip;
}
</style>
