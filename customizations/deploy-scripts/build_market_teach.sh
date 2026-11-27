#!/bin/bash
# 重新编译并部署 market 服务（教学行情模拟组件）
set -u
export LC_ALL=C
BASE=/opt/ex76483
MVN=/opt/stocktrade/build/apache-maven-3.9.9/bin/mvn
SETTINGS=$BASE/build/settings-central.xml
LOG=$BASE/logs/build/build_market_teach_$(date +%Y%m%d_%H%M%S).log
echo "=== $(date -Is) build market with teaching simulator ==="
cp -f "$BASE/apps/market.jar" "$BASE/backup/market.jar.bak.$(date +%s)"
cd "$BASE/build/src/java/market" || { echo "SRC_MISSING"; exit 1; }
grep -n 'TeachingScenarioService' src/main/java/com/e4/controller/BIBKlineController.java | head -2
JAVA_HOME="$BASE/jdk17" "$MVN" -B -s "$SETTINGS" -DskipTests -Dmaven.test.skip=true clean package > "$LOG" 2>&1
rc=$?
tail -10 "$LOG"
echo "MARKET_BUILD_RC=$rc"
[ "$rc" -ne 0 ] && { echo "BUILD_FAILED"; exit 1; }
ls -l target/market-2025.jar
cp -f target/market-2025.jar "$BASE/apps/market.jar"
systemctl restart ex76483-market
for i in $(seq 1 90); do ss -ltn | grep -q ':6004 ' && break; sleep 2; done
ss -ltn | grep ':6004 ' || { echo "MARKET_PORT_NOT_UP"; exit 1; }
sleep 6
echo '=== health ==='
curl -s -o /dev/null -w 'market_home_http %{http_code}\n' 'http://127.0.0.1:6004/market/binance/redis/getHomeLatestQuotationsV2024'
curl -s 'http://127.0.0.1:6004/market/teach/status' | head -c 500
echo
echo "=== done $(date -Is) ==="
