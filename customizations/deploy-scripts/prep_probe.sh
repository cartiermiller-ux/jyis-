#!/bin/bash
export LC_ALL=C
date -Is
echo '=== current mt4 vhost (backup) ==='
cat /opt/ex76483/backup/mt4.vexus.us.com.conf 2>/dev/null
echo '=== site root current ==='
ls -la /www/wwwroot/mt4.vexus.us.com/ 2>/dev/null
echo '=== upload progress ==='
ls -l /opt/ex76483/apps/ 2>/dev/null
echo '=== tradeswitcher reachability ==='
curl -m 8 -s -o /dev/null -w 'tsw http=%{http_code} time=%{time_total} remote=%{remote_ip}\n' 'https://quote.tradeswitcher.com/quote-b-api/kline?token=601a74e45444f2b74fe65ce97b7a383f-c-app&query=%7B%22data%22%3A%7B%22code%22%3A%22EURUSD%22%2C%22kline_type%22%3A4%2C%22query_kline_num%22%3A2%7D%7D' 2>&1 || echo 'curl failed rc='$?
echo '=== jdk17 status ==='
ls -l /opt/ex76483/dist/ 2>/dev/null
ls -d /opt/ex76483/jdk17 2>/dev/null && /opt/ex76483/jdk17/bin/java -version 2>&1 | head -2
echo '=== units ==='
systemctl list-unit-files 'ex76483*' --no-pager 2>/dev/null
systemctl is-active ex76483-redis ex76483-mongo ex76483-kafka 2>/dev/null
echo '=== ports now ==='
ss -ltn | grep -E ':(6381|27017|9092|3307) ' || echo none
echo '=== java ver ==='
/opt/ex76483/jdk17/bin/java -version 2>&1 | head -2
