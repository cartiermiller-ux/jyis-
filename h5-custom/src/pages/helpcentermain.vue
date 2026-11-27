<script>
export default {
  name: "helpcentermain",
  computed:{
    i18n(){
      return this.$t("transaction")
    }
  }
}
</script>

<template>
  <div  style="overflow-x: hidden;">
    <u-navbar title="Help Center" showback="true"></u-navbar>
    <div class="d-flex px-30 pt-30 align-items-center"  style="background: #ffffff;">

      <u-search :placeholder="i18n.searchPlaceholder" v-model="keyword" border-color="#242424;"
                :show-action="false" @change="search"></u-search>
    </div>
    <div style="display: flex;flex-direction: row;width: 100%;height: 100px;justify-content: space-between">
      <div style="flex: 1;background: #f8f8f8;height:100%;margin: 10px;border-radius: 6px;border: 1px solid #333;"  @click="$utils.jump('/pages/common/bindingemail');">
        <div style="width: 100%;font-size: 14px;text-align: center;margin-top: 20px;text-align: center;color: #000000;">{{$t("bind_email")}}</div>
        <div style="display: flex;justify-content: center;align-items: center;padding-top: 10px;">



          <svg width="19" height="20" viewBox="0 0 19 20" fill="none" xmlns="http://www.w3.org/2000/svg">
            <path d="M18.3346 7.49992V3.33325H1.66797V7.49992" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
            <path d="M18.3346 7.5H1.66797V16.6667H18.3346V7.5Z" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
            <path d="M5 12.0833H5.83333" stroke="#34E1A2" stroke-width="1.25"/>
            <path d="M8.33203 12.0833H9.16536" stroke="#34E1A2" stroke-width="1.25"/>
            <path d="M11.668 12.0833H12.5013" stroke="#34E1A2" stroke-width="1.25"/>
          </svg>


        </div>
      </div>
      <div style="flex: 1;background: #242424;height:100%;margin: 10px;border-radius: 6px;border: 1px solid #333;" v-if="false">
        <div style="width: 100%;font-size: 14px;text-align: center;margin-top: 20px;">{{$t("setting.xgdlmm")}}</div>
        <div style="display: flex;">
          <div style="flex: 1;"></div>
          <div style="margin: 20px;">
            <svg width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path d="M9.52842 10.1242C10.5877 11.1639 11.0057 12.6885 10.6238 14.1193C10.2419 15.55 9.1185 16.6674 7.68021 17.0473C6.24192 17.4273 4.70925 17.0115 3.66406 15.9577C2.09253 14.3392 2.11501 11.7664 3.71458 10.1752C5.31417 8.58409 7.90054 8.56171 9.52767 10.125L9.52842 10.1242Z" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
              <path d="M9.58203 10.0001L16.6654 2.91675" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
              <path d="M12.6289 7.04175L14.8908 9.29175L17.5297 6.66675L15.2678 4.41675L12.6289 7.04175Z" stroke="#88F7D5" stroke-width="1.25"/>
            </svg>
          </div>
        </div>
      </div>
      <div style="flex: 1;background: #242424;height:100%;margin: 10px;border-radius: 6px;border: 1px solid #333;" v-if="false">
        <div style="width: 100%;font-size: 14px;text-align: center;margin-top: 20px;">{{$t("setting.editPayPassword")}}</div>
        <div style="display: flex;">
          <div style="flex: 1;"></div>
          <div style="margin: 20px;">
            <svg width="20" height="20" viewBox="0 0 20 20" fill="none" xmlns="http://www.w3.org/2000/svg">
              <path fill-rule="evenodd" clip-rule="evenodd" d="M7.49219 4.98712L13.2433 1.66675L15.1651 4.99546L7.49219 4.98712Z" stroke="#34E1A2" stroke-width="1.25"/>
              <path d="M1.66797 5.83333C1.66797 5.37308 2.04106 5 2.5013 5H17.5013C17.9616 5 18.3346 5.37308 18.3346 5.83333V17.5C18.3346 17.9602 17.9616 18.3333 17.5013 18.3333H2.5013C2.04106 18.3333 1.66797 17.9602 1.66797 17.5V5.83333Z" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
              <path d="M14.6875 13.7499H18.3333V9.58325H14.6875C13.4794 9.58325 12.5 10.516 12.5 11.6666C12.5 12.8172 13.4794 13.7499 14.6875 13.7499Z" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
              <path d="M18.332 6.875V16.875" stroke="white" stroke-opacity="0.8" stroke-width="1.25"/>
            </svg>

          </div>
        </div>
      </div>

      <div style="flex: 1;background:transparent;height:100%;margin: 10px;border-radius: 6px;">
      </div>

      <div style="flex: 1;background:transparent;height:100%;margin: 10px;border-radius: 6px;">

      </div>




    </div>
    <div style="flex: 1;background: #f8f8f8;height:100px;margin: 10px;border-radius: 6px;border: 1px solid #333;margin-top: 30px;display: flex;"   @click="$utils.jump('/pages/helpcenter');">
         <div style="display: flex;flex-direction: column;vertical-align: center;flex: 1;margin-left: 20px;">
           <div style="height: 40px;line-height: 40px;margin-top: 10px;font-size: 20px;color: #000000;">{{$t("setting.faq")}}</div>
           <div style="height: 20px;line-height: 20px;color: #939393;">{{$t("helping_use_uzx_better")}}</div>
         </div>
         <div>
           <img data-v-dc650a6c=""  style="width: 100px;height: 100px;margin-top: 0px;"
                src="data:image/png;base64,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" alt="UZX">
         </div>
         <div>
              <img src="/static/icon_arrow_right_white_16.png" style="width: 20px;height: 20px;margin-top: 40px;">
         </div>
         <div>

         </div>
    </div>

    <div style="flex: 1;background: #242424;height:100px;margin: 10px;border-radius: 6px;border: 1px solid #333;margin-top: 30px;display: flex;"  @click="$utils.jump('/pages/feedback')">
      <div style="display: flex;flex-direction: column;
      vertical-align: center;flex: 1;margin-left: 20px;margin-top: -10px;">
        <div style="height: 40px;line-height: 40px;margin-top: 20px;font-size: 20px;">{{$t("feedback")}}</div>
        <div style="height: 20px;line-height: 20px;color: #939393;">{{$t("report_bugs")}}</div>
      </div>
      <div>
        <img data-v-dc650a6c=""  style="width: 100px;height: 100px;"
             src="data:image/png;base64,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" alt="UZX">
      </div>
      <div>
        <img src="/static/icon_arrow_right_white_16.png" style="width: 20px;height: 20px;margin-top: 40px;">
      </div>
      <div>

      </div>
    </div>

    <div style="flex: 1;background: #242424;height:100px;margin: 10px;border-radius: 6px;border: 1px solid #333;margin-top: 30px;display: flex;"  @click="$utils.jump('/pages/uzxcommunity')">
      <div style="display: flex;flex-direction: column;vertical-align: center;flex: 1;
      margin-top: -10px;
      margin-left: 20px;">
        <div style="height: 40px;line-height: 40px;margin-top: 20px;font-size: 20px;">{{$t("link_up_with_UZX")}}</div>
        <div style="height: 20px;line-height: 20px;color: #939393;">{{$t("engage_cryptocurrency_exchange_communities")}}</div>
      </div>
      <div>
        <img src="@/static/icon_community_1709285369029.png" style="width: 80px;height: 80px;margin-top:10px;">

      </div>
      <div>
        <img src="/static/icon_arrow_right_white_16.png" style="width: 20px;height: 20px;margin-top: 40px;">
      </div>
      <div>

      </div>
    </div>


  </div>
</template>

<style scoped lang="scss">
page{
  background: #ffffff;
}
</style>
