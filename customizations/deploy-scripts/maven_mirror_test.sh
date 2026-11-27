#!/bin/bash
export LC_ALL=C
echo '=== geo ==='
curl -s -m 8 https://ipinfo.io/json 2>/dev/null | head -10
echo '=== mirror speed tests ==='
for u in \
 'https://maven.aliyun.com/repository/public/org/springframework/spring-core/6.1.14/spring-core-6.1.14.jar' \
 'https://repo1.maven.org/maven2/org/springframework/spring-core/6.1.14/spring-core-6.1.14.jar' \
 'https://repo.huaweicloud.com/repository/maven/org/springframework/spring-core/6.1.14/spring-core-6.1.14.jar' \
 'https://mirrors.cloud.tencent.com/nexus/repository/maven-public/org/springframework/spring-core/6.1.14/spring-core-6.1.14.jar' ; do
  echo -n "$u -> "
  curl -s -o /dev/null -m 20 -w 'code=%{http_code} size=%{size_download} speed=%{speed_download}B/s time=%{time_total}\n' "$u"
done
echo '=== build log tail ==='
tail -5 /opt/ex76483/logs/build/build_backend.log
echo '=== m2 repo size ==='
du -sh /root/.m2/repository 2>/dev/null
echo '=== settings.xml mirrors ==='
grep -E '<id>|<url>|<mirrorOf>' /root/.m2/settings.xml | head -20
