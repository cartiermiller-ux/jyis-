import request from '/@/utils/request';

/**
 * （不建议写成 request.post(xxx)，因为这样 post 时，无法 params 与 data 同时传参）
 *
 * 登录api接口集合
 * @method signIn 用户登录
 * @method signOut 用户退出登录
 */
export function useLoginApi() {
	return {
		login: (data: object) => {
			return request({
				url: '/admin/doLogin?username='+data.username+'&password='+data.password+"&captcha="+data.captcha+"&googleCode="+data.googleCode,
				method: 'post',
				data,
			});
		},
		signOut: (data: object) => {
			return request({
				url: '/user/signOut',
				method: 'post',
				data,
			});
		},
		getNewSysInfo: (data: object) => {
			return request({
				url: '/newSysInfo/getNewSysInfo',
				method: 'post',
				data,
			});
		},
		updateNewSysInfo: (data: object) => {
			return request({
				url: '/admin/newSysInfo/updateNewSysInfo',
				method: 'post',
				data,
			});
		},





	};
}
