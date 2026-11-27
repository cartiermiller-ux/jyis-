#!/bin/bash
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
ADMINLOG=/www/ex76483/logs/admin/spring.log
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
echo '--- set control pid5 pushMarket=1 target 30 duration 10min ---'
curl -s -X POST "$ADMIN/admin/position/control?positionId=5&targetRate=30&durationMinutes=10&trend=auto&pushMarket=1&remark=uitest" -H "$AH" | head -c 400; echo
sleep 2
echo '--- scenario status ---'
curl -s 'http://127.0.0.1:6004/market/teach/status' | head -c 300; echo
echo -n 'AUDUSD quote: '; curl -s 'http://127.0.0.1:6004/market/market/forex/getPrice2?code=AUDUSD' | grep -oE '"close":"[0-9.]+"' | head -1
