/* 验证后台新增「订单控制 / 单控 / 全局控制」菜单与页面 */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  const errs = [];
  page.on('pageerror', e => errs.push('pageerror: ' + e.message));
  page.on('console', m => { if (m.type() === 'error') errs.push('console: ' + m.text().slice(0, 200)); });
  const raw = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922', '--timeout', '90', '--script-file', path.join(WS, 'deploy76483', 'scripts', 'admin_token.sh')], { encoding: 'utf8', timeout: 120000 });
  const m = /"AdminToken":"([^"]+)"/.exec(raw);
  const token = m ? m[1] : '';
  await page.setCookie({ name: 'token', value: token, domain: 'mt4.vexus.us.com', path: '/', secure: true });
  const ev = { tokenOk: !!token, pages: {} };

  // 1) 打开 订单控制
  await page.goto(DOMAIN + '/admin/#/option/control_order', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  ev.menuText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1200));
  await page.screenshot({ path: path.join(OUT, 'admin-option-control-order.png') });

  // 2) 单控
  await page.goto(DOMAIN + '/admin/#/option/person_control', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  ev.personText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 700));
  await page.screenshot({ path: path.join(OUT, 'admin-option-person-control.png') });

  // 3) 全局控制
  await page.goto(DOMAIN + '/admin/#/option/global_control', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  ev.globalText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 700));
  await page.screenshot({ path: path.join(OUT, 'admin-option-global-control.png') });

  // 4) 交易管理菜单展开文字
  ev.menuHasOrderControl = /订单控制/.test(ev.menuText);
  ev.menuHasPersonControl = /单控/.test(ev.menuText);
  ev.menuHasGlobalControl = /全局控制/.test(ev.menuText);
  ev.errors = errs.slice(0, 10);
  fs.writeFileSync(path.join(OUT, 'admin-option-control-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
