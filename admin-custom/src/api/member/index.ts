import request from '/@/utils/request';

export function useMemberApi() {
    return {
        fundWalletPage: (data: object) => {
            return request({
                url: '/admin/fundWalletPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction=1&uid='+data.uid+'&coinname='+data.coinname,
                method: 'post',
                data,
            });
        },
        memberWalletPage: (data: object) => {
            return request({
                url: '/admin/member/memberWalletPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction=1&uid='+data.uid,
                method: 'post',
                data,
            });
        },
        swapWalletPage: (data: object) => {
            return request({
                url: '/admin/swap/position/swapWalletPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction=1&uid='+data.uid,
                method: 'post',
                data,
            });
        },

        getMemberDetail: (data: object) => {
            return request({
                url: '/admin/member/detail?id='+data.id,
                method: 'post',
                data,
            });
        },
        getRoleList: (data: object) => {
            return request({
                url: '/admin/manager/getRoleList',
                method: 'post',
                data,
            });
        },
        getManagerList: (data: object) => {
            return request({
                url: '/admin/salesman/getManagerList',
                method: 'post',
                data,
            });
        },
        //后台人工充值
        saveRecharge: (data: object) => {
            return request({
                url: '/admin/dMember/saveRecharge',
                method: 'post',
                data,
            });
        },
        updateManager: (data: object) => {
            return request({
                url: '/admin/manager/updateManager',
                method: 'post',
                data,
            });
        },
        delManager: (data: object) => {
            return request({
                url: '/admin/manager/delManager',
                method: 'post',
                data,
            });
        },
    };
}
