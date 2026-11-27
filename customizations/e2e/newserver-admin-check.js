/* 新服务器 38.14.197.87 后台菜单/页面验证 */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const DOMAIN = '38.14.197.87';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const raw = execFileSync(PY, [SSHJ, 'run', '--host', DOMAIN, '--password', '__SERVER_ROOT_PASSWORD__', '--timeout', '120', '--', 'bash /www/ex76483/scripts/newserver_admin_login_token.sh'], { encoding: 'utf8', timeout: 180000 });
  const token = raw.trim();
  console.log('token_len=', token.length);
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  const errs = []; page.on('pageerror', e => errs.push(String(e).slice(0,150)));
  await page.setCookie({ name: 'token', value: token, domain: DOMAIN, path: '/', secure: true });
  const ev = {};
  await page.goto('https://' + DOMAIN + '/admin/#/option/control_order', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(6000);
  ev.orderText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 900));
  await page.screenshot({ path: path.join(OUT, 'newserver-admin-order-control.png') });

  await page.goto('https://' + DOMAIN + '/admin/#/option/person_control', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  ev.personText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 700));
  await page.screenshot({ path: path.join(OUT, 'newserver-admin-person-control.png') });

  await page.goto('https://' + DOMAIN + '/admin/#/option/global_control', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  ev.globalText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 700));
  await page.screenshot({ path: path.join(OUT, 'newserver-admin-global-control.png') });

  await page.goto('https://' + DOMAIN + '/admin/#/kline_control/index', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  const clicked = await page.evaluate(() => {
    const s = document.querySelectorAll('.el-select');
    if (s.length) { s[0].click(); return true; }
    return false;
  });
  await sleep(1200);
  ev.klineOptions = await page.evaluate(() => Array.from(document.querySelectorAll('.el-select-dropdown__item')).map(n => (n.innerText || '').trim()).filter(Boolean));
  ev.klineClicked = clicked;
  await page.screenshot({ path: path.join(OUT, 'newserver-admin-kline-options.png') });
  ev.menuHasOrder = /订单控制/.test(ev.orderText);
  ev.menuHasPerson = /单控/.test(ev.orderText);
  ev.menuHasGlobal = /全局控制/.test(ev.orderText);
  ev.errors = errs.slice(0, 8);
  fs.writeFileSync(path.join(OUT, 'newserver-admin-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
