#!/bin/bash
# Deploy rebuilt admin frontend (new hashes: dropdown includes forex/perpetual symbols)
set -u
export LC_ALL=C
WWW=/www/wwwroot/mt4.vexus.us.com
BASE=/opt/ex76483
TS=$(date +%s)
echo "=== $(date -Is) deploy admin rebuild ==="
ls -l /tmp/admin-dist.tar.gz
cp -a "$WWW/admin" "$BASE/backup/admin.bak.$TS" 2>/dev/null && echo "backup -> $BASE/backup/admin.bak.$TS"
rm -rf /tmp/admin_new && mkdir -p /tmp/admin_new
tar -xzf /tmp/admin-dist.tar.gz -C /tmp/admin_new || { echo "EXTRACT_FAILED"; exit 1; }
rm -rf "$WWW/admin"
mkdir -p "$WWW/admin"
cp -a /tmp/admin_new/dist/. "$WWW/admin/" || { echo "COPY_FAILED"; exit 1; }
chown -R www:www "$WWW/admin"
echo '--- index.html ---'
head -c 600 "$WWW/admin/index.html"; echo
echo '--- assets count ---'
ls "$WWW/admin/assets" | wc -l
echo '--- new main chunk ---'
ls "$WWW/admin/assets" | grep -E '^index\.[a-f0-9]+\.js$' | head -5
echo '--- kline control chunk contains symbols? ---'
KCHUNK=$(ls "$WWW/admin/assets" | grep -E '^klineControlIndex\.' | head -1)
echo "chunk=$KCHUNK"
grep -o 'name:"USDCAD"' "$WWW/admin/assets/$KCHUNK" | head -1
grep -o 'name:"BTC"' "$WWW/admin/assets/$KCHUNK" | head -1
echo '--- HTTP check ---'
curl -s -o /dev/null -w 'admin_index %{http_code}\n' --resolve mt4.vexus.us.com:443:127.0.0.1 'https://mt4.vexus.us.com/admin/' -k
curl -s -o /dev/null -w 'admin_js %{http_code}\n' --resolve mt4.vexus.us.com:443:127.0.0.1 "https://mt4.vexus.us.com/admin/assets/$KCHUNK" -k
echo "=== done $(date -Is) ==="
