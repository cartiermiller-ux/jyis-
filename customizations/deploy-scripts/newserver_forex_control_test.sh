#!/bin/bash
# 新服务器 外汇订单单控 端到端测试
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
MKT=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
CLI=/www/server/redis/src/redis-cli
echo "=== $(date -Is) forex order single-control test ==="

echo '--- 1) admin token ---'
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
echo "admin_token_len=${#TOKEN}"

echo '--- 2) member login ---'
LOGIN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456')
echo "$LOGIN" | head -c 200; echo
MTOKEN=$(echo "$LOGIN" | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
echo "member_token_len=${#MTOKEN}"
if [ -z "$MTOKEN" ]; then echo "MEMBER_LOGIN_FAILED"; exit 1; fi
echo -n 'contract wallet: '; curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | head -c 200; echo

echo '--- 3) open forex order AUDUSD (buy, 0.01 lot, 100x) ---'
curl -s -X POST "$USER/uc/order/submitOrder?direction=0&entrustType=0&volume=0.01&symbol=AUDUSD&sl=0&leverage=100&tp=0" -H "$MH" | head -c 300; echo
sleep 2
POS=$(curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH")
echo "$POS" | head -c 700; echo
PID=$(echo "$POS" | sed -n 's/.*"id":\([0-9]*\).*/\1/p' | head -1)
echo "position_id=$PID"

echo '--- 4) admin set single control: +30%%, 2min, auto trend, push market ---'
curl -s -X POST "$ADMIN/admin/position/control?positionId=$PID&targetRate=30&durationMinutes=2&trend=auto&pushMarket=1&remark=test" -H "$AH" | head -c 600; echo
sleep 2
echo '--- admin position page row ---'
curl -s -X POST "$ADMIN/admin/position/page?pageNo=1&pageSize=10&login=user@ymkuzhan.com&winLose=" -H "$AH" | head -c 1200; echo
echo '--- user position list (should show controlled profitAndLoss) ---'
curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH" | head -c 700; echo
echo '--- market scenario status ---'
curl -s "$MKT/market/teach/status" | head -c 400; echo
echo -n 'AUDUSD quote: '; curl -s "$MKT/market/market/forex/getPrice2?code=AUDUSD" | grep -oE '"close":"[0-9.]+"' | head -1

echo '--- 5) close position (controlled) ---'
W0=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_before=$W0"
curl -s -X POST "$USER/uc/order/closePosition?positionId=$PID&symbol=AUDUSD" -H "$MH" | head -c 300; echo
sleep 2
W1=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_after=$W1"
echo '--- history position row (DB) ---'
mysql -h127.0.0.1 -uex76483 -p'__DB_PASSWORD__' -e "SELECT id,member_id,symbol,direction,open_price,close_price,principal_amount,profit_and_loss,status FROM ex76483.t_position WHERE id=$PID;" 2>/dev/null
echo '--- control key after close ---'
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*forexOrderControl*' 2>/dev/null
echo
echo '--- stop market scenario ---'
curl -s "$MKT/market/teach/stop" >/dev/null
echo cleaned
echo "=== done $(date -Is) ==="
