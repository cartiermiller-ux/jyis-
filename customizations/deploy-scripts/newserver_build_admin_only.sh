#!/bin/bash
# 仅重建 admin 服务（新服务器），部署后重启
set -u
export LC_ALL=C
BASE=/www/ex76483
MVN=$BASE/build/maven/apache-maven-3.9.9/bin/mvn
export JAVA_HOME=$BASE/jdk17
export MAVEN_OPTS='-Xmx512m'
TS=$(date +%Y%m%d_%H%M%S)
LOG=$BASE/logs/build_admin_$TS.log
echo "=== $(date -Is) rebuild admin ==="
cp -f "$BASE/apps/admin.jar" "$BASE/backup/admin.jar.bak.$TS"
cd "$BASE/build/src/java/admin" || exit 1
"$MVN" -B -o -DskipTests -Dmaven.test.skip=true clean package > "$LOG" 2>&1
rc=$?
if [ $rc -ne 0 ]; then
  echo "offline failed, retry online"
  "$MVN" -B -DskipTests -Dmaven.test.skip=true clean package > "$LOG" 2>&1
  rc=$?
fi
tail -6 "$LOG"
echo "ADMIN_BUILD_RC=$rc"
[ $rc -ne 0 ] && { echo BUILD_FAILED; exit 1; }
cp -f target/*.jar "$BASE/apps/admin.jar"
ls -l "$BASE/apps/admin.jar"
systemctl restart ex76483-admin
for i in $(seq 1 90); do ss -ltn | grep -q ':6010 ' && break; sleep 2; done
ss -ltn | grep -q ':6010 ' && echo PORT_UP || echo PORT_FAIL
sleep 5
curl -s -o /dev/null -w 'captcha %{http_code}\n' 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
echo "=== done $(date -Is) ==="
