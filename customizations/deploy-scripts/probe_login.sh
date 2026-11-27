#!/bin/bash
export LC_ALL=C
M() { docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "$1" 2>&1 | grep -v 'Warning'; }
echo '=== t_member columns ==='
M "SHOW COLUMNS FROM ex76483.t_member;" | awk '{print $1}' | tr '\n' ' '; echo
echo '=== demo member ==='
M "SELECT id,email FROM ex76483.t_member WHERE email LIKE '%ymkuzhan%' OR email LIKE '%vexus%' LIMIT 10;"
echo '=== login test ==='
curl -s -X POST 'http://127.0.0.1:6001/uc/v2/login' -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | head -c 400; echo
echo '=== tx wallet (no token) ==='
curl -s 'http://127.0.0.1:6012/tx/swap/wallet/getUSDTWallet' | head -c 200; echo
