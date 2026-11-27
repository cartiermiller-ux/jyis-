#!/bin/bash
# Print a valid admin login JSON (AdminToken) from localhost
export LC_ALL=C
curl -s -o /dev/null 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
LUA="local v=redis.call('GET','\172\237\000\005t\000\019CAPTCHA_ADMIN_LOGIN'); if v then return v end return 'NIL'"
V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw EVAL "$LUA" 0 2>/dev/null)
CAP=${V: -4}
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=$CAP"
