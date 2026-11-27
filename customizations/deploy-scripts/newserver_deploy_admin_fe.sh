#!/bin/bash
# 部署重建后的 admin 前端到新服务器（含订单控制/单控/全局控制菜单、插针设置平台币扩充）
set -u
export LC_ALL=C
BASE=/www/ex76483
WWW=/www/wwwroot/ex76483
TS=$(date +%Y%m%d_%H%M%S)
echo "=== $(date -Is) deploy admin frontend (control menus) ==="
ls -l /tmp/admin-dist-b.tar.gz || { echo TAR_MISSING; exit 1; }
cp -a "$WWW/admin" "$BASE/backup/admin-before-control-$TS" && echo "backup -> $BASE/backup/admin-before-control-$TS"
rm -rf /tmp/admin_new_b && mkdir -p /tmp/admin_new_b
tar -xzf /tmp/admin-dist-b.tar.gz -C /tmp/admin_new_b || { echo EXTRACT_FAILED; exit 1; }
rm -rf "$WWW/admin"
mkdir -p "$WWW/admin"
cp -a /tmp/admin_new_b/dist/. "$WWW/admin/" || { echo COPY_FAILED; exit 1; }
chown -R www:www "$WWW/admin" 2>/dev/null || true
echo '--- index chunk ---'
grep -o 'assets/index\.[a-f0-9]*\.js' "$WWW/admin/index.html" | head -2
echo '--- assets count ---'
ls "$WWW/admin/assets" | wc -l
K=$(ls "$WWW/admin/assets" | grep -E '^klineControlIndex\..*\.js$' | head -1)
echo "kline chunk=$K"
grep -o 'name:"USDCAD"' "$WWW/admin/assets/$K" 2>/dev/null | head -1
grep -o 'name:"USOIL"' "$WWW/admin/assets/$K" 2>/dev/null | head -1
echo '--- http check (local via Host) ---'
curl -s -o /dev/null -w 'admin_index %{http_code}\n' -H 'Host: 38.14.197.87' 'http://127.0.0.1/admin/'
curl -s -o /dev/null -w 'admin_js %{http_code}\n' -H 'Host: 38.14.197.87' "http://127.0.0.1/admin/assets/$K"
echo "=== done $(date -Is) ==="
