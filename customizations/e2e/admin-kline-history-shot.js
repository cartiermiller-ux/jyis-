/* 后台「历史插针」截图：ETH 拉低记录 */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const TOKEN_SCRIPT = path.join(WS, 'deploy76483', 'scripts', 'admin_token.sh');
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  const raw = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922', '--timeout', '90', '--script-file', TOKEN_SCRIPT], { encoding: 'utf8', timeout: 120000 });
  const m = /"AdminToken":"([^"]+)"/.exec(raw);
  await page.setCookie({ name: 'token', value: m ? m[1] : '', domain: 'mt4.vexus.us.com', path: '/', secure: true });
  await page.goto('https://mt4.vexus.us.com/admin/#/kline_control/klineControlPage', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(6000);
  const ev = { text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1500)) };
  await page.screenshot({ path: path.join(OUT, 'admin-kline-history-eth.png') });
  fs.writeFileSync(path.join(OUT, 'admin-kline-history-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
