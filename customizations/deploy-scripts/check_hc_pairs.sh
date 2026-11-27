#!/bin/bash
export LC_ALL=C
echo '=== exchange_coin columns ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW COLUMNS FROM ex76483.exchange_coin;" 2>/dev/null | awk '{print $1}' | tr '\n' ' '; echo
echo '=== pairs involving HC ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT * FROM ex76483.exchange_coin WHERE coin_name='HC' OR symbol LIKE '%HC%' LIMIT 5;" 2>/dev/null
echo '=== all exchange pairs (first 30) ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT id,symbol,coin_name,enable FROM ex76483.exchange_coin LIMIT 30;" 2>/dev/null
echo '=== HC current quote now (after pump window) ==='
curl -s 'http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=hc' | head -c 260; echo
echo
echo '=== hc pump test log tail ==='
tail -12 /opt/ex76483/logs/hc_pump_test.log
