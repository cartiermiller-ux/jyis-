#!/bin/bash
# 外汇点数单控验证
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
MKT=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
CLI=/www/server/redis/src/redis-cli
TOKEN=""
for i in 1 2 3 4 5 6 7 8; do
  curl -s -o /dev/null "$ADMIN/admin/captcha?cid=ADMIN_LOGIN"
  curl -s -X POST "$ADMIN/admin/doLogin" -d 'username=admin&password=123456&captcha=DUMMY' >/dev/null
  sleep 3
  CAP=$(tail -200 "$ADMINLOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
  [ -n "$CAP" ] || continue
  TOKEN=$(curl -s -X POST "$ADMIN/admin/doLogin" -d "username=admin&password=123456&captcha=$CAP" | sed -n 's/.*"AdminToken":"\([^"]*\)".*/\1/p')
  [ -n "$TOKEN" ] && break
done
AH="AdminToken: $TOKEN"
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
echo "admin=${#TOKEN} member=${#MTOKEN}"
POS=$(curl -s "$USER/uc/order/getPositionList?status=1" -H "$MH")
echo "$POS" | head -c 1200; echo
PID=$(echo "$POS" | grep -o '"id":[0-9]*' | head -1 | cut -d: -f2)
SYM=$(echo "$POS" | sed -n 's/.*"symbol":"\([^"]*\)".*/\1/p' | head -1)
OPEN=$(echo "$POS" | sed -n 's/.*"openPrice":\([0-9.]*\).*/\1/p' | head -1)
echo "position_id=$PID symbol=$SYM open=$OPEN"
# AUDUSD 5位报价，10个点=0.0010；GOLD 10点=10
POINTS=0.0010
case "$SYM" in GOLD|XAUUSD) POINTS=10;; esac
echo '--- set forex points control ---'
curl -s -X POST "$ADMIN/admin/position/control?positionId=$PID&points=$POINTS&durationMinutes=2&trend=auto&pushMarket=1&remark=points" -H "$AH" | head -c 800; echo
sleep 2
echo '--- admin row ---'
curl -s -X POST "$ADMIN/admin/position/page?pageNo=1&pageSize=10&login=user@ymkuzhan.com&winLose=" -H "$AH" > /tmp/fxpoints.json
grep -o "\"id\":$PID[^}]*" /tmp/fxpoints.json | head -c 1100; echo
echo '--- market ---'
curl -s "$MKT/market/teach/status" | head -c 300; echo
echo '--- cancel control & stop scenario ---'
curl -s -X POST "$ADMIN/admin/position/control-cancel?positionId=$PID" -H "$AH" | head -c 120; echo
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*forexOrderControl*' 2>/dev/null
echo
curl -s "$MKT/market/teach/stop" >/dev/null
echo done
