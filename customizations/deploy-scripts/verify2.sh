#!/bin/bash
export LC_ALL=C
date -Is
echo '=== ADMIN LOGIN TEST (localhost) ==='
curl -s -o /tmp/cap.jpg -w 'captcha http=%{http_code} type=%{content_type} size=%{size_download}\n' 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
CAP=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' GET CAPTCHA_ADMIN_LOGIN 2>/dev/null)
echo "captcha_key=$CAP"
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=$CAP" -w '\nlogin_http=%{http_code}\n' | head -c 700
echo
echo '=== error summaries ==='
for s in market user tx admin; do
  echo "--- $s ---"
  grep -hE 'ERROR|Exception' /opt/ex76483/logs/$s/spring.log 2>/dev/null | sed -E 's/^[0-9T:.+-]+ +//' | cut -c1-160 | sort | uniq -c | sort -rn | head -4
done
echo '=== kafka pull ==='
ps aux | grep 'docker pull' | grep -v grep | head -2
docker images --format '{{.Repository}}:{{.Tag}} {{.Size}}' | grep -i kafka | head -3
echo '=== memory ==='
free -m | head -3
