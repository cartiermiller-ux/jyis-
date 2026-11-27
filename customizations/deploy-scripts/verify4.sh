#!/bin/bash
export LC_ALL=C
date -Is
echo '=== KAFKA CONTAINER ==='
docker ps --format '{{.ID}} {{.Names}} {{.Status}}' | grep kafka
echo '=== TOPICS ==='
docker exec ex76483-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server 127.0.0.1:9092 --list 2>/dev/null
echo '=== CREATE MISSING TOPICS ==='
for t in member-register forex-trader-open swap-trader-open swap-order-open swap-order-close swap-order-cancel member-wallet-change; do
  docker exec ex76483-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server 127.0.0.1:9092 --create --if-not-exists --topic "$t" --partitions 1 --replication-factor 1 2>&1 | tail -1
done
echo '=== APP KAFKA CONNECTIVITY LOGS ==='
grep -hE 'Kafka|kafka' /opt/ex76483/logs/*/spring.log 2>/dev/null | grep -iE 'connected|subscribed|partitions assigned|Broker may not be available|Connection to node' | tail -8
echo '=== FULL PUBLIC LOGIN TEST (captcha read from redis) ==='
curl -s -o /dev/null 'https://mt4.vexus.us.com/admin/captcha?cid=ADMIN_LOGIN'
LUA="local v=redis.call('GET','\172\237\000\005t\000\019CAPTCHA_ADMIN_LOGIN'); if v then return v end return 'NIL'"
V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw EVAL "$LUA" 0 2>/dev/null)
CODE=${V: -4}
echo "captcha=$CODE"
curl -s -X POST 'https://mt4.vexus.us.com/admin/doLogin' -d "username=admin&password=123456&captcha=$CODE" -w '\nlogin_http=%{http_code}\n' | head -c 700
echo
echo '=== MARKET TRADE API + KAFKA PING ==='
curl -s -o /dev/null -w 'spot_symbols %{http_code} time=%{time_total}\n' 'https://mt4.vexus.us.com/tx/coin/findSpotSymbolList'
curl -s -o /dev/null -w 'market_home %{http_code} time=%{time_total}\n' 'https://mt4.vexus.us.com/market/binance/redis/getHomeLatestQuotationsV2024'
echo '=== MEMORY ==='
free -m | head -3; swapon --show
echo '=== UNITS ==='
systemctl is-active ex76483-cloud ex76483-market ex76483-user ex76483-tx ex76483-admin ex76483-redis ex76483-mongo 2>/dev/null
