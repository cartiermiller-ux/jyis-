#!/bin/bash
export LC_ALL=C
date -Is
echo '=== cleanup orphaned db1 (old token/caches were moved to db0) ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 FLUSHDB 2>/dev/null
echo -n 'db1 keys after flush: '; redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 DBSIZE 2>/dev/null
echo -n 'db0 keys: '; redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 0 DBSIZE 2>/dev/null
echo
echo '=== final cross-service auth sanity (login on user -> call tx) ==='
rm -f /tmp/cj3
LOGIN=$(curl -s -c /tmp/cj3 -X POST 'http://127.0.0.1:6001/uc/v2/login' -d 'email=user@ymkuzhan.com&password=123456')
TOKEN=$(echo "$LOGIN" | grep -oE '"Authorization":"[^"]+"' | cut -d'"' -f4)
echo "token=$TOKEN"
echo '--- /tx authenticated with cookie ---'
curl -s -b /tmp/cj3 -X POST 'http://127.0.0.1:6012/tx/swap/wallet/getUSDTWallet' | head -c 160; echo
echo '--- /uc authenticated with cookie (GET user info) ---'
curl -s -b /tmp/cj3 -X GET 'http://127.0.0.1:6001/uc/getUserInfo' | head -c 160; echo
echo '--- admin login still works ---'
bash /opt/ex76483/scripts/admin_token.sh | head -c 160; echo
echo
echo '=== services ==='
systemctl is-active ex76483-cloud ex76483-market ex76483-user ex76483-tx ex76483-admin ex76483-redis ex76483-mongo
docker ps --format '{{.Names}} {{.Status}}' | grep kafka
free -m | head -3
