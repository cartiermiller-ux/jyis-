#!/bin/bash
export LC_ALL=C
echo '=== bt mysql pwd files ==='
ls -la /www/server/panel/data/default.pl 2>/dev/null
cat /www/server/panel/data/default.pl 2>/dev/null
echo
echo '=== try mysql no pwd ==='
mysql -uroot -e 'SELECT 1' 2>&1 | head -3
echo '=== try bt pwd ==='
P=$(cat /www/server/panel/data/default.pl 2>/dev/null | head -1)
if [ -n "$P" ]; then mysql -uroot -p"$P" -e 'SHOW DATABASES' 2>&1 | head -25; fi
echo '=== panel config ==='
cat /www/server/panel/config/config.ini 2>/dev/null | head -10
echo '=== stock-mysql container check ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e 'SHOW DATABASES;' 2>&1 | head -12
echo '=== system mysql users ==='
grep -rIl 'mysql' /www/server/panel/data/ 2>/dev/null | head -5
echo '=== .my.cnf again ==='
cat /root/.my.cnf 2>/dev/null
echo
echo '=== mysql root plugin auth ==='
mysql -uroot -p'VxRoot!2026Pass' -e "SELECT user,host,plugin FROM mysql.user;" 2>&1 | head -10
