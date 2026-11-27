#!/bin/bash
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
MKT=http://127.0.0.1:6004
TOKEN=$(bash /www/ex76483/scripts/newserver_admin_login_token.sh)
AH="AdminToken: $TOKEN"
echo "admin_token_len=${#TOKEN}"
echo '--- set contract control orderId=3 targetPrice=1676.86 ---'
curl -s -X POST "$ADMIN/admin/swapOrder/control?orderId=3&targetPrice=1676.86&durationMinutes=2&trend=auto&pushMarket=1&remark=test" -H "$AH" | head -c 800; echo
sleep 2
echo '--- admin contract page row ---'
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=10&contractCoinId=2" -H "$AH" -H 'Content-Type: application/json' -d '{}' > /tmp/contract_admin2.json
grep -o '"id":3[^}]*' /tmp/contract_admin2.json | head -c 1200; echo
echo '--- market scenario ---'
curl -s "$MKT/market/teach/status" | head -c 400; echo
echo -n 'ETH quote: '; curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
