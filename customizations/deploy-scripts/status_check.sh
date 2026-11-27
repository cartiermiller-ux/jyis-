#!/bin/bash
export LC_ALL=C
date -Is
echo '=== /opt/ex76483/apps ==='
ls -l /opt/ex76483/apps/ 2>/dev/null
echo '=== /opt/ex76483/dist downloads ==='
ls -l /opt/ex76483/dist/ 2>/dev/null
echo '=== ex76483 units ==='
systemctl is-active ex76483-redis ex76483-mongo ex76483-kafka 2>/dev/null
echo '=== ports ==='
ss -ltn 2>/dev/null | grep -E ':(6381|27017|9092|9093|7001|6001|6004|6010|6012) ' || echo '(none of app ports yet)'
echo '=== java17 ==='
ls -d /opt/ex76483/jdk17 2>/dev/null && /opt/ex76483/jdk17/bin/java -version 2>&1 | head -2
echo '=== free/swap ==='
free -m | head -3; swapon --show
echo '=== load/disk ==='
uptime; df -h / | tail -1
echo '=== running proc mem top5 ==='
ps aux --sort=-%mem | head -6
