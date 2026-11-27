<template>
  <view class="text-white">
    <u-navbar :title="i18n.editWallet" showback="true" style="color: #000000;"></u-navbar>
    <view class="mx-30">
      <view class="mt-36 input-item"  @click="showSelectCurrency=true">
        <text class="d-block font-weight-bold font-size-28" style="color: #fff;opacity: 0.7;">{{i18n.selectCurrency}}</text>
        <input type="hidden" class="input"   style="color: #fff;border: 1px solid #242424;"
               :placeholder="i18n.plsSelectCurrency" v-model="currency.name">
      </view>

      <view class="mt-36 input-item" >
        <text class="d-block font-weight-bold font-size-28" style="color: #fff;opacity: 0.7;">{{i18n.walletAddress}}</text>
        <input type="text" class="input"  style="color: #fff;border: 1px solid #242424;"
               :placeholder="i18n.plsIptAddress" v-model="address">
      </view>


      <view class="mt-36 input-item" >
        <text class="d-block font-weight-bold font-size-28" style="color: #fff;opacity: 0.7;">{{i18n.walletQrcode}}</text>
        <view class="text-center" style="border: 1px solid #444;border-radius: 10px;margin-top: 10px;">
          <view class="upload-wrap" @click="uploadImage"  style="background: transparent">
            <u-icon name="plus" size="60" v-if="!qrcode" style="color: #c0dd2b;text-align: center;"></u-icon>
            <image class="w-100 h-100" :src="qrcode" mode="aspectFill" v-else></image>
          </view>
        </view>
      </view>
      <button class="error-button mt-50 connect_btn"
              style="color: #000;background: #c0dd2b;border-radius: 22px;"
              @click="submit">{{$t("common.submit")}}</button>
    </view>

    <!-- 弹出币种选择 -->
    <u-action-sheet :list="currencyList" v-model="showSelectCurrency" @click="confirmCurrency"></u-action-sheet>
  </view>
</template>

<script>
export default {
  data() {
    return {
      wallet:{},
      id:0,
      currency:{},
      currencyList:[
        {
          "id": 23,
          "name": "USDT(TRC20)",
          "text": "USDT(TRC20)",
        },
        {
          "id": 23,
          "name": "USDT(ERC20)",
          "text": "USDT(ERC20)",
        },
        {
          "id": 32,
          "name": "BTC",
          "text": "BTC",
        },
        {
          "id": 35,
          "name": "ETH",
          "text": "ETH",
        },




      ],
      showSelectCurrency:false,
      address:'',
      qrcode:''
    };
  },
  onShow() {
    //this.showSelectCurrency=true;
    this.getOne();

  },
  onLoad (option){
    let id=option.id;
    this.id=id;

  },
  methods:{
    getOne(){
      this.$https.initDataToken({
        url: 'uc/v2/getWithdrawWallet?id='+this.id,
        type: 'GET'
      }, (res, msg) => {
        this.wallet= res.data;
        this.wallet= this.wallet.data;
        let coin= this.wallet.coin;
        for (let item of this.currencyList){
           if (coin== item.name){
             this.currency= item;
           }
        }
        this.address = this.wallet.address;
        this.qrcode= this.wallet.uploadPic;
         console.log("钱包地址this.wallet==》"+JSON.stringify(this.wallet));
      })
    },

    getCurrencyList(){
      this.$https.initDataToken({
        url: 'currency/list',
        type: 'GET'
      }, (res, msg) => {
        this.currencyList = res.legal.map(el=>{
          el.text = el.name
          return el
        })
      })
    },
    confirmCurrency(index){
      this.currency = this.currencyList[index]
    },
    uploadImage(){
      this.$utils.uploadImage().then(res=>{
        console.log("上传图片==>"+JSON.stringify(res));
        this.qrcode = "http://h5.ymkuzhan.com/"+res.data;

      })
    },
    submit(){
      this.$u.throttle(()=>{
        const {qrcode,currency,address,i18n} = this
        if(!currency.name || !currency.id){
          this.$utils.showToast(i18n.plsSelectCurrency)
          return false
        }

        if(!address){
          this.$utils.showToast(i18n.plsIptWalletAddress)
          return false
        }

        if(this.$utils.charTest(address)){
          this.$utils.showToast(this.$t("common.specialChart"))
          return false
        }

        if(!qrcode){
          this.$utils.showToast(i18n.plsUploadWalletQrcode)
          return false
        }
        let data={currency:currency.id,coin:currency.name,address:address,
          lang:uni.getStorageSync("lang")||"en",
          upload_pic:qrcode};
        this.$https.initDataToken({
          url: 'uc/v2/saveWithdrawWallet?address='+address+'&coin='+currency.name+'&uploadPic='+qrcode+'&id='+this.id,
          type: 'POST',
          data
        }, (res, msg) => {
          console.log("上传钱包地址返回===>"+JSON.stringify(res));
          this.$utils.showToast(res)
          setTimeout(()=>{
            uni.navigateBack({
              delta:1
            })
          },1200)
        })


      },1200)
    }
  },
  computed:{
    i18n(){
      return this.$t("setting")
    }
  }
}
</script>

<style lang="scss" scoped>
page{
  background: #000000;
}
.input{
  background-color: #242424;
}

.connect_btn{
  background: -webkit-gradient(linear, left top, right top, color-stop(10%, #1FA2FF), color-stop(55.21%, #12D8FA), to(#A6FFCB));
  background: -webkit-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: -o-linear-gradient(left, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);
  background: linear-gradient(90deg, #1FA2FF 10%, #12D8FA 55.21%, #A6FFCB 100%);

  //-webkit-background-clip: text;
  //-webkit-text-fill-color: transparent;
  //background-clip: text;
  //text-fill-color: transparent;
  //text-align: center;
}
</style>
