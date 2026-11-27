#!/bin/bash
# 新服务器(38.14.197.87) 控制功能验收 v2（无 python3 依赖）
export LC_ALL=C
BASE_H=http://127.0.0.1:6010
BASE_M=http://127.0.0.1:6004
ADMINLOG=/www/ex76483/logs/admin/spring.log
CLI=/www/server/redis/src/redis-cli
DATE=$(date +%Y-%m-%d); F=$(date +%H:%M); T=$(date -d '+3 minutes' +%H:%M)
echo "=== $(date -Is) acceptance v2 ==="

echo '--- 1) admin token ---'
TOKEN=""
for i in 1 2 3 4 5 6; do
  curl -s -o /dev/null "$BASE_H/admin/captcha?cid=ADMIN_LOGIN"
  curl -s -X POST "$BASE_H/admin/doLogin" -d 'username=admin&password=123456&captcha=DUMMY' >/dev/null
  sleep 2
  CAP=$(tail -120 "$ADMINLOG" 2>/dev/null | grep -a '从redis获取的验证码' | tail -1 | sed 's/.*：//' | tr -d '\r\n')
  [ -z "$CAP" ] && continue
  TOKEN=$(curl -s -X POST "$BASE_H/admin/doLogin" -d "username=admin&password=123456&captcha=$CAP" | sed -n 's/.*"AdminToken":"\([^"]*\)".*/\1/p')
  [ -n "$TOKEN" ] && break
done
echo "token_len=${#TOKEN}"
H="AdminToken: $TOKEN"

echo '--- 2) 未登录访问应被拒绝 ---'
echo -n 'no-token controlOrder: '; curl -s -X POST "$BASE_H/admin/controlOrder/page-query?pageNo=1&pageSize=10" | head -c 120; echo
echo '--- 3) 登录后三个页面接口 ---'
for p in controlOrder dPersonControl dGlobalControl; do
  echo -n "$p: "; curl -s -X POST "$BASE_H/admin/$p/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 150; echo
done

echo '--- 4) 保存规则并查询 ---'
curl -s -X POST "$BASE_H/admin/controlOrder/saveControlOrder" -H "$H" -H 'Content-Type: application/json' -d '{"name":"验收-100到200包赢","min":100,"max":200,"result":1}' >/dev/null
curl -s -X POST "$BASE_H/admin/dGlobalControl/saveGlobalControl" -H "$H" -H 'Content-Type: application/json' -d '{"minMoney":300,"maxMoney":400,"probability":100,"remark":"验收"}' >/dev/null
curl -s -X POST "$BASE_H/admin/dPersonControl/savePersonControl" -H "$H" -H 'Content-Type: application/json' -d '{"controlType":"2","member":"900001","remark":"验收"}' >/dev/null
echo -n 'controlOrder row: '; curl -s -X POST "$BASE_H/admin/controlOrder/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 300; echo
echo -n 'person row: '; curl -s -X POST "$BASE_H/admin/dPersonControl/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 300; echo
echo -n 'global row: '; curl -s -X POST "$BASE_H/admin/dGlobalControl/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 300; echo

echo '--- 5) 教学模拟：外汇 USDCAD 拉高 ---'
US0=$(curl -s "$BASE_M/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
curl -s -X POST "$BASE_M/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1.42&maxPrice=1.50&symbol=USDCAD" -o /dev/null -w 'saveKline http=%{http_code}\n'
curl -s "$BASE_M/market/teach/status" | head -c 260; echo
sleep 4
US1=$(curl -s "$BASE_M/market/market/forex/getPrice2?code=USDCAD" | grep -oE '"close":"[0-9.]+"' | head -1)
echo "USDCAD before=$US0 after(模拟)=$US1"

echo '--- 6) 教学模拟：ETH 冻结 1700 ---'
curl -s -X POST "$BASE_M/market/binance/kline/saveKline?fromDate=$DATE&fromTime=$F&toDate=$DATE&toTime=$T&minPrice=1700&maxPrice=1700&symbol=ETH" -o /dev/null -w 'saveKline(ETH) http=%{http_code}\n'
sleep 2
echo -n 'ETH quote: '; curl -s "$BASE_M/market/binance/redis/getLatestQuotation?coin=eth" | grep -oE '"close":[0-9.]+' | head -1

echo '--- 7) 结算控制验证（构造到期订单） ---'
NOWMS=$(( $(date +%s) * 1000 + 4000 ))
for spec in '990101 150' '990102 250' '990103 350'; do
  set -- $spec
  curl -s -X POST "$BASE_M/market/v2/second_contract/submit2Redis" -H 'Content-Type: application/json' \
    -d "{\"orderId\":$1,\"coinName\":\"btc\",\"type\":1,\"openPrice\":100000,\"endTime\":$NOWMS,\"category\":0,\"profitRatio\":80,\"lossRatio\":80,\"amount\":$2,\"memberId\":900001}" -o /dev/null -w "submit $1(http=%{http_code}) "
done
echo
sleep 8
grep -a '\[option-control\]' /www/ex76483/logs/market/spring.log 2>/dev/null | tail -4
grep -a '控制亏损\|203行  profit' /www/ex76483/logs/market/spring.log 2>/dev/null | tail -3

echo '--- 8) 停止模拟 + 清理测试数据 ---'
curl -s "$BASE_M/market/teach/stop" >/dev/null
$CLI -p 6381 -a '__REDIS_PASSWORD__' EVAL "local n=0; for _,p in ipairs(ARGV) do local ks=redis.call('KEYS',p); for _,k in ipairs(ks) do redis.call('DEL',k); n=n+1 end end; return n" 0 '*controlOrder*' '*optionPersonControl*' '*optionGlobalControl*' 2>/dev/null
echo
echo -n 'after cleanup controlOrder rows: '; curl -s -X POST "$BASE_H/admin/controlOrder/page-query?pageNo=1&pageSize=10" -H "$H" | head -c 160; echo
echo "=== done $(date -Is) ==="
