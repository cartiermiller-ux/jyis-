<template>
  <div style="width:100%">
    <v-chart :options="polar" :style="'width: '+width+';height:'+height+';'"/>
  </div>
</template>
<script>
import ECharts from 'vue-echarts' // 在 webpack 环境下指向 components/ECharts.vue
import echarts from 'echarts'

export default {
  props: {
    symbol: {
      type: String,
      default: ''
    },
    peorid: {
      type: String,
      default: '1day'
    },
    count: {
      type: Number,
      default: 7
    },
    color: {
      type: String,
      default: ''
    },
    width: {
      type: String,
      default: '150px'
    },
    height: {
      type: String,
      default: '50px'
    }
  },
  name: "ChartBox",
  data() {

    return {
      books: ["book0", "book1"],
      msg: 'this is BookList',
      polar: {
        left: 0,
        right: 0,
        top: 0,
        bottom: 0,
        xAxis: {
          type: 'category',
          data: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
          splitLine: false,
          show: false,
        },
        yAxis: {
          type: 'value',
          splitLine: false,
          show: false
        },
        series: [{
          data: [0, 0, 0, 0, 0, 0, 0],
          type: 'line',
          symbol: "none",
          smooth: true,
          areaStyle: {
            normal: {
              color: {
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [{
                  offset: 0,
                  color: this.color == 'up' ? "rgba(53,182,90,.9)" : 'rgba(255,73,74,9)' // 0% 处的颜色
                }, {
                  offset: 0.7,
                  color: this.color == 'up' ? "rgba(53,182,90,.0)" : 'rgba(255,73,74,0)' // 100% 处的颜色
                }],
                globalCoord: false // 缺省为 false
              }
            }
          },
          itemStyle: {
            normal: {
              color: this.color == 'up' ? "#17BE9E" : "#E65261",//折线点的颜色
              lineStyle: {
                color: this.color == 'up' ? "#17BE9E" : "#E65261",//折线的颜色
                width: .4
              }
            }
          }
        }]
      }

    };
  },
  components: {
    'v-chart': ECharts
  },
  methods: {},
  watch: {
    color(val) {
      this.polar.series[0].itemStyle.normal.color = val == 'up' ? '#17BE9E' : '#E65261';
      this.polar.series[0].itemStyle.normal.lineStyle.color = val == 'up' ? '#17BE9E' : '#E65261';

      this.polar.series[0].areaStyle.normal.color.colorStops[0].color = this.color == 'up' ? "rgba(53,182,90,.9)" : 'rgba(255,73,74,.9)'
      this.polar.series[0].areaStyle.normal.color.colorStops[1].color = this.color == 'up' ? "rgba(53,182,90,.0)" : 'rgba(255,73,74,0)'
    }
  },
  mounted() {

    let that = this;
    let now = parseInt((new Date()).valueOf() / 1000);
    let start = now - (3600 * 24 * 7);

    let url = "http://h5.ymkuzhan.com/market/binance/history/kline?period=" + period + "&coin=" +"btcusdt";
    let data = [];
    uni.request({
      url: url,
      method: "GET",
      dataType: "json",  //指定服务器返回的数据类型
      //jsonpCallback: "showData",  //指定回调函数名称
      success: function (response) {
        data = response.data;
        data = JSON.parse(data.data);
        data = data.sort((a, b) => a[0] - b[0]);
        if (data && data.length > 0) {
          data.forEach((item, i) => {
            let time = item[0];
            item.id = parseInt(time);
            item.timestamp = parseInt(time);
            item.open = Number(item[1])
            item.close = Number(item[4])
            item.high = Number(item[2])
            item.low = Number(item[3])
            item.volume = Number(item[5])
          })
        }

        let data0 = [];
          let data1 = [];
        data.forEach(x => {
            data0.push(x.id);
            data1.push(x.close);
          });
          let min = Math.min.apply(null, data1);

          for (let i = 0; i < data1.length; i++) {
            data1[i] = data1[i] - min;
          }
          that.polar.xAxis.data = data;
          that.polar.series[0].data = data1;




      }
    });


  }

}
</script>
