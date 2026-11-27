import request from '/@/utils/request';

/**
 * （不建议写成 request.post(xxx)，因为这样 post 时，无法 params 与 data 同时传参）
 *
 * 登录api接口集合
 * @method signIn 用户登录
 * @method signOut 用户退出登录
 */
export function useCoinManageApi() {
    return {
        page: (data: object) => {
            let name=data.name;
            if (name==null){
                name="";
            }
            return request({
                url: '/admin/coin/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&name='+data.name+'&id='+data.id,
                method: 'post',
                data,
            });
        },
        saveCoin: (data: object) => {
            return request({
                url: '/admin/coin/update?canRecharge='+data.canRecharge+'&canWithdraw='+data.canWithdraw+'&id='+data.id+'&name='+data.name+'&sort='+data.sort+'&status='+data.isDisplay+'&information='+data.information,
                method: 'post',
                data,
            });
        },

    };
}
