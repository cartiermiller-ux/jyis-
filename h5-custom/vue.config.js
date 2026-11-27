const path = require('path')

module.exports = {
  transpileDependencies: ['@dcloudio/uni-ui'],
  configureWebpack: {
    resolve: {
      // HBuilderX projects resolve bare imports against the project root as well
      // (e.g. `import 'common/areas.js'`, `require('static/image/...')`,
      // `import uView from 'uview-ui'`, scss `@import "uview-ui/index.scss"`).
      // The CLI build must reproduce that behaviour.
      modules: [path.resolve(__dirname, 'src'), 'node_modules'],
      alias: {
        'uview-ui': path.resolve(__dirname, 'src/uview-ui')
      }
    }
  }
}
