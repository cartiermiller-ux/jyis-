#!/bin/bash
# 清理：停止模拟场景 + 平掉演示用 ETH 空单
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
echo "=== $(date -Is) cleanup ETH demo ==="
echo '--- stop scenarios ---'
curl -s "$M/market/teach/stop"; echo
echo '--- login ---'
TOKEN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
AUTH="Authorization: $TOKEN"
echo "token_len=${#TOKEN}"
echo '--- close position orderId=3 ---'
curl -s -X POST "$T/tx/uCloseOrder/close?orderId=3" -H "$AUTH" | head -c 400; echo
sleep 3
echo '--- positions after ---'
curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 500; echo
echo '--- wallet after ---'
curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | head -c 300; echo
echo '--- ETH quote restored ---'
curl -s "$M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo '--- DB position status ---'
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,member_id,symbol,direction,open_price,close_price,profit_and_loss,status,close_status FROM ex76483.t_position WHERE member_id=14 ORDER BY id DESC LIMIT 5;" 2>/dev/null
echo "=== done $(date -Is) ==="
