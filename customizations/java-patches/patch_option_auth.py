# -*- coding: utf-8 -*-
import io, re, os
p = r"C:\Users\Admin\Desktop\新任务\deploy76483\build\option-control\com\e4\controller\OptionControlController.java"
t = io.open(p, encoding="utf-8").read()
if "cn.dev33.satoken.stp.StpUtil" not in t:
    t = t.replace("import com.alibaba.fastjson.JSONArray;", "import cn.dev33.satoken.stp.StpUtil;\nimport com.alibaba.fastjson.JSONArray;")
    # add guard to each endpoint method
    def repl(m):
        head = m.group(0)
        return head + '\n        if (!StpUtil.isLogin()) {\n            return MessageResult.error(4000, "Not Login");\n        }'
    # match 'public MessageResult name(' ... '){\n' only for methods (not private helpers); pattern with closing brace on same line
    t = re.sub(r'    public MessageResult \w+\([^)]*\) \{\n', repl, t)
    io.open(p, "w", encoding="utf-8", newline="\n").write(t)
    print("patched guards, len", len(t))
else:
    print("already patched")
