#!/bin/bash
set -e
export LC_ALL=C
echo "=== $(date -Is) MySQL setup for ex76483 on stock-mysql container ==="
docker ps --format '{{.Names}} {{.Status}}' | grep -E 'stock-mysql' || { echo "stock-mysql not running"; exit 1; }
echo '--- create db + user ---'
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' 2>/dev/null <<'SQL'
CREATE DATABASE IF NOT EXISTS ex76483 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
CREATE USER IF NOT EXISTS 'ex76483'@'%' IDENTIFIED BY '__DB_PASSWORD__';
ALTER USER 'ex76483'@'%' IDENTIFIED BY '__DB_PASSWORD__';
GRANT ALL PRIVILEGES ON ex76483.* TO 'ex76483'@'%';
FLUSH PRIVILEGES;
SELECT user,host FROM mysql.user WHERE user='ex76483';
SQL
echo '--- import dump ---'
ls -l /tmp/9niuym_com.sql
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' ex76483 < /tmp/9niuym_com.sql 2>/dev/null
echo '--- verify ---'
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT COUNT(*) AS tables_count FROM information_schema.tables WHERE table_schema='ex76483';" 2>/dev/null
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,username,LEFT(password,40) AS pwd, real_name FROM ex76483.admin;" 2>/dev/null
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' -e "SHOW TABLES FROM ex76483;" 2>/dev/null | head -20
echo '--- test app user login ---'
docker exec -i stock-mysql mysql -uex76483 -p'__DB_PASSWORD__' -h127.0.0.1 -e "SELECT COUNT(*) AS admin_rows FROM ex76483.admin;" 2>/dev/null
echo '--- size ---'
docker exec -i stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT ROUND(SUM(data_length+index_length)/1024/1024,1) AS MB FROM information_schema.tables WHERE table_schema='ex76483';" 2>/dev/null
echo "=== DONE $(date -Is) ==="
