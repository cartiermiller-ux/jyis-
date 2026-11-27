#!/bin/bash
# Build the 5 independent Spring Boot modules on the server (JDK17 + Maven 3.9.9)
# NOTE: root java/pom.xml is NOT a parent of the modules (each module uses
# spring-boot-starter-parent directly), so build each module separately.
export LC_ALL=C
export JAVA_HOME=/opt/ex76483/jdk17
export PATH="$JAVA_HOME/bin:$PATH"
MVN=/opt/stocktrade/build/apache-maven-3.9.9/bin/mvn
SETTINGS=/opt/ex76483/build/settings-central.xml
[ -f "$SETTINGS" ] || SETTINGS=/root/.m2/settings.xml
BUILD=/opt/ex76483/build
LOG=/opt/ex76483/logs/build
mkdir -p "$BUILD" "$LOG"
echo "=== BUILD START $(date -Is) settings=$SETTINGS ==="
java -version 2>&1 | head -2
$MVN -version 2>&1 | head -2
rm -rf "$BUILD/src" && mkdir -p "$BUILD/src"
tar -xzf /opt/ex76483/dist/java-src.tar.gz -C "$BUILD/src" || { echo "EXTRACT_FAILED"; exit 1; }
cd "$BUILD/src/java" || { echo "CD_FAILED"; exit 1; }
rc_all=0
for m in cloud market user tx admin; do
  echo "=== building $m $(date -Is) ==="
  ( cd "$m" && $MVN -B -s "$SETTINGS" -DskipTests -Dmaven.test.skip=true \
      -Dmaven.wagon.http.retryHandler.count=5 clean package )
  rc=$?
  echo "MODULE_${m}_RC=$rc"
  [ $rc -ne 0 ] && rc_all=1
  ls -l "$m"/target/*.jar 2>/dev/null
done
echo "BUILD_RC=$rc_all $(date -Is)"
echo "--- all jars ---"
ls -l */target/*.jar 2>/dev/null
echo "=== BUILD END $(date -Is) ==="
exit $rc_all
