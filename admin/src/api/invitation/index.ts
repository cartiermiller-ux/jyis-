import request from '/@/utils/request';

export function useInvitationApi() {
    return {
        inviteRecord: (data: object) => {
            return request({
                url: '/admin/invite/management/query?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction=1&uid='+data.uid,
                method: 'post',
                data,
            });
        },
        inviteRankList: (data: object) => {
            return request({
                url: '/admin/invite/management/rank',
                method: 'post',
                data,
            });
        },


        contractRewardList: (data: object) => {
        return request({
            url: '/admin/swap/reward/page-query',
            method: 'post',
            data,
        });
    },

    };
}
