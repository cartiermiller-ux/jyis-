#!/bin/bash
export LC_ALL=C
echo '=== admin table columns ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW COLUMNS FROM ex76483.admin;" 2>/dev/null | awk '{print $1}' | tr '\n' ' '; echo
echo '=== admin rows ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,username,google_key,google_state,enable,status FROM ex76483.admin;" 2>/dev/null
echo '=== app_config google ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,value FROM ex76483.app_config WHERE name LIKE '%google%' OR name LIKE '%auth%';" 2>/dev/null
echo '=== system_config ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT * FROM ex76483.system_config;" 2>/dev/null
echo '=== login without google code (localhost) ==='
curl -s -o /dev/null 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
LUA="local v=redis.call('GET','\172\237\000\005t\000\019CAPTCHA_ADMIN_LOGIN'); if v then return v end return 'NIL'"
V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw EVAL "$LUA" 0 2>/dev/null)
CAP=${V: -4}
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=$CAP"
echo
