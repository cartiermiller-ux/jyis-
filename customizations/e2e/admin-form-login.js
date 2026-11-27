/* Real-form admin login test: username + password + image captcha, Google code LEFT EMPTY */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const CAP = path.join(WS, 'deploy76483', 'scripts', 'captcha_code.sh');
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--disable-gpu','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  const ev = { started: new Date().toISOString(), consoleErrors: [], failed: [], steps: {} };
  page.on('console', m => { if (m.type() === 'error') ev.consoleErrors.push(m.text().slice(0, 200)); });
  page.on('requestfailed', r => ev.failed.push(r.url().slice(0, 150)));
  page.on('response', r => { if (r.url().includes('doLogin')) ev.loginResponse = { status: r.status(), body: '' }; });
  page.on('response', async r => { if (r.url().includes('doLogin')) { try { ev.loginResponse.body = (await r.text()).slice(0, 300); } catch (e) {} } });

  await page.goto(DOMAIN + '/admin/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(3000);
  const inputs = await page.$$('input');
  ev.inputs = [];
  for (const el of inputs) ev.inputs.push(await el.evaluate(n => ({ type: n.type, placeholder: n.placeholder || '' })));
  // index 0 username, 1 password, 2 Google(optional), 3 image captcha
  await inputs[0].click(); await inputs[0].type('admin', { delay: 30 });
  await inputs[1].click(); await inputs[1].type('123456', { delay: 30 });
  // left Google (idx 2) EMPTY on purpose
  const out = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922', '--timeout', '60', '--script-file', CAP], { encoding: 'utf8', timeout: 90000 });
  const code = (out || '').trim();
  ev.captcha = code;
  await inputs[3].click(); await inputs[3].type(code, { delay: 30 });
  await page.evaluate(() => {
    const btns = Array.from(document.querySelectorAll('button'));
    const b = btns.find(x => (x.innerText || '').trim() === '登 录' || (x.innerText || '').includes('登'));
    if (b) b.click();
  });
  await sleep(8000);
  ev.steps.afterLogin = {
    url: page.url(),
    text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400)),
    hasDashboardMenu: await page.evaluate(() => document.body.innerText.includes('客户管理') && document.body.innerText.includes('系统设置')),
  };
  await page.screenshot({ path: path.join(OUT, 'admin-form-login-result.png') });
  fs.writeFileSync(path.join(OUT, 'admin-form-login.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
