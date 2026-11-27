#!/bin/bash
export LC_ALL=C
echo '=== fix leading-slash logo paths (frontend prepends "/" so stored value must not start with "/") ==='
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' ex76483 2>/dev/null <<'SQL'
UPDATE currency SET logo = TRIM(LEADING '/' FROM logo) WHERE logo LIKE '/%';
UPDATE coin SET logo = TRIM(LEADING '/' FROM logo) WHERE logo LIKE '/%';
UPDATE exchange_coin SET logo = TRIM(LEADING '/' FROM logo) WHERE logo LIKE '/%';
SELECT id,name,logo FROM currency WHERE name IN ('BTC','ETH','USDT') LIMIT 5;
SQL
echo '=== remaining leading slash counts ==='
for t in currency coin exchange_coin; do
  n=$(docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT COUNT(*) FROM ex76483.$t WHERE logo LIKE '/%';" 2>/dev/null)
  echo "$t: $n"
done
echo '=== /coin missing refs: create fallbacks where bundle lacks file ==='
ls /www/wwwroot/mt4.vexus.us.com/coin/ | head -5
for f in rusk.jpg; do
  if [ ! -f "/www/wwwroot/mt4.vexus.us.com/coin/$f" ]; then cp -f /www/wwwroot/mt4.vexus.us.com/coin/trx.png "/www/wwwroot/mt4.vexus.us.com/coin/$f" 2>/dev/null && echo "created fallback $f"; fi
done
