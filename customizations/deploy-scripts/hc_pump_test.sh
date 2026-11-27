#!/bin/bash
# HC 平台币“拉盘/修复”实测：插入人工K线 → 观察 Redis 报价被覆盖与恢复
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
NOWHM=$(date +%H:%M)
FROM=$(date -d '-1 minute' +%H:%M)
TO=$(date -d '+3 minutes' +%H:%M)
echo "=== $(date -Is) HC pump test: ${FROM}~${TO} min=0.15 max=0.18 ==="
echo '--- before ---'
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=hc" | head -c 320; echo
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=agld" | head -c 200; echo
echo '--- insert artificial kline (拉高) ---'
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$FROM&toDate=$DATE&toTime=$TO&minPrice=0.15&maxPrice=0.18&symbol=hc" -o /dev/null -w 'saveKline http=%{http_code}\n'
echo '--- verify mongo artificial klines ---'
curl -s -X POST "$BASE/market/binance/kline/findKline?symbol=hc&period=1m" | head -c 400; echo
echo '--- poll hc quote every 10s for 240s ---'
for i in $(seq 1 24); do
  TS=$(date +%H:%M:%S)
  HC=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=hc")
  CLOSE=$(echo "$HC" | grep -oE '"close":[0-9.]+' | head -1)
  AG=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=agld" | grep -oE '"close":[0-9.]+' | head -1)
  echo "$TS hc:$CLOSE agld:$AG"
  sleep 10
done
echo '=== done $(date -Is) ==='
