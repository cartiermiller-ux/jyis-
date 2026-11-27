#!/bin/bash
export LC_ALL=C
M="/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p__DB_PASSWORD__"
echo '=== position-related tables ==='
$M -N -e "SHOW TABLES FROM ex76483 LIKE '%position%';" 2>/dev/null
echo '=== t_position columns ==='
$M -e "SHOW COLUMNS FROM ex76483.t_position;" 2>/dev/null | awk '{print $1}' | tr '\n' ' '; echo
echo '=== t_position count & samples ==='
$M -e "SELECT COUNT(*) AS cnt FROM ex76483.t_position;" 2>/dev/null
$M -e "SELECT id,member_id,login,symbol,direction,category,leverage,open_price,current_price,volume,principal_amount,profit_and_loss,status,close_status,create_date FROM ex76483.t_position ORDER BY id DESC LIMIT 12;" 2>/dev/null
echo '=== contract_order_entrust count & samples ==='
$M -e "SELECT COUNT(*) AS cnt FROM ex76483.contract_order_entrust;" 2>/dev/null
$M -e "SELECT id,member_id,symbol,coin_symbol,direction,contract_id,leverage,open_price,current_price,volume,principal_amount,profit_and_loss,status,close_status,create_date FROM ex76483.contract_order_entrust ORDER BY id DESC LIMIT 10;" 2>/dev/null
echo '=== forex-related tables ==='
$M -N -e "SHOW TABLES FROM ex76483 LIKE '%forex%';" 2>/dev/null
$M -N -e "SHOW TABLES FROM ex76483 LIKE '%second%';" 2>/dev/null
