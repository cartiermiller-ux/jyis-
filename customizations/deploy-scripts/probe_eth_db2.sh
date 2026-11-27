#!/bin/bash
export LC_ALL=C
M() { docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "$1" 2>/dev/null; }
echo '=== tables swap/contract ==='
M "SHOW TABLES FROM ex76483 LIKE '%swap%';"
M "SHOW TABLES FROM ex76483 LIKE '%contract%';"
echo '=== tables member wallet ==='
M "SHOW TABLES FROM ex76483 LIKE '%wallet%';"
echo '=== tables position/entrust ==='
M "SHOW TABLES FROM ex76483 LIKE '%position%';"
M "SHOW TABLES FROM ex76483 LIKE '%entrust%';"
echo '=== demo member ==='
M "SELECT id,email FROM ex76483.member WHERE email='user@ymkuzhan.com';"
echo '=== ETH quote close ==='
curl -s 'http://127.0.0.1:6004/market/binance/redis/getLatestQuotation?coin=eth' | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print('close=',d.get('close'),'open=',d.get('open'))" 2>/dev/null
