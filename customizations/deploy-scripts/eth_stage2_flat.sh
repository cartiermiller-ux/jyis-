#!/bin/bash
# ETH 拉低：第2段 冻结在 1620.70（收益率约 30%），保持 5 分钟
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+6 minutes' +%H:%M)
echo "=== $(date -Is) ETH flat freeze at 1620.70 window $F~$T ==="
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1620.70&maxPrice=1620.70&symbol=ETH" -o /dev/null -w 'saveKline flat http=%{http_code}\n'
sleep 2
curl -s "$BASE/market/teach/status" | head -c 400; echo
echo -n 'ETH quote now: '; curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
