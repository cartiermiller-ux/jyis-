#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
date -Is
echo '=== HC / AGLD / DENT currency rows ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,clone_name,is_display FROM ex76483.currency WHERE name IN ('HC','AGLD','DENT','LSH');" 2>/dev/null
echo
echo '=== current quotes ==='
for c in hc agld dent lsh; do echo -n "$c => "; curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=$c" | head -c 200; echo; done
echo
echo '=== HC quote twice 10s apart (is it live?) ==='
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=hc" | head -c 220; echo
sleep 10
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=hc" | head -c 220; echo
echo
echo '=== check artificial hc klines currently in Mongo ==='
curl -s -X POST "$BASE/market/binance/kline/findKline?symbol=hc&period=1m" | head -c 300; echo
