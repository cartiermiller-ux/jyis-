import request from '/@/utils/request';

export function useExchangeOrderApi() {
    return {
        page: (data: object,pageInfo:any) => {
            return request({
                url: '/admin/spot/getOrderPage?pageNo=' + pageInfo.pageNo + '&pageSize=' + pageInfo.pageSize+'&status='+data.status+'&symbol='+data.symbol+'&account='+data.account,
                method: 'post',
                data
            });
        },
        cancelOrder: (data: any) => {
            return request({
                url: '/admin/spot/cancel?orderId='+data.orderId,
                method: 'post',
                data
            });
        },

    }
}
