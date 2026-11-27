#!/bin/bash
export LC_ALL=C
echo '=== DNS MX for vexus.us.com ==='
which dig >/dev/null 2>&1 && dig +short MX vexus.us.com || nslookup -type=MX vexus.us.com 2>/dev/null | head -10
echo '=== noreply / smtp references in deployed projects ==='
grep -rIl --exclude-dir=node_modules --exclude-dir=logs 'noreply@vexus' /www/wwwroot /opt 2>/dev/null | head -10
echo '--- smtp host refs ---'
grep -rIn --exclude-dir=node_modules --exclude-dir=logs -E 'smtp\.(exmail|qq|gmail|163|aliyun|outlook|office365|zoho|sendgrid|mailgun|mxroute)' /www/wwwroot /opt 2>/dev/null | head -20
echo '=== postfix config ==='
postconf -n 2>/dev/null | head -20
echo '=== /root and /etc mail-related ==='
ls -la /root/.msmtprc /etc/msmtprc /root/.mailrc /etc/mail.rc 2>/dev/null
echo '=== BT panel mail / other project env files ==='
ls -la /www/wwwroot/vexus 2>/dev/null | head -10
grep -rIn --include='*.env' --include='*.yml' --include='*.yaml' --include='*.json' -E 'noreply|smtp|MAIL_' /www/wwwroot/vexus /opt/stocktrade /opt/bico 2>/dev/null | head -20
