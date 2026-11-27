#!/bin/bash
# ETH 冻结在 1620.70，用于截图（收益率≈30%）
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+10 minutes' +%H:%M)
echo "=== $(date -Is) freeze ETH at 1620.70 (${F}~${T}) ==="
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1620.70&maxPrice=1620.70&symbol=ETH" -o /dev/null -w 'saveKline flat http=%{http_code}\n'
sleep 2
curl -s "$BASE/market/teach/status" | head -c 400; echo
echo -n 'ETH quote: '; curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
