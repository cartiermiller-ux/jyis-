import request from '/@/utils/request';

export function useNewsManageApi() {
    return {
        announcementPage: (data: object) => {
            return request({
                url: '/admin/system/announcement/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&lang='+data.lang+'&announcementClassification='+data.cId+'&keyword='+data.keyword,
                method: 'post',
                data,
            });
        },
        saveAnnouncement: (data: object) => {
            return request({
                url: '/admin/system/announcement/v2/save',
                method: 'post',
                data,
            });
        },
        delAnnouncement: (data: object) => {
            return request({
                url: '/admin/system/announcement/v2/del?id='+data.id,
                method: 'post',
                data,
            });
        },



        bannerPage: (data: object) => {
            return request({
                url: '/admin/cms/system-advertise/page-query?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },

        saveBanner: (data: object) => {
            return request({
                url: '/admin/cms/system-advertise/create',
                method: 'post',
                data,
            });
        },




    };
}
