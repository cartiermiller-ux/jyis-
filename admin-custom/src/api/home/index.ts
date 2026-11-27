import request from '/@/utils/request';

export function useHomeApi() {
    return {
        memberBoard: (data: object) => {
            return request({
                url: 'admin/index/statistics/member-statistics-info',
                method: 'post',
                data,
            });
        },
        otcBoard: (data: object) => {
            return request({
                url: 'admin/index/statistics/otc-statistics-turnover',
                method: 'post',
                data,
            });
        },

        allOtcCoin: () => {
            return request({
                url: 'admin/otc/otc-coin/all-otc-coin-units',
                method: 'post',

            });
        },

    };
}
