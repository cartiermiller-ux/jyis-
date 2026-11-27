import request from '/@/utils/request';

export function useWithdrawManageApi() {
    return {
        rechargeOption: (data: object) => {
            return request({
                url: "/admin/member/updateOptionWallet?walletId="+data.walletId+"&amount="+data.amount+"&uid="+data.uid                                   ,
                method: 'post',
                data,
            });
        },

        rechargeFinace: (data: object) => {
            return request({
                url: "/admin/member/updateFinaceWallet?walletId="+data.walletId+"&amount="+data.amount+"&uid="+data.uid                                   ,
                method: 'post',
                data,
            });
        },
        rechargeFund: (data: object) => {
            return request({
                url: "/admin/member/updateFundWallet?walletId="+data.walletId+"&amount="+data.amount+"&uid="+data.uid                                   ,
                method: 'post',
                data,
            });
        },
        rechargeSpot: (data: object) => {
            return request({
                url: "/admin/member/updateSpotWallet?walletId="+data.walletId+"&amount="+data.amount+"&uid="+data.uid                                  ,
                method: 'post',
                data,
            });
        },
        rechargeSwap: (data: object) => {
            return request({
                url: "/admin/member/updateSwapWallet?walletId="+data.walletId+"&amount="+data.amount+"&uid="+data.uid                                  ,
                method: 'post',
                data,
            });
        },
        walletLogPage: (data: object) => {
            return request({
                url: '/admin/memberWalletLog/page?status=0&pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&memberId='+data.memberId+'&fromDate='+data.fromDate+'&endDate='+data.endDate
                +'&account='+data.account,
                method: 'post',
                data,
            });
        },
        recharge: (data: object) => {
            return request({
                url: "/admin/member/addUSD?unit=USD&uid="+data.uid+"&amount="+data.amount                                   ,
                method: 'post',
                data,
            });
        },

        page: (data: object) => {
            return request({
                url: '/admin/finance/withdraw-record/page-query?orderNo='+data.orderNo+'&pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&fromDate='+data.fromDate+'&endDate='+data.endDate,
                method: 'post',
                data,
            });
        },
        reportPage: (data: any,pageInfo:any) => {
            return request({
                url: '/admin/finance/withdraw-record/page-query?pageNo='+pageInfo.pageNo+'&pageSize='+pageInfo.pageSize,
                method: 'post',
                data,
            });
        },

        auditSuccess: (data: object) => {
            return request({
                url: '/admin/finance/withdraw-record/auditSuccess?id='+data.id+"&status="+data.status                                   ,
                method: 'post',
                data,
            });
        },
        auditFail: (data: object) => {
            return request({
                url: '/admin/finance/withdraw-record/auditFail?id='+data.id+"&status="+data.status                                   ,
                method: 'post',
                data,
            });
        },
        getManagerList: (data: object) => {
            return request({
                url: '/admin/dWithdraw/getManagerList',
                method: 'post',
                data,
            });
        },
        saveManager: (data: object) => {
            return request({
                url: '/admin/dWithdraw/saveManager',
                method: 'post',
                data,
            });
        },
        updateManager: (data: object) => {
            return request({
                url: '/admin/dWithdraw/updateManager',
                method: 'post',
                data,
            });
        },
        delManager: (data: object) => {
            return request({
                url: '/admin/dWithdraw/delManager',
                method: 'post',
                data,
            });
        },
    };
}
