import request from '/@/utils/request';

export function useAppConfigManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/appConfig/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&remark='+data.keyword,
                method: 'post',
                data,
            });
        },

        updateApiConfig: (data: object) => {
            return request({
                url: '/admin/appConfig/updateAppConfig?id='+data.id+"&value="+data.value,
                method: 'post',
                data,
            });
        },

    };
}
