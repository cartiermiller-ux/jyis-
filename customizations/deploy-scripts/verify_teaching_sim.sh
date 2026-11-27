#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+2 minutes' +%H:%M)
echo "=== $(date -Is) verify teaching simulator (v2 with forex kline) ==="
echo '--- market health ---'
curl -s -o /dev/null -w 'home_api %{http_code}\n' "$BASE/market/binance/redis/getHomeLatestQuotationsV2024"
echo '--- initial ---'
curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1
BTCR=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc")
echo "$BTCR" | grep -oE '"close":[0-9.]+' | head -1
BTCV=$(echo "$BTCR" | grep -oE '"close":[0-9.]+' | head -1 | grep -oE '[0-9.]+')
MIN=$(python3 -c "print(round(float('$BTCV')*1.03,2))")
MAX=$(python3 -c "print(round(float('$BTCV')*1.10,2))")
echo
echo '=== 1) 外汇拉盘场景 USDCAD 1.42 -> 1.50 ==='
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.50&symbol=USDCAD" -o /dev/null -w 'saveKline http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 500; echo
for i in 1 2 3; do
  sleep 8
  P=$(curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
  L=$(curl -s "$BASE/market/getForexList" | grep -oE '\{"kline".{0,20}"code":"USDCAD"' | head -1)
  # extract USDCAD close from list via python
  CL=$(curl -s "$BASE/market/getForexList" | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print([x.get('close') for x in d if x.get('code')=='USDCAD'])" 2>/dev/null)
  KL=$(curl -s -m 20 "$BASE/market/market/forex/v3/kline?symbol=USDCAD&interval=1min" | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print(d[-1].get('close_price'))" 2>/dev/null)
  echo "$(date +%H:%M:%S) getPrice2=$P list_close=$CL forex_kline_last_close=$KL"
done
echo
echo '=== 2) BTC 永续标的拉盘场景 ==='
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=$MIN&maxPrice=$MAX&symbol=btc" -o /dev/null -w 'saveKline http=%{http_code}\n'
sleep 6
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1
curl -s -m 25 "$BASE/market/binance/history/controlKline?platformCoin=&period=1m&coin=btcusdt" | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print('controlKline_last:', d[-1][:6])" 2>/dev/null
echo
echo '=== 3) 停止恢复 ==='
curl -s "$BASE/market/teach/stop" >/dev/null
sleep 3
curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1
echo "=== done $(date -Is) ==="
