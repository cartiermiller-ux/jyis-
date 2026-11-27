#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
date -Is
echo '=== 1) current crypto quote (BTC) twice (10s apart) ==='
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | head -c 220; echo
sleep 10
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | head -c 220; echo
echo
echo '=== 2) forex list twice (10s apart) ==='
curl -s "$BASE/market/market/getForexList" | head -c 300; echo
sleep 10
curl -s "$BASE/market/market/getForexList" | head -c 300; echo
echo
echo '=== 3) 插针 API test with fake symbol (not displayed) ==='
TODAY=$(date +%Y-%m-%d)
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$TODAY&fromTime=00:00&toDate=$TODAY&toTime=00:10&minPrice=100&maxPrice=150&symbol=teachtest" -o /dev/null -w 'saveKline http=%{http_code}\n'
curl -s -X POST "$BASE/market/binance/kline/findKline?symbol=teachtest&period=1m" | head -c 400; echo
echo '--- down kline test ---'
curl -s -X POST "$BASE/market/binance/kline/saveDownKline?fromDate=$TODAY&fromTime=00:10&toDate=$TODAY&toTime=00:20&minPrice=100&maxPrice=150&symbol=teachtest" -o /dev/null -w 'saveDownKline http=%{http_code}\n'
echo
echo '=== 4) front-end chart endpoint controlKline for RUSK/USDT (mapped to dentusdt) ==='
curl -s -m 25 "$BASE/market/binance/history/controlKline?platformCoin=ruskusdt&period=1m&coin=dentusdt" | head -c 300; echo
echo
echo '=== 5) contract pairs (RUSK etc) ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT id,symbol,coin_symbol,enable,spread FROM ex76483.contract_coin LIMIT 20;" 2>/dev/null
echo '=== 6) forex pairs ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT id,code,close,spread,digits,status FROM ex76483.t_forex LIMIT 20;" 2>/dev/null
echo '=== 7) redis keys db0 sample (market quote keys are JDK-serialized) ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n 0 --raw KEYS '*' 2>/dev/null | head -40
echo
echo '=== 8) market recent external feed logs ==='
grep -cE '行情==>>' /opt/ex76483/logs/market/spring.log 2>/dev/null
tail -3 /opt/ex76483/logs/market/spring.log
