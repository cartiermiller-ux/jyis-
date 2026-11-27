import request from '/@/utils/request';

/**
 * （不建议写成 request.post(xxx)，因为这样 post 时，无法 params 与 data 同时传参）
 *
 * 登录api接口集合
 * @method signIn 用户登录
 * @method signOut 用户退出登录
 */
export function useStockManageApi() {
    return {
        page: (data: object) => {
            let code=data.code;
            if (code==null){
                code="";
            }
            return request({
                url: '/admin/forex/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&code='+data.code,
                method: 'post',
                data,
            });
        },
        saveCoin: (data: object) => {
            return request({
                url: '/admin/system/stock/update',
                method: 'post',
                data,
            });
        },

    };
}
