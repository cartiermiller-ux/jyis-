#!/bin/bash
export LC_ALL=C
echo '=== files containing 6012 ==='
grep -rln '6012' /etc/nginx/conf.d/ /www/server/panel/vhost/nginx/ 2>/dev/null | head -5
echo '=== nginx -T around tx block ==='
nginx -T 2>/dev/null | grep -n -A14 'tx service 6012' | head -40
echo '=== tx location details ==='
nginx -T 2>/dev/null | awk '/location \/tx/{f=1} f{print} /^    }/{if(f){f=0}}' | head -40
echo '=== check H5 tx/swap path through nginx (external) ==='
TOKEN=$(curl -s -k -X POST 'https://mt4.vexus.us.com/uc/v2/login' -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
echo "token_len=${#TOKEN}"
echo -n 'GET https://.../tx/swap/order/getPositionList => '
curl -s -k "https://mt4.vexus.us.com/tx/swap/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "Authorization: $TOKEN" | head -c 250; echo
echo -n 'GET https://.../tx/order/getPositionList => '
curl -s -k "https://mt4.vexus.us.com/tx/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "Authorization: $TOKEN" | head -c 250; echo
