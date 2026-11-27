#!/bin/bash
export LC_ALL=C
TOKEN=$(bash /opt/ex76483/scripts/admin_token.sh | python3 -c "import sys,json;print(json.load(sys.stdin).get('data',{}).get('AdminToken',''))")
echo "token_len=${#TOKEN}"
for p in controlOrder dPersonControl dGlobalControl; do
  echo -n "$p: "
  curl -s -X POST "http://127.0.0.1:6010/admin/$p/page-query?pageNo=1&pageSize=10" -H "AdminToken: $TOKEN" | head -c 220
  echo
done
echo '--- services ---'
systemctl is-active ex76483-admin ex76483-market ex76483-user ex76483-tx ex76483-cloud
echo '--- redis control keys ---'
for db in 0 1; do echo "db$db:"; redis-cli -p 6381 -a '__REDIS_PASSWORD__' -n $db --scan 2>/dev/null | grep -E 'controlOrder|optionPerson|optionGlobal' | head -5; done
echo done
