import request from '/@/utils/request';

export function usePhoneManageApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/phone_manage/page',
                method: 'post',
                data,
            });
        },
        getGroupList: (data: object) => {
            return request({
                url: '/admin/phone_manage/getGroupList',
                method: 'post',
                data,
            });
        },
        getManagerList: (data: object) => {
            return request({
                url: '/admin/phone_manage/getManagerList',
                method: 'post',
                data,
            });
        },
        savePhoneManage: (data: object) => {
            return request({
                url: '/admin/phone_manage/savePhoneManage',
                method: 'post',
                data,
            });
        },
        updatePhoneManage: (data: object) => {
            return request({
                url: '/admin/phone_manage/updatePhoneManage',
                method: 'post',
                data,
            });
        },
        transferPhoneManage: (data: object) => {
            return request({
                url: '/admin/phone_manage/transferPhoneManage',
                method: 'post',
                data,
            });
        },
        delPhoneManage: (data: object) => {
            return request({
                url: '/admin/phone_manage/delPhoneManage',
                method: 'post',
                data,
            });
        },
    };
}
