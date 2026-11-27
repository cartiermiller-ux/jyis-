#!/bin/bash
# 联动测试：外汇(2笔) + 永续(2笔) 单控 -> 行情联动 / 后台显示 / 平仓结算一致性
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
MKT=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
MYSQL="/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p__DB_PASSWORD__"
CLI=/www/server/redis/src/redis-cli

# ---- admin token ----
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
echo "=== $(date -Is) multi control tests admin=${#TOKEN} member=${#MTOKEN} ==="

wallet() { curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p'; }
cleanup_keys() {
  $CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*forexOrderControl*' '*contractOrderControl*' 2>/dev/null
  curl -s "$MKT/market/teach/stop" >/dev/null
}

fx_case() {
  local name=$1 dir=$2 pts=$3 pipmode=$4
  echo "---------- FX CASE $name : AUDUSD dir=$dir points=$pts pipMode=$pipmode ----------"
  curl -s -X POST "$USER/uc/order/submitOrder?direction=$dir&entrustType=0&volume=0.01&symbol=AUDUSD&sl=0&leverage=100&tp=0" -H "$MH" >/dev/null
  sleep 2
  POS=$(curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH")
  PID=$(echo "$POS" | grep -o '"id":[0-9]*' | head -1 | cut -d: -f2)
  OPEN=$(echo "$POS" | sed -n 's/.*"openPrice":\([0-9.]*\).*/\1/p' | head -1)
  PRIN=$(echo "$POS" | sed -n 's/.*"principalAmount":\([0-9.]*\).*/\1/p' | head -1)
  echo "pid=$PID open=$OPEN principal=$PRIN"
  CTRL=$(curl -s -X POST "$ADMIN/admin/position/control?positionId=$PID&points=$pts&pipMode=$pipmode&durationMinutes=2&trend=auto&pushMarket=1&remark=$name" -H "$AH")
  echo "$CTRL" | head -c 700; echo
  TP=$(echo "$CTRL" | sed -n 's/.*"targetPrice":\([0-9.]*\).*/\1/p' | head -1)
  TR=$(echo "$CTRL" | sed -n 's/.*"targetRate":\([0-9.-]*\).*/\1/p' | head -1)
  PV=$(echo "$CTRL" | sed -n 's/.*"pipValue":\([0-9.eE-]*\).*/\1/p' | head -1)
  sleep 6
  Q1=$(curl -s "$MKT/market/market/forex/getPrice2?code=AUDUSD" | grep -oE '"close":"[0-9.]+"' | head -1)
  echo "quote_after_ctrl=$Q1  targetPrice=$TP targetRate=$TR pipValue=$PV"
  echo -n 'admin row: '; curl -s -X POST "$ADMIN/admin/position/page?pageNo=1&pageSize=10&login=user@ymkuzhan.com&winLose=" -H "$AH" > /tmp/fxr.json; grep -o "\"id\":$PID[^}]*" /tmp/fxr.json | grep -oE '"controlTargetRate":[0-9.]*|"controlStatus":"[^"]*"|"controlTrend":"[^"]*"' | tr '\n' ' '; echo
  echo -n 'user display pnl: '; curl -s "$USER/uc/order/getPositionList?status=1&symbol=AUDUSD" -H "$MH" | grep -o "\"id\":$PID[^}]*" | grep -oE '"profitAndLoss":[0-9.-]*' | head -1; echo
  sleep 4
  W0=$(wallet)
  curl -s -X POST "$USER/uc/order/closePosition?positionId=$PID&symbol=AUDUSD" -H "$MH" >/dev/null
  sleep 2
  W1=$(wallet)
  DELTA=$(awk -v a="$W0" -v b="$W1" 'BEGIN{printf "%.4f", b-a}')
  DBP=$($MYSQL -N -e "SELECT profit_and_loss FROM ex76483.t_position WHERE id=$PID;" 2>/dev/null | head -1)
  EXPECTED=$(awk -v p="$PRIN" -v r="$TR" 'BEGIN{printf "%.4f", p*r/100}')
  echo "RESULT-FX-$name wallet_delta=$DELTA db_profit=$DBP expected_forced_pnl=$EXPECTED"
  cleanup_keys
  sleep 1
}

ct_case() {
  local name=$1 dir=$2 pts=$3
  echo "---------- CT CASE $name : ETH dir=$dir points=$pts price-points ----------"
  RESP=$(curl -s -X POST "$TX/tx/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=2000&leverage=20&direction=$dir&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$MH")
  OID=$(echo "$RESP" | sed -n 's/.*"id":\([0-9]*\).*/\1/p' | head -1)
  OPEN=$(echo "$RESP" | sed -n 's/.*"openPrice":\([0-9.]*\).*/\1/p' | head -1)
  PRIN=$(echo "$RESP" | sed -n 's/.*"principalAmount":\([0-9.]*\).*/\1/p' | head -1)
  echo "oid=$OID open=$OPEN principal=$PRIN"
  CTRL=$(curl -s -X POST "$ADMIN/admin/swapOrder/control?orderId=$OID&points=$pts&durationMinutes=2&trend=auto&pushMarket=1&remark=$name" -H "$AH")
  echo "$CTRL" | head -c 700; echo
  TP=$(echo "$CTRL" | sed -n 's/.*"targetPrice":\([0-9.]*\).*/\1/p' | head -1)
  TR=$(echo "$CTRL" | sed -n 's/.*"targetRate":\([0-9.-]*\).*/\1/p' | head -1)
  sleep 8
  Q1=$(curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1)
  echo "quote_after_ctrl=$Q1 targetPrice=$TP targetRate=$TR"
  echo -n 'admin row: '; curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=10&contractCoinId=2" -H "$AH" -H 'Content-Type: application/json' -d '{}' > /tmp/ctr.json; grep -o "\"id\":$OID[^}]*" /tmp/ctr.json | grep -oE '"controlTargetPrice":[0-9.]*|"controlStatus":"[^"]*"|"controlTrend":"[^"]*"' | tr '\n' ' '; echo
  sleep 4
  QCLOSE=$(curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1 | grep -oE '[0-9.]+')
  W0=$(wallet)
  curl -s -X POST "$TX/tx/uCloseOrder/close?orderId=$OID" -H "$MH" >/dev/null
  sleep 2
  W1=$(wallet)
  DELTA=$(awk -v a="$W0" -v b="$W1" 'BEGIN{printf "%.4f", b-a}')
  DBP=$($MYSQL -N -e "SELECT profit_and_loss FROM ex76483.contract_order_entrust WHERE id=$OID;" 2>/dev/null | head -1)
  # 合约盈亏近似：涨跌幅 * 名义价值 volume(2000)
  EXPECTED=$(awk -v o="$OPEN" -v c="$QCLOSE" -v d="$dir" -v v=2000 'BEGIN{ if(d==0) pnl=(c-o)/o*v; else pnl=(o-c)/o*v; printf "%.4f", pnl }')
  echo "RESULT-CT-$name quote_open=$OPEN quote_close=$QCLOSE wallet_delta=$DELTA db_profit=$DBP expected_market_pnl=$EXPECTED"
  cleanup_keys
  sleep 1
}

fx_case fx-buy-up 0 10 1
fx_case fx-buy-down 0 -10 1
ct_case ct-long-up 0 10
ct_case ct-short-down 1 -10

echo "=== $(date -Is) ALL TESTS DONE ==="
