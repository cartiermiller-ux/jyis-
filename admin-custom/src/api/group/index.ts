import request from '/@/utils/request';

export function useGroupManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/groupInfo/page',
                method: 'post',
                data,
            });
        },
        saveGroupInfo: (data: object) => {
            return request({
                url: '/admin/groupInfo/saveGroupInfo',
                method: 'post',
                data,
            });
        },

        delGroupInfo: (data: object) => {
            return request({
                url: '/admin/groupInfo/delGroupInfo',
                method: 'post',
                data,
            });
        },
    };
}
