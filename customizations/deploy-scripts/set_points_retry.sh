#!/bin/bash
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
MKT=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
TOKEN=""
for i in 1 2 3 4 5 6 7 8 9 10; do
  curl -s -o /dev/null "$ADMIN/admin/captcha?cid=ADMIN_LOGIN"
  curl -s -X POST "$ADMIN/admin/doLogin" -d 'username=admin&password=123456&captcha=DUMMY' >/dev/null
  sleep 3
  CAP=$(tail -200 "$ADMINLOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
  echo "attempt=$i cap=[$CAP]"
  if [ -n "$CAP" ]; then
    TOKEN=$(curl -s -X POST "$ADMIN/admin/doLogin" -d "username=admin&password=123456&captcha=$CAP" | sed -n 's/.*"AdminToken":"\([^"]*\)".*/\1/p')
    if [ -n "$TOKEN" ]; then echo "TOKEN_OK attempt=$i"; break; fi
  fi
done
AH="AdminToken: $TOKEN"
echo "token_len=${#TOKEN}"
if [ -z "$TOKEN" ]; then echo NO_TOKEN; exit 1; fi
echo '--- set control order 3 points=10 duration=2min push=1 ---'
curl -s -X POST "$ADMIN/admin/swapOrder/control?orderId=3&points=10&durationMinutes=2&trend=auto&pushMarket=1&remark=points" -H "$AH" | head -c 900; echo
sleep 2
echo '--- admin row ---'
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=10&contractCoinId=2" -H "$AH" -H 'Content-Type: application/json' -d '{}' > /tmp/cc2.json
grep -o '"id":3[^}]*' /tmp/cc2.json | head -c 1300; echo
echo '--- market ---'
curl -s "$MKT/market/teach/status" | head -c 350; echo
echo -n 'ETH quote: '; curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
