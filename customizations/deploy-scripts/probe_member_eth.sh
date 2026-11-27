#!/bin/bash
export LC_ALL=C
M() { docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "$1" 2>&1 | grep -v 'Warning' ; }
echo '=== tables like member ==='
M "SHOW TABLES FROM ex76483 LIKE '%member%';"
echo '=== members id>=14 ==='
M "SELECT id,email,account,status FROM ex76483.member WHERE id>=14 ORDER BY id LIMIT 20;"
echo '=== currency columns & ETH ==='
M "SHOW COLUMNS FROM ex76483.currency;" | awk '{print $1}' | tr '\n' ' '; echo
M "SELECT id,name,unit,is_display FROM ex76483.currency WHERE name IN ('ETH','BTC') OR unit IN ('ETH','BTC');"
echo '=== t_position for member 17 ==='
M "SELECT id,member_id,symbol,direction,type,leverage,open_price,current_price,traded_price,volume,principal_amount,profit_and_loss,status,close_status,create_date FROM ex76483.t_position WHERE member_id=17 ORDER BY id DESC LIMIT 10;"
echo '=== open positions all ==='
M "SELECT id,member_id,symbol,direction,opened=open_price,current_price,status,close_status,create_date FROM ex76483.t_position WHERE close_status=0 ORDER BY id DESC LIMIT 10;"
