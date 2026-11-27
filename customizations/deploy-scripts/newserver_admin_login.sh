#!/bin/bash
export LC_ALL=C
echo '=== generate captcha & dummy login ==='
curl -s -o /dev/null 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d 'username=admin&password=123456&captcha=DUMMY' | head -c 200; echo
sleep 1
echo '=== admin log captcha lines ==='
LOG=$(ls -t /www/ex76483/logs/admin/*.log 2>/dev/null | head -1); echo "log=$LOG"
tail -20 "$LOG" 2>/dev/null | grep -a '验证码' | tail -3
CAP=$(tail -50 "$LOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
echo "captcha_from_log=[$CAP]"
if [ -n "$CAP" ]; then
  echo '=== login with captcha from log ==='
  curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=$CAP" | head -c 400; echo
fi
