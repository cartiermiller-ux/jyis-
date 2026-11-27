#!/bin/bash
export LC_ALL=C
echo '=== admin row ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,username,CONCAT('[',IFNULL(google_key,'NULL'),']') AS google_key,enable,status FROM ex76483.admin;" 2>/dev/null
echo '=== all admin google_key non-empty count ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT COUNT(*) FROM ex76483.admin WHERE google_key IS NOT NULL AND google_key<>'';" 2>/dev/null
