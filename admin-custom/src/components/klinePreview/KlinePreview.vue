<template>
  <div class="kline-preview-root">
    <div ref="chartRef" class="kline-preview-canvas" :style="{ height: (height || 300) + 'px' }"></div>
  </div>
</template>

<script setup lang="ts">
import { computed, nextTick, onBeforeUnmount, onMounted, ref, watch } from 'vue';
import * as echarts from 'echarts';

const props = defineProps({
  symbol: { type: String, default: '' },
  openPrice: { type: [Number, String], default: 0 },
  targetPrice: { type: [Number, String], default: 0 },
  durationMinutes: { type: [Number, String], default: 10 },
  direction: { type: String, default: 'up' },
  height: { type: [Number, String], default: 300 },
});

const chartRef = ref<HTMLDivElement>();
let chart: echarts.ECharts | null = null;
let resizeObserver: ResizeObserver | null = null;

const openNum = computed(() => Number(props.openPrice));
const targetNum = computed(() => Number(props.targetPrice));
const totalMinutes = computed(() => Math.max(1, Number(props.durationMinutes) || 10));

const valid = computed(() => Number.isFinite(openNum.value) && Number.isFinite(targetNum.value) && openNum.value > 0 && targetNum.value > 0);

function priceDigits(v: number) {
  const a = Math.abs(v);
  if (a < 1) return 5;
  if (a < 10) return 4;
  if (a < 1000) return 2;
  return 2;
}

function buildCandles() {
  const open = openNum.value;
  const target = targetNum.value;
  const n = 24;
  const move = target - open;
  const step = move / n;
  // 模拟波动幅度：让走势有涨有跌、有上下影线，而不是一条直线
  const vol = Math.max(Math.abs(move) * 0.12, open * 0.00004);
  let seed = Math.round(Math.abs(open) * 1000 + Math.abs(target) * 1000 + (props.symbol || '').length * 17) % 9973;
  const rnd = (k: number) => {
    const x = Math.sin((k + 1) * 12.9898 + seed * 0.017) * 43758.5453;
    return x - Math.floor(x);
  };
  const closes: number[] = [open];
  for (let i = 1; i < n; i++) {
    const wave = Math.sin(i * 1.7 + seed * 0.03) * vol * 0.55 + (rnd(i) - 0.5) * vol * 0.9;
    closes.push(open + step * i + wave);
  }
  closes.push(target);
  // 把中间波动收敛到目标价：保证最后一根K线收盘=目标价
  const err = target - closes[n];
  for (let i = 1; i <= n; i++) {
    closes[i] += err * (i / n);
  }
  closes[n] = target;

  const totalMs = totalMinutes.value * 60 * 1000;
  const candles: any[] = [];
  const labels: string[] = [];
  for (let i = 0; i < n; i++) {
    const o = closes[i];
    const c = closes[i + 1];
    const range = Math.abs(c - o);
    const wick = (0.25 + 0.55 * rnd(i + 300)) * Math.max(range, vol * 0.8);
    const h = Math.max(o, c) + wick;
    const l = Math.min(o, c) - wick;
    candles.push([
      Number(o.toFixed(8)),
      Number(c.toFixed(8)),
      Number(l.toFixed(8)),
      Number(h.toFixed(8)),
    ]);
    const minutes = (i + 1) * totalMinutes.value / n;
    labels.push(totalMinutes.value <= 2 ? `${(minutes * 60).toFixed(0)}s` : (minutes >= 60 ? `${(minutes / 60).toFixed(1)}h` : `${minutes.toFixed(0)}m`));
  }
  return { candles, labels, start: Date.now(), totalMs };
}

function render() {
  if (!chart || !chartRef.value) return;
  if (!valid.value) {
    chart.clear();
    return;
  }
  const { candles, labels } = buildCandles();
  const open = openNum.value;
  const target = targetNum.value;
  const up = target >= open;
  const digit = priceDigits(open);
  const directionText = up ? '拉高' : '拉低';
  chart.setOption({
    animation: true,
    grid: { left: 8, right: 18, top: 52, bottom: 26, containLabel: true },
    title: {
      text: `${props.symbol || ''} ${directionText}模拟走势 · ${totalMinutes.value} 分钟`,
      subtext: `起点 ${open.toFixed(digit)}  →  目标 ${target.toFixed(digit)}（${((target / open - 1) * 100).toFixed(2)}%）`,
      left: 10,
      top: 6,
      textStyle: { fontSize: 13, fontWeight: 600, color: '#303133' },
      subtextStyle: { fontSize: 12, color: up ? '#e63946' : '#14a44d' },
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' },
      valueFormatter: (v: any) => (typeof v === 'number' ? v.toFixed(digit) : v),
    },
    xAxis: {
      type: 'category',
      data: labels,
      boundaryGap: true,
      axisLine: { lineStyle: { color: '#dcdfe6' } },
      axisLabel: { color: '#909399', fontSize: 10, interval: Math.max(0, Math.floor(labels.length / 8) - 1) },
    },
    yAxis: {
      type: 'value',
      scale: true,
      splitLine: { lineStyle: { color: '#f0f2f5' } },
      axisLabel: { color: '#909399', fontSize: 10, formatter: (v: number) => v.toFixed(digit) },
    },
    series: [
      {
        type: 'candlestick',
        name: props.symbol || '模拟K线',
        data: candles,
        itemStyle: {
          color: '#ef232a',
          color0: '#14b143',
          borderColor: '#ef232a',
          borderColor0: '#14b143',
        },
        markLine: {
          symbol: ['none', 'none'],
          silent: true,
          lineStyle: { type: 'dashed', color: up ? '#ef232a' : '#14b143', width: 1 },
          label: { formatter: `目标 ${target.toFixed(digit)}`, color: '#606266', fontSize: 11, position: 'insideEndTop' },
          data: [{ yAxis: target }],
        },
      },
    ],
  }, true);
}

function resize() {
  chart && chart.resize();
}

onMounted(() => {
  if (!chartRef.value) return;
  chart = echarts.init(chartRef.value);
  render();
  window.addEventListener('resize', resize);
  // 弹窗/布局动画完成后容器宽度才稳定，需延迟 resize，否则图表会挤在左侧
  setTimeout(() => {
    resize();
    render();
  }, 150);
  setTimeout(resize, 500);
  if (typeof ResizeObserver !== 'undefined') {
    resizeObserver = new ResizeObserver(() => resize());
    resizeObserver.observe(chartRef.value);
  }
});

watch(
  () => [props.symbol, props.openPrice, props.targetPrice, props.durationMinutes, props.direction],
  () => nextTick(render)
);

onBeforeUnmount(() => {
  window.removeEventListener('resize', resize);
  if (resizeObserver) {
    resizeObserver.disconnect();
    resizeObserver = null;
  }
  if (chart) {
    chart.dispose();
    chart = null;
  }
});
</script>

<style scoped>
.kline-preview-root {
  width: 100%;
}
.kline-preview-canvas {
  width: 100%;
  min-height: 220px;
  background: #fff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
}
</style>
