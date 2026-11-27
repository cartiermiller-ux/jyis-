import request from '/@/utils/marketRequest';

export function useKlineControlApi() {
    return {
        getPrice: (data: string) => {
            return request({
                url: '/market/binance/redis/getLatestQuotation?coin='+data,
                method: 'post',
                data,
            });
        },



        saveDownKline: (data: object) => {
            return request({
                url: '/market/binance/kline/saveDownKline?fromDate='+data.fromDate+'&fromTime='+data.fromTime+'&toDate='+data.toDate+'&toTime='+data.toTime
                    +'&minPrice='+data.minPrice+'&maxPrice='+data.maxPrice
                    +'&symbol='+data.symbol,
                method: 'post',
                data,
            });
        },

        saveKline: (data: object) => {
            return request({
                url: '/market/binance/kline/saveKline?fromDate='+data.fromDate+'&fromTime='+data.fromTime+'&toDate='+data.toDate+'&toTime='+data.toTime
                    +'&minPrice='+data.minPrice+'&maxPrice='+data.maxPrice
                    +'&symbol='+data.symbol,
                method: 'post',
                data,
            });
        },

        findKline: (data: object) => {
            return request({
                url: "/market/binance/kline/findKline?symbol="+data.symbol+"&fromTime=1&toTime=2693422180000&period=1m&pageNo="+data.pageNo+"&pageSize="+data.pageSize,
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
