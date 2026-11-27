#!/bin/bash
# 重建 admin 服务（仅后台接口）
set -u
export LC_ALL=C
BASE=/opt/ex76483
MVN=/opt/stocktrade/build/apache-maven-3.9.9/bin/mvn
SETTINGS=$BASE/build/settings-central.xml
TS=$(date +%Y%m%d_%H%M%S)
LOG=$BASE/logs/build/build_admin_${TS}.log
echo "=== $(date -Is) rebuild admin ==="
cp -f "$BASE/apps/admin.jar" "$BASE/backup/admin.jar.bak.$TS"
cd "$BASE/build/src/java/admin" || exit 1
JAVA_HOME="$BASE/jdk17" "$MVN" -B -s "$SETTINGS" -DskipTests -Dmaven.test.skip=true clean package > "$LOG" 2>&1
rc=$?
tail -4 "$LOG"; echo "ADMIN_BUILD_RC=$rc"
[ "$rc" -ne 0 ] && { echo BUILD_FAILED; exit 1; }
cp -f target/*.jar "$BASE/apps/admin.jar"
systemctl restart ex76483-admin
for i in $(seq 1 90); do ss -ltn | grep -q ':6010 ' && break; sleep 2; done
ss -ltn | grep -q ':6010 ' && echo PORT_UP || { echo PORT_FAIL; exit 1; }
sleep 5
echo "=== done $(date -Is) ==="
