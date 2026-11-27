#!/bin/bash
# 收尾：按订单ID平仓（模拟价）并停止模拟
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
OID=${1:-5}
echo "=== $(date -Is) close order $OID at simulated price ==="
TOKEN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
AUTH="Authorization: $TOKEN"
echo -n 'wallet before: '; curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('coinBalance'))" 2>/dev/null
echo -n 'close: '; curl -s -X POST "$T/tx/uCloseOrder/close?orderId=$OID" -H "$AUTH" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print('profitAndLoss=',d.get('profitAndLoss'),'status=',d.get('status'))" 2>/dev/null
sleep 2
echo -n 'wallet after: '; curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('coinBalance'))" 2>/dev/null
echo -n 'positions: '; curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 120; echo
curl -s "$M/market/teach/stop" >/dev/null; echo 'scenario stopped'
echo -n 'ETH quote restored: '; curl -s "$M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo "=== done $(date -Is) ==="
