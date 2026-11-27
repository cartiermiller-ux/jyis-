#!/bin/bash
# Build the 5 Spring Boot modules on the server using JDK17 + Maven 3.9.9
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
echo "JAVA_HOME=$JAVA_HOME"
java -version 2>&1 | head -3
$MVN -version 2>&1 | head -3
echo "--- mirror ---"
grep -E '<url>' "$SETTINGS" | head -3
rm -rf "$BUILD/src" && mkdir -p "$BUILD/src"
tar -xzf /opt/ex76483/dist/java-src.tar.gz -C "$BUILD/src" || { echo "EXTRACT_FAILED"; exit 1; }
cd "$BUILD/src/java" || { echo "CD_FAILED"; exit 1; }
echo "--- modules ---"
ls -d */ | head -10
echo "=== mvn package $(date -Is) ==="
$MVN -B -s "$SETTINGS" -DskipTests -Dmaven.test.skip=true \
  -Dmaven.wagon.http.retryHandler.count=5 -Dmaven.wagon.httpconnectionManager.ttlSeconds=120 \
  clean package
rc=$?
echo "BUILD_RC=$rc $(date -Is)"
echo "--- jars ---"
ls -l */target/*.jar 2>/dev/null
echo "=== BUILD END $(date -Is) ==="
exit $rc
