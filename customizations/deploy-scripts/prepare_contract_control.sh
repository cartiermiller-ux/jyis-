#!/bin/bash
# 永续合约单控测试准备：开 ETH 多单 -> 设置目标价（开仓价+10）2分钟 -> 保留用于截图
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
MKT=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
echo "=== $(date -Is) prepare contract single control ==="
TOKEN=""
for i in 1 2 3 4 5 6; do
  curl -s -o /dev/null "$ADMIN/admin/captcha?cid=ADMIN_LOGIN"
  curl -s -X POST "$ADMIN/admin/doLogin" -d 'username=admin&password=123456&captcha=DUMMY' >/dev/null
  sleep 2
  CAP=$(tail -120 "$ADMINLOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
  [ -z "$CAP" ] && continue
  TOKEN=$(curl -s -X POST "$ADMIN/admin/doLogin" -d "username=admin&password=123456&captcha=$CAP" | sed -n 's/.*"AdminToken":"\([^"]*\)".*/\1/p')
  [ -n "$TOKEN" ] && break
done
AH="AdminToken: $TOKEN"
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
echo "admin=${#TOKEN} member=${#MTOKEN}"

echo '--- open ETH long volume=2000 lev=20 ---'
curl -s -X POST "$TX/tx/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=2000&leverage=20&direction=0&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$MH" | head -c 300; echo
sleep 2
POS=$(curl -s "$TX/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$MH")
echo "$POS" | head -c 800; echo
OID=$(echo "$POS" | grep -o '"id":[0-9]*' | head -1 | cut -d: -f2)
OPEN=$(echo "$POS" | sed -n 's/.*"openPrice":\([0-9.]*\).*/\1/p' | head -1)
echo "order_id=$OID open_price=$OPEN"
TARGET=$(awk -v o="$OPEN" 'BEGIN{printf "%.2f", o+10}')
echo "target_price(open+10)=$TARGET"

echo '--- set contract control target price ---'
curl -s -X POST "$ADMIN/admin/swapOrder/control?orderId=$OID&targetPrice=$TARGET&durationMinutes=2&trend=auto&pushMarket=1&remark=test" -H "$AH" | head -c 600; echo
sleep 2
echo '--- admin contract page row ---'
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=10&contractCoinId=2" -H "$AH" -H 'Content-Type: application/json' -d '{}' > /tmp/contract_admin.json
grep -o "\"id\":$OID[^}]*" /tmp/contract_admin.json | head -c 1000; echo
echo '--- market scenario ---'
curl -s "$MKT/market/teach/status" | head -c 400; echo
echo -n 'ETH quote: '; curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo "$OID $TARGET $OPEN" > /tmp/contract_control_test.txt
