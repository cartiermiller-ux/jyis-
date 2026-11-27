#!/bin/bash
# Final acceptance evidence collector for ex76483 on 103.42.182.238
export LC_ALL=C
date -Is
echo '########## 1. SERVICES ##########'
systemctl is-active ex76483-cloud ex76483-market ex76483-user ex76483-tx ex76483-admin ex76483-redis ex76483-mongo 2>/dev/null
echo '--- ports ---'
ss -ltn | grep -E ':(7001|6001|6004|6010|6012|6381|27017|9092) ' | awk '{print $4}'
echo '--- rss ---'
ps -o pid,rss,pcpu,args -p $(pgrep -d, -f '/opt/ex76483/apps/') 2>/dev/null | head -8
echo '########## 2. MEMORY ##########'
free -m; swapon --show
echo '########## 3. KAFKA ##########'
docker ps --format '{{.Names}} {{.Image}} {{.Status}}' | grep kafka
docker exec ex76483-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server 127.0.0.1:9092 --list 2>/dev/null
echo '########## 4. DB ##########'
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT CONCAT('tables=',COUNT(*)) FROM information_schema.tables WHERE table_schema='ex76483';" 2>/dev/null
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,username FROM ex76483.admin; SELECT id,email FROM ex76483.t_member LIMIT 3;" 2>/dev/null
echo '########## 5. NGINX ##########'
/www/server/nginx/sbin/nginx -t 2>&1 | tail -2
echo '########## 6. BACKEND HEALTH (through nginx, local) ##########'
for spec in "cloud|http://127.0.0.1:7001/" "market|http://127.0.0.1:6004/market/binance/redis/getHomeLatestQuotationsV2024" "user|http://127.0.0.1:6001/uc/announcement/page?pageNo=1&pageSize=3" "tx|http://127.0.0.1:6012/tx/coin/findSpotSymbolList" "admin_captcha|http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN"; do
  n=${spec%%|*}; u=${spec#*|}
  curl -s -o /dev/null -w "$n %{http_code} %{time_total}s\n" "$u"
done
echo '########## 7. FRONTEND HEALTH (through nginx + domain) ##########'
for p in "/" "/index.html" "/static/js/index.a1070492.js" "/admin/" "/admin/assets/index.ce22c1e7.js" "/coin/btc.png" "/4e/1.jpg"; do
  curl -s -o /dev/null -w "$p => %{http_code}\n" --resolve mt4.vexus.us.com:443:127.0.0.1 "https://mt4.vexus.us.com$p" -k
done
echo '########## 8. ADMIN LOGIN FLOW ##########'
bash /opt/ex76483/scripts/admin_token.sh
echo
echo '########## 9. H5 LOGIN FLOW ##########'
curl -s -X POST 'http://127.0.0.1:6001/uc/v2/login' -d 'email=user@ymkuzhan.com&password=123456' | head -c 300
echo
echo '########## 10. OLD APP STATE ##########'
docker ps -a --format '{{.Names}} {{.Status}}' | grep -E 'xgj|wpj' | head -8
echo '########## DONE ##########'
