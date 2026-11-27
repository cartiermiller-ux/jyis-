#!/bin/bash
# Prints the current admin captcha code stored in Redis (JDK-serialized key/value)
export LC_ALL=C
LUA="local v=redis.call('GET','\172\237\000\005t\000\019CAPTCHA_ADMIN_LOGIN'); if v then return v end return 'NIL'"
V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw EVAL "$LUA" 0 2>/dev/null)
printf '%s' "${V: -4}"
