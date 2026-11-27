import request from '/@/utils/request';

export function useMemberLogApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/memberLoginLog/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&email='+data.account+'&useId='+data.useId,
                method: 'post',
                data,
            });
        },


    };
}
