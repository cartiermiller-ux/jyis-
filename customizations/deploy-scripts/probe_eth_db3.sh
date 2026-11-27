#!/bin/bash
export LC_ALL=C
M() { docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "$1" 2>/dev/null; }
echo '=== members ==='
M "SELECT id,email,username,status FROM ex76483.member LIMIT 10;"
echo '=== contract_coin rows ==='
M "SELECT id,symbol,name,coin_symbol,base_symbol,leverage,open_fee,close_fee,enable FROM ex76483.contract_coin WHERE symbol LIKE '%ETH%' OR coin_symbol LIKE '%ETH%' OR name LIKE '%ETH%' LIMIT 5;"
echo '=== all contract coins ==='
M "SELECT id,symbol,coin_symbol,leverage,enable FROM ex76483.contract_coin LIMIT 30;"
echo '=== member_contract_wallet schema+rows ==='
M "SHOW COLUMNS FROM ex76483.member_contract_wallet;"
M "SELECT * FROM ex76483.member_contract_wallet LIMIT 10;"
echo '=== t_position rows ==='
M "SHOW COLUMNS FROM ex76483.t_position;"
M "SELECT * FROM ex76483.t_position ORDER BY id DESC LIMIT 10;"
echo '=== user sa-token config ==='
grep -a -A6 'sa-token' /opt/ex76483/config/user/application.yml | head -20
echo '=== currency id for ETH ==='
M "SELECT id,name,unit,is_display FROM ex76483.currency WHERE name LIKE '%ETH%' LIMIT 5;" 2>/dev/null || docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SHOW TABLES FROM ex76483 LIKE '%curr%';" 2>/dev/null
