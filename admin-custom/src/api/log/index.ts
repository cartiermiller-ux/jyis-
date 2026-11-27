import request from '/@/utils/request';

export function useSystemLogManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/system/op-log/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&param='+data.account+'&ip='+data.ip,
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
        getManagerList: (data: object) => {
            return request({
                url: '/admin/salesman/getManagerList',
                method: 'post',
                data,
            });
        },
        saveManager: (data: object) => {
            return request({
                url: '/admin/manager/saveManager',
                method: 'post',
                data,
            });
        },
        updateManager: (data: object) => {
            return request({
                url: '/admin/manager/updateManager',
                method: 'post',
                data,
            });
        },
        delManager: (data: object) => {
            return request({
                url: '/admin/manager/delManager',
                method: 'post',
                data,
            });
        },
    };
}
