import request from '/@/utils/request';

export function usePlatformWalletApi() {
    return {
        page: (data: object) => {
            return request({
                url: '/admin/platformWallet/page?pageNo='+data.pageNo+'&pageSize='+data.pageSize,
                method: 'post',
                data,
            });
        },
        save: (data: object) => {
            return request({
                url: '/admin/platformWallet/save?minVal='+data.minVal+'&status='+data.status+'&id='+data.id+'&name='+data.name
                    +'&tokenAddress='+data.tokenAddress+'&chainName='+data.chainName+'&remark='+data.remark
                    +'&tokenAddress1='+data.tokenAddress1+'&chainName1='+data.chainName1
                    +'&tokenAddress2='+data.tokenAddress2+'&chainName2='+data.chainName2
                    +'&tokenAddress3='+data.tokenAddress3+'&chainName3='+data.chainName3
                ,
                method: 'post'
            });
        },
    };
}
