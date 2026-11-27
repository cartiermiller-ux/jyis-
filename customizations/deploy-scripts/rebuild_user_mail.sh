#!/bin/bash
# Rebuild ONLY the user module with the configurable SMTP mail sender, deploy, restart, test.
set -u
export LC_ALL=C
BASE=/opt/ex76483
MVN=/opt/stocktrade/build/apache-maven-3.9.9/bin/mvn
SETTINGS=$BASE/build/settings-central.xml
LOG=$BASE/logs/build/build_user_mail_$(date +%Y%m%d_%H%M%S).log
echo "=== $(date -Is) user-mail rebuild ==="
cp -f "$BASE/apps/user.jar" "$BASE/backup/user.jar.bak.$(date +%Y%m%d_%H%M%S)"

echo '=== 0) SMTP auth test from this server (python3) ==='
python3 - <<'PY'
import smtplib
try:
    s = smtplib.SMTP_SSL('smtp.share-email.com', 465, timeout=20)
    r = s.login('noreply@vexus.us.com', 'Ws961230@')
    print('SMTP_LOGIN_OK', r)
    s.quit()
except Exception as e:
    print('SMTP_LOGIN_FAIL', type(e).__name__, str(e)[:300])
PY

echo '=== 1) source check ==='
cd "$BASE/build/src/java/user" || { echo "SOURCE_MISSING"; exit 1; }
grep -n 'ex76483.mail.host' src/main/java/com/e4/controller/MemberController.java | head -2
grep -c 'Vexus' src/main/resources/templates/bindCodeEmail.ftl

echo '=== 2) maven build user ==='
JAVA_HOME="$BASE/jdk17" "$MVN" -B -s "$SETTINGS" -DskipTests -Dmaven.test.skip=true clean package > "$LOG" 2>&1
rc=$?
tail -6 "$LOG"
echo "USER_BUILD_RC=$rc"
[ "$rc" -ne 0 ] && { echo "BUILD_FAILED"; exit 1; }

echo '=== 3) deploy jar + config + restart ==='
cp -f target/user-2025.jar "$BASE/apps/user.jar"
ls -l "$BASE/apps/user.jar"
systemctl restart ex76483-user
for i in $(seq 1 60); do ss -ltn | grep -q ':6001 ' && break; sleep 2; done
ss -ltn | grep ':6001 ' || { echo "USER_PORT_NOT_UP"; exit 1; }
sleep 6

echo '=== 4) test send registration code ==='
curl -s -X POST 'http://127.0.0.1:6001/uc/reg/email/code' -d 'email=qa-76483-test@example.com' -w '\nHTTP=%{http_code}\n'
sleep 4

echo '=== 5) logs ==='
grep -E 'send email for|sendRegEmail|Mail|smtp|Authentication|MessagingException' "$BASE/logs/user/spring.log" | tail -10

echo '=== 6) redis key / value ==='
LUA="local ks=redis.call('KEYS','*EMAIL_REG_CODE_qa-76483-test@example.com*'); if #ks==0 then return 'NOKEY' end; local v=redis.call('GET',ks[1]); return ks[1]"
redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw EVAL "$LUA" 0 2>/dev/null
echo
echo "=== done $(date -Is) ==="
