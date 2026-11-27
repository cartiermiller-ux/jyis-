#!/bin/bash
# 输出新服务器 admin 登录 token（依赖 admin 日志中的验证码）
export LC_ALL=C
BASE_H=http://127.0.0.1:6010
ADMINLOG=/www/ex76483/logs/admin/spring.log
TOKEN=""
for i in 1 2 3 4 5 6; do
  curl -s -o /dev/null "$BASE_H/admin/captcha?cid=ADMIN_LOGIN"
  curl -s -X POST "$BASE_H/admin/doLogin" -d 'username=admin&password=123456&captcha=DUMMY' >/dev/null
  sleep 2
  CAP=$(tail -120 "$ADMINLOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
  [ -z "$CAP" ] && continue
  TOKEN=$(curl -s -X POST "$BASE_H/admin/doLogin" -d "username=admin&password=123456&captcha=$CAP" | sed -n 's/.*"AdminToken":"\([^"]*\)".*/\1/p')
  [ -n "$TOKEN" ] && break
done
printf '%s' "$TOKEN"
