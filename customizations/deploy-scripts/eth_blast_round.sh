#!/bin/bash
# 爆仓演示：ETH 多头 100x（保证金100U，名义10000U），模拟下跌 -1.05% => 浮亏超过保证金
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
echo "=== $(date -Is) ETH LONG 100x blast demo ==="
TOKEN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
AUTH="Authorization: $TOKEN"
echo -n 'wallet before: '; curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('coinBalance'))" 2>/dev/null
RESP=$(curl -s -X POST "$T/tx/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=10000&leverage=100&direction=0&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$AUTH")
echo "$RESP" | head -c 500; echo
OPEN=$(echo "$RESP" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print(d.get('openPrice',0))" 2>/dev/null)
OID=$(echo "$RESP" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print(d.get('id',0))" 2>/dev/null)
TARGET=$(python3 -c "print(round(float('$OPEN')*0.9895,2))")
echo "ORDER_ID=$OID OPEN=$OPEN BLAST_TARGET(-1.05%)=$TARGET"
sleep 2
F=$(date +%H:%M)
TO=$(date -d '+10 minutes' +%H:%M)
curl -s -X POST "$M/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$TO&minPrice=$TARGET&maxPrice=$TARGET&symbol=ETH" -o /dev/null -w 'freeze http=%{http_code}\n'
sleep 4
echo '--- positions (检查是否被引擎自动强平) ---'
curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 700; echo
echo -n 'ETH quote: '; curl -s "$M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo "$OID" > /tmp/eth_blast_order_id
