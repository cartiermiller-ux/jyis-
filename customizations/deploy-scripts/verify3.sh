#!/bin/bash
export LC_ALL=C
date -Is
CAPKEY=$(printf '\xac\xed\x00\x05t\x00\x13CAPTCHA_ADMIN_LOGIN')
CAPVAL=$(printf '\xac\xed\x00\x05t\x00\x041234')
echo '=== set known captcha (jdk-serialized) ==='
redis-cli -p 6381 -a '__REDIS_PASSWORD__' SET "$CAPKEY" "$CAPVAL" 2>/dev/null
redis-cli -p 6381 -a '__REDIS_PASSWORD__' --raw TTL "$CAPKEY" 2>/dev/null
echo '=== doLogin with captcha=1234 ==='
curl -s -X POST 'http://127.0.0.1:6010/admin/doLogin' -d "username=admin&password=123456&captcha=1234" -w '\nlogin_http=%{http_code}\n' | head -c 800
echo
echo '=== mirror dir listings ==='
for u in 'https://mirrors.aliyun.com/apache/kafka/' 'https://mirrors.tuna.tsinghua.edu.cn/apache/kafka/' 'https://mirrors.bfsu.edu.cn/apache/kafka/' 'https://mirrors.ustc.edu.cn/apache/kafka/' 'https://mirrors.huaweicloud.com/apache/kafka/'; do
  echo "--- $u"
  curl -s -m 10 "$u" | grep -oE 'href="[0-9][^"]*/"' | head -8 | tr -d 'href="/' | tr '\n' ' '; echo
done
echo '=== docker pull log ==='
tail -6 /opt/ex76483/infra/kafka_pull.log 2>/dev/null
ps aux | grep 'docker pull' | grep -v grep | head -2
echo '=== memory ==='
free -m | head -3
