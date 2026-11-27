#!/bin/bash
export LC_ALL=C
echo '=== weijiaoyi mail.php ==='
cat '/www/wwwroot/weijiaoyi/application/extra/mail.php' 2>/dev/null
echo
echo '=== vexus email.properties (all webapps) ==='
for f in /opt/vexus/tomcat9/webapps/*/WEB-INF/classes/config/email.properties; do echo "--- $f ---"; cat "$f" 2>/dev/null; echo; done
echo '=== vexus config.properties email lines ==='
grep -iE 'mail|email|smtp' /opt/vexus/tomcat9/webapps/admin/WEB-INF/classes/config.properties 2>/dev/null
grep -iE 'mail|email|smtp' /opt/vexus/tomcat9/webapps/web/WEB-INF/classes/config.properties 2>/dev/null
echo '=== weijiaoyi other mail configs ==='
grep -rIn --include='*.php' -E 'noreply@|smtp|mail_password|mail_user|username.*mail' /www/wwwroot/weijiaoyi/application/extra/ 2>/dev/null | head -20
echo '=== bico DB sys_config EMAIL values ==='
docker exec xgj-nginx true 2>/dev/null
docker ps --format '{{.Names}}' | grep -iE 'bico|mysql' 
mysql -h127.0.0.1 -P3307 -uex76483 -p'__DB_PASSWORD__' -N -e "SELECT 1" 2>/dev/null || true
echo '=== search all sites for noreply@vexus.us.com with context ==='
grep -rIn --exclude-dir=node_modules --exclude-dir=vendor --exclude-dir=runtime 'noreply@vexus' /www/wwwroot /opt 2>/dev/null | head -20
echo '=== postfix virtual/local users ==='
ls -la /etc/postfix/virtual* /etc/postfix/local* 2>/dev/null; postconf -n virtual_alias_maps 2>/dev/null
echo '=== DNS: MX via nslookup ==='
nslookup -type=MX vexus.us.com 2>&1 | head -15
nslookup -type=TXT vexus.us.com 2>&1 | head -25
