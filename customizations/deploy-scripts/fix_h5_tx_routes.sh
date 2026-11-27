#!/bin/bash
# 修复 H5 合约页路径：/tx/swap/(uorder|uCloseOrder|order)/... -> tx 服务内部 /tx/... 
set -u
export LC_ALL=C
CONF=/www/server/panel/vhost/nginx/mt4.vexus.us.com.conf
cp -f "$CONF" "/opt/ex76483/backup/mt4.conf.bak.$(date +%s)"
echo "=== $(date -Is) patch nginx tx/swap routes ==="
if grep -q '/tx/swap/uorder/' "$CONF"; then
  echo 'already patched'
else
python3 - <<'PY'
# -*- coding: utf-8 -*-
path = '/www/server/panel/vhost/nginx/mt4.vexus.us.com.conf'
s = open(path, 'r', encoding='utf-8').read()
anchor = '    # tx service 6012 (ctx /tx) — trading + websockets'
if anchor not in s:
    raise SystemExit('ANCHOR_NOT_FOUND')
blocks = ''
for name, target in [('uorder', '/tx/uorder/'), ('uCloseOrder', '/tx/uCloseOrder/'), ('order', '/tx/order/')]:
    blocks += """    location ^~ /tx/swap/%s/ {
        proxy_http_version 1.1;
        proxy_set_header Host              $host;
        proxy_set_header X-Real-IP         $remote_addr;
        proxy_set_header X-Forwarded-For   $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        proxy_set_header Upgrade           $http_upgrade;
        proxy_set_header Connection        $ex_conn_upgrade;
        proxy_pass http://127.0.0.1:6012%s;
    }

""" % (name, target)
s = s.replace(anchor, blocks + anchor, 1)
open(path, 'w', encoding='utf-8').write(s)
print('patched nginx conf')
PY
fi
echo '--- nginx -t ---'
nginx -t 2>&1 | tail -3
nginx -s reload 2>&1 || systemctl reload nginx 2>&1
sleep 2
echo '--- verify external H5 position path ---'
TOKEN=$(curl -s -k -X POST 'https://mt4.vexus.us.com/uc/v2/login' -H 'Content-Type: application/x-www-form-urlencoded' -d 'email=user@ymkuzhan.com&password=123456' | python3 -c "import sys,json;print((json.load(sys.stdin).get('data') or {}).get('Authorization',''))")
echo "token_len=${#TOKEN}"
echo -n '/tx/swap/order/getPositionList => '
curl -s -k "https://mt4.vexus.us.com/tx/swap/order/getPositionList?contractCoinId=2&pageNo=1&pageSize=100" -H "Authorization: $TOKEN" | head -c 300; echo
echo -n '/tx/swap/wallet/getUSDTWallet => '
curl -s -k "https://mt4.vexus.us.com/tx/swap/wallet/getUSDTWallet" -H "Authorization: $TOKEN" | head -c 150; echo
echo "=== done $(date -Is) ==="
