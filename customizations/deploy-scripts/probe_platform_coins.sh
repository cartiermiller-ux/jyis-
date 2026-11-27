#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
echo '=== currency rows for self-issued coins ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT id,name,clone_name,is_display FROM ex76483.currency WHERE name IN ('RUSK','LSH','LZBF','XGFC','PMBM','HC') OR clone_name IS NOT NULL AND clone_name<>'' LIMIT 20;" 2>/dev/null
echo '=== exchange_coin (spot pairs) containing RUSK/LSH ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -e "SELECT * FROM ex76483.exchange_coin WHERE coin_name LIKE '%RUSK%' OR coin_name LIKE '%LSH%' OR symbol LIKE '%RUSK%' OR symbol LIKE '%LSH%' LIMIT 10;" 2>/dev/null
echo '=== redis quote for rusk ==='
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=rusk" | head -c 300; echo
echo '=== redis quote for dent (mapped underlying) ==='
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=dent" | head -c 300; echo
echo '=== redis quote for lsh ==='
curl -s "$BASE/market/binance/redis/getLatestQuotation?coin=lsh" | head -c 300; echo
echo '=== spot symbol list (H5 source) contains? ==='
curl -s -X POST "$BASE/tx/coin/findSpotSymbolList" -o /dev/null -w 'tx list http=%{http_code}\n'
echo '=== contract coin list all symbols ==='
docker exec stock-mysql mysql -uroot -p'StockRoot!2026' -N -e "SELECT symbol,coin_symbol,enable FROM ex76483.contract_coin;" 2>/dev/null | tr '\n' ' '; echo
