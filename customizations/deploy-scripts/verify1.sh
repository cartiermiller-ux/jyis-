#!/bin/bash
export LC_ALL=C
date -Is
echo '=== ADMIN LOGIN TEST (localhost) ==='
curl -s -o /tmp/cap.jpg -w 'captcha http=%{http_code} type=%{content_type} size=%{size_download}\n' 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
CAP=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --no-auth-warning GET CAPTCHA_ADMIN_LOGIN)
echo "captcha_key=$CAP"
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=$CAP" -w '\nlogin_http=%{http_code}\n' | head -c 600
echo
echo '=== EXTERNAL CAPTCHA HEADERS ==='
curl -s -o /dev/null -D - 'https://mt4.vexus.us.com/admin/captcha?cid=ADMIN_LOGIN' 2>/dev/null | head -12
echo '=== SERVICE LOG ERRORS ==='
for s in cloud market user tx admin; do
  f=/opt/ex76483/logs/$s/spring.log
  echo "--- $s: $(ls -l $f 2>/dev/null | awk '{print $5}') bytes ---"
  grep -hE 'ERROR|Started .*Application|Tomcat started' $f 2>/dev/null | tail -3
done
echo '=== spring logs exist? ==='
ls -l /opt/ex76483/logs/*/spring.log 2>/dev/null
echo '=== REDIS 6381 keys ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' --no-auth-warning DBSIZE
echo '=== kafka / docker pull ==='
docs=$(ps aux | grep -E 'docker pull|kafka' | grep -v grep | head -5); echo "$docs"
docker images --format '{{.Repository}}:{{.Tag}} {{.Size}}' | grep -i kafka | head -3
echo '=== nginx error log tail ==='
tail -5 /www/wwwlogs/mt4.vexus.us.com.error.log 2>/dev/null
