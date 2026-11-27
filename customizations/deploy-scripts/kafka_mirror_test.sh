#!/bin/bash
export LC_ALL=C
echo "=== Kafka mirror speed tests (8s partial download each) ==="
for u in \
 'https://downloads.apache.org/kafka/3.9.1/kafka_2.13-3.9.1.tgz' \
 'https://dlcdn.apache.org/kafka/3.9.1/kafka_2.13-3.9.1.tgz' \
 'https://archive.apache.org/dist/kafka/3.6.2/kafka_2.13-3.6.2.tgz' \
 'https://mirrors.huaweicloud.com/apache/kafka/3.6.2/kafka_2.13-3.6.2.tgz' \
 'https://mirrors.aliyun.com/apache/kafka/3.9.1/kafka_2.13-3.9.1.tgz' \
 'https://mirrors.tuna.tsinghua.edu.cn/apache/kafka/3.9.1/kafka_2.13-3.9.1.tgz' ; do
  echo -n "$u -> "
  curl -s -o /dev/null -m 10 -w 'code=%{http_code} got=%{size_download}B speed=%{speed_download}B/s time=%{time_total}\n' "$u"
done
echo "=== docker hub pull speed test (manifest only) ==="
timeout 15 docker pull bitnami/kafka:3.6 2>&1 | head -3
echo "=== latest build log ==="
tail -3 /opt/ex76483/logs/build/build_backend2.log
grep -cE 'Downloaded from' /opt/ex76483/logs/build/build_backend2.log
