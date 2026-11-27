#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+6 minutes' +%H:%M)
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.80&symbol=USDCAD" -o /dev/null -w 'saveKline http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 300; echo
