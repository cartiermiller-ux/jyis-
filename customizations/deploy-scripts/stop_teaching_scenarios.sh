#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
date -Is
echo '=== stop all teaching scenarios ==='
curl -s "$BASE/market/teach/stop"; echo
sleep 2
curl -s "$BASE/market/teach/status" | head -c 200; echo
echo '=== real quotes restored ==='
curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=btc" | grep -oE '"close":[0-9.]+' | head -1
echo '=== services ==='
systemctl is-active ex76483-market ex76483-user ex76483-tx ex76483-admin ex76483-cloud
