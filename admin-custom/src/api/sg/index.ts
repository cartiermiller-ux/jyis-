import request from '/@/utils/request';
//申购
export function useSgManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/currency/project/list',
                method: 'post',
                data,
            });
        },
        orderPage: (data: object) => {
            return request({
                url: '/admin/currency/project/order/list',
                method: 'post',
                data,
            });
        },
    };
}
