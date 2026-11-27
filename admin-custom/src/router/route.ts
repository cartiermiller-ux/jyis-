import {RouteRecordRaw} from 'vue-router';

declare module 'vue-router' {
    interface RouteMeta {
        title?: string;
        isLink?: string;
        isHide?: boolean;
        isKeepAlive?: boolean;
        isAffix?: boolean;
        isIframe?: boolean;
        roles?: string[];
        icon?: string;
    }
}

export const dynamicRoutes: Array<RouteRecordRaw> = [
    {
        path: '/',
        name: '/',
        component: () => import('/@/layout/index.vue'),
        redirect: '/home',
        meta: {
            isKeepAlive: true,
        },
        children: [
            {
                path: '/home',
                name: 'home',
                component: () => import('/@/views/home/index.vue'),
                meta: {
                    title: '大数据',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: true,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'iconfont icon-shouye',
                },
            },
            {
                path: '/limits',
                name: 'limits',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '客户管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'fa fa-universal-access',
                },
                children: [
                    {
                        path: '/member/memberPage',
                        name: 'MemberPage',
                        component: () => import('/@/views/member/MemberPage.vue'),
                        meta: {
                            title: '客户列表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/member/memberAuditPage',
                        name: 'memberAuditPage',
                        component: () => import('/@/views/member/MemberAuditPage.vue'),
                        meta: {
                            title: '会员实名管理',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/member/memberAsset',
                        name: 'memberAsset',
                        component: () => import('/@/views/member/memberAsset.vue'),
                        meta: {
                            title: '会员钱包调节',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/member/msgPage',
                        name: 'msgPage',
                        component: () => import('/@/views/member/msgPage.vue'),
                        meta: {
                            title: '站内消息',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },

                    {
                        path: '/memberLog/index',
                        name: 'memberLog',
                        component: () => import('/@/views/memberLog/index.vue'),
                        meta: {
                            title: '客户登录日志',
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

            {
                path: '/systemmgr',
                name: 'systemmgr',
                component: () => import('/@/layout/routerView/parent.vue'),
                meta: {
                    title: '系统设置',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'iconfont icon-quanxian',
                },
                children: [
                    {
                        path: '/system/user/index',
                        name: 'systemUser',
                        component: () => import('/@/views/system/user/index.vue'),
                        meta: {
                            title: '后台用户',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/system/config',
                        name: 'systemConfig',
                        component: () => import('/@/views/system/config/SystemConfig.vue'),
                        meta: {
                            title: '系统维护',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/appconfig/index',
                        name: 'appconfig',
                        component: () => import('/@/views/appconfig/index.vue'),
                        meta: {
                            title: '平台设置',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/log/index',
                        name: 'systemLog',
                        component: () => import('/@/views/log/index.vue'),
                        meta: {
                            title: '操作日志',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/systemmgr/CoinPage',
                        name: 'CoinPage',
                        component: () => import('/@/views/system/coin/CoinPage.vue'),
                        meta: {
                            title: '加密货币管理',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/personal',
                        name: 'personalset',
                        component: () => import('/@/views/personal/index.vue'),
                        meta: {
                            title: '管理员中心',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    }
                ],
            },

            {
                path: '/xx',
                name: 'xx',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '跟单管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'fa fa-universal-access',
                },
                children: [
                    {
                        path: '/copytrade/trader',
                        name: 'trader',
                        component: () => import('/@/views/copytrade/trader.vue'),
                        meta: {
                            title: '交易员列表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/copytrade/apply',
                        name: 'apply',
                        component: () => import('/@/views/copytrade/apply.vue'),
                        meta: {
                            title: '交易员申请',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/copytrade/traderorders',
                        name: 'traderorders',
                        component: () => import('/@/views/copytrade/traderorders.vue'),
                        meta: {
                            title: '交易员订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                ]
            },
            {
                path: '/c2c',
                name: 'c2c',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: 'C2C管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'fa fa-universal-access',
                },
                children: [
                    {
                        path: '/c2c/merchant_page',
                        name: 'trader_page',
                        component: () => import('/@/views/c2c/merchant_page.vue'),
                        meta: {
                            title: '商家列表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/c2c/advertisementPage',
                        name: 'advertisementPage',
                        component: () => import('/@/views/c2c/advertisementPage.vue'),
                        meta: {
                            title: '商家广告',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/c2c/order',
                        name: 'c2cUserOrder',
                        component: () => import('/@/views/c2c/order.vue'),
                        meta: {
                            title: '用户订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/c2c/merchant_apply',
                        name: 'trader_apply',
                        component: () => import('/@/views/c2c/merchant_apply.vue'),
                        meta: {
                            title: '商家申请',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    }
                ]
            },

            {
                path: '/forex',
                name: 'forex',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '外汇管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'fa fa-universal-access',
                },
                children: [
                    {
                        path: '/systemmgr/ForeignExchangePage',
                        name: 'ForeignExchangePage',
                        component: () => import('/@/views/system/forex/ForeignExchangePage.vue'),
                        meta: {
                            title: '外汇币种管理',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/forex/position_list',
                        name: 'position_list',
                        component: () => import('/@/views/forex/position_list.vue'),
                        meta: {
                            title: '外汇订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    }
                ]
            },


            {
                path: '/kline_control',
                name: 'kline_control',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '行情控制',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'ele-SetUp',
                },
                children: [
                    {
                        path: '/kline_control/index',
                        name: 'kline_control_index',
                        component: () => import('/@/views/kline_control/klineControlIndex.vue'),
                        meta: {
                            title: '插针设置',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/kline_control/klineControlPage',
                        name: 'klineControlPage',
                        component: () => import('/@/views/kline_control/klineControlPage.vue'),
                        meta: {
                            title: '历史插针',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    }


                ],
            },

            {
                path: '/position',
                name: 'position',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '交易管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'ele-AlarmClock',
                },
                children: [
                    {
                        path: '/exchange/bbSetting',
                        name: 'bbSetting',
                        component: () => import('/@/views/exchange/bbSetting.vue'),
                        meta: {
                            title: '现货交易对管理',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/exchange/exchange_order',
                        name: 'spotOrder',
                        component: () => import('/@/views/exchange/exchange_order.vue'),
                        meta: {
                            title: '现货订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },

                    {
                        path: '/swap/contractCoinList',
                        name: 'contractCoinList',
                        component: () => import('/@/views/swap/contractCoinList.vue'),
                        meta: {
                            title: '合约交易对管理',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },

                    {
                        path: '/swap/orderEntrustPage',
                        name: 'orderEntrustPage',
                        component: () => import('/@/views/swap/orderEntrustPage.vue'),
                        meta: {
                            title: '合约订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },

                    {
                        path: '/option/seconds',
                        name: 'seconds',
                        component: () => import('/@/views/option/seconds.vue'),
                        meta: {
                            title: '秒合约配置',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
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

                    {
                        path: '/option/control_order',
                        name: 'option_control_order',
                        component: () => import('/@/views/option/controlOrder.vue'),
                        meta: {
                            title: '订单控制',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/option/person_control',
                        name: 'option_person_control',
                        component: () => import('/@/views/option/person_control.vue'),
                        meta: {
                            title: '单控',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/option/global_control',
                        name: 'option_global_control',
                        component: () => import('/@/views/option/global_control.vue'),
                        meta: {
                            title: '全局控制',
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


            {
                path: '/mining',
                name: 'mining',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '理财管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'iconfont icon-quanxian',
                },
                children: [
                    {
                        path: '/mining/pledge_mining_order',
                        name: 'pledge_mining_order',
                        component: () => import('/@/views/mining/lock_mining_order.vue'),
                        meta: {
                            title: 'AI订单',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    // {
                    // 	path: '/mining/non_pledge_mining_order',
                    // 	name: 'non_pledge_mining_order',
                    // 	component: () => import('/@/views/mining/non_pledge_mining_order.vue'),
                    // 	meta: {
                    // 		title: '非质押挖矿',
                    // 		isLink: '',
                    // 		isHide: false,
                    // 		isKeepAlive: true,
                    // 		isAffix: false,
                    // 		isIframe: false,
                    // 		roles: ['admin', 'common'],
                    // 		icon: 'ele-Pointer',
                    // 	},
                    // },
                    {
                        path: '/mining/lock_mining_product',
                        name: 'lock_mining_product',
                        component: () => import('/@/views/mining/lock_mining_product.vue'),
                        meta: {
                            title: 'AI理财套餐管理',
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

            {
                path: '/content',
                name: 'content',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: 'CMS管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'iconfont icon-zidingyibuju',
                },
                children: [
                    {
                        path: '/banner/index',
                        name: 'banner',
                        component: () => import('/@/views/banner/index.vue'),
                        meta: {
                            title: '轮播广告',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/announcement/index',
                        name: 'announcement',
                        component: () => import('/@/views/announcement/index.vue'),
                        meta: {
                            title: '信息发布管理',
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


            {
                path: '/report',
                name: 'report',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '报表管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'iconfont icon-quanxian',
                },
                children: [
                    {
                        path: '/recharge_report',
                        name: 'recharge_report',
                        component: () => import('/@/views/report/recharge_report.vue'),
                        meta: {
                            title: '充值报表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/member_report',
                        name: 'member_report',
                        component: () => import('/@/views/report/member_report.vue'),
                        meta: {
                            title: '会员报表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/wallet_log',
                        name: 'wallet_log',
                        component: () => import('/@/views/report/wallet_log.vue'),
                        meta: {
                            title: '帐变报表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    // {
                    // 	path: '/agent_report',
                    // 	name: 'agent_report',
                    // 	component: () => import('/@/views/report/agent_report.vue'),
                    // 	meta: {
                    // 		title: '代理报表',
                    // 		isLink: '',
                    // 		isHide: false,
                    // 		isKeepAlive: true,
                    // 		isAffix: false,
                    // 		isIframe: false,
                    // 		roles: ['admin', 'common'],
                    // 		icon: 'ele-Pointer',
                    // 	}
                    // },
                    {
                        path: '/withdraw_report',
                        name: 'withdraw_report',
                        component: () => import('/@/views/report/withdraw_report.vue'),
                        meta: {
                            title: '提币报表',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        }
                    },
                ],
            },


            // {
            // 	path: '/channel',
            // 	name: 'channel',
            // 	component: () => import('/@/layout/routerView/parent.vue'),
            // 	redirect: '/limits/frontEnd',
            // 	meta: {
            // 		title: '通道管理',
            // 		isLink: '',
            // 		isHide: false,
            // 		isKeepAlive: true,
            // 		isAffix: false,
            // 		isIframe: false,
            // 		roles: ['admin', 'common'],
            // 		icon: 'iconfont icon-quanxian',
            // 	},
            // 	children: [
            // 		{
            // 			path: '/collection_wallet',
            // 			name: 'collection_wallet',
            // 			component: () => import('/@/views/channel/collection_wallet.vue'),
            // 			meta: {
            // 				title: '收款钱包',
            // 				isLink: '',
            // 				isHide: false,
            // 				isKeepAlive: true,
            // 				isAffix: false,
            // 				isIframe: false,
            // 				roles: ['admin', 'common'],
            // 				icon: 'ele-Pointer',
            // 			},
            // 		},
            // 		{
            // 			path: '/withdraw/index',
            // 			name: 'withdraw',
            // 			component: () => import('/@/views/withdraw/index.vue'),
            // 			meta: {
            // 				title: '提币审核',
            // 				isLink: '',
            // 				isHide: false,
            // 				isKeepAlive: true,
            // 				isAffix: false,
            // 				isIframe: false,
            // 				roles: ['admin', 'common'],
            // 				icon: 'ele-Pointer',
            // 			},
            // 		},
            // 	],
            // },


            {
                path: '/financial',
                name: 'financial',
                component: () => import('/@/layout/routerView/parent.vue'),
                redirect: '/limits/frontEnd',
                meta: {
                    title: '资金管理',
                    isLink: '',
                    isHide: false,
                    isKeepAlive: true,
                    isAffix: false,
                    isIframe: false,
                    roles: ['admin', 'common'],
                    icon: 'iconfont icon-quanxian',
                },
                children: [
                    {
                        path: '/collection_wallet',
                        name: 'collection_wallet',
                        component: () => import('/@/views/channel/collection_wallet.vue'),
                        meta: {
                            title: '收款钱包',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/recharge/index',
                        name: 'recharge',
                        component: () => import('/@/views/recharge/index.vue'),
                        meta: {
                            title: '充值审核',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/withdraw/index',
                        name: 'withdraw',
                        component: () => import('/@/views/withdraw/index.vue'),
                        meta: {
                            title: '提币审核',
                            isLink: '',
                            isHide: false,
                            isKeepAlive: true,
                            isAffix: false,
                            isIframe: false,
                            roles: ['admin', 'common'],
                            icon: 'ele-Pointer',
                        },
                    },
                    {
                        path: '/withdraw/withdrawset',
                        name: 'withdrawset',
                        component: () => import('/@/views/withdraw/withdrawset.vue'),
                        meta: {
                            title: '提币设置',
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



        ],
    },
];

export const notFoundAndNoPower = [
    {
        path: '/:path(.*)*',
        name: 'notFound',
        component: () => import('/@/views/error/404.vue'),
        meta: {
            title: 'message.staticRoutes.notFound',
            isHide: true,
        },
    },
    {
        path: '/401',
        name: 'noPower',
        component: () => import('/@/views/error/401.vue'),
        meta: {
            title: 'message.staticRoutes.noPower',
            isHide: true,
        },
    },
];

export const staticRoutes: Array<RouteRecordRaw> = [
    {
        path: '/login',
        name: 'login',
        component: () => import('/@/views/login/index.vue'),
        meta: {
            title: '登录',
        },
    },
    /**
     * 提示：写在这里的为全屏界面，不建议写在这里
     * 请写在 `dynamicRoutes` 路由数组中
     */
    {
        path: '/visualizingDemo1',
        name: 'visualizingDemo1',
        component: () => import('/@/views/visualizing/demo1.vue'),
        meta: {
            title: 'message.router.visualizingLinkDemo1',
        },
    },
    {
        path: '/visualizingDemo2',
        name: 'visualizingDemo2',
        component: () => import('/@/views/visualizing/demo2.vue'),
        meta: {
            title: 'message.router.visualizingLinkDemo2',
        },
    },
];
