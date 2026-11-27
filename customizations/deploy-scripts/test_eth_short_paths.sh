#!/bin/bash
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
TOKEN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
echo "token_len=${#TOKEN}"
AUTH="Authorization: $TOKEN"
echo '--- direct paths test ---'
echo -n 'GET /tx/order/getPositionList => '; curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 200; echo
echo -n 'POST /tx/uorder/open => '; curl -s -X POST "$T/tx/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=2000&leverage=20&direction=1&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$AUTH" | head -c 300; echo
sleep 2
echo '--- positions after ---'
curl -s "$T/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 1500; echo
echo '--- wallet after ---'
curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | head -c 300; echo
