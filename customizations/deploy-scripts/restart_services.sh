#!/bin/bash
# Restart app services to reload DB-backed caches (currency logos were patched in DB)
set -u
export LC_ALL=C
date -Is
for s in market user tx admin; do
  systemctl restart ex76483-$s
  echo "restarted $s"
  sleep 4
done
echo '--- wait ports ---'
for i in $(seq 1 60); do
  n=$(ss -ltn | grep -cE ':(6004|6001|6012|6010) ')
  [ "$n" = "4" ] && break
  sleep 2
done
ss -ltn | grep -E ':(7001|6001|6004|6010|6012) '
echo '--- health ---'
curl -s -o /dev/null -w 'market %{http_code}\n' 'http://127.0.0.1:6004/market/binance/redis/getHomeLatestQuotationsV2024'
curl -s -o /dev/null -w 'tx %{http_code}\n' 'http://127.0.0.1:6012/tx/coin/findSpotSymbolList'
curl -s -o /dev/null -w 'admin %{http_code}\n' 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
curl -s -o /dev/null -w 'user %{http_code}\n' -X POST 'http://127.0.0.1:6001/uc/announcement/page?pageNo=1&pageSize=3'
echo '--- redis flush (fresh caches) ---'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' FLUSHALL 2>/dev/null
echo '--- logo value from market API (expect no leading slash) ---'
curl -s 'http://127.0.0.1:6004/market/binance/redis/getHomeQuotations' | head -c 400
echo
echo '--- memory ---'
free -m | head -3
echo "=== done $(date -Is) ==="
