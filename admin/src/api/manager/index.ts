import request from '/@/utils/request';

export function useManagerManageApi() {
    return {
        systemConfigDetail: (data: object) => {
            return request({
                url: '/admin/systemConfig/detail',
                method: 'GET',
                data,
            });
        },
        updateSystemConfig: (data: object) => {
            return request({
                url: '/admin/systemConfig/update',
                method: 'post',
                data,
            });
        },

        updatecopyTrader: (data: object) => {
            return request({
                url: '/admin/copyTrader/update',
                method: 'post',
                data,
            });
        },


        optionWalletPage: (data: object,pageInfo:object) => {
            return request({
                url: '/admin/optionWalletPage?pageNo='+pageInfo.pageNo+'&pageSize='+pageInfo.pageSize+'&memberId='+data.memberId+'&account='+data.account+'&coinname='+data.coinname,
                method: 'post',
                data,
            });
        },
        financialWalletPage: (data: object,pageInfo:object) => {
            return request({
                url: '/admin/financialWalletPage?pageNo='+pageInfo.pageNo+'&pageSize='+pageInfo.pageSize+'&memberId='+data.memberId+'&account='+data.account+'&coinname='+data.coinname,
                method: 'post',
                data,
            });
        },
        swapWalletPage: (data: object,pageInfo:object) => {
            return request({
                url: '/admin/swap/position/swapWalletPage?pageNo='+pageInfo.pageNo+'&pageSize='+pageInfo.pageSize+'&memberId='+data.memberId+'&account='+data.account+'&coinname='+data.coinname,
                method: 'post',
                data,
            });
        },

        memberAssetsPage: (data: object,pageInfo:object) => {
            return request({
                url: '/admin/member/memberWalletPage?pageNo='+pageInfo.pageNo+'&pageSize='+pageInfo.pageSize+'&memberId='+data.memberId+'&account='+data.account+'&coinname='+data.coinname,
                method: 'post',
                data,
            });
        },

        //账变记录
        walletLogPage: (data: object) => {
            return request({
                url: '/admin/memberWalletLog/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction=1',
                method: 'post',
                data,
            });
        },





        page: (data: object) => {
            return request({
                url: '/admin/member/memberPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&email='+data.email+'&memberType='+data.memberType,
                method: 'post',
                data,
            });
        },
        auditPage: (data: object) => {
            return request({
                url: '/admin/member/member-application/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&account='+data.account+'&cardNo='+data.cardNo,
                method: 'post',
                data,
            });
        },
        MemberRealNameDetail: (data: object) => {
            return request({
                url: '/admin/member/member-application/detail?id='+data.id,
                method: 'post',
                data,
            });
        },

        memberCheckPass: (data: object) => {
            let id=data.id;
            return request({
                url: '/admin/member/member-application/'+id+'/pass',
                method: 'PATCH',
                data,
            });
        },

        memberCheckNotPass: (data: object) => {
            let id=data.id;
            return request({
                url: '/admin/member/member-application/'+id+'/no-pass?rejectReason='+data.rejectReason,
                method: 'PATCH',
                data,
            });
        },

        updateMemberInfo: (data: object) => {
            return request({
                url: '/admin/member/update?uid='+data.id+"&memo="+data.memo+"&controlVal="+data.controlVal,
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
