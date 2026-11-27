#!/bin/bash
# ETH 拉低：第1段 现在价 -> 1619.2（2分钟）
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+2 minutes' +%H:%M)
CUR=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=eth" | python3 -c "import sys,json;print(json.load(sys.stdin)['data']['close'])")
echo "=== $(date -Is) ETH pull-down stage1: current=$CUR -> 1619.20  window $F~$T ==="
curl -s -X POST "$BASE/market/binance/kline/saveDownKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1619.20&maxPrice=$CUR&symbol=ETH" -o /dev/null -w 'saveDownKline http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 400; echo
