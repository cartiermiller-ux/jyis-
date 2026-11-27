#!/bin/bash
# 补充验收：全局控制概率（会员不在单控名单时生效）
export LC_ALL=C
BASE_H=http://127.0.0.1:6010
BASE_M=http://127.0.0.1:6004
echo "=== $(date -Is) global-control test ==="
TOKEN=$(bash /opt/ex76483/scripts/admin_token.sh | python3 -c "import sys,json;print(json.load(sys.stdin).get('data',{}).get('AdminToken',''))")
H="AdminToken: $TOKEN"
curl -s -X POST "$BASE_H/admin/dGlobalControl/saveGlobalControl" -H "$H" -H 'Content-Type: application/json' \
  -d '{"minMoney":300,"maxMoney":400,"probability":100,"remark":"全局100%盈利测试"}' | head -c 160; echo
NOWMS=$(python3 -c "import time;print(int(time.time()*1000)+4000)")
curl -s -X POST "$BASE_M/market/v2/second_contract/submit2Redis" -H 'Content-Type: application/json' \
  -d "{\"orderId\":990010,\"coinName\":\"btc\",\"type\":1,\"openPrice\":100000,\"endTime\":$NOWMS,\"category\":0,\"profitRatio\":80,\"lossRatio\":80,\"amount\":350,\"memberId\":900002}" -o /dev/null -w 'submit http=%{http_code}\n'
sleep 9
echo '--- settlement logs ---'
grep -a '\[option-control\]' /opt/ex76483/logs/market/spring.log | tail -5
echo '--- order act logs ---'
grep -a '203行  profit\|控制亏损' /opt/ex76483/logs/market/spring.log | tail -4
echo '--- cleanup ---'
for k in controlOrder controlOrderRules optionPersonControlList optionPersonControlMap optionGlobalControlList; do
  redis-cli -p 6381 -a '__REDIS_PASSWORD__' --no-auth-warning DEL "$k" >/dev/null 2>&1
done
echo 'cleaned'
echo "=== done $(date -Is) ==="
