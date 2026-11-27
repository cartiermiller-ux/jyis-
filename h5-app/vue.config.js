module.exports = {
	// 配置路径别名
	configureWebpack: {
		devServer: {
			// 调试时允许内网穿透，让外网的人访问到本地调试的H5页面
			disableHostCheck: true,
			proxy: {
				'/api': {
					target: 'http://h5.ymkuzhan.com/',
					changeOrigin: true,
					pathRewrite: {
						'^/api': '' // 替换成空字符，去掉/api前缀
					}
				},
				// '/publication': {
				//   // target:'https://wwew.imxlc.com/:4040/api/',
				//   target: 'https://www.researchgate.net/',
				//   changeOrigin: true,
				// }
			}
		}
	},
	//productionSourceMap: false,
}
