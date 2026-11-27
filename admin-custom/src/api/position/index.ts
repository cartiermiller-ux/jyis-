import request from '/@/utils/request';

export function usePositionApi() {
    return {
        // 外汇订单单控
        forexControlSave: (data: object) => {
            const d: any = data;
            return request({
                url: '/admin/position/control?positionId=' + d.positionId
                    + '&targetRate=' + (d.targetRate == null ? '' : d.targetRate)
                    + (d.targetPrice === null || d.targetPrice === undefined || d.targetPrice === '' ? '' : '&targetPrice=' + d.targetPrice)
                    + (d.points === null || d.points === undefined || d.points === '' ? '' : '&points=' + d.points)
                    + '&pipMode=' + (d.pointMode === 'pip' ? 1 : 0)
                    + '&durationMinutes=' + d.durationMinutes
                    + '&trend=' + d.trend
                    + '&pushMarket=' + d.pushMarket
                    + '&remark=' + encodeURIComponent(d.remark || ''),
                method: 'post',
                data,
            });
        },
        forexControlInfo: (positionId: any) => {
            return request({
                url: '/admin/position/control-info?positionId=' + positionId,
                method: 'post',
            });
        },
        forexControlCancel: (positionId: any) => {
            return request({
                url: '/admin/position/control-cancel?positionId=' + positionId,
                method: 'post',
            });
        },

        saveControlOrder: (data: object) => {
            return request({
                url: '/admin/controlOrder/saveControlOrder',
                method: 'post',
                data,
            });
        },
        orderControlPage: (data: object) => {
            return request({
                url: '/admin/controlOrder/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },
        saveMicroSeconds: (data: object) => {
            return request({
                url: '/admin/microseconds/saveMicroSeconds',
                method: 'post',
                data,
            });
        },


        secondsPage: (data: object) => {
            return request({
                url: '/admin/microseconds/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&symbol='+data.symbol+'&optionNo='+data.optionNo+'&totalBuyCount='+data.totalBuyCount
                    +'&totalSellCount='+data.totalSellCount+'&totalPl='+data.totalPl,
                method: 'post',
                data,
            });
        },

        setPresetPrice: (data: object) => {
            return request({
                url: '/admin/secondorder/alter?id='+data.id+'&presetPrice='+data.presetPrice,
                method: 'post',
                data,
            });
        },
        queryOptionCoinList: (data: object) => {
            return request({
                url: '/admin/option-coin/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },

        productPage: (data: object) => {
            return request({
                url: '/admin/secondorder/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&symbol='+data.symbol+'&optionNo='+data.optionNo+'&totalBuyCount='+data.totalBuyCount
                +'&totalSellCount='+data.totalSellCount+'&totalPl='+data.totalPl,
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
        orderPage: (data: object) => {
            return request({
                url: '/admin/position/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&login='+data.login+'&winLose='+data.winLose+"&category="+data.category,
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
