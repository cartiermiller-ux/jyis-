#!/bin/bash
# 第二轮收尾：在模拟价平仓（实现约30%收益），然后停止模拟恢复真实行情
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
echo "=== $(date -Is) close ETH short at simulated price ==="
TOKEN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
AUTH="Authorization: $TOKEN"
echo '--- wallet before close ---'
curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print('coinBalance=',d.get('coinBalance'))" 2>/dev/null
echo '--- close orderId=4 ---'
curl -s -X POST "$T/tx/uCloseOrder/close?orderId=4" -H "$AUTH" | head -c 500; echo
sleep 3
echo '--- wallet after close ---'
curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print('coinBalance=',d.get('coinBalance'))" 2>/dev/null
echo '--- positions ---'
curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 300; echo
echo '--- stop scenario ---'
curl -s "$M/market/teach/stop"; echo
echo -n 'ETH quote restored: '; curl -s "$M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo "=== done $(date -Is) ==="
