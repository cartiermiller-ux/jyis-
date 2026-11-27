import request from '/@/utils/request';

export function useRechargeManageApi() {
    return {
        page: (data: any) => {
            return request({
                url: '/admin/finance/rechargeRecord/page-query?isReport='+data.isReport+'&pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&account='+data.memberAddress
                    +'&fromDate='+data.fromDate+'&endDate='+data.endDate+'&orderNo='+data.orderNo+'&status='+data.status,
                method: 'post',
                data,
            });
        },
        getRoleList: (data: any) => {
            return request({
                url: '/admin/dRecharge/getRoleList',
                method: 'post',
                data,
            });
        },
        getManagerList: (data: any) => {
            return request({
                url: '/admin/dRecharge/getManagerList',
                method: 'post',
                data,
            });
        },
        saveManager: (data: any) => {
            return request({
                url: '/admin/dRecharge/saveManager',
                method: 'post',
                data,
            });
        },
        updateManager: (data: any) => {
            return request({
                url: '/admin/dRecharge/updateManager',
                method: 'post',
                data,
            });
        },
        audit: (data: any) => {
            return request({
                url: '/admin/finance/rechargeRecord/audit?orderId='+data.id+'&status='+data.status,
                method: 'post'
            });
        },
    };
}
