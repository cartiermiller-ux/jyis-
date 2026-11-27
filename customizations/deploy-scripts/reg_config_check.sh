#!/bin/bash
export LC_ALL=C
echo '=== app_config all ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,value FROM ex76483.app_config ORDER BY id;" 2>/dev/null
echo '=== register-related keys in code (user) ==='
grep -rn 'invite_code_must\|mobile_must\|INVITE_CODE_MUST\|MOBILE_MUST' /opt/ex76483/build/src/java/user/src/main/java 2>/dev/null | head -10
echo '=== current email code keys in redis db1 ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS '*EMAIL_REG_CODE_*' 2>/dev/null
