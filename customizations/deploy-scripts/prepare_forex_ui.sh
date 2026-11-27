#!/bin/bash
# 为后台截图准备：开一笔外汇订单并设置单控，保持持仓
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
ADMINLOG=/www/ex76483/logs/admin/spring.log
echo "=== $(date -Is) prepare forex control for UI screenshot ==="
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
echo '--- open forex order EURUSD 0.01 lot ---'
curl -s -X POST "$USER/uc/order/submitOrder?direction=0&entrustType=0&volume=0.01&symbol=AUDUSD&sl=0&leverage=100&tp=0" -H "$MH" | head -c 200; echo
sleep 2
POS=$(curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH")
PID=$(echo "$POS" | sed -n 's/.*"id":\([0-9]*\).*/\1/p' | head -1)
echo "position_id=$PID"
echo '--- set control +30% 5min auto ---'
curl -s -X POST "$ADMIN/admin/position/control?positionId=$PID&targetRate=30&durationMinutes=5&trend=auto&pushMarket=0&remark=UI截图" -H "$AH" | head -c 300; echo
sleep 1
echo '--- user position list ---'
curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH" | head -c 1200; echo
echo '--- admin page row ---'
curl -s -X POST "$ADMIN/admin/position/page?pageNo=1&pageSize=10&login=user@ymkuzhan.com&winLose=" -H "$AH" | sed -n 's/.*\("id":'"$PID"'.*\)/\1/p' | head -c 900; echo
echo "PID_SAVED=$PID"
