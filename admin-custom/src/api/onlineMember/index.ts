import request from '/@/utils/request';

export function useOnlineMemberApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/dOnlineMember/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&account='+data.account,
                method: 'post',
                data,
            });
        },
        getRoleList: (data: object) => {
            return request({
                url: '/admin/dOnlineMember/getRoleList',
                method: 'post',
                data,
            });
        },
        getManagerList: (data: object) => {
            return request({
                url: '/admin/dOnlineMember/getManagerList',
                method: 'post',
                data,
            });
        },
        saveManager: (data: object) => {
            return request({
                url: '/admin/dOnlineMember/saveManager',
                method: 'post',
                data,
            });
        },
        updateManager: (data: object) => {
            return request({
                url: '/admin/dOnlineMember/updateManager',
                method: 'post',
                data,
            });
        },
        delManager: (data: object) => {
            return request({
                url: '/admin/dOnlineMember/delManager',
                method: 'post',
                data,
            });
        },
    };
}
