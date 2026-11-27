#!/bin/bash
export LC_ALL=C
M() { docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "$1" 2>&1 | grep -v 'Warning'; }
echo '=== t_member 14+ ==='
M "SELECT id,email,account,status FROM ex76483.t_member WHERE id>=14 ORDER BY id LIMIT 20;"
echo '=== demo member search ==='
M "SELECT id,email,account,status FROM ex76483.t_member WHERE email LIKE '%ymkuzhan%' OR email LIKE '%vexus%' LIMIT 10;"
echo '=== ETH currency ==='
M "SELECT id,name,clone_name,is_platform_coin,is_display FROM ex76483.currency WHERE name IN ('ETH','BTC') LIMIT 5;"
echo '=== positions member 17 all ==='
M "SELECT id,member_id,symbol,direction,type,leverage,open_price,current_price,volume,principal_amount,profit_and_loss,status,close_status,create_date FROM ex76483.t_position WHERE member_id=17 ORDER BY id DESC LIMIT 10;"
echo '=== contract wallet member 17 ==='
M "SELECT id,member_id,coin_balance,usdt_balance,usdt_buy_position,usdt_sell_position,usdt_frozen_balance,usdt_buy_principal_amount,usdt_sell_principal_amount FROM ex76483.member_contract_wallet WHERE member_id=17;"
echo '=== profit_and_loss update logic grep ==='
grep -rl 'profitAndLoss\|profit_and_loss' /opt/ex76483/build/src/java/tx/src/main/java 2>/dev/null | head -5
echo '=== tx job classes ==='
ls /opt/ex76483/build/src/java/tx/src/main/java/com/e4/ 2>/dev/null
