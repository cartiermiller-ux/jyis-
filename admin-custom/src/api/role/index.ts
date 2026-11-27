import request from '/@/utils/request';

export function useRoleManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/dRole/all',
                method: 'get',
                data,
            });
        },
        updateRole: (data: object) => {
            return request({
                url: '/admin/dRole/update?permission='+data.permission+"&id="+data.id,
                method: 'post',
                data,
            });
        },
        detail: (data: object) => {
            return request({
                url: '/admin/dRole/detail?id='+data.id,
                method: 'post',
                data,
            });
        },
        updateName: (data: object) => {
            return request({
                url: '/admin/dRole/updateName?roleName='+data.roleName+"&id="+data.id,
                method: 'post',
                data,
            });
        },
    };
}
