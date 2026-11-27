#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
date -Is
echo '=== A) forex quotes via correct path (/market/getForexList) twice ==='
curl -s "$BASE/market/getForexList" | head -c 400; echo
sleep 8
curl -s "$BASE/market/getForexList" | head -c 400; echo
echo
echo '=== B) forex DB rows (correct columns) ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT id,code,close,spread,digits,is_forex FROM ex76483.t_forex LIMIT 25;" 2>/dev/null
echo
echo '=== C) contract pairs containing RUSK/LSH ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT id,symbol,coin_symbol,enable,spread FROM ex76483.contract_coin WHERE symbol LIKE '%RUSK%' OR symbol LIKE '%LSH%';" 2>/dev/null
echo
echo '=== D) existing quote-write endpoints in market module (grep) ==='
grep -rIn 'valueOperations.set(' /opt/ex76483/build/src/java/market/src/main/java/com/e4/controller /opt/ex76483/build/src/java/market/src/main/java/com/e4/service 2>/dev/null | head -20
echo
echo '=== E) BIBInitCurrencyController mappings ==='
grep -nE '@RequestMapping|@PostMapping|@GetMapping' /opt/ex76483/build/src/java/market/src/main/java/com/e4/controller/BIBInitCurrencyController.java 2>/dev/null | head -30
echo
echo '=== F) artificial klines for rusk already in mongo? ==='
curl -s -X POST "$BASE/market/binance/kline/findKline?symbol=rusk&period=1m" | head -c 300; echo
echo
echo '=== G) admin 历史插针 route check: findKline for teachtest (cleanup candidate) ==='
curl -s -X POST "$BASE/market/binance/kline/findKline?symbol=teachtest&period=1m" | head -c 200; echo
