#!/bin/bash
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
TOKEN=$(bash /opt/ex76483/scripts/admin_token.sh | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('AdminToken',''))")
H="AdminToken: $TOKEN"
echo "token_len=${#TOKEN}"
echo '=== admin position list V2 (ETH) ==='
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=20&contractCoinId=2" -H "$H" -H 'Content-Type: application/json' -d '{}' | head -c 4000; echo
echo '=== admin position list V2 (all) ==='
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=50" -H "$H" -H 'Content-Type: application/json' -d '{}' | head -c 4000; echo
