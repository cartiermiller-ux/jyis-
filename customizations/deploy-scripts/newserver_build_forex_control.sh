#!/bin/bash
# 构建并部署 外汇订单单控：admin jar + user jar
set -u
export LC_ALL=C
BASE=/www/ex76483
MVN=$BASE/build/maven/apache-maven-3.9.9/bin/mvn
export JAVA_HOME=$BASE/jdk17
export MAVEN_OPTS='-Xmx512m'
TS=$(date +%Y%m%d_%H%M%S)
LOG=$BASE/logs/build_forex_control_$TS.log
mkdir -p "$BASE/logs" "$BASE/backup"
exec > >(tee -a "$LOG") 2>&1
echo "=== $(date -Is) build forex order control (admin+user) ==="
for m in admin user; do cp -f "$BASE/apps/$m.jar" "$BASE/backup/$m.jar.bak.$TS" 2>/dev/null; done

build_module() {
  local m=$1
  echo "--- building $m ---"
  ( cd "$BASE/build/src/java/$m" && "$MVN" -B -o -DskipTests -Dmaven.test.skip=true clean package > "$BASE/logs/${m}_fc_$TS.log" 2>&1 )
  local rc=$?
  if [ $rc -ne 0 ]; then
    echo "offline failed, retry online"
    ( cd "$BASE/build/src/java/$m" && "$MVN" -B -DskipTests -Dmaven.test.skip=true clean package > "$BASE/logs/${m}_fc2_$TS.log" 2>&1 )
    rc=$?
  fi
  tail -6 "$BASE/logs/${m}_fc"*_$TS.log 2>/dev/null
  echo "${m}_BUILD_RC=$rc"
  [ $rc -ne 0 ] && { echo "${m}_BUILD_FAILED"; tail -40 "$BASE/logs/${m}_fc"*_$TS.log 2>/dev/null; return 1; }
  cp -f "$BASE/build/src/java/$m/target/"*.jar "$BASE/apps/$m.jar"
  ls -l "$BASE/apps/$m.jar"
  return 0
}
for m in admin user; do build_module "$m" || { echo BUILD_STOP; exit 1; }; done

echo '=== restart services ==='
systemctl restart ex76483-user
systemctl restart ex76483-admin
for p in 6001 6010; do
  ok=0
  for i in $(seq 1 120); do ss -ltn | grep -q ":$p " && { ok=1; break; }; sleep 2; done
  [ $ok -eq 1 ] && echo "port $p up" || echo "PORT_$p_FAIL"
done
sleep 6
echo '=== health ==='
curl -s -o /dev/null -w 'admin %{http_code}\n' 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
curl -s -o /dev/null -w 'user %{http_code}\n' 'http://127.0.0.1:6001/uc/announcement/page?lang=zh&pageNo=1&pageSize=5'
echo "=== done $(date -Is) ==="
