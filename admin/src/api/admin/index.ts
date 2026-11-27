import request from '/@/utils/request';

export function useAdminApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&username='+data.username,
                method: 'post',
                data,
            });
        },
        getRoleList: (data: object) => {
            return request({
                url: '/admin/manager/getRoleList',
                method: 'post',
                data,
            });
        },

        saveAdmin: (data: object) => {
            return request({
                url: '/admin/dAdminList/saveAdmin',
                method: 'post',
                data,
            });
        },

    };
}
