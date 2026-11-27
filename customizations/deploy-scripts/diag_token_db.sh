#!/bin/bash
export LC_ALL=C
date -Is
echo '=== 1) login on user service (6001), keep cookie jar ==='
rm -f /tmp/cj_tx
LOGIN=$(curl -s -c /tmp/cj_tx -X POST 'http://127.0.0.1:6001/uc/v2/login' -d 'email=user@ymkuzhan.com&password=123456')
echo "$LOGIN" | head -c 300; echo
TOKEN=$(echo "$LOGIN" | grep -oE '"Authorization":"[^"]+"' | cut -d'"' -f4)
echo "token=$TOKEN"
echo '--- cookie jar ---'
cat /tmp/cj_tx | sed -E 's/\t/ | /g' | head -5
echo
echo '=== 2) /uc/getUserInfo with cookie ==='
curl -s -b /tmp/cj_tx -X POST 'http://127.0.0.1:6001/uc/getUserInfo' | head -c 200; echo
echo
echo '=== 3) tx authenticated endpoint with same cookie ==='
curl -s -b /tmp/cj_tx -X POST 'http://127.0.0.1:6012/tx/swap/wallet/getUSDTWallet' | head -c 200; echo
echo
echo '=== 4) tx endpoint with x-auth-token header ==='
curl -s -X POST 'http://127.0.0.1:6012/tx/swap/wallet/getUSDTWallet' -H "x-auth-token: $TOKEN" | head -c 200; echo
echo
echo '=== 5) tx endpoint with Authorization header ==='
curl -s -X POST 'http://127.0.0.1:6012/tx/swap/wallet/getUSDTWallet' -H "Authorization: $TOKEN" | head -c 200; echo
echo
echo '=== 6) redis: where is the token stored ==='
for db in 0 1; do
  echo "--- db$db ---"
  redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n $db --raw KEYS 'Authorization*' 2>/dev/null | head -5
done
echo
echo '=== 7) service redis db configs ==='
for s in cloud market user tx admin; do
  echo -n "$s: "; grep -A3 'data:' /opt/ex76483/config/$s/application.yml 2>/dev/null | grep -E 'database' | head -1
  echo -n "   alone-redis: "; grep -A8 'alone-redis' /opt/ex76483/config/$s/application.yml 2>/dev/null | grep -E 'database' | head -1
done
