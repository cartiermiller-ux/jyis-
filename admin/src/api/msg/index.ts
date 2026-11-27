import request from '/@/utils/request';

export function useMsgApi() {
    return {
        msgPage: (data: object) => {
            return request({
                url: '/admin/message/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },

        saveMessage: (data: object) => {
            return request({
                url: '/admin/message/saveMessage',
                method: 'post',
                data,
            });
        },
        delMessage: (data: object) => {
            return request({
                url: '/admin/message/delMessage?id='+data.id,
                method: 'post',
                data,
            });
        },




    };
}
