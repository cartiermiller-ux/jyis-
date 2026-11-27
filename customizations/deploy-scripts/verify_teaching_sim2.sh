#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+2 minutes' +%H:%M)
echo "=== $(date -Is) verify part2 ==="
echo '=== A) BTC scenario + controlKline(period=1min) ==='
BTCV=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1 | grep -oE '[0-9.]+')
MIN=$(python3 -c "print(round(float('$BTCV')*1.03,2))")
MAX=$(python3 -c "print(round(float('$BTCV')*1.10,2))")
echo "real BTC=$BTCV  sim range=$MIN~$MAX"
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=$MIN&maxPrice=$MAX&symbol=btc" -o /dev/null -w 'saveKline http=%{http_code}\n'
sleep 6
echo -n 'BTC quote now: '; curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1
echo 'controlKline 1min first/last:'
curl -s -m 25 "$BASE/market/binance/history/controlKline?platformCoin=&period=1min&coin=btcusdt" | python3 -c "
import sys,json
d=json.load(sys.stdin).get('data') or []
print('len=',len(d))
for row in d[:1]+d[-3:]:
    print(row[:6])
" 2>/dev/null
echo
echo '=== B) 拉低场景：USDCAD 1.45 -> 1.35 ==='
curl -s -X POST "$BASE/market/binance/kline/saveDownKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.35&maxPrice=1.45&symbol=USDCAD" -o /dev/null -w 'saveDownKline http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 500; echo
for i in 1 2 3; do sleep 8; P=$(curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1); echo "$(date +%H:%M:%S) USDCAD $P"; done
echo
echo '=== C) 修复场景：平线拉回 1.42 ==='
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.42&symbol=USDCAD" -o /dev/null -w 'flat saveKline http=%{http_code}\n'
sleep 8
curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1
echo
echo '=== D) stop ==='
curl -s "$BASE/market/teach/stop" >/dev/null
sleep 3
curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1
echo "=== done $(date -Is) ==="
