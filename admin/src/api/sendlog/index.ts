import request from '/@/utils/request';

export function useSendLogManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/send_log/page',
                method: 'post',
                data,
            });
        },
        getGroupList: (data: object) => {
            return request({
                url: '/admin/salesman/getGroupList',
                method: 'post',
                data,
            });
        },
        getManagerList: (data: object) => {
            return request({
                url: '/admin/salesman/getManagerList',
                method: 'post',
                data,
            });
        },
        saveSalesman: (data: object) => {
            return request({
                url: '/admin/salesman/saveSalesman',
                method: 'post',
                data,
            });
        },
        updateSalesman: (data: object) => {
            return request({
                url: '/admin/salesman/updateSalesman',
                method: 'post',
                data,
            });
        },
        delSalesman: (data: object) => {
            return request({
                url: '/admin/salesman/delSalesman',
                method: 'post',
                data,
            });
        },
    };
}
