#!/bin/bash
# 点数单控最终验证：order3 points=10 1分钟 -> 平仓验证收益
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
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
echo '--- set points=10 duration=1min order3 ---'
curl -s -X POST "$ADMIN/admin/swapOrder/control?orderId=3&points=10&durationMinutes=1&trend=auto&pushMarket=1&remark=points-final" -H "$AH" | head -c 600; echo
sleep 50
echo -n 'ETH quote before close: '; curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
W0=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_before=$W0"
echo '--- close order 3 ---'
curl -s -X POST "$TX/tx/uCloseOrder/close?orderId=3" -H "$MH" | head -c 400; echo
sleep 2
W1=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_after=$W1"
DELTA=$(awk -v a="$W0" -v b="$W1" 'BEGIN{printf "%.4f", b-a}')
echo "wallet_delta=$DELTA"
echo '--- DB contract order 3 ---'
/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p'__DB_PASSWORD__' -e "SELECT id,member_id,symbol,open_price,close_price,principal_amount,profit_and_loss,status,close_status,leverage,direction FROM ex76483.contract_order_entrust WHERE id=3;" 2>/dev/null
echo '--- cleanup ---'
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*contractOrderControl*' 2>/dev/null
echo
curl -s "$MKT/market/teach/stop" >/dev/null
echo done
