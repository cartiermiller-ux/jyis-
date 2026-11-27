import request from '/@/utils/request';

export function useApiConfigManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/appConfig/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&code='+data.code,
                method: 'post',
                data,
            });
        },
        withdrawSetPage: (data: object) => {
            return request({
                url: '/admin/finance/withdraw-record/withdrawSetPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&code='+data.code,
                method: 'post',
                data,
            });
        },
        saveApiConfig: (data: object) => {
            return request({
                url: '/admin/api_config/saveApiConfig',
                method: 'post',
                data,
            });
        },
        updateApiConfig: (data: object) => {
            return request({
                url: '/admin/api_config/updateApiConfig',
                method: 'post',
                data,
            });
        },
        delApiConfig: (data: object) => {
            return request({
                url: '/admin/api_config/delApiConfig',
                method: 'post',
                data,
            });
        },
    };
}
