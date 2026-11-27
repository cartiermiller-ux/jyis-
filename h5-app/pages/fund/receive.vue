<template>
  <view class="text-white">
    <u-navbar :title="i18n.receive" showback="true">
      <navigator url="/pages/fund/receive_withdraw_record" slot="right" style="color: #2A64FB;display: none">
        <u-icon name="order" size="38" style="color: #ffffff;"></u-icon>
      </navigator>
    </u-navbar>
    <view class="mx-36 py-20">
      <navigator open-type="redirect" url="/pages/fund/select?url=receive"
                 class="text-white px-30 py-16 border-radius-10"  style="background: #242424;">
        <view class="select-coin">
          <view class="d-flex align-items-center">
            <image :src="'/static/image/icon/icon-' + selectCoin.name + '.png'"
                   style="width: 34rpx; height: 34rpx;"></image>
            <text class="font-size-32 ml-18" style="color: #ffffff;">{{ selectCoin.name }}</text>
          </view>
          <view class="">
            <text class="type" v-if="false">{{ $t('setting.selectCoinType') }}</text>
            <text class="iconfont icon-yanzhengma text-ddd font-size-22 ml-16" style="color: #ffffff;"></text>
          </view>
        </view>
      </navigator>


      <view v-show="step == 1" class="mt-38">
        <view style="color: #666;">{{$t("select_network")}}</view>
        <view style="margin-top: 10px;">
          <view style="display: flex;">
            <view style="display: flex;" v-for="(item,index) in chainList">
              <view :class="currentChain==index ? 'activeBtn':'normalBtn' "  @click="changeChainFn(index)">{{item.chainName}}</view>
            </view>


          </view>
        </view>


        <!-- #ifdef APP-PLUS -->
        <view class="p-30 box-shadow border-radius-20 mx-auto" style="width: 254px;background: #000000;padding: 10px;">
          <uqrcode id="uqrcode" class="d-inline-block"></uqrcode>
        </view>
        <!-- #endif -->
        <!-- #ifndef APP-PLUS -->
        <view class="p-30 box-shadow border-radius-20 mx-auto" style="width: 230px;background: #ffffff;padding: 10px;margin-top: 20px;">
          <!--					<uqrcode ref="uqrcode" class="d-inline-block" v-if="showQrcode"></uqrcode>-->

          <div class="d-inline-block" id="uqrcode" v-if="showQrcode"></div>


        </view>
        <!-- #endif -->
<!--        <button class="save-button connect_btn" style="color: #ffffff;width: 120px;" @click="saveQrcode">{{ i18n.saveQrcode }}-->
<!--        </button>-->
        <text class="d-block mt-50 text-black" style="display: flex;">
          <text style="color: #ffffff;opacity: 1;">{{ i18n.plsTrans }}</text>
          <text class="text-warning font-weight-bold ml-8" style="color:#c5ff30">{{ selectCoin.name }}</text>
        </text>
        <view class="p-0 position-relative  border-radius-20 font-weight-bold mt-20 text-white"
              style="display: flex;justify-content: space-between;">
          <text class="font-size-26" style="word-wrap: break-word;color: #ffffff;text-align: left;padding-left: 0px;">
            {{ address }}
          </text>
          <text class="iconfont icon-fuzhi font-size-50 position-absolute" @click="copy" style="right:2rpx;bottom:2rpx;color: #ffffff;"></text>
<!--          <img src="@/static/toobit/icon_copy.png" @click="copy();" class="iconfont icon-fuzhi font-size-60"-->
<!--               style="width: 16px;height: 16px;">-->
        </view>
        <button class="warning-button mt-70 connect_btn" @click="step++"
                style="color: #000000;">{{ $t("common.nextStep") }}
        </button>

        <view
            style="color: #ff8a00;margin-top: 20px;background-color: rgba(255, 138, 0, 0.08);padding: 10px;border-radius: 8px;">
          {{ $t('cz_tipA') }}
        </view>
      </view>

      <view v-show="step == 2" class="mt-30 p-30 border-radius-20">

        <view class="mt-30">
          <text class="d-block" style="color: #ffffff;">{{ i18n.rechargeNumer }}</text>

          <input type="digit" inputmode="decimal" v-model="amount" class="wallet-input mt-20"
                 :placeholder="i18n.plsIptRechargeNumer" id="amountID"
                 placeholder-style="color:#848484;font-weight: 400;"
                 style="color: #ffffff;background: #242424;padding: 2px;height: 40px;font-weight: 700;
                 padding-left: 8px;font-size: 18px;
                 line-height: 40px;border-radius: 4px;">

          <text class="d-block mt-30" style="color: #ffffff">{{ i18n.paymentVoucher }}</text>
          <view class="border-radius-20 mt-20 d-flex justify-content-center align-items-center" id="imgID"
                style="width: 100%;height: 400rpx;background: #242424;" @click="uploadImage">
            <image :src="uploadImg" style="width: 100%;height: 100%;" v-if="uploadImg"
                   class="border border-radius-20"></image>
            <u-icon name="plus" size="50" color="#ffffff" v-else></u-icon>
          </view>
          <button class="warning-button mt-70 connect_btn" @click="submit" style="color: #000000;">
            {{ $t("common.submit") }}
          </button>
        </view>
      </view>

    </view>

  </view>
</template>

<script>
import QRCode from 'qrcodejs2'

export default {
  data() {
    return {
      qrcode:null,
      currentChain: 0,
      currentChainStr:'',
      currentAddress:'',
      chainList: [],

      uploadFile: null,
      uploadImg: null,
      selectCoin: '',
      activeAddressList: 0,
      rechargeChannel: null,
      //增加地址
      showAddNewAddress: false,
      addNewAddressValue: '',
      //修改备注名
      showUpdateAddress: false,
      updateAddressValue: '',
      //删除地址
      showDeleteAddress: false,
      //钱包一些数据
      info: {},
      user: {},
      address: '',
      addressImage: '',
      showQrcode: true,
      step: 1,
      //充值数量
      amount: '',
      //充值凭证
      account: ''
    };
  },
  onLoad() {
    this.selectCoin = uni.getStorageSync('selectCoin')
    //this.getInfo();
    this.getCZAddress();
  },
  onShow() {
  },
  methods: {
    changeChainFn(index){
      this.currentChain= index;
      let item= this.chainList[index];
      this.currentChainStr=item.chainName;
      this.address= item.address;
      this.qrcode.makeCode(this.address); // 这里的newData是你新的数据
    },
    async getCZAddress() {
      let key = "";
      let name = this.selectCoin.name;
      this.address = "";
      let currencyId = 23;


      let retInfo = null;
      this.chainList = [];
      this.$https.initDataToken({
        url: 'uc/api/home/getCZAddress?key=' + name,
        data: {
          lang: uni.getStorageSync('lang')
        },
        type: 'POST'
      }, (res, msg) => {
        retInfo = res.data;
        retInfo = retInfo.data;
        let tokenAddress = retInfo.tokenAddress;
        let chainName= retInfo.chainName;
        if (tokenAddress&&tokenAddress.length>0){
          let  item={address:tokenAddress,chainName:chainName};
          this.chainList.push(item);
          this.address= tokenAddress;

          this.currentChainStr=chainName;

        }

        let tokenAddress1 = retInfo.tokenAddress1;
        let chainName1= retInfo.chainName1;
        if (tokenAddress1&&tokenAddress1.length>0){
          let  item={address:tokenAddress1,chainName:chainName1};
          this.chainList.push(item);
        }


        let tokenAddress2 = retInfo.tokenAddress2;
        let chainName2= retInfo.chainName2;
        if (tokenAddress2&&tokenAddress2.length>0){
          let  item={address:tokenAddress2,chainName:chainName2};
          this.chainList.push(item);
        }



        let tokenAddress3 = retInfo.tokenAddress3;
        let chainName3= retInfo.chainName3;

        if (tokenAddress3&&tokenAddress3.length>0){
          let  item={address:tokenAddress3,chainName:chainName3};
          this.chainList.push(item);
        }


        console.log("充值地址==>" + JSON.stringify(retInfo));

        this.address = retInfo.tokenAddress;

        this.qrcode = new QRCode("uqrcode", {
          width: 200, //二维码的宽度
          height: 180, //二维码的高度
          text: this.address, // 二维码地址
          colorDark: "#000", //二维码颜色
          colorLight: "#fff" //二维码背景颜色
        });




      });


    },
    // 钱包,用户的一些相关信息
    async getInfo() {
      //uni.showLoading()
      const _this = this
      const {
        selectCoin,
        activeAddressList
      } = this

      const retUser = await this.$u.api.setting.getUserInfo()
      this.user = retUser.message

      const retInfo = await this.$u.api.wallet.getWalletInfo(selectCoin.id)
      this.info = retInfo.message

      this.address = selectCoin.address
      // const addressInfo = await this.$u.api.wallet.getInAddress(selectCoin.id, retUser.message.id)

      // // USDT
      // if (selectCoin.id == 3) {
      // 	if(selectCoin.subName == "ERC20"){
      // 		this.address = addressInfo.message.erc20
      // 	}else if(selectCoin.subName == "TRC20"){
      // 		this.address = addressInfo.message.trc20
      // 	}
      // } else {
      // 	this.address = addressInfo.message
      // }
      this.$refs.uqrcode.make({
        canvasId: 'qrcode',
        mode: 'canvas', // 默认为view
        size: 200,
        text: this.address
      }).then(res => {
        this.addressImage = res.tempFilePath
        //uni.hideLoading()
      })
    },
    saveQrcode() {
      const {addressImage} = this
      const _this = this
      // #ifdef H5
      uni.previewImage({
        urls: [addressImage]
      })
      // #endif

      // #ifdef APP-PLUS
      uni.saveImageToPhotosAlbum({
        filePath: addressImage,
        success: function () {
          _this.$utils.showToast(_this.$t("common.saveSuccess"))
        }
      });
      // #endif
    },
    copy() {

      uni.setClipboardData({
        data: this.address,
      });
      //
      uni.setClipboardData({
        data: this.address,
        success: () => {
          uni.hideToast();
          this.$nextTick(() => {
            const lang = uni.getStorageSync('lang') || 'en'
            if (lang == "zh" || lang == "zh_cn") {
              this.$u.toast("复制成功");
            } else {
              this.$u.toast("Success");
            }

          })
        }
      });

    },
    //弹出新增地址
    showAddNewAddressFunc() {
      const name = `新地址` + this.$u.random(100000, 999999)
      this.addNewAddressValue = name
      this.showAddNewAddress = true
    },
    //弹出修改地址
    updateNewAddressFunc(item) {
      const updateAddressValue = item.name
      this.updateAddressValue = updateAddressValue
      this.showUpdateAddress = true
    },
    //弹出删除地址
    showDeleteAddressFunc(item) {
      this.showDeleteAddress = true
    },
    openImagePage() {
      let that = this;
      // if (that.fileList.length >= 3) {
      //   uni.showToast({
      //     title: "最多支持3张图片",
      //     icon: "none"
      //   })
      //   return;
      // }
      uni.chooseImage({
        count: 1,
        sizeType: ['compressed'],
        sourceType: ['album', 'camera'],
        success: function (chooseImageRes) {
          uni.showLoading({
            title: that.$t('b_tpscz')
          });
          //that.uploadImage(res.tempFilePaths)
          const tempFilePaths = chooseImageRes.tempFilePaths;
          uni.uploadFile({
            url: 'http://h5.ymkuzhan.com/uc/upload/local/image',
            // url: 'http://106.15.197.53/api/upload',
            filePath: tempFilePaths[0],
            name: 'file',
            formData: {
              'user': 'test'
            },
            success: (uploadFileRes) => {
              var data = JSON.parse(uploadFileRes.data);
              console.log(data);
              if (data.type == 'ok') {
                that.uploadImg = data.message;
                // that.uploadImg = "http://106.15.197.53/upload/20221114/57d84a5b82daafb5e6c2489fa06f2c9e.jpeg";
                uni.hideLoading();
                // var img='img'+i;
                // var hsup='hasUp'+i;
                // that[img]=data.message;
                // that[hsup]=true;
              }
            }
          });
        }
      });
    },
    uploadImage() {
      this.$utils.uploadImage().then(res => {
        console.log("图片上传====>" + JSON.stringify(res));
        this.uploadImg = "http://h5.ymkuzhan.com/" + res.data;
        this.uploadImg = this.uploadImg.replaceAll('\\', '\/');
        console.log("图片地址==>" + this.uploadImg);
      })
    },
    //提交
    submit() {
      const {amount, account, selectCoin, i18n} = this
      if (!this.$u.test.amount(amount)) {
        this.$utils.showToast(i18n.plsIptCrtAmount)
        return
      }
      if (!this.uploadImg) {
        this.$utils.showToast(i18n.plsUploadPaymentVoucher)
        return
      }

      const {id: currency} = selectCoin
      //dianhui,address,money,voucher-上传凭证-account,currency,twd,channel,usdt_type--selectCoin.name
      //console.log("address=>"+this.address+"  money=>"+amount+" account=>"+account+" currency=>"+currency+"  channel=>"+selectCoin.subName+"selectCoin=>"+JSON.stringify(selectCoin));
      //this.$u.api.wallet.recharge(0,this.address,amount,account,currency,'',selectCoin.subName,selectCoin.name).then(res=>{
      this.$https.initDataToken({
        url: 'uc/api/home/submitRechargeRecord',
        data: {
          dianhui: 0,
          address: this.address,
          money: amount,
          voucher: this.uploadImg,
          currency: currency,
          truename: '',
          cashtype: this.currentChainStr,
          usdtType: selectCoin.name,
          lang: uni.getStorageSync('lang') || 'en'
        },
        type: 'POST'
      }, (res, msg) => {
        this.$utils.showToast(res)
        // this.amount = ''
        // this.account = ''
        setTimeout(() => {
          uni.reLaunch({
            url: "/pages/index/index"
          })
        }, 1200)

      })
    }
  },
  filters: {
    substring(value, start, end) {
      if (value) {
        value = value + ''
        return value.substring(start, end)
      } else {
        return ''
      }
    }
  },
  watch: {},
  computed: {
    i18n() {
      return this.$t("fund")
    }
  }
}
</script>

<style lang="scss" scoped>
page {
  background: #000000;
}

.select-coin {
  @extend .d-flex,
  .align-items-center,
  .justify-content-between;
  border-bottom: 1px solid #f5f5f5;

  &:last-child {
    border-bottom: none;
  }

  .type {
    background-color: $uni-color-success;
    border-radius: 22 rpx;
    color: #fff;
    padding: 6 rpx 18 rpx;
    font-size: 20 rpx;
  }

  &.cannot {
    view {
      opacity: .3;
    }

    .type {
      background-color: #d6d6d6;
    }
  }
}

.receive-alert {
  @extend .alert;
  color: #001649;
  background-color: #f7f8fc;
}

.slide-wrap {
  border: 1px solid rgba(0, 7, 37, .1);
  border-radius: 34 rpx;
  background-color: #f7f8fc;
  font-size: 26 rpx;
  color: #001649;
  height: 60 rpx;
  line-height: 60 rpx;
  overflow: hidden;

  .item {
    height: 100%;
    line-height: inherit;
    text-align: center;
    width: 50%;
    border-radius: 34 rpx;
    background-color: inherit;

    &.active {
      background-color: #b20000;
      color: #fff;
      transition: all .3s ease 0s;
    }
  }
}

.list-item {
  @extend .border-radius-20,
  .box-shadow;
  padding: 26 rpx 30 rpx;

  .coin-name {
    background-color: $uni-color-success;
    border-radius: 22 rpx;
    color: #fff;
    padding: 6 rpx 18 rpx;
    font-size: 20 rpx;
  }

  .name {
    font-size: 28 rpx;
    color: rgba(0, 22, 73, 1);
    margin-right: 10 rpx;
  }

  .value {
    font-size: 28 rpx;
    color: rgba(0, 22, 73, .6);
    font-weight: bold;
  }

  .func {
    font-size: 28 rpx;
    color: rgba(0, 22, 73, .6);
  }

  .copy {
    width: 92 rpx;
    height: 48 rpx;
    line-height: 48 rpx;
    color: white;
    background-color: $uni-color-primary;
    font-size: 28 rpx;
    border-radius: 5 rpx;
    text-align: center;
  }

  .count {
    font-size: 28 rpx;
    color: rgba(0, 22, 73, .6);
    margin-top: 20 rpx;
  }
}

.receive-input {
  height: 60 rpx;
  background-color: #F4F5F7;
  border: 1px solid #EBEBEB;
  line-height: 60 rpx;
  padding: 0 20 rpx;
  border-radius: 10 rpx;
  color: #333;
  font-size: 28 rpx;
}

.save-button {
  background-color: $uni-color-warning;
  color: #fff;
  font-size: 18 rpx;
  width: 40%;
  margin-top: 10 rpx;
}

.wallet-input {
  background-color: $uni-color-333;
  height: 80 rpx;
  line-height: 80 rpx;
  border-radius: 10 rpx;
  padding: 0 20 rpx;
}

.connect_btn {

  background: #c5ff30;
  color: #ffffff;
  border-radius: 20px;

}

.activeBtn {
  background: #c5ff30;
  color: #000000;
  border-radius: 4px;
  width: 60px;
  height: 26px;
  line-height: 26px;
  text-align: center;
  margin: 5px;
}

.normalBtn {
  background: #ffffff;
  color: #000;
  border-radius: 4px;
  width: 60px;
  height: 26px;
  line-height: 26px;
  border: 1px solid #939393;
  text-align: center;
  margin: 5px;
}

#amountID:hover, #amountID:focus {
  border: 1px solid #ffffff;
}

#imgID:hover, #imgID:focus {
  border: 1px solid #ffffff;
}
</style>
