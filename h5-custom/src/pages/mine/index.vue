<script>
export default {
  name: "index",
  data() {
    return {

    };
  },
  methods: {
    recharge() {
      uni.navigateTo({
        url: '/pages/mine/rechargeList'
      })
    }
  }
}
</script>

<template>
  <view style="background: #f5f5f7;">
    <view style="width: 100%;">
      <view
          style="background: url('http://206.119.176.176/my/bg.png') no-repeat;background-size:100% 100%;background-repeat: no-repeat;">

        <view class="d-flex"
              style="padding: 10px;margin-left: 10px;display: flex;justify-content: flex-start;padding-top: 30px;">

          <text class="d-block font-size-24" style="color: #ffffff;margin-top: -6px;">
            <image src="/static/my/avatar.png"
                   style="width:58px;height: 58px;margin-top: 15px;border-radius: 29px;"></image>
          </text>

          <view class="iconfont  font-size-36"
                style="display: flex;flex-direction: column;padding: 5px;flex: 1;justify-content: flex-start;">
            <view
                style="color: #ffffff;font-size: 12px;margin-left: 5px;line-height: 16px;margin-top: 12px;font-size: 20px;">
              aaaa@gmail.com
            </view>
            <view
                style="color: #ffffff;font-size: 12px;margin-left: 5px;line-height: 16px;display: flex;margin-top: 10px;">
              <view style="font-size: 14px;">ID:11111</view>
              <view>
                <image src="/static/my/9.png" style="width:12px;height: 12px;margin-top: 2px;margin-left: 5px;"></image>
              </view>
            </view>
          </view>

        </view>

        <view style="margin-top:15px;justify-content: center;align-items: center;display: flex;padding-bottom: 40px;">
          <view class="mr-20" style="color: #ffffff;font-size: 14px;flex: 1;text-align: center;">
            <div>0</div>
            <div>商品收藏</div>
          </view>
          <view class="vertical-line">1</view>
          <view class="mr-20" style="color: #ffffff;font-size: 14px;flex: 1;text-align: center;">
            <div>0</div>
            <div>关注店铺</div>
          </view>

        </view>


      </view>
      <view style="margin-top: -40px;display: flex;justify-content: center;align-items: center;">
        <view style="background: #ffffff;width: 100%;height: 154px;margin-top: -20px;margin: 20px;">
          <view style="display: flex;justify-content: center;align-items: center;margin-top: 20px;">
            <view style="font-size: 14px;color: #999999;">账户余额(USD)</view>
            <view>
              <image src="/static/my/hidebalance.png"
                     style="width:16px;height: 11px;margin-top: 2px;margin-left: 5px;"></image>
            </view>
          </view>
          <view style="text-align: center;font-size: 35px;margin-top: 10px;color: #000000;">
            0.00
          </view>
          <view style="margin-top:20px;justify-content: center;align-items: center;display: flex;padding-bottom: 40px;">
            <view class="mr-20"
                  style="color: #ffffff;font-size: 14px;flex: 1;text-align: center;display: flex;justify-content: center;align-items: center">
              <div
                  style="border: 1px solid #000000;height: 38px;width: 140px;border-radius: 4px;color: #333333;text-align: center;line-height: 38px;">
                提现
              </div>

            </view>

            <view class="mr-20" @click="recharge"
                  style="color: #ffffff;font-size: 14px;flex: 1;text-align: center;display: flex;justify-content: center;align-items: center">
              <div
                  style="background: #f89900;height: 38px;width: 140px;border-radius: 4px;color: #ffffff;text-align: center;line-height: 38px;">
                充值
              </div>
            </view>

          </view>

        </view>
      </view>


      <view style="margin-top:0px;display: flex;justify-content: center;align-items: center;width: 100%;height: 50px;">
        <view
            style="display: flex;background: url('http://206.119.176.176/my/loan.png') no-repeat;background-size:100% 100%;background-repeat: no-repeat;height: 50px;width: 100%;margin: 20px;background-color: rgba(0, 0, 0, .8);margin-top: 10px;">
          <view style="display: flex;">
            <image src="/static/my/11.png"
                   style="width:25px;height: 25px;margin-top: 14px;margin-left: 10px;"></image>
            <view
                style="color: #ffffff;height: 25px;margin-top: 12px;line-height: 25px;margin-left: 8px;font-size: 18px;">
              商家登录
            </view>
          </view>
          <view style="flex: 1;"></view>
          <view>
            <image src="/static/my/12.png"
                   style="width:5px;height:9px;margin-top: 21px;margin-right: 10px;"></image>
          </view>

        </view>
      </view>

      <view style="margin-top:-10px;display: flex;justify-content: center;align-items: center;">

        <view style="background: #ffffff;width: 100%;height: 140px;margin-top: 0px;margin: 20px;text-align: center;">

          <view style="display: flex;">
            <view style="margin-left: 15px;margin-top: 20px;color: #333333;font-size: 16px;">我的订单</view>
            <view style="flex: 1;"></view>

            <view style="display: flex;margin-right: 10px;">
              <view style="color: #999999;margin-top: 20px;font-size: 14px;">全部</view>
              <view>
                <image style="width:5px;height:9px;margin-top: 26px;margin-left: 6px;"
                       src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAgAAAAOCAYAAAASVl2WAAAACXBIWXMAABYlAAAWJQFJUiTwAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAADGSURBVHgBdZDNEYIwEIXZDMNZO6AFO7AFO5ALA8NBOyB2oCfgRAt2oFagHUgJnCGTuG8mMFHDO+R/3/c2QV3XLWsVLEgQ0X4YhmdVVbH3gZ1jIcS7aRr590BrnfDc2X0JpOtGGJCBMSUvj/a8Q2Ge53dy7VDJqBuQ9uhEgUecBW7SDTkLOO5s/ZXBQWwZ0ToIOYccx1EaYw5TSPxPmqYP8lRdoyhKWD02oU0N9ewgsyy7uNhwslRK7YqieP2GRhdnttz4LqEPfe9QPQp1k/cAAAAASUVORK5CYII="
                       alt="" class="image_reversed"></image>
              </view>

            </view>

          </view>

          <view style="width: 100%;height:50px;">
            <view style="display: flex;margin: 20px;justify-content: space-around;">
              <view style="width: 5px;height: 100%;">&nbsp;</view>
              <view style="text-align: center;flex: 1;justify-content: center;align-items: center;">
                <view style="justify-content: center;align-items: center;width: 100%;display: flex;">
                  <image src="/static/my/waitpay.png"
                         style="width:23px;height:23px;"></image>
                </view>
                <view style="font-size: 14px;color: #000000;text-align: center;width: 100%;margin-top: 8px;display: flex;justify-content: center;">待付款</view>
              </view>
              <view style="width: 5px;height: 100%;">&nbsp;</view>
              <view style="text-align: center;flex: 1;justify-content: center;align-items: center;">
                <view style="justify-content: center;align-items: center;width: 100%;display: flex;">
                  <image src="/static/my/waitfahuo.png"
                         style="width:23px;height:23px;"></image>
                </view>
                <view style="font-size: 14px;color: #000000;text-align: center;width: 100%;margin-top: 8px;display: flex;justify-content: center;">待发货</view>
              </view>
              <view style="width: 5px;height: 100%;">&nbsp;</view>
              <view style="text-align: center;flex: 1;justify-content: center;align-items: center;">
                <view style="justify-content: center;align-items: center;width: 100%;display: flex;">
                  <image src="/static/my/waitshouhuo.png"
                         style="width:23px;height:23px;"></image>
                </view>
                <view style="font-size: 14px;color: #000000;text-align: center;width: 100%;margin-top: 8px;display: flex;justify-content: center;">待收货</view>
              </view>
              <view style="width: 5px;height: 100%;">&nbsp;</view>
              <view style="text-align: center;flex: 1;justify-content: center;align-items: center;">
                <view style="justify-content: center;align-items: center;width: 100%;display: flex;">
                  <image src="/static/my/waitpay.png"
                         style="width:23px;height:23px;"></image>
                </view>
                <view style="font-size: 14px;color: #000000;text-align: center;width: 100%;margin-top: 8px;display: flex;justify-content: center;">待评价</view>
              </view>
              <view style="width: 5px;height: 100%;">&nbsp;</view>
              <view style="text-align: center;flex: 1;justify-content: center;align-items: center;">
                <view style="justify-content: center;align-items: center;width: 100%;display: flex;">
                  <image src="/static/my/shouhou.png"
                         style="width:23px;height:23px;"></image>
                </view>
                <view style="font-size: 14px;color: #000000;text-align: center;width: 100%;margin-top: 8px;display: flex;justify-content: center;">退款/售后
                </view>
              </view>
              <view style="width: 5px;height: 100%;">&nbsp;</view>
            </view>
          </view>



        </view>
      </view>


      <view style="margin-top:0px;display: flex;justify-content: center;align-items: center;width: 100%;height: 50px;">
        <view
            style="display: flex;background: url('http://206.119.176.176/my/35.png') no-repeat;background-size:100% 100%;background-repeat: no-repeat;height: 50px;width: 100%;margin: 20px;background-color: rgba(0, 0, 0, .8);margin-top: 10px;">
          <view style="display: flex;">
            <image src="/static/my/ruzhu.png"
                   style="width:41px;height: 41px;margin-top:5px;margin-left: 6px;"></image>
            <view
                style="color: #ffffff;height: 25px;margin-top: 12px;line-height: 25px;margin-left: 0px;font-size: 18px;">
              商家入驻
            </view>
          </view>
          <view style="flex: 1;"></view>
          <view>
            <image src="/static/my/12.png"
                   style="width:5px;height:9px;margin-top: 21px;margin-right: 10px;"></image>
          </view>

        </view>
      </view>

      <view style="margin-top:15px;display: flex;justify-content: center;align-items: center;width: 100%;height: 50px;">
        <view
            style="display: flex;background: url('http://206.119.176.176/my/loan.png') no-repeat;background-size:100% 100%;background-repeat: no-repeat;height: 50px;width: 100%;margin: 20px;background-color: rgba(0, 0, 0, .8);margin-top: 10px;">
          <view style="display: flex;">
            <image src="/static/my/11.png"
                   style="width:25px;height: 25px;margin-top: 14px;margin-left: 10px;"></image>
            <view
                style="color: #ffffff;height: 25px;margin-top: 12px;line-height: 25px;margin-left: 8px;font-size: 18px;">
              贷款申请
            </view>
          </view>
          <view style="flex: 1;"></view>
          <view>
            <image src="/static/my/12.png"
                   style="width:5px;height:9px;margin-top: 21px;margin-right: 10px;"></image>
          </view>

        </view>
      </view>


      <view style="margin-top:-5px;display: flex;justify-content: center;align-items: center;">


        <view style="margin: 20px;background: #ffffff;width: 100%;height: 110px;display: flex;flex-direction: column;">

          <view style="width: 100%;height:45px;display: flex;">
            <view style="display: flex;">
              <image src="/static/my/lang.png"
                     style="width:21px;height: 21px;margin-top: 16px;margin-left: 10px;"></image>
              <view
                  style="color: #333333;height: 25px;margin-top: 12px;line-height: 25px;margin-left: 8px;font-size: 18px;padding-top: 2px;">
                语言
              </view>
            </view>
            <view style="flex: 1;"></view>
            <view style="display: flex;margin-right: 10px;height: 100%;">
              <view style="color:#333333;height: 25px;margin-top: 12px;line-height: 25px;font-size: 16px;padding-top: 2px;">
                简体中文
              </view>
              <view>
                <image style="width:5px;height:9px;margin-top: 24px;margin-left: 6px;"
                       src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAgAAAAOCAYAAAASVl2WAAAACXBIWXMAABYlAAAWJQFJUiTwAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAADGSURBVHgBdZDNEYIwEIXZDMNZO6AFO7AFO5ALA8NBOyB2oCfgRAt2oFagHUgJnCGTuG8mMFHDO+R/3/c2QV3XLWsVLEgQ0X4YhmdVVbH3gZ1jIcS7aRr590BrnfDc2X0JpOtGGJCBMSUvj/a8Q2Ge53dy7VDJqBuQ9uhEgUecBW7SDTkLOO5s/ZXBQWwZ0ToIOYccx1EaYw5TSPxPmqYP8lRdoyhKWD02oU0N9ewgsyy7uNhwslRK7YqieP2GRhdnttz4LqEPfe9QPQp1k/cAAAAASUVORK5CYII="
                       alt="" class="image_reversed"></image>
              </view>

            </view>
          </view>
          <u-divider></u-divider>


          <view style="width: 100%;height:45px;display: flex;">

            <view style="display: flex;height: 45px;">
              <image src="/static/my/set.png"
                     style="width:21px;height: 21px;margin-top:3px;margin-left: 10px;font-size: 16px;"></image>
              <view
                  style="color: #333333;height: 21px;margin-top: 3px;line-height: 21px;margin-left: 8px;font-size: 18px;">
                设置
              </view>
            </view>

            <view style="flex: 1;"></view>
            <view style="display: flex;margin-right: 12px;height: 100%;">
              <image style="width:5px;height:9px;margin-top: 10px;margin-left: 6px;"
                     src="data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAgAAAAOCAYAAAASVl2WAAAACXBIWXMAABYlAAAWJQFJUiTwAAAAAXNSR0IArs4c6QAAAARnQU1BAACxjwv8YQUAAADGSURBVHgBdZDNEYIwEIXZDMNZO6AFO7AFO5ALA8NBOyB2oCfgRAt2oFagHUgJnCGTuG8mMFHDO+R/3/c2QV3XLWsVLEgQ0X4YhmdVVbH3gZ1jIcS7aRr590BrnfDc2X0JpOtGGJCBMSUvj/a8Q2Ge53dy7VDJqBuQ9uhEgUecBW7SDTkLOO5s/ZXBQWwZ0ToIOYccx1EaYw5TSPxPmqYP8lRdoyhKWD02oU0N9ewgsyy7uNhwslRK7YqieP2GRhdnttz4LqEPfe9QPQp1k/cAAAAASUVORK5CYII="
                     alt="" class="image_reversed"></image>
            </view>
          </view>

        </view>
      </view>


    </view>
  </view>

</template>

<style scoped>
.vertical-line {
  width: 1px; /* 线的宽度 */
  height: 100%; /* 线的高度，可以根据需要自定义 */
  background-color: #ffffff; /* 线的颜色 */

}

.loan-content {
  width: 100%;
  height: 2.8125rem;
  background-color: rgba(0, 0, 0, .8);
  background-size: cover;
  background-repeat: no-repeat;
  background-position: top;
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: .625rem;
}
</style>
