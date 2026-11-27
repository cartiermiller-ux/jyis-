#!/bin/bash
export LC_ALL=C
echo '=== swap_coin ETH ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,symbol,name,coin_symbol,base_symbol,leverage,open_fee,close_fee,enable,visible,share_number,min_volume,max_volume FROM ex76483.swap_coin WHERE symbol LIKE '%ETH%' OR coin_symbol LIKE '%ETH%' LIMIT 5;" 2>/dev/null
echo '=== demo member contract wallet ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT m.id,m.email,w.id wallet_id,w.coin_name,w.balance,w.frozen FROM ex76483.member m LEFT JOIN ex76483.member_contract_wallet w ON w.member_id=m.id WHERE m.email='user@ymkuzhan.com';" 2>/dev/null
echo '=== existing swap positions ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,member_id,contract_coin_id,direction,status,amount,open_price,leverage FROM ex76483.member_contract_position WHERE status=1 ORDER BY id DESC LIMIT 10;" 2>/dev/null
echo '=== tables like position ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW TABLES FROM ex76483 LIKE '%position%';" 2>/dev/null
echo '=== ETH latest quote ==='
curl -s 'http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=eth' | head -c 260; echo
