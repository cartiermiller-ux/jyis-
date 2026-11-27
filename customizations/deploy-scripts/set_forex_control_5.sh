#!/bin/bash
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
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
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
PID=5
echo '--- set control position 5 +30% 5min auto remark=uitest ---'
curl -s -X POST "$ADMIN/admin/position/control?positionId=$PID&targetRate=30&durationMinutes=5&trend=auto&pushMarket=0&remark=uitest" -H "$AH" | head -c 400; echo
sleep 2
echo '--- user position list id=5 ---'
curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH" > /tmp/fxlist.json
grep -o '"id":5[^}]*' /tmp/fxlist.json | head -c 900; echo
echo '--- admin page id=5 ---'
curl -s -X POST "$ADMIN/admin/position/page?pageNo=1&pageSize=10&login=user@ymkuzhan.com&winLose=" -H "$AH" > /tmp/fxadmin.json
grep -o '"id":5[^}]*' /tmp/fxadmin.json | head -c 1200; echo
