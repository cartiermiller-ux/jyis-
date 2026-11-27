#!/bin/bash
# 收尾：平掉测试持仓 5（按单控收益率），清理控制 key / 模拟行情
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
MKT=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
CLI=/www/server/redis/src/redis-cli
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
W0=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_before=$W0"
echo '--- close position 5 (controlled) ---'
curl -s -X POST "$USER/uc/order/closePosition?positionId=5&symbol=AUDUSD" -H "$MH" | head -c 200; echo
sleep 2
W1=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_after=$W1"
echo '--- DB position 5 ---'
/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p'__DB_PASSWORD__' -e "SELECT id,member_id,symbol,direction,open_price,close_price,principal_amount,profit_and_loss,status FROM ex76483.t_position WHERE id=5;" 2>/dev/null
echo '--- cleanup control keys ---'
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*forexOrderControl*' 2>/dev/null
echo
echo '--- stop market scenarios ---'
curl -s "$MKT/market/teach/stop" >/dev/null
echo done
