#!/bin/bash
export LC_ALL=C
echo '=== admin row (google fields) ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,username,google_key,google_state,enable,status FROM ex76483.admin;" 2>/dev/null
echo '=== app_config google ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,value FROM ex76483.app_config WHERE name LIKE '%google%';" 2>/dev/null
echo '=== deployed admin login chunk mentions google validation? ==='
grep -o '请输入验证码' /www/wwwroot/mt4.vexus.us.com/admin/assets/*.js 2>/dev/null | head -3
grep -o 'Google验证码' /www/wwwroot/mt4.vexus.us.com/admin/assets/*.js 2>/dev/null | head -3
grep -o '请输入Google' /www/wwwroot/mt4.vexus.us.com/admin/assets/*.js 2>/dev/null | head -3
