<script>
import Image from "./component/image/image.vue";

export default {
  name: "helpcenter",
  components: {Image},
  data() {
    return {
      news: [],
      tabList: [
        {
          name: this.$t("topquestions"),
          img: 'https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/7b9901e2-4ef5-4338-a727-eebb2ce600b6.png',
          id: 1
        },
        {
          name: this.$t("gettingstarted"),
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/84561ff9-aee0-4be3-88a3-dbdb1e95d615.png",
          id: 2
        },
        {
          name: this.$t("account_security_verification"),
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/9e260d84-3798-410f-90a7-ca5cf578be7e.png",
          id: 4
        },

        {
          name: this.$t("deposi_withdraw"),
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/60228e75-3ba4-4959-88cb-b44c5dcb1519.png",
          id: 5
        },
        /////
        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/c06edf7f-3945-4203-b608-85c1e03168c9.png",
          name: this.$t("trading"),
          id: 6
        },

        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/670217eb-ab28-43d0-8616-7a3045c69823.png",
          name: this.$t("Grow"),
          id: 7
        },
        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/25f9e00a-dcae-4257-a93e-4a98bcc0fed0.png",
          name: this.$t("inviteFriendsPartnership"),
          id: 8
        },
        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/a720c23d-17e2-44f1-840c-a8ca2fe751cb.png",
          name: this.$t("tradingGuide"),
          id: 10
        },
        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/d1b5c5a5-b549-4303-8144-362844a4dc82.png",
          name: this.$t("currencyinformation"),
          id: 11
        },
        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/7eb7f172-5cc6-485b-979a-f285d870cd2a.png",
          name: this.$t("marketTechnology"),
          id: 12
        },
        {
          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/fd1a5fc4-7c5f-42d0-ba03-f7b07a4ccb10.png",
          name: this.$t("termsAgreement"),
          id: 13
        },
        {

          img: "https://uzx.oss-cn-hongkong.aliyuncs.com/2024/03/04/605e201e-7e49-4f24-b803-831a6dfb5fdb.png",
          name: this.$t("Other"),
          id: 14
        }


      ],
    }
  },
  onLoad() {
    this.getNews();
  },
  methods: {
    myformatdate(inputTime) {
      if (!inputTime && typeof inputTime !== 'number') {
        return '';
      }
      var localTime = '';
      inputTime = new Date(inputTime).getTime();
      const offset = (new Date()).getTimezoneOffset();
      localTime = (new Date(inputTime - offset * 60000)).toISOString();
      localTime = localTime.substr(0, localTime.lastIndexOf('.'));
      localTime = localTime.replace('T', ' ');
      return localTime;
    },

// 获取首页公告
    getNews() {
      let lang = uni.getStorageSync('lang');
      let that = this;
      that.$https.initData({
        url: 'uc/announcement/page?pageNo=1&pageSize=8&catId=7&lang=' + lang,
        type: 'POST'
      }, (res, msg) => {
        //console.log("新闻==>"+JSON.stringify(res.data));
        that.news = res.data;

        that.news.forEach((item) => {
          item.createTime = this.myformatdate(item.createTime);
        });
      })
    },
    //点击公告
    clickNoticeBar(item) {

      uni.navigateTo({
        url: '/pages/common/article?id=' + item.id
      })
    },
  }

}
</script>

<template>
  <view style="overflow-x: hidden;">
    <u-navbar :title="$t('home.help')" showback="true"></u-navbar>

    <section class="flex-outer flex-attr">
      <article v-for="(item,index) in tabList">
        <view style="display: flex;"  @click="$utils.jump('/pages/announcement?catId='+item.id)">
          <image :src="item.img" style="width: 20px;height: 20px;margin-top: 10px;margin-left: 3px;"></image>
          <text class="font-size-24 d-block "
                style="flex: 1;height: 20px;line-height: 20px;font-weight: 600;text-align: left;width: auto;margin-top: 10px;margin-left: 3px;">
            {{ item.name }}
          </text>
        </view>
      </article>

    </section>




    <!--          <view v-for="item in news">-->
    <!--            <view @click="clickNoticeBar(item)">-->
    <!--              <view style="color: #ffffff;margin: 15px;font-size: 16px;margin-left: 10px;">{{ item.title }}</view>-->

    <!--            </view>-->
    <!--          </view>-->

    <!--
    <view v-for="item in news">
      <view @click="clickNoticeBar(item)" style="background: #f8f8f8;margin: 5px;padding: 1px;border-radius: 4px;">
        <view style="color: #000000;margin: 15px;font-size: 16px;margin-left: 10px;">{{ item.title }}</view>
        <view
            style="color: #848484;font-size: 12px;margin-top: 4px;text-align: right;margin: 15px;font-size: 16px;margin-right: 10px;">
          {{ item.createTime }}
        </view>
      </view>
    </view>
    -->


  </view>
</template>

<style scoped lang="scss">
page {
  background: #ffffff;
}

.content-box {
  padding: 0 0 0 4.26667vw;
  box-sizing: border-box;
}

.content-box .main-tools {
  display: flex;
  margin-top: 4.26667vw;
  overflow-x: auto;
  margin-bottom: 8vw;
}

.content-box .main-tools ul .item {
  width: auto;
  height: 11.2vw;
  border-radius: 2.13333vw;
  background-color: #343434;
  border: .26667vw solid #929292;
  white-space: nowrap;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 0 2.66667vw;
}

.content-box .main-tools ul .mask {
  background-color: #343434;
  filter: grayscale(.7);
  color: #939393;
}

.currentTab {
  width: 200px;
  height: 50px;
  background: #ffffff;
  padding-left: 5px;
  padding-right: 5px;
  padding-top: 5px;
  padding-bottom: 5px;
  border-radius: 10px;
  color: #000000;
}

.normalTab2024 {
  width: 200px;
  height: 50px;
  background: #ffffff;
  color: #000000;
  margin: 10px;
  padding-left: 5px;
  padding-right: 5px;
  padding-top: 5px;
  padding-bottom: 5px;
  border-radius: 10px;
}

.swiper-item8:hover {
  background: transparent;
}

.content-box .more-text {
  margin: 0;
  margin-bottom: 7.46667vw;
  font-size: 3.73333vw;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  padding-right: 4.26667vw;
  box-sizing: border-box;
}

 .flex-outer {
   display: flex;
   flex-wrap: wrap;
 }

.flex-outer article {
  background: #ffffff;
  border: 0px solid #ffffff;
  box-sizing: border-box;
  color: #000000;
  padding: 15px;
}

/* flex合并属性 */
.flex-outer.flex-attr article  {
  flex: 1 0 50%;
}

/* flex-basis */
.flex-outer.flex-basis article {
  flex-basis: 50%;
}

/* 设置width */
.flex-outer.width-attr article {
  width: 50%;
}

pre {
  display: flex;
  justify-content: space-between;
}
</style>

