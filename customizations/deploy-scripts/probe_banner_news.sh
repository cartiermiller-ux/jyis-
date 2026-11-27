#!/bin/bash
export LC_ALL=C
MYSQL="/www/server/mysql/bin/mysql -h127.0.0.1 -uex76483 -p__DB_PASSWORD__"
echo '=== news related tables ==='
$MYSQL -N -e "SHOW TABLES FROM ex76483 LIKE '%news%';" 2>/dev/null
echo '=== news_category rows ==='
$MYSQL -e "SELECT * FROM ex76483.news_category LIMIT 30;" 2>/dev/null
echo '=== news rows for c_id=5 ==='
$MYSQL -e "SELECT id,c_id,title,img,url,create_time,sort,status FROM ex76483.news WHERE c_id=5 ORDER BY id DESC LIMIT 10;" 2>/dev/null
echo '=== system advertise table? ==='
$MYSQL -N -e "SHOW TABLES FROM ex76483 LIKE '%advert%';" 2>/dev/null
$MYSQL -e "SELECT * FROM ex76483.system_advertise LIMIT 20;" 2>/dev/null
echo '=== news columns ==='
$MYSQL -e "SHOW COLUMNS FROM ex76483.news;" 2>/dev/null | awk '{print $1}' | tr '\n' ' '; echo
