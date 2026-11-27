# -*- coding: utf-8 -*-
"""Insert 订单控制/单控/全局控制 menus into admin trade menu (no str.format on JS braces)."""
import io, sys

P = r"C:\Users\Admin\Desktop\新任务\deploy76483\build-admin\src\router\route.ts"
text = io.open(P, "r", encoding="utf-8").read()

anchor = """                    {
                        path: '/option/option_order',
                        name: 'option_order',
                        component: () => import('/@/views/option/option_order.vue'),
                        meta: {
                            title: '秒合约订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },

                ],
            },
"""

entry_tpl = """                    {
                        path: '/option/@@PATH@@',
                        name: 'option_@@NAME@@',
                        component: () => import('/@/views/option/@@COMPONENT@@.vue'),
                        meta: {
                            title: '@@TITLE@@',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
"""

def make(path, name, component, title):
    return (entry_tpl.replace("@@PATH@@", path).replace("@@NAME@@", name)
            .replace("@@COMPONENT@@", component).replace("@@TITLE@@", title))

entries = (make("control_order", "control_order", "controlOrder", "订单控制")
           + make("person_control", "person_control", "person_control", "单控")
           + make("global_control", "global_control", "global_control", "全局控制"))

if anchor not in text:
    sys.exit("ANCHOR NOT FOUND")
new_text = text.replace(anchor, anchor.replace("\n                ],\n            },\n", "\n" + entries + "\n                ],\n            },\n"), 1)
io.open(P, "w", encoding="utf-8", newline="\n").write(new_text)
print("route.ts patched, new len", len(new_text))
