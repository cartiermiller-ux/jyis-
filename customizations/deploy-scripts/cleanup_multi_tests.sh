#!/bin/bash
export LC_ALL=C
USER=http://127.0.0.1:6001
MKT=http://127.0.0.1:6004
MYSQL="/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p__DB_PASSWORD__"
CLI=/www/server/redis/src/redis-cli
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
echo '--- open forex positions ---'
$MYSQL -e "SELECT id,member_id,symbol,direction,open_price,volume,principal_amount,status,create_date FROM ex76483.t_position WHERE status=1 ORDER BY id;" 2>/dev/null
echo '--- close leftover test forex positions (id>=6) ---'
for id in $($MYSQL -N -e "SELECT id FROM ex76483.t_position WHERE status=1 AND id>=6;" 2>/dev/null); do
  SYM=$($MYSQL -N -e "SELECT symbol FROM ex76483.t_position WHERE id=$id;" 2>/dev/null)
  echo -n "close $id $SYM: "
  curl -s -X POST "$USER/uc/order/closePosition?positionId=$id&symbol=$SYM" -H "$MH" | head -c 120; echo
done
echo '--- open contract orders ---'
$MYSQL -e "SELECT id,member_id,symbol,direction,status,close_status,open_price,profit_and_loss FROM ex76483.contract_order_entrust WHERE status=3 OR close_status=0 ORDER BY id;" 2>/dev/null
echo '--- cleanup keys/scenarios ---'
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*forexOrderControl*' '*contractOrderControl*' 2>/dev/null
echo
curl -s "$MKT/market/teach/stop" >/dev/null
echo done
