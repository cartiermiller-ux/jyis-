#!/bin/bash
# 永续 ETH “拉低”场景：从现价跌 1.5%（约 1620），窗口 4 分钟
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+4 minutes' +%H:%M)
CUR=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=eth" | python3 -c "import sys,json;print(json.load(sys.stdin)['data']['close'])")
MIN=$(python3 -c "print(round(float('$CUR')*0.985,2))")
echo "=== $(date -Is) ETH pull-down scenario: current=$CUR  target_min=$MIN  $F ~ $T ==="
curl -s -X POST "$BASE/market/binance/kline/saveDownKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=$MIN&maxPrice=$CUR&symbol=ETH" -o /dev/null -w 'saveDownKline http=%{http_code}\n'
echo '--- status ---'
curl -s "$BASE/market/teach/status" | head -c 500; echo
echo '--- quote now ---'
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
