#!/bin/bash
# 教学模拟器验收：外汇(USDCAD) 拉盘 + 永续标的(BTC) 拉盘 + 停止恢复
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+2 minutes' +%H:%M)
echo "=== $(date -Is) teaching simulator acceptance ==="
echo '--- initial quotes ---'
USDCAD0=$(curl -s "$BASE/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
BTC0=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1)
echo "USDCAD0=$USDCAD0  BTC0=$BTC0"
BTCV=$(echo "$BTC0" | grep -oE '[0-9.]+' | head -1)
MIN=$(python3 -c "print(round(float('$BTCV')*1.03,2))" 2>/dev/null || echo 60000)
MAX=$(python3 -c "print(round(float('$BTCV')*1.10,2))" 2>/dev/null || echo 64000)
echo "BTC simulated range: $MIN ~ $MAX"

echo
echo '=== 1) 外汇拉盘：USDCAD 1.42 -> 1.50 ==='
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.50&symbol=USDCAD" -o /dev/null -w 'saveKline(USDCAD) http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 400; echo
for i in 1 2 3; do
  sleep 8
  P=$(curl -s "$BASE/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
  L=$(curl -s "$BASE/market/stock/getInitForexListData" | grep -oE '"code":"USDCAD"[^}]*' | head -c 220)
  echo "$(date +%H:%M:%S) getPrice2 $P | list: $L"
done

echo
echo '=== 2) 永续标的拉盘：BTC 现价×1.03 -> ×1.10 ==='
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=$MIN&maxPrice=$MAX&symbol=btc" -o /dev/null -w 'saveKline(BTC) http=%{http_code}\n'
curl -s "$BASE/market/teach/status" | head -c 600; echo
sleep 8
B=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1)
K=$(curl -s -m 25 "$BASE/market/binance/history/controlKline?platformCoin=&period=1m&coin=btcusdt" | tail -c 260)
echo "$(date +%H:%M:%S) BTC getLatestQuotation $B"
echo "controlKline last: $K"

echo
echo '=== 3) 停止恢复（真实行情） ==='
curl -s "$BASE/market/teach/stop"; echo
sleep 3
USDCAD1=$(curl -s "$BASE/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
BTC1=$(curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1)
echo "after stop: USDCAD1=$USDCAD1  BTC1=$BTC1"
echo '--- status after stop ---'
curl -s "$BASE/market/teach/status" | head -c 300; echo
echo "=== done $(date -Is) ==="
