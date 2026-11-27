#!/bin/bash
export LC_ALL=C
echo '=== currency.logo samples ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,logo FROM ex76483.currency ORDER BY id LIMIT 12;" 2>/dev/null
echo '=== count leading-slash logos ==='
for t in currency coin exchange_coin c2c_currency contract_coin; do
  n=$(docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT COUNT(*) FROM ex76483.$t WHERE logo LIKE '/%';" 2>/dev/null)
  echo "$t leading-slash logos: $n"
done
echo '=== columns with logo/icon/url in coin ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW COLUMNS FROM ex76483.coin;" 2>/dev/null | awk '{print $1}' | tr '\n' ' '; echo
echo '=== member_wallet logo? ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW COLUMNS FROM ex76483.member_wallet;" 2>/dev/null | awk '{print $1}' | tr '\n' ' '; echo
echo '=== app_config / system_config image values ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT * FROM ex76483.system_config;" 2>/dev/null
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,value FROM ex76483.app_config LIMIT 12;" 2>/dev/null
