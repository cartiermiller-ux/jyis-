#!/bin/bash
# HC “黑客攻击/暴跌→修复”场景实测
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
T1=$(date -d '+1 minute' +%H:%M)
T2=$(date -d '+2 minutes' +%H:%M)
T3=$(date -d '+4 minutes' +%H:%M)
echo "=== $(date -Is) HC crash+repair test: crash ${T1}-${T2} @0.06-0.07, repair ${T2}-${T3} @0.128 ==="
echo '--- before ---'
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=hc" | grep -oE '"(close|open|high|low)":[0-9.]+' | tr '\n' ' '; echo
echo '--- insert crash kline ---'
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$T1&toDate=$DATE&toTime=$T2&minPrice=0.06&maxPrice=0.07&symbol=hc" -o /dev/null -w 'crash saveKline http=%{http_code}\n'
echo '--- insert repair kline (flat 0.128) ---'
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$T2&toDate=$DATE&toTime=$T3&minPrice=0.128&maxPrice=0.128&symbol=hc" -o /dev/null -w 'repair saveKline http=%{http_code}\n'
echo '--- poll hc 180s ---'
for i in $(seq 1 18); do
  TS=$(date +%H:%M:%S)
  HC=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=hc" | grep -oE '"close":[0-9.]+' | head -1)
  echo "$TS hc:$HC"
  sleep 10
done
echo '=== done $(date -Is) ==='
