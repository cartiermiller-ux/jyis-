#!/bin/bash
# Unify sa-token Redis DB: user(6001)/market(6004) now use db0 like tx/admin.
set -u
export LC_ALL=C
BASE=/opt/ex76483
echo "=== $(date -Is) apply unified redis db ==="
cp -a "$BASE/config/user/application.yml" "$BASE/backup/user-application.yml.bak.$(date +%s)" 2>/dev/null
cp -a "$BASE/config/market/application.yml" "$BASE/backup/market-application.yml.bak.$(date +%s)" 2>/dev/null
# show diff relevant lines
echo '--- user config redis db ---'
grep -A4 '    redis:' "$BASE/config/user/application.yml" | head -6
echo '--- market config redis db ---'
grep -A4 '    redis:' "$BASE/config/market/application.yml" | head -6

echo '=== restart user + market ==='
systemctl restart ex76483-market
sleep 3
systemctl restart ex76483-user
for i in $(seq 1 90); do
  n=$(ss -ltn | grep -cE ':(6001|6004) ')
  [ "$n" = "2" ] && break
  sleep 2
done
ss -ltn | grep -E ':(6001|6004) ' || echo 'PORTS NOT UP'
sleep 5

echo '=== login -> token db check -> tx authenticated call ==='
rm -f /tmp/cj2
LOGIN=$(curl -s -c /tmp/cj2 -X POST 'http://127.0.0.1:6001/uc/v2/login' -d 'email=user@ymkuzhan.com&password=123456')
echo "$LOGIN" | head -c 260; echo
TOKEN=$(echo "$LOGIN" | grep -oE '"Authorization":"[^"]+"' | cut -d'"' -f4)
echo "token=$TOKEN"
echo '--- token keys in db0 ---'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 0 --raw KEYS 'Authorization*' 2>/dev/null | head -5
echo '--- db1 leftover tokens (old, harmless) ---'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS 'Authorization*' 2>/dev/null | head -5
echo '--- /uc/getUserInfo with cookie (POST) ---'
curl -s -b /tmp/cj2 -X POST 'http://127.0.0.1:6001/uc/getUserInfo' | head -c 180; echo
echo '--- /tx/swap/wallet/getUSDTWallet with cookie (expect code 0, not 4000) ---'
curl -s -b /tmp/cj2 -X POST 'http://127.0.0.1:6012/tx/swap/wallet/getUSDTWallet' | head -c 260; echo
echo '--- /market authenticated endpoint check (getHomeQuotations) ---'
curl -s -b /tmp/cj2 -o /dev/null -w 'market http=%{http_code}\n' 'http://127.0.0.1:6004/market/binance/redis/getHomeQuotations'
echo '=== services ==='
systemctl is-active ex76483-user ex76483-market ex76483-tx ex76483-admin
echo "=== done $(date -Is) ==="
