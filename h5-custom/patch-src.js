/**
 * Deployment patch for the uni-app H5 build (deploy76483).
 * Rewrites the dead hardcoded API host (h5.ymkuzhan.com) so the H5 bundle always
 * talks to the origin it is served from (https://mt4.vexus.us.com).
 *
 * Run with any Node.js (pure fs, no build deps): node patch-src.js
 */
const fs = require('fs')
const path = require('path')

const root = path.join(__dirname, 'src')
const logLines = []
function log(msg) {
  logLines.push(msg)
  console.log(msg)
}

const EXTS = new Set(['.js', '.vue', '.json', '.html', '.scss', '.css'])
function walk(dir, out) {
  for (const entry of fs.readdirSync(dir, { withFileTypes: true })) {
    const p = path.join(dir, entry.name)
    if (entry.isDirectory()) {
      if (entry.name === 'node_modules' || entry.name === 'unpackage') continue
      if (p.includes(path.join('uni_modules', 'uni-id'))) continue
      walk(p, out)
    } else if (EXTS.has(path.extname(entry.name).toLowerCase())) {
      out.push(p)
    }
  }
  return out
}

// ---------- 1. common/domain.js ----------
const domainFile = path.join(root, 'common', 'domain.js')
const domainNew = [
  '// #ifndef APP-PLUS',
  '// Deployment patch (deploy76483): derive the API origin from the page origin so the',
  '// H5 bundle always calls the host it is served from (https://mt4.vexus.us.com).',
  'var host = window.location.host;',
  "var domain = window.location.protocol + '//' + window.location.host;",
  '// #endif',
  '// #ifdef APP-PLUS',
  "var host = 'h5.ymkuzhan.com';",
  "var domain ='http://h5.ymkuzhan.com/'",
  '// #endif',
  '',
  'var nocontract=true;',
  'var mnemonicWord="123456";',
  'export {domain,mnemonicWord,host,nocontract}',
  ''
].join('\n')
fs.writeFileSync(domainFile, domainNew, 'utf8')
log('[patched] common/domain.js  hardcoded host -> window.location.host / protocol+host')

// ---------- 2. common/http.interceptor.js ----------
const interceptorFile = path.join(root, 'common', 'http.interceptor.js')
let it = fs.readFileSync(interceptorFile, 'utf8')
const itOld = `baseUrl: process.env.NODE_ENV === 'development' ? '' : "http://h5.ymkuzhan.com/",`
if (it.includes(itOld)) {
  it = it.replace(itOld, `baseUrl: '',`)
  fs.writeFileSync(interceptorFile, it, 'utf8')
  log("[patched] common/http.interceptor.js  prod baseUrl http://h5.ymkuzhan.com/ -> '' (same origin)")
} else {
  log('[warn] http.interceptor.js baseUrl pattern not found')
}

// ---------- 3. global host rewrite ----------
const files = walk(root, [])
log(`scan: ${files.length} text files under ${root}`)
const wsRe = /(['"])ws:\/\/h5\.ymkuzhan\.com([^'"]*)\1/g
const httpRe = /https?:\/\/h5\.ymkuzhan\.com/g
let changedFiles = 0
let totalOcc = 0
const perFile = {}
for (const file of files) {
  if (file === domainFile || file === interceptorFile) continue
  if (file === path.join(root, 'template.h5.html')) continue
  const before = fs.readFileSync(file, 'utf8')
  let after = before
  let n = 0
  after = after.replace(wsRe, (m, q, p) => {
    n++
    return `window.__dyWs("${p}")`
  })
  after = after.replace(httpRe, () => {
    n++
    return ''
  })
  if (after !== before) {
    fs.writeFileSync(file, after, 'utf8')
    changedFiles++
    totalOcc += n
    perFile[path.relative(root, file)] = n
  }
}
log(`global host rewrite: ${changedFiles} files / ${totalOcc} occurrences`)
log('--- files changed by global host rewrite (occurrences) ---')
Object.keys(perFile)
  .sort()
  .forEach((k) => log(`  ${k}  (${perFile[k]})`))

// ---------- 4. legal text mention ----------
const tos = path.join(root, 'pages', 'termsofservice.vue')
if (fs.existsSync(tos)) {
  let t = fs.readFileSync(tos, 'utf8')
  const b = t
  t = t.replace('(with the domain name )', '(with the domain name https://mt4.vexus.us.com)')
  if (t !== b) {
    fs.writeFileSync(tos, t, 'utf8')
    log('[patched] pages/termsofservice.vue  domain mention -> https://mt4.vexus.us.com')
  }
}

// ---------- 5. leftover check ----------
const leftovers = []
for (const file of walk(root, [])) {
  const txt = fs.readFileSync(file, 'utf8')
  if (txt.includes('ymkuzhan')) {
    const lines = txt.split('\n')
    lines.forEach((line, i) => {
      if (line.includes('ymkuzhan')) leftovers.push(`${path.relative(root, file)}:${i + 1}: ${line.trim()}`)
    })
  }
}
if (leftovers.length) {
  log('[warn] ymkuzhan still present:')
  leftovers.forEach((l) => log('  ' + l))
} else {
  log("[ok] no 'ymkuzhan' left in src text files")
}

// ---------- 6. template.h5.html: runtime ws helper ----------
const tpl = path.join(root, 'template.h5.html')
let tplTxt = fs.readFileSync(tpl, 'utf8')
if (!tplTxt.includes('__dyWs')) {
  const helper = [
    '\t\t<script>',
    '\t\t\t// Deployment patch (deploy76483): same-origin helper used by patched page code.',
    '\t\t\twindow.__dyWs = function (path) {',
    "\t\t\t\treturn (window.location.protocol === 'https:' ? 'wss://' : 'ws://') + window.location.host + path;",
    '\t\t\t};',
    '\t\t</script>',
    ''
  ].join('\n')
  tplTxt = tplTxt.replace(
    '<meta http-equiv="X-UA-Compatible" content="IE=edge">',
    '<meta http-equiv="X-UA-Compatible" content="IE=edge">\n' + helper
  )
  fs.writeFileSync(tpl, tplTxt, 'utf8')
  log('[patched] template.h5.html  added window.__dyWs() helper')
}

fs.writeFileSync(path.join(__dirname, 'patch-log.txt'), logLines.join('\r\n') + '\r\n', 'utf8')
console.log('patch log written to patch-log.txt')
