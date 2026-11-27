# -*- coding: utf-8 -*-
import io
p = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\option-control\com\e4\controller\OptionControlController.java"
t = io.open(p, encoding="utf-8").read()
paths = ['/controlOrder/page-query','/controlOrder/saveControlOrder','/option-coin/page-query',
         '/dPersonControl/page-query','/dPersonControl/savePersonControl',
         '/dGlobalControl/page-query','/dGlobalControl/saveGlobalControl']
added = 0
for path in paths:
    idx = t.find('@PostMapping("%s")' % path)
    if idx < 0:
        print('path missing', path); continue
    brace = t.find(') {', idx)
    if brace < 0:
        print('brace missing', path); continue
    pos = brace + 4
    window = t[pos:pos+350]
    if 'StpUtil.isLogin' in window:
        continue
    guard = '\n        if (!StpUtil.isLogin()) {\n            return MessageResult.error(4000, "Not Login");\n        }'
    t = t[:pos] + guard + t[pos:]
    added += 1
io.open(p, "w", encoding="utf-8", newline="\n").write(t)
print('guards added', added, 'len', len(t))
