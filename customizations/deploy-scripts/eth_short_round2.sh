#!/bin/bash
# 第二轮演示：开空 ETH 100U 保证金(20x)，随后冻结在 开仓价×0.985 => 约 +30% 收益率
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
echo "=== $(date -Is) ETH short demo round2 ==="
TOKEN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
AUTH="Authorization: $TOKEN"
echo "token_len=${#TOKEN}"
echo '--- open SHORT ETH volume=2000 leverage=20 ---'
RESP=$(curl -s -X POST "$T/tx/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=2000&leverage=20&direction=1&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$AUTH")
echo "$RESP" | head -c 400; echo
OPEN=$(echo "$RESP" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print(d.get('openPrice',0))" 2>/dev/null)
echo "OPEN_PRICE=$OPEN"
TARGET=$(python3 -c "print(round(float('$OPEN')*0.985,2))")
echo "TARGET_PRICE(0.985x)=$TARGET"
sleep 2
POS=$(curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH")
echo "$POS" | head -c 600; echo
F=$(date +%H:%M)
TO=$(date -d '+10 minutes' +%H:%M)
echo "--- freeze ETH at $TARGET ($F~$TO) ---"
curl -s -X POST "$M/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$TO&minPrice=$TARGET&maxPrice=$TARGET&symbol=ETH" -o /dev/null -w 'saveKline http=%{http_code}\n'
sleep 2
curl -s "$M/market/teach/status" | head -c 350; echo
echo -n 'ETH quote now: '; curl -s "$M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
