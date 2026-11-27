#!/usr/bin/env python3
# 用 KEYS pattern 找到控制配置 key（二进制安全）并删除
import subprocess

BASE = ["redis-cli", "-p", "6381", "-a", "__REDIS_PASSWORD__"]

def run(args, stdin=None):
    p = subprocess.Popen(BASE + args, stdin=subprocess.PIPE if stdin is not None else None,
                         stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    out, err = p.communicate(stdin)
    return out, err

total = 0
for db in [0, 1]:
    for pat in [b"*control*", b"*option*"]:
        out, err = run(["-n", str(db), "KEYS", pat])
        keys = [l.rstrip(b"\r\n") for l in out.split(b"\n") if l.strip()]
        print("db", db, "pattern", pat, "keys", len(keys))
        for k in keys:
            _o, _e = run(["-n", str(db), "-x", "DEL"], stdin=k)
            total += 1
print("deleted=", total)

print("--- verify ---")
for db in [0, 1]:
    for pat in [b"*control*", b"*option*"]:
        out, _ = run(["-n", str(db), "KEYS", pat])
        remain = [l for l in out.split(b"\n") if l.strip()]
        print("db", db, "pattern", pat, "remaining", len(remain))
print("done")
