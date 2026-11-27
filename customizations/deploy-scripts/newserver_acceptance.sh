#!/bin/bash
# 新服务器(38.14.197.87) 验收：订单控制接口 + 教学行情模拟 + 结算控制
export LC_ALL=C
BASE_H=http://127.0.0.1:6010
BASE_M=http://127.0.0.1:6004
BASE_U=http://127.0.0.1:6001
ADMINLOG=/www/ex76483/logs/admin/spring.log
CLI=/www/server/redis/src/redis-cli
echo "=== $(date -Is) acceptance on server B ==="
echo '--- ports ---'
ss -ltn | grep -E ':(6001|6004|6010|6012) ' | awk '{print $4}'

echo '--- get admin token (captcha from log) ---'
TOKEN=""
for i in 1 2 3 4 5; do
  curl -s -o /dev/null "$BASE_H/admin/captcha?cid=ADMIN_LOGIN"
  curl -s -X POST "$BASE_H/admin/doLogin" -d 'username=admin&password=123456&captcha=DUMMY' >/dev/null
  sleep 1
  CAP=$(tail -80 "$ADMINLOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
  TOKEN=$(curl -s -X POST "$BASE_H/admin/doLogin" -d "username=admin&password=123456&captcha=$CAP" | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('AdminToken',''))" 2>/dev/null || true)
  [ -n "$TOKEN" ] && break
done
echo "token_len=${#TOKEN}"
H="AdminToken: $TOKEN"

echo '--- 1) 三个控制页面接口 ---'
for p in controlOrder dPersonControl dGlobalControl; do
  echo -n "$p: "; curl -s -X POST "$BASE_H/admin/$p/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 140; echo
done
echo '--- 2) 保存测试规则 ---'
curl -s -X POST "$BASE_H/admin/controlOrder/saveControlOrder" -H "$H" -H 'Content-Type: application/json' -d '{"name":"验收-100到200包赢","min":100,"max":200,"result":1}' | head -c 120; echo
curl -s -X POST "$BASE_H/admin/dGlobalControl/saveGlobalControl" -H "$H" -H 'Content-Type: application/json' -d '{"minMoney":300,"maxMoney":400,"probability":100,"remark":"验收"}' | head -c 120; echo
curl -s -X POST "$BASE_H/admin/dPersonControl/savePersonControl" -H "$H" -H 'Content-Type: application/json' -d '{"controlType":"2","member":"900001","remark":"验收"}' | head -c 120; echo
echo -n 'controlOrder rows: '; curl -s -X POST "$BASE_H/admin/controlOrder/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 260; echo

echo '--- 3) 教学行情模拟：外汇 USDCAD 拉高 ---'
DATE=$(date +%Y-%m-%d); F=$(date +%H:%M); T=$(date -d '+3 minutes' +%H:%M)
US0=$(curl -s "$BASE_M/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
echo "USDCAD before=$US0"
curl -s -X POST "$BASE_M/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.50&symbol=USDCAD" -o /dev/null -w 'saveKline http=%{http_code}\n'
curl -s "$BASE_M/market/teach/status" | head -c 300; echo
sleep 4
CL=$(curl -s "$BASE_M/market/getForexList" | python3 -c "import sys,json;d=json.load(sys.stdin)['data'];print([(x.get('code'),x.get('close')) for x in d if x.get('code')=='USDCAD'])" 2>/dev/null)
echo "USDCAD after(模拟)=$CL"

echo '--- 4) 永续/币种模拟：ETH 冻结 1700 ---'
curl -s -X POST "$BASE_M/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1700&maxPrice=1700&symbol=ETH" -o /dev/null -w 'saveKline(ETH) http=%{http_code}\n'
sleep 2
curl -s "$BASE_M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1
echo '--- 5) 停止模拟 ---'
curl -s "$BASE_M/market/teach/stop"; echo

echo '--- 6) 结算控制验证（构造到期秒合约订单） ---'
NOWMS=$(date +%s%3N 2>/dev/null); [ -z "$NOWMS" ] && NOWMS=$(php -r 'echo round(microtime(true)*1000);' 2>/dev/null)
NOWMS=$(( $(date +%s) * 1000 + 4000 ))
for spec in '990101 150' '990102 250' '990103 350'; do
  set -- $spec
  curl -s -X POST "$BASE_M/market/v2/second_contract/submit2Redis" -H 'Content-Type: application/json' \
    -d "{\"orderId\":$1,\"coinName\":\"btc\",\"type\":1,\"openPrice\":100000,\"endTime\":$NOWMS,\"category\":0,\"profitRatio\":80,\"lossRatio\":80,\"amount\":$2,\"memberId\":900001}" -o /dev/null -w "submit $1(http=%{http_code}) "
done
echo
sleep 8
grep -a '\[option-control\]' /www/ex76483/logs/market/spring.log 2>/dev/null | tail -6
grep -a '控制亏损\|203行  profit' /www/ex76483/logs/market/spring.log 2>/dev/null | tail -4

echo '--- 7) 清理测试数据 ---'
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local ps=ARGV; local n=0; for _,p in ipairs(ps) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*controlOrder*' '*optionPersonControl*' '*optionGlobalControl*' 2>/dev/null
echo ' cleaned'
echo "=== done $(date -Is) ==="
