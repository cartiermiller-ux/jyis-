/* Headless-Chrome smoke test for the built H5 bundle (deploy76483).
 * Serves are external: start `python -m http.server 8899 --directory dist/h5` first.
 * Run with any modern node (uses puppeteer-core from ../e2e/node_modules):
 *   node browser-smoke.js
 */
const path = require('path')
const puppeteer = require('C:/Users/Admin/Desktop/新任务/e2e/node_modules/puppeteer-core')

const CHROME = 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe'
const BASE = process.env.SMOKE_BASE || 'http://127.0.0.1:8899'

async function main() {
  const browser = await puppeteer.launch({
    executablePath: CHROME,
    headless: 'new',
    args: ['--no-sandbox', '--disable-gpu', '--disable-dev-shm-usage', '--mute-audio']
  })
  const page = await browser.newPage()
  await page.setViewport({ width: 390, height: 844, deviceScaleFactor: 2, isMobile: true, hasTouch: true })

  const pageErrors = []
  const consoleErrors = []
  const failedLocal = []
  page.on('pageerror', (e) => pageErrors.push(String(e && e.message || e).slice(0, 300)))
  page.on('console', (m) => {
    if (m.type() === 'error') consoleErrors.push(m.text().slice(0, 300))
  })
  page.on('requestfailed', (r) => {
    const u = r.url()
    if (!/^https?:/.test(u)) return
    if (/\/(market|uc|coin|4e|follow|toobit)\//.test(u)) return // API calls: expected to fail locally (no backend)
    failedLocal.push(u.slice(0, 140) + ' | ' + ((r.failure() && r.failure().errorText) || ''))
  })

  const resp = await page.goto(BASE + '/', { waitUntil: 'networkidle2', timeout: 60000 })
  await new Promise((r) => setTimeout(r, 5000))
  const info = await page.evaluate(() => {
    const app = document.getElementById('app')
    const text = ((document.body && document.body.innerText) || '').replace(/\s+/g, ' ').trim()
    return {
      title: document.title,
      appChildren: app ? app.children.length : -1,
      appHTMLlen: app ? app.innerHTML.length : -1,
      hasUniApp: !!document.querySelector('uni-app, uni-page, uni-page-body, .uni-page'),
      bodyText: text.slice(0, 500)
    }
  })
  const shot1 = path.join(__dirname, 'local-smoke-home.png')
  await page.screenshot({ path: shot1 })

  let login = null
  try {
    const resp2 = await page.goto(BASE + '/#/pages/common/login', { waitUntil: 'networkidle2', timeout: 60000 })
    await new Promise((r) => setTimeout(r, 3000))
    login = await page.evaluate(() => {
      const app = document.getElementById('app')
      return {
        status: null,
        appChildren: app ? app.children.length : -1,
        bodyText: ((document.body && document.body.innerText) || '').replace(/\s+/g, ' ').slice(0, 400)
      }
    })
    login.hash = await page.evaluate(() => location.hash)
    await page.screenshot({ path: path.join(__dirname, 'local-smoke-login.png') })
  } catch (e) {
    login = { error: String(e.message || e).slice(0, 200) }
  }

  console.log(JSON.stringify({
    homeStatus: resp && resp.status(),
    home: info,
    login,
    pageErrors: pageErrors.slice(0, 20),
    consoleErrors: consoleErrors.slice(0, 20),
    failedLocalResources: failedLocal.slice(0, 15),
    screenshots: [shot1, path.join(__dirname, 'local-smoke-login.png')]
  }, null, 2))

  await browser.close()
}

main().catch((e) => {
  console.error('SMOKE_FAIL: ' + (e && e.stack || e))
  process.exit(2)
})
