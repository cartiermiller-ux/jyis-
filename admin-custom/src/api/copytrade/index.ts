import request from '/@/utils/request';

export function useCopyTradeApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/copyTrader/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&status='+data.status+'&traderCategory='+data.traderCategory+'&account='+data.account,
                method: 'GET',
                data,
            });
        },
        audit: (data: object) => {
            return request({
                url: '/admin/copyTrader/audit?id='+data.id+"&status="+data.status                                   ,
                method: 'post',
                data,
            });
        },
        block: (data: object) => {
            return request({
                url: '/admin/copyTrader/block?id='+data.id                                  ,
                method: 'post',
                data,
            });
        },
        //交易员自己的订单
        traderOrderPage: (data: object) => {
            return request({
                url: '/admin/trader/getOrderList?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&status='+data.status+'&traderCategory='+data.traderCategory+'&account='+data.account,
                method: 'GET',
                data,
            });
        },
        //某交易员的跟随订单
        followOrderPage: (data: object) => {
            return request({
                url: '/admin/trader/getFollowOrderList?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&copyId='+data.copyId,
                method: 'GET',
                data,
            });
        },
        //某交易员的跟随用户列表
        getFollowUserList: (data: object) => {
            return request({
                url: '/admin/copytrade/getFollowUserList?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&traderId='+data.traderId,
                method: 'GET',
                data,
            });
        },


    };
}
