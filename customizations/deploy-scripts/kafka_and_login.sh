#!/bin/bash
export LC_ALL=C
date -Is
echo '=== CAPTCHA read via Lua (binary-safe) ==='
curl -s -o /dev/null 'http://127.0.0.1:6010/admin/captcha?cid=ADMIN_LOGIN'
LUA="local v=redis.call('GET','\172\237\000\005t\000\019CAPTCHA_ADMIN_LOGIN'); if v then return v end return 'NIL'"
V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw EVAL "$LUA" 0 2>/dev/null)
CODE=${V: -4}
echo "captcha_code=$CODE"
echo '=== login ==='
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=$CODE" -w '\nlogin_http=%{http_code}\n' | head -c 900
echo
echo '=== START KAFKA CONTAINER ==='
mkdir -p /opt/ex76483/kafka-data
docker rm -f ex76483-kafka >/dev/null 2>&1
docker run -d --name ex76483-kafka --restart unless-stopped --network host \
  -v /opt/ex76483/kafka-data:/tmp/kraft-combined-logs \
  -e KAFKA_NODE_ID=1 \
  -e KAFKA_PROCESS_ROLES=broker,controller \
  -e KAFKA_LISTENERS=PLAINTEXT://127.0.0.1:9092,CONTROLLER://127.0.0.1:9093 \
  -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://127.0.0.1:9092 \
  -e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER \
  -e KAFKA_LISTENER_SECURITY_PROTOCOL_MAP=CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT \
  -e KAFKA_CONTROLLER_QUORUM_VOTERS=1@127.0.0.1:9093 \
  -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 \
  -e KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR=1 \
  -e KAFKA_TRANSACTION_STATE_LOG_MIN_ISR=1 \
  -e KAFKA_GROUP_INITIAL_REBALANCE_DELAY_MS=0 \
  -e KAFKA_AUTO_CREATE_TOPICS_ENABLE=true \
  -e KAFKA_HEAP_OPTS='-Xmx256m -Xms128m' \
  apache/kafka:3.8.0 2>&1 | tail -2
sleep 25
docker ps --format '{{.Names}} {{.Status}}' | grep kafka
ss -ltn | grep -E ':(9092|9093) ' || echo 'kafka ports not up yet'
echo '=== kafka logs tail ==='
docker logs ex76483-kafka 2>&1 | tail -8
