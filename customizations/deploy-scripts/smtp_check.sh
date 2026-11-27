#!/bin/bash
export LC_ALL=C
echo '=== smtp.share-email.com DNS ==='
getent hosts smtp.share-email.com
echo '=== TCP 465 reachability from server ==='
timeout 10 bash -c 'exec 3<>/dev/tcp/smtp.share-email.com/465 && echo TCP_465_OK && head -c 100 <&3' 2>&1 || echo TCP_465_FAIL
echo
echo '=== openssl handshake test ==='
timeout 15 openssl s_client -connect smtp.share-email.com:465 -brief </dev/null 2>&1 | head -12
echo '=== python availability ==='
which python2 python3 python 2>/dev/null
echo '=== user config current mail? ==='
grep -A8 -i 'mail' /opt/ex76483/config/user/application.yml | head -20 || echo 'no mail config'
