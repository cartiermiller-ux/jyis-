#!/bin/bash
export LC_ALL=C
date -Is
echo '=== MAVEN BUILD ==='
tail -4 /opt/ex76483/logs/build/build_backend2.log 2>/dev/null
echo "log_lines=$(wc -l < /opt/ex76483/logs/build/build_backend2.log 2>/dev/null)"
grep -E 'BUILD SUCCESS|BUILD FAILURE|BUILD_RC|Compiling [0-9]+ source|Building [a-z]+ ' /opt/ex76483/logs/build/build_backend2.log 2>/dev/null | tail -8
echo '=== m2 ==='
du -sh /root/.m2/repository
echo '=== jars ==='
ls -l /opt/ex76483/build/src/java/*/target/*.jar 2>/dev/null
echo '=== KAFKA ==='
systemctl is-active ex76483-kafka 2>/dev/null; ls -l /opt/ex76483/dist/kafka* 2>/dev/null | tail -3; tail -3 /opt/ex76483/infra/kafka_dl.log 2>/dev/null; ls -l /opt/ex76483/kafka 2>/dev/null | head -3
echo '=== trade switcher reachability ==='
curl -m 8 -s -o /dev/null -w 'tsw http=%{http_code} time=%{time_total} ip=%{remote_ip}\n' 'https://quote.tradeswitcher.com/quote-b-api/kline?token=601a74e45444f2b74fe65ce97b7a383f-c-app' || echo 'tsw failed rc='$?
echo '=== static bundle ==='
ls -l /opt/ex76483/dist/static-bundle.tar.gz 2>/dev/null
echo '=== mem/load ==='
free -m | head -3; uptime
