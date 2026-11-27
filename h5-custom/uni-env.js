// Preloaded with `node -r ./uni-env.js ...` before vue-cli-service starts.
//
// 1) uni-app 2.x CLI resolves its platform plugins (e.g. @dcloudio/uni-h5) while the
//    @vue/cli-service constructor loads project plugins, i.e. BEFORE vue.config.js /
//    .env files are read. That resolution needs UNI_CLI_CONTEXT, so it must be set
//    here (works around "The path argument must be of type string").
// 2) uni-app's own vue-loader fork (packages/vue-loader) requires
//    '@vue/component-compiler-utils', but its DCloud-patched copy (which emits
//    `recyclableRender`/`components`) is bundled at
//    @dcloudio/vue-cli-plugin-uni/packages/@vue/component-compiler-utils and is not
//    aliased by the plugin itself. Without this alias the H5 build fails with
//    "Export 'recyclableRender' is not defined".
const path = require('path')

process.env.UNI_CLI_CONTEXT = process.env.UNI_CLI_CONTEXT || __dirname
process.env.UNI_INPUT_DIR = process.env.UNI_INPUT_DIR || path.join(__dirname, 'src')

const moduleAlias = require('module-alias')
moduleAlias.addAlias(
  '@vue/component-compiler-utils',
  path.join(__dirname, 'node_modules/@dcloudio/vue-cli-plugin-uni/packages/@vue/component-compiler-utils')
)
