#!/bin/bash
export LC_ALL=C
date -Is
echo '=== test members before cleanup ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,email,status FROM ex76483.t_member WHERE email LIKE 'qatest%' OR email LIKE 'qa-76483%' OR email LIKE 'qa%test%';" 2>/dev/null
echo '=== delete test members ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "DELETE FROM ex76483.t_member WHERE email IN ('qatest7648@example.com','qa-76483-test@example.com','qa-76483-test2@example.com');" 2>/dev/null
echo '=== email send log for the successful registration ==='
grep -E 'qatest7648|send email for' /opt/ex76483/logs/user/spring.log | tail -5
echo '=== delete test email-code keys (db1) ==='
LUA="local ks=redis.call('KEYS','*EMAIL_REG_CODE_*'); local n=0; for i,k in ipairs(ks) do local s=tostring(k); if string.find(s,'qa-76483-test',1,true) or string.find(s,'qatest7648',1,true) then redis.call('DEL',k); n=n+1 end end; return n"
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw EVAL "$LUA" 0 2>/dev/null
echo '=== remaining email code keys ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS '*EMAIL_REG_CODE*' 2>/dev/null
echo '=== members count now ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT COUNT(*) FROM ex76483.t_member;" 2>/dev/null
echo '=== SMTP config in user service config ==='
grep -A8 'ex76483:' /opt/ex76483/config/user/application.yml | head -12
echo '=== user service status ==='
systemctl is-active ex76483-user
