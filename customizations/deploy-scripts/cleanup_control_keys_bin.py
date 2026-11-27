#!/usr/bin/env python3
# 删除教学/测试用的秒合约控制配置（Redis key 是 JDK 序列化二进制，需按二进制匹配删除）
import subprocess

RC = ["redis-cli", "-p", "6381", "-a", "__REDIS_PASSWORD__"]

def scan():
    p = subprocess.run(RC + ["--scan"], stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    return p.stdout

def delete(key_bytes):
    # redis-cli -x 从 stdin 读取最后一个参数（原始字节）
    p = subprocess.run(RC + ["-x", "DEL"], input=key_bytes, stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    return p.stdout.strip().decode(errors="ignore")

out = scan()
markers = [b"controlOrder", b"optionPerson", b"optionGlobal"]
keys = []
for line in out.split(b"\n"):
    line = line.strip(b"\r")
    if not line:
        continue
    if any(m in line for m in markers):
        keys.append(line)
print("found_keys=", len(keys))
for k in keys:
    print("del:", delete(k))

print("--- after ---")
out = scan()
n = 0
for line in out.split(b"\n"):
    if any(m in line for m in markers):
        n += 1
print("remaining_keys=", n)
