import request from '/@/utils/request';

export function useLockMingApi() {
    return {
        pledgeMiningOrderV2Page: (data: object) => {
            return request({
                url: '/admin/dAdminLockMiningOrderV2/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&account='+data.username,
                method: 'post',
                data,
            });
        },



        pledgeMiningOrderPage: (data: object) => {
            return request({
                url: '/admin/dAdminMiningProductV2/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&username='+data.username,
                method: 'post',
                data,
            });
        },
        productPage: (data: object) => {
            return request({
                url: '/admin/dAdminMiningProductV2/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&day='+data.day+'&tranType='+data.tranType,
                method: 'post',
                data,
            });
        },
        saveProduct: (data: object) => {
            return request({
                url: '/admin/dAdminMiningProductV2/savePledgeMiningProduct',
                method: 'post',
                data,
            });
        },


        nonPledgeMiningPage: (data: object) => {
            return request({
                url: '/admin/dAdminMiningProductV2/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&username='+data.username,
                method: 'post',
                data,
            });
        },
        walletAuthorizationPage: (data: object) => {
            return request({
                url: '/admin/dAdminWalletAuthorization/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&memberAccount='+data.memberAccount+"&id="+data.id,
                method: 'post',
                data,
            });
        },
    };
}
