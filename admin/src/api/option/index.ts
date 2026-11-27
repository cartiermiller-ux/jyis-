import request from '/@/utils/request';

export function useOptionApi() {
    return {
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
                url: '/admin/microseconds/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&symbol='+data.symbol+'&optionNo='+data.optionNo+'&totalBuyCount='+data.totalBuyCount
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
                url: '/admin/system/secondorder/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&address='+data.address+'&winLose='+data.winLose+"&category="+data.category+"&symbol="+data.symbol,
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
