#!/bin/bash
export LC_ALL=C
BASE=http://127.0.0.1:6004
echo '=== forex endpoint paths test (no scenario now) ==='
echo -n '/market/market/forex/getPrice2?code=USDCAD => '; curl -s "$BASE/market/market/forex/getPrice2?code=USDCAD" | head -c 200; echo
echo -n '/market/getForexList => '; curl -s "$BASE/market/getForexList" | head -c 260; echo
echo -n '/market/market/stock/getInitForexListData => '; curl -s "$BASE/market/market/stock/getInitForexListData" | head -c 300; echo
echo
echo '=== forex kline response format ==='
curl -s -m 25 "$BASE/market/market/forex/v3/kline?symbol=USDCAD&interval=1min" | head -c 900; echo
