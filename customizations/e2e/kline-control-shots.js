/* 截取：后台「行情控制→插针设置」页面（含 HC 下拉）+ H5 行情页（看 HC 价格） */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const TOKEN_SCRIPT = path.join(WS, 'deploy76483', 'scripts', 'admin_token.sh');
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox', '--ignore-certificate-errors', '--lang=zh-CN'] });
  const ev = {};

  // -------- admin: 插针设置 --------
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  const raw = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922', '--timeout', '90', '--script-file', TOKEN_SCRIPT], { encoding: 'utf8', timeout: 120000 });
  const m = /"AdminToken":"([^"]+)"/.exec(raw);
  const token = m ? m[1] : '';
  await page.setCookie({ name: 'token', value: token, domain: 'mt4.vexus.us.com', path: '/', secure: true });
  await page.goto(DOMAIN + '/admin/#/kline_control/index', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  await page.screenshot({ path: path.join(OUT, 'admin-kline-control.png') });
  // open platform coin select and capture options
  const selectClicked = await page.evaluate(() => {
    const inputs = Array.from(document.querySelectorAll('.el-select'));
    if (inputs.length) { inputs[0].click(); return true; }
    return false;
  });
  await sleep(1500);
  ev.options = await page.evaluate(() => Array.from(document.querySelectorAll('.el-select-dropdown__item')).map(n => (n.innerText || '').trim()));
  await page.screenshot({ path: path.join(OUT, 'admin-kline-control-options.png') });
  ev.selectClicked = selectClicked;
  ev.pageText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400));

  // -------- H5 行情页 --------
  const h5 = await browser.newPage();
  await h5.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  await h5.goto(DOMAIN + '/#/pages/market/market', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(6000);
  await h5.screenshot({ path: path.join(OUT, 'h5-market-hc.png') });
  ev.h5Text = await h5.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 600));
  ev.h5HasHC = /HC/.test(ev.h5Text);

  fs.writeFileSync(path.join(OUT, 'kline-control-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
