#!/bin/bash
export LC_ALL=C
date -Is
echo '=== db0 EMAIL_REG_CODE keys ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 0 --raw KEYS '*EMAIL_REG_CODE*' 2>/dev/null
echo '=== db1 EMAIL_REG_CODE keys ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 1 --raw KEYS '*EMAIL_REG_CODE*' 2>/dev/null
echo '=== code for test2 ==='
bash /opt/ex76483/scripts/reg_code_peek.sh 'qa-76483-test2@example.com'
echo
echo '=== code for test1 ==='
bash /opt/ex76483/scripts/reg_code_peek.sh 'qa-76483-test@example.com'
echo
echo '=== user log send lines ==='
grep -E 'send email for|sendRegEmail|SEND_FAILED|MessagingException' /opt/ex76483/logs/user/spring.log | tail -8
echo '=== doReg log ==='
grep -E 'doReg|register' /opt/ex76483/logs/user/spring.log | tail -6
