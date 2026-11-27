#!/bin/bash
export LC_ALL=C
echo "=== requests from 47.237.123.135 (user test IP), last 120 lines ==="
grep '47\.237\.123\.135' /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | tail -120 | awk '{print $4, $6, $7, $9, $10}' 
echo
echo "=== websocket 101 count / 400-500 statuses for that IP ==="
grep '47\.237\.123\.135' /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | awk '$9==101' | wc -l
grep '47\.237\.123\.135' /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | awk '$9>=400' | tail -20
echo "=== redis db1 keys (user tokens?) ==="
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS '*' 2>/dev/null | head -30
echo "=== db1 Authorization token count ==="
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS 'Authorization*' 2>/dev/null | head -10
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS 'Authorization*' 2>/dev/null | wc -l
echo "=== db0 also check ==="
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 0 --raw KEYS 'Authorization*' 2>/dev/null | head -5
