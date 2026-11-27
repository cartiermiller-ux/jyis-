#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
DATE=$(date +%Y-%m-%d)
F=$(date +%H:%M)
T=$(date -d '+2 minutes' +%H:%M)
echo "=== $(date -Is) H5 forex endpoints check with active scenario ==="
curl -s -X POST "$BASE/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.55&symbol=USDCAD" -o /dev/null -w 'saveKline http=%{http_code}\n'
sleep 4
echo '--- /market/getForexList (MarketHomeController) ---'
curl -s "$BASE/market/getForexList" | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print([(x.get('code'),x.get('close')) for x in d][:6])" 2>/dev/null
echo '--- /market/market/stock/getInitForexListData (ForexController) ---'
curl -s "$BASE/market/market/stock/getInitForexListData" | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print([(x.get('code'),x.get('close')) for x in d][:6])" 2>/dev/null
echo '--- /market/market/forex/getPrice2?code=USDCAD ---'
curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | head -c 180; echo
echo '--- /uc/market/forex/v3/kline?symbol=USDCAD&interval=1min (H5 via user proxy?) ---'
curl -s -m 20 "$BASE/market/market/forex/v3/kline?symbol=USDCAD&interval=1min" | python3 -c "import sys,json; d=json.load(sys.stdin)['data']; print('last',d[-1] if d else None)" 2>/dev/null
echo
echo '--- exact H5 home cards source guess: /market/getForexList close values vs real ---'
curl -s -X POST "$BASE/market/binance/kline/findKline?symbol=USDCAD&period=1m" | head -c 200; echo
echo '--- status ---'
curl -s "$BASE/market/teach/status" | head -c 400; echo
