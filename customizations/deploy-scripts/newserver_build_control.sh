#!/bin/bash
# 在新服务器(38.14.197.87)构建并部署：admin(订单控制/单控/全局控制接口) + market(教学模拟器+WS覆盖) + user(结算控制)
set -u
export LC_ALL=C
BASE=/www/ex76483
MVN=$BASE/build/maven/apache-maven-3.9.9/bin/mvn
export JAVA_HOME=$BASE/jdk17
export MAVEN_OPTS='-Xmx512m'
TS=$(date +%Y%m%d_%H%M%S)
LOG=$BASE/logs/build_control_$TS.log
mkdir -p "$BASE/logs" "$BASE/backup"
exec > >(tee -a "$LOG") 2>&1
echo "=== $(date -Is) build control+teach on server B ==="

for m in admin market user; do
  cp -f "$BASE/apps/$m.jar" "$BASE/backup/$m.jar.bak.$TS" 2>/dev/null
done

build_module() {
  local m=$1
  echo "--- building $m ---"
  ( cd "$BASE/build/src/java/$m" && "$MVN" -B -o -DskipTests -Dmaven.test.skip=true clean package > "$BASE/logs/${m}_build_$TS.log" 2>&1 )
  local rc=$?
  if [ $rc -ne 0 ]; then
    echo "OFFLINE_FAILED rc=$rc, retry online"
    ( cd "$BASE/build/src/java/$m" && "$MVN" -B -DskipTests -Dmaven.test.skip=true clean package > "$BASE/logs/${m}_build2_$TS.log" 2>&1 )
    rc=$?
  fi
  tail -6 "$BASE/logs/${m}_build"*_$TS.log 2>/dev/null | tail -6
  echo "${m}_BUILD_RC=$rc"
  if [ $rc -ne 0 ]; then
    echo "${m}_BUILD_FAILED"
    tail -40 "$BASE/logs/${m}_build"*_$TS.log 2>/dev/null
    return 1
  fi
  cp -f "$BASE/build/src/java/$m/target/"*.jar "$BASE/apps/$m.jar" 2>/dev/null
  ls -l "$BASE/apps/$m.jar"
  return 0
}

for m in admin market user; do build_module "$m" || { echo "BUILD_STOP"; exit 1; }; done

echo '=== restart services ==='
systemctl restart ex76483-market
systemctl restart ex76483-user
systemctl restart ex76483-admin
for p in 6004 6001 6010; do
  ok=0
  for i in $(seq 1 120); do ss -ltn | grep -q ":$p " && { ok=1; break; }; sleep 2; done
  [ $ok -eq 1 ] && echo "port $p up" || echo "PORT_$p_FAIL"
done
sleep 8
echo '=== health ==='
curl -s -o /dev/null -w 'market %{http_code}\n' 'http://127.0.0.1:6004/market/binance/redis/getHomeLatestQuotationsV2024'
curl -s -o /dev/null -w 'admin %{http_code}\n' 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
curl -s -o /dev/null -w 'user %{http_code}\n' 'http://127.0.0.1:6001/uc/announcement/page?lang=zh&pageNo=1&pageSize=5'
echo -n 'teach_status: '; curl -s 'http://127.0.0.1:6004/market/teach/status' | head -c 300; echo
echo "=== done $(date -Is) ==="
