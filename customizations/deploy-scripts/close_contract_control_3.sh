#!/bin/bash
# 平掉 ETH 单控订单 3（场景未结束时平仓，验证按目标价结算）
export LC_ALL=C
USER=http://127.0.0.1:6001
TX=http://127.0.0.1:6012
MKT=http://127.0.0.1:6004
CLI=/www/server/redis/src/redis-cli
MTOKEN=$(curl -s -X POST "$USER/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | sed -n 's/.*"Authorization":"\([^"]*\)".*/\1/p')
MH="Authorization: $MTOKEN"
W0=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_before=$W0"
echo -n 'ETH quote now: '; curl -s "$MKT/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo '--- close order 3 ---'
curl -s -X POST "$TX/tx/uCloseOrder/close?orderId=3" -H "$MH" | head -c 500; echo
sleep 2
W1=$(curl -s "$TX/tx/swap/wallet/getUSDTWallet" -H "$MH" | sed -n 's/.*"coinBalance":\([0-9.]*\).*/\1/p')
echo "wallet_after=$W1"
echo '--- close-order record / DB ---'
/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p'__DB_PASSWORD__' -e "SELECT id,member_id,symbol,open_price,close_price,principal_amount,profit_and_loss,status,close_status,leverage,direction FROM ex76483.contract_order_entrust WHERE id=3;" 2>/dev/null
echo '--- cleanup control key & stop scenario ---'
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*contractOrderControl*' 2>/dev/null
echo
curl -s "$MKT/market/teach/stop" >/dev/null
echo done
