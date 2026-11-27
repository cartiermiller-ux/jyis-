#!/bin/bash
export LC_ALL=C
date -Is
echo '=== mt4 nginx access log: recent 404/500 (last 4000 lines) ==='
tail -4000 /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | awk '$9 ~ /^(404|500|502|403)$/ {print $9, $7}' | sort | uniq -c | sort -rn | head -25
echo '=== recent upstream 404s by prefix ==='
tail -4000 /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | awk '$9==404 {print $7}' | sed -E 's#^(/[^/?]+/?).*#\1#' | sort | uniq -c | sort -rn | head -20
echo '=== t_member demo accounts ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,username,email,phone,LEFT(password,32) pwd,status FROM ex76483.t_member LIMIT 5;" 2>/dev/null
echo '=== t_member columns ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SHOW COLUMNS FROM ex76483.t_member;" 2>/dev/null | head -40
echo '=== services + mem ==='
systemctl is-active ex76483-cloud ex76483-market ex76483-user ex76483-tx ex76483-admin ex76483-redis ex76483-mongo 2>/dev/null
docker ps --format '{{.Names}} {{.Status}}' | grep kafka
free -m | head -3
echo '=== kafka topics ==='
docker exec ex76483-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server 127.0.0.1:9092 --list 2>/dev/null
