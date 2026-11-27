#!/bin/bash
export LC_ALL=C
date -Is
echo '=== REDIS 6381 INFO (memory/keyspace/stats) ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' INFO memory 2>/dev/null | grep -E 'used_memory_human|used_memory_peak_human|maxmemory_human|maxmemory_policy'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' INFO stats 2>/dev/null | grep -E 'evicted_keys|expired_keys|keyspace_hits|keyspace_misses'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' INFO keyspace 2>/dev/null
echo '--- key count ---'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' DBSIZE 2>/dev/null
echo '--- sample keys ---'
redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw KEYS '*' 2>/dev/null | head -20
echo '=== sa-token keys count ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw KEYS '*' 2>/dev/null | grep -c 'satoken' || true
echo '=== user service log: last 30 lines + Not Login stats ==='
tail -30 /opt/ex76483/logs/user/spring.log
echo '--- 4000/Not Login occurrences (last 24h lines) ---'
grep -c 'Not Login' /opt/ex76483/logs/user/spring.log 2>/dev/null
grep -E 'ERROR|Exception' /opt/ex76483/logs/user/spring.log 2>/dev/null | tail -5
echo '=== nginx: /uc API status distribution since deploy ==='
tail -20000 /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | awk '$7 ~ /^\/uc\// {print $9}' | sort | uniq -c
echo '=== memory ==='
free -m | head -3
