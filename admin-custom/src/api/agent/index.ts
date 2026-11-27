import request from '/@/utils/request';

export function useAgentManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/dAdminAgent/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&account='+data.account,
                method: 'post',
                data,
                headers:{"token":"123456"}
            });
        },

        save: (data: object) => {
            return request({
                url: '/admin/dAdminAgent/save',
                method: 'post',
                data,
            });
        },
    };
}
