#!/bin/bash
export LC_ALL=C
date -Is
echo '=== systemd restart counts ==='
for s in cloud market user tx admin redis mongo; do
  echo -n "ex76483-$s: NRestarts="; systemctl show -p NRestarts --value ex76483-$s.service 2>/dev/null
done
echo '=== OOM / kill evidence in journal (last 2h) ==='
journalctl -u ex76483-user -u ex76483-market -u ex76483-tx -u ex76483-admin --since '-2 hours' 2>/dev/null | grep -iE 'oom|killed|restart|failed' | tail -20
echo '=== dmesg OOM ==='
dmesg -T 2>/dev/null | grep -iE 'oom|killed process' | tail -10
echo '=== user service sa-token usage: pom deps ==='
ls /opt/ex76483/build/src/java/user/target 2>/dev/null | head -3
echo '=== user jwt/redis jars in fat jar ==='
unzip -l /opt/ex76483/apps/user.jar 2>/dev/null | grep -iE 'sa-token|spring-session|spring-data-redis' | head -10
echo '=== current sa-token-ish keys in redis 6381 db0/db1 ==='
for db in 0 1; do echo -n "db$db: "; redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n $db DBSIZE 2>/dev/null; done
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 0 --raw KEYS '*' 2>/dev/null | head -20
echo '=== H5 recent API responses with code 4000? grep nginx log for getUserInfo 200 sizes ==='
grep 'getUserInfo' /www/wwwlogs/mt4.vexus.us.com.log 2>/dev/null | tail -5
echo '=== free/load ==='
free -m | head -3; uptime
