#!/bin/bash
# Print ONLY the 6-digit registration email code for the given/default email (user module stores it in redis db1)
export LC_ALL=C
TARGET="${1:-qa-76483-test@example.com}"
LUA="local ks=redis.call('KEYS','*EMAIL_REG_CODE_*'); for i,k in ipairs(ks) do local v=redis.call('GET',k); if string.find(k,'$TARGET',1,true) then return tostring(v) end end return 'NOKEY'"
V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw EVAL "$LUA" 0 2>/dev/null)
echo "$V" | grep -oE '[0-9]{6}' | tail -1
