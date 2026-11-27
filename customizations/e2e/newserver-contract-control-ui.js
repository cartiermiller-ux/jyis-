/* 后台 合约订单 单控 UI 截图 */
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
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  await page.setCookie({ name: 'token', value: token, domain: DOMAIN, path: '/', secure: true });
  await page.goto('https://' + DOMAIN + '/admin/#/swap/orderEntrustPage', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(7000);
  const ev = { pageText: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1600)) };
  await page.screenshot({ path: path.join(OUT, 'newserver-contract-order-list.png') });
  const clicked = await page.evaluate(() => {
    const rows = Array.from(document.querySelectorAll('.el-table__row'));
    for (const r of rows) {
      const txt = (r.innerText || '').replace(/\s+/g, ' ');
      if (txt.includes('ETH') && txt.includes('2000')) {
        const btns = Array.from(r.querySelectorAll('button'));
        const b = btns.find(x => (x.innerText || '').trim() === '单控');
        if (b) { const rect = b.getBoundingClientRect(); return { x: rect.x + rect.width / 2, y: rect.y + rect.height / 2 }; }
      }
    }
    return null;
  });
  ev.clicked = !!clicked;
  if (clicked) {
    await page.mouse.click(clicked.x, clicked.y);
    await sleep(2000);
    ev.dialogText = await page.evaluate(() => {
      const d = document.querySelector('.el-dialog');
      return d ? d.innerText.replace(/\s+/g, ' ').slice(0, 900) : '';
    });
    await page.screenshot({ path: path.join(OUT, 'newserver-contract-control-dialog.png') });
  }
  fs.writeFileSync(path.join(OUT, 'newserver-contract-control-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
