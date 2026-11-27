import request from '/@/utils/request';

export function useExchangeCoinApi() {
    return {
        page: (data: object,pageInfo:any) => {
            return request({
                url: '/admin/spot/getCoinPage?pageNo=' + pageInfo.pageNo + '&pageSize=' + pageInfo.pageSize+'&symbol='+data.symbol,
                method: 'post',
                data
            });
        },
        addCoin: (data: any) => {
            return request({
                url: '/admin/exchange/exchange-order/cancel?orderId='+data.orderId,
                method: 'post',
                data
            });
        },

        saveSpotSymbol: (data: any) => {
            return request({
                url: '/admin/spot/saveSpotSymbol?symbol='+data.symbol+'&enable='+data.enable+'&coinSymbol='+data.coinSymbol+'&visible='+data.visible+'&sort='+data.sort
                +'&fee='+data.fee+'&minVolume='+data.minVolume+'&coinScale='+data.coinScale+'&id='+data.id,
                method: 'post',
                data
            });
        },

    }
}
