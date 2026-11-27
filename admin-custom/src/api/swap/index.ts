import request from '/@/utils/request';

export function useSwapApi() {
    return {
        // 永续合约订单单控
        contractControlSave: (data: object) => {
            const d: any = data;
            let url = '/admin/swapOrder/control?orderId=' + d.orderId
                + '&durationMinutes=' + d.durationMinutes
                + '&trend=' + d.trend
                + '&pushMarket=' + d.pushMarket
                + '&remark=' + encodeURIComponent(d.remark || '');
            if (d.targetPrice !== null && d.targetPrice !== undefined && d.targetPrice !== '') {
                url += '&targetPrice=' + d.targetPrice;
            }
            if (d.targetRate !== null && d.targetRate !== undefined && d.targetRate !== '') {
                url += '&targetRate=' + d.targetRate;
            }
            return request({ url, method: 'post', data });
        },
        contractControlInfo: (orderId: any) => {
            return request({ url: '/admin/swapOrder/control-info?orderId=' + orderId, method: 'post' });
        },
        contractControlCancel: (orderId: any) => {
            return request({ url: '/admin/swapOrder/control-cancel?orderId=' + orderId, method: 'post' });
        },

        updateSwapCoin: (data: object) => {
            return request({
                url: '/admin/swap-coin/updateCoin?symbol='+data.symbol
                    +'&name='+data.name
                    +'&coinSymbol='+data.coinSymbol
                    +'&baseSymbol='+data.baseSymbol
                    +"&sort="+data.sort
                    +"&id="+data.id
                    +"&leverage="+data.leverage
                +"&openFee="+data.openFee
                +"&closeFee="+data.closeFee
                +"&enable="+data.enable
                +"&visible="+data.visible
                +"&shareNumber="+data.shareNumber
                ,
                method: 'post',
                data,
            });
        },



        swapOrderPage: (data: object) => {
            return request({
                url: '/admin/swapOrder/getPositionListV2?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction='+data.direction+'&contractCoinId='+data.contractId+"&status="+data.status
                +'&email='+data.email,
                method: 'post',
                data,
            });
        },


        swapCoinPage: (data: object) => {
            return request({
                url: '/admin/swap-coin/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&symbol='+data.symbol+'&optionNo='+data.optionNo+'&totalBuyCount='+data.totalBuyCount
                    +'&totalSellCount='+data.totalSellCount+'&totalPl='+data.totalPl,
                method: 'post',
                data,
            });
        },


        setPresetPrice: (data: object) => {
            return request({
                url: '/admin/option/alter?id='+data.id+'&presetPrice='+data.presetPrice,
                method: 'post',
                data,
            });
        },
        queryContractCoinList: (data: object) => {
            return request({
                url: '/admin/swapOrder/symbol-thumb-v2?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },

        configPage: (data: object) => {
            return request({
                url: '/admin/option-coin/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&seconds='+data.seconds+'&status='+data.status,
                method: 'post',
                data,
            });
        },
        //仓位管理
        memberContractWalletPage: (data: object) => {
            return request({
                url: '/admin/swap/position/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },

        feePage: (data: object) => {
            return request({
                url: '/admin/dOptionFee/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },
        personControlPage: (data: object) => {
            return request({
                url: '/admin/dPersonControl/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&memberAccount='+data.memberAccount+'&memberId='+data.memberId+"&controlType="+data.controlType,
                method: 'post',
                data,
            });
        },
        globalControlPage: (data: object) => {
            return request({
                url: '/admin/dGlobalControl/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&memberAccount='+data.memberAccount+'&memberId='+data.memberId+"&controlType="+data.controlType,
                method: 'post',
                data,
            });
        },
        saveOption: (data: object) => {
            return request({
                url: '/admin/option-coin/add',
                method: 'post',
                data,
            });
        },
        saveOptionConfig: (data: object) => {
            return request({
                url: '/admin/dOptionConfig/saveOptionConfig',
                method: 'post',
                data,
            });
        },
        saveOptionFee: (data: object) => {
            return request({
                url: '/admin/dOptionConfig/saveOptionConfig',
                method: 'post',
                data,
            });
        },
        savePersonControl: (data: object) => {
            return request({
                url: '/admin/dPersonControl/savePersonControl',
                method: 'post',
                data,
            });
        },
        saveGlobalControl: (data: object) => {
            return request({
                url: '/admin/dGlobalControl/saveGlobalControl',
                method: 'post',
                data,
            });
        },







    };
}
