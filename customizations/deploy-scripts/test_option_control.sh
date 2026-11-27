#!/bin/bash
# 验收：后台订单控制/单控/全局控制接口 + 结算控制逻辑
export LC_ALL=C
BASE_H=http://127.0.0.1:6010
BASE_M=http://127.0.0.1:6004
echo "=== $(date -Is) option-control acceptance ==="
TOKEN=$(bash /opt/ex76483/scripts/admin_token.sh | python3 -c "import sys,json;print(json.load(sys.stdin).get('data',{}).get('AdminToken',''))")
echo "token_len=${#TOKEN}"
if [ -z "$TOKEN" ]; then echo "NO_TOKEN"; exit 1; fi
H="AdminToken: $TOKEN"

api() { # method path data
  local m=$1 p=$2 d=$3
  if [ -n "$d" ]; then
    curl -s -X POST "$BASE_H$p" -H "$H" -H 'Content-Type: application/json' -d "$d"
  else
    curl -s -X POST "$BASE_H$p" -H "$H"
  fi
}

echo '--- 1) 三个页面查询接口 ---'
echo -n 'controlOrder: '; api POST '/admin/controlOrder/page-query?pageNo=1&pageSize=10' '' | head -c 160; echo
echo -n 'dPersonControl: '; api POST '/admin/dPersonControl/page-query?pageNo=1&pageSize=10' '' | head -c 160; echo
echo -n 'dGlobalControl: '; api POST '/admin/dGlobalControl/page-query?pageNo=1&pageSize=10' '' | head -c 160; echo

echo '--- 2) 保存规则 ---'
echo -n 'saveControlOrder: '; api POST '/admin/controlOrder/saveControlOrder' '{"name":"测试-100至200包赢","min":100,"max":200,"result":1}' | head -c 120; echo
echo -n 'saveGlobalControl: '; api POST '/admin/dGlobalControl/saveGlobalControl' '{"minMoney":300,"maxMoney":400,"probability":100,"remark":"测试-100%盈利"}' | head -c 120; echo
echo -n 'savePersonControl: '; api POST '/admin/dPersonControl/savePersonControl' '{"controlType":"2","member":"900001","remark":"测试-包输"}' | head -c 120; echo

echo '--- 3) 保存后查询 ---'
echo -n 'controlOrder: '; api POST '/admin/controlOrder/page-query?pageNo=1&pageSize=10' '' | head -c 300; echo
echo -n 'dPersonControl: '; api POST '/admin/dPersonControl/page-query?pageNo=1&pageSize=10' '' | head -c 300; echo
echo -n 'dGlobalControl: '; api POST '/admin/dGlobalControl/page-query?pageNo=1&pageSize=10' '' | head -c 300; echo

echo '--- 4) Redis keys ---'
for k in controlOrder controlOrderRules optionPersonControlList optionPersonControlMap optionGlobalControlList; do
  V=$(redis-cli -p 6381 -a '__REDIS_PASSWORD__' --no-auth-warning --raw GET "$k" 2>/dev/null | tr -d '\000' | tail -c 300)
  echo "$k => $V"
done

echo '--- 5) 结算控制验证（构造3笔到期秒合约订单） ---'
NOWMS=$(python3 -c "import time;print(int(time.time()*1000)+4000)")
for spec in '990001 150 abc' '990002 250 def' '990003 350 ghi'; do
  set -- $spec
  OID=$1; AMT=$2
  curl -s -X POST "$BASE_M/market/v2/second_contract/submit2Redis" -H 'Content-Type: application/json' \
    -d "{\"orderId\":$OID,\"coinName\":\"btc\",\"type\":1,\"openPrice\":100000,\"endTime\":$NOWMS,\"category\":0,\"profitRatio\":80,\"lossRatio\":80,\"amount\":$AMT,\"memberId\":900001}" -o /dev/null -w "submit $OID(http=%{http_code}) "
done
echo
sleep 10
echo '--- settlement logs (market) ---'
grep -a '\[option-control\]' /opt/ex76483/logs/market/spring.log | tail -10
echo '--- control action logs (market) ---'
grep -a '控制亏损\|203行  profit\|控制盈利' /opt/ex76483/logs/market/spring.log | tail -6

echo '--- 6) cleanup test data ---'
for k in controlOrder controlOrderRules optionPersonControlList optionPersonControlMap optionGlobalControlList; do
  redis-cli -p 6381 -a '__REDIS_PASSWORD__' --no-auth-warning DEL "$k" >/dev/null 2>&1
done
echo 'cleaned'
echo "=== done $(date -Is) ==="
