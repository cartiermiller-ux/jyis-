import request from '/@/utils/request';

export function usePhraseManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/phrase/page',
                method: 'post',
                data,
            });
        },
        savePhrase: (data: object) => {
            return request({
                url: '/admin/phrase/savePhrase',
                method: 'post',
                data,
            });
        },
        updatePhrase: (data: object) => {
            return request({
                url: '/admin/phrase/updatePhrase',
                method: 'post',
                data,
            });
        },
        delPhrase: (data: object) => {
            return request({
                url: '/admin/phrase/delPhrase',
                method: 'post',
                data,
            });
        },
    };
}
