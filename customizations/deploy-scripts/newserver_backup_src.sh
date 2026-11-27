#!/bin/bash
# 备份现有源码并在新服务器准备迁移目录
set -u
export LC_ALL=C
BASE=/www/ex76483
SRC=$BASE/build/src/java
TS=$(date +%Y%m%d_%H%M%S)
BK=$BASE/backup/control-teach-src-$TS
mkdir -p "$BK"/{market/controller,market/job,market/teach,user/job,admin/controller}
echo "backup dir: $BK"
cp -a "$SRC/market/src/main/java/com/e4/controller/BIBKlineController.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/controller/BIBKlineDownController.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/controller/BIBInitCurrencyController.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/controller/ForexController.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/controller/MarketHomeController.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/controller/BinanceController.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/controller/BinanceV2024Controller.java" "$BK/market/controller/" 2>/dev/null
cp -a "$SRC/market/src/main/java/com/e4/job/OrderUpdateJob.java" "$BK/market/job/" 2>/dev/null
cp -a "$SRC/user/src/main/java/com/e4/job/OrderUpdateJob.java" "$BK/user/job/" 2>/dev/null
mkdir -p "$SRC/market/src/main/java/com/e4/teach"
mkdir -p "$BASE/backup/jars-$TS"
for m in admin market user; do cp -f "$BASE/apps/$m.jar" "$BASE/backup/jars-$TS/" 2>/dev/null; done
echo 'backup done'
ls -l "$BK"/market/controller | head
ls -l "$BK"/market/job "$BK"/user/job | head
