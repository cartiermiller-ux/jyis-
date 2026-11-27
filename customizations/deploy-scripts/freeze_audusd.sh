#!/bin/bash
# 把 AUDUSD 模拟价固定在 0.66644（相对开仓价 0.66445 约 +0.3% → 100x 约 +30%），用于 H5 截图
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d); F=$(date +%H:%M); T=$(date -d '+15 minutes' +%H:%M)
echo "=== $(date -Is) freeze AUDUSD at 0.66644 ==="
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=0.66644&maxPrice=0.66644&symbol=AUDUSD" -o /dev/null -w 'saveKline http=%{http_code}\n'
sleep 2
curl -s "$BASE/market/teach/status" | head -c 300; echo
echo -n 'AUDUSD quote: '; curl -s "$BASE/market/market/forex/getPrice2?code=AUDUSD" | grep -oE '"close":"[0-9.]+"' | head -1
