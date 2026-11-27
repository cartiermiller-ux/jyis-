#!/bin/bash
# 永续合约 ETH 做空开仓 + 状态查询（用于教学演示“拉低 ETH 赚 30% 收益率”）
export LC_ALL=C
U=http://127.0.0.1:6001
T=http://127.0.0.1:6012
M=http://127.0.0.1:6004
echo "=== $(date -Is) ETH perp short open test ==="
echo '--- ETH price ---'
curl -s "$M/market/binance/redis/getLatestQuotation?coin=eth" | python3 -c "import sys,json;d=json.load(sys.stdin)['data'];print('ETH close=',d['close'])" 2>/dev/null
echo '--- login ---'
LOGIN=$(curl -s -X POST "$U/uc/v2/login" -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456')
echo "$LOGIN" | head -c 300; echo
TOKEN=$(echo "$LOGIN" | python3 -c "import sys,json;d=json.load(sys.stdin).get('data') or {};print(d.get('Authorization',''))" 2>/dev/null)
echo "token_len=${#TOKEN}"
if [ -z "$TOKEN" ]; then echo LOGIN_FAILED; exit 1; fi
AUTH="Authorization: $TOKEN"
echo '--- contract wallet before ---'
curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | head -c 400; echo
echo '--- open SHORT ETH: volume=2000 USDT, leverage=20, direction=1 ---'
curl -s -X POST "$T/tx/swap/uorder/open?contractCoinId=2&category=0&currency_name=ETH&volume=2000&leverage=20&direction=1&type=0&triggerPrice=0&entrustPrice=0&targetProfitPrice=0&stopLossPrice=0" -H "$AUTH" -H 'Content-Type: application/x-www-form-urlencoded' | head -c 400; echo
sleep 2
echo '--- positions now ---'
curl -s "$T/tx/swap/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "$AUTH" | head -c 2000; echo
echo '--- wallet after ---'
curl -s "$T/tx/swap/wallet/getUSDTWallet" -H "$AUTH" | head -c 400; echo
