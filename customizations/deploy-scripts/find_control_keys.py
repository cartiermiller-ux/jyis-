#!/usr/bin/env python3
# 找出控制配置 key 实际所在 DB 并删除（二进制安全）
import subprocess

BASE = ["redis-cli", "-p", "6381", "-a", "__REDIS_PASSWORD__"]

def run(args, stdin=None):
    p = subprocess.Popen(BASE + args, stdin=subprocess.PIPE if stdin is not None else None,
                         stdout=subprocess.PIPE, stderr=subprocess.PIPE)
    out, err = p.communicate(stdin)
    return out, err

markers = [b"controlOrder", b"optionPerson", b"optionGlobal", b"OPTION"]

def scan_db(db):
    out, err = run(["-n", str(db), "--scan"])
    keys = [l.rstrip(b"\r") for l in out.split(b"\n") if l.strip()]
    found = [k for k in keys if any(m in k for m in markers)]
    return keys, found

for db in range(0, 16):
    keys, found = scan_db(db)
    if found:
        print("db", db, "total_keys", len(keys), "control_keys", len(found))
        for k in found:
            print("  key_hex:", k.hex()[:120])
            out, err = run(["-n", str(db), "-x", "DEL"], stdin=k)
            print("  del:", out.decode(errors="ignore").strip())
    elif keys:
        # 看看其它 db 的 key 格式（前3个 key 的 hex 前缀）
        print("db", db, "total_keys", len(keys), "sample_hex:", [k.hex()[:40] for k in keys[:3]])
print("done")
