#!/bin/bash
export LC_ALL=C
ADMIN=http://127.0.0.1:6010
TOKEN=$(bash /opt/ex76483/scripts/admin_token.sh | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('AdminToken',''))")
H="AdminToken: $TOKEN"
echo "token_len=${#TOKEN}"
echo '=== admin swap positions (ETH contractCoinId=2) ==='
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=20&direction=&contractCoinId=2&status=&email=" -H "$H" | head -c 3000; echo
echo '=== all swap positions ==='
curl -s -X POST "$ADMIN/admin/swapOrder/getPositionListV2?pageNo=1&pageSize=50&direction=&contractCoinId=&status=&email=" -H "$H" | head -c 3000; echo
