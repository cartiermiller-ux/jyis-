#!/bin/bash
# Build & deploy option-control feature: admin (APIs) + market & user (settlement control)
set -u
export LC_ALL=C
BASE=/opt/ex76483
MVN=/opt/stocktrade/build/apache-maven-3.9.9/bin/mvn
SETTINGS=$BASE/build/settings-central.xml
TS=$(date +%Y%m%d_%H%M%S)
echo "=== $(date -Is) build option-control package ==="
for m in admin market user; do cp -f "$BASE/apps/$m.jar" "$BASE/backup/$m.jar.bak.$TS" 2>/dev/null; done

build_module() {
  local m=$1
  local log=$BASE/logs/build/build_${m}_${TS}.log
  echo "--- building $m ---"
  ( cd "$BASE/build/src/java/$m" && JAVA_HOME="$BASE/jdk17" "$MVN" -B -s "$SETTINGS" -DskipTests -Dmaven.test.skip=true clean package > "$log" 2>&1 )
  local rc=$?
  tail -4 "$log"
  echo "${m}_BUILD_RC=$rc"
  [ "$rc" -ne 0 ] && return 1
  cp -f "$BASE/build/src/java/$m/target/"*.jar "$BASE/apps/$m.jar" 2>/dev/null
  ls -l "$BASE/apps/$m.jar"
  return 0
}
for m in admin market user; do build_module $m || { echo "BUILD_FAILED_$m"; exit 1; }; done

echo '=== restart services ==='
systemctl restart ex76483-admin
systemctl restart ex76483-market
systemctl restart ex76483-user
for p in 6010 6004 6001; do
  for i in $(seq 1 90); do ss -ltn | grep -q ":$p " && break; sleep 2; done
  if ss -ltn | grep -q ":$p "; then echo "port $p up"; else echo "PORT_$p_NOT_UP"; exit 1; fi
done
sleep 8
echo '=== health ==='
curl -s -o /dev/null -w 'admin_http %{http_code}\n' 'http://127.0.0.1:6010/admin/admin/login'
curl -s -o /dev/null -w 'market_http %{http_code}\n' 'http://127.0.0.1:6004/market/binance/redis/getHomeLatestQuotationsV2024'
curl -s -o /dev/null -w 'user_http %{http_code}\n' 'http://127.0.0.1:6001/uc/'
echo "=== done $(date -Is) ==="
