#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+3 minutes' +%H:%M)
echo "=== $(date -Is) final verify: BTC chart overlay + start USDCAD scenario for H5 screenshot ==="
BTCV=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1 | grep -oE '[0-9.]+')
MIN=$(python3 -c "print(round(float('$BTCV')*1.03,2))")
MAX=$(python3 -c "print(round(float('$BTCV')*1.10,2))")
echo "real BTC=$BTCV range=$MIN~$MAX"
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=$MIN&maxPrice=$MAX&symbol=btc" -o /dev/null -w 'saveKline(btc) http=%{http_code}\n'
sleep 5
echo -n 'BTC quote: '; curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1
echo 'controlKline last rows (period=1min):'
curl -s -m 25 "$BASE/market/binance/history/controlKline?platformCoin=&period=1min&coin=btcusdt" | python3 -c "
import sys,json
d=json.load(sys.stdin).get('data') or []
for row in d[-3:]:
    print(row[:6])
" 2>/dev/null
echo
echo '=== start USDCAD rise scenario 1.42 -> 1.55 (3 min) for H5 screenshot ==='
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.55&symbol=USDCAD" -o /dev/null -w 'saveKline(USDCAD) http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 400; echo
