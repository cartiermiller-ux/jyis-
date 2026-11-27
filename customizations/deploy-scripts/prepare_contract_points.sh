#!/bin/bash
# 点数单控测试：对当前 ETH 持仓订单设置 points=10（拉高10点）2分钟
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
MKT=http://127.0.0.1:6004
TOKEN=$(bash /www/ex76483/scripts/newserver_admin_login_token.sh)
AH="AdminToken: $TOKEN"
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
echo "admin=${#TOKEN} member=${#MTOKEN}"
POS=$(curl -s "$TX/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$MH")
echo "$POS" | head -c 900; echo
OID=$(echo "$POS" | grep -o '"id":[0-9]*' | head -1 | cut -d: -f2)
OPEN=$(echo "$POS" | sed -n 's/.*"openPrice":\([0-9.]*\).*/\1/p' | head -1)
echo "order_id=$OID open=$OPEN"
if [ -z "$OID" ]; then
  echo '--- no open position; open new ETH long ---'
  curl -s -X POST "$TX/tx/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=2000&leverage=20&direction=0&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$MH" >/dev/null
  sleep 2
  POS=$(curl -s "$TX/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$MH")
  OID=$(echo "$POS" | grep -o '"id":[0-9]*' | head -1 | cut -d: -f2)
  OPEN=$(echo "$POS" | sed -n 's/.*"openPrice":\([0-9.]*\).*/\1/p' | head -1)
  echo "order_id=$OID open=$OPEN"
fi
echo '--- set control points=10 duration=2min ---'
curl -s -X POST "$ADMIN/admin/swapOrder/control?orderId=$OID&points=10&durationMinutes=2&trend=auto&pushMarket=1&remark=points" -H "$AH" | head -c 800; echo
sleep 2
echo '--- admin row ---'
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=10&contractCoinId=2" -H "$AH" -H 'Content-Type: application/json' -d '{}' > /tmp/cctrl.json
grep -o "\"id\":$OID[^}]*" /tmp/cctrl.json | head -c 1200; echo
echo '--- market ---'
curl -s "$MKT/market/teach/status" | head -c 350; echo
echo -n 'ETH quote: '; curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo "$OID" > /tmp/contract_points_oid
