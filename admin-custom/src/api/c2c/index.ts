import request from '/@/utils/request';

/**
 * （不建议写成 request.post(xxx)，因为这样 post 时，无法 params 与 data 同时传参）
 *
 * 登录api接口集合
 * @method signIn 用户登录
 * @method signOut 用户退出登录
 */
export function useC2CApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/c2c/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&status='+data.status+'&account='+data.account,
                method: 'GET',
                data,
            });
        },
        audit: (data: object) => {
            return request({
                url: '/admin/c2c/audit?id='+data.id+"&status="+data.status                                   ,
                method: 'post',
                data,
            });
        },
        block: (data: object) => {
            return request({
                url: '/admin/c2c/block?id='+data.id                                  ,
                method: 'post',
                data,
            });
        },

        advertisementPage: (data: object) => {
            return request({
                url: '/admin/c2c/advertisementList?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&direction='+data.direction+'&currencyName='+data.currencyName+'&id='+data.id+'&merchantName='+data.merchantName,
                method: 'POST',
                data,
            });
        },
        //广告关联订单
        orderByAdvPage: (data: object) => {
            return request({
                url: '/admin/c2c/orderByAdvPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&status='+data.status+'&advId='+data.advId,
                method: 'POST',
                data,
            });
        },
        //用户订单
        userOrderPage: (data: object) => {
            return request({
                url: '/admin/c2c/userOrderPage?pageNo='+data.pageNo+'&pageSize='+data.pageSize+'&status='+data.status+'&direction='
                    +data.direction+'&orderNo='+data.orderNo+'&account='+data.account,
                method: 'POST',
                data,
            });
        },

    };
}
