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
async function token() {
  for (let i = 0; i < 3; i++) {
    try { const raw = execFileSync(PY, [SSHJ, 'run', '--host', DOMAIN, '--password', 'xiclBNJX3740', '--timeout', '120', '--', 'bash /www/ex76483/scripts/admin_token_robust.sh'], { encoding: 'utf8', timeout: 180000 }).trim(); if (raw.length > 20) return raw; } catch (e) {}
    await sleep(1500);
  }
  return '';
}
async function clickControl(page) {
  return await page.evaluate(() => {
    const rows = Array.from(document.querySelectorAll('.el-table__row'));
    for (const r of rows) {
      const b = Array.from(r.querySelectorAll('button')).find(x => (x.innerText || '').trim() === '单控');
      if (b) { const rect = b.getBoundingClientRect(); return { x: rect.x + rect.width / 2, y: rect.y + rect.height / 2 }; }
    }
    return null;
  });
}
async function capture(page, pathTop, pathBottom) {
  await page.screenshot({ path: pathTop });
  await page.evaluate(() => {
    const dlg = document.querySelector('.el-dialog');
    if (!dlg) return;
    const all = [dlg, ...dlg.querySelectorAll('*')];
    for (const el of all) {
      if (el.scrollHeight > el.clientHeight + 20 && el.clientHeight > 200) {
        el.scrollTop = el.scrollHeight;
      }
    }
  });
  await sleep(800);
  await page.screenshot({ path: pathBottom });
}
(async () => {
  const tk = await token();
  if (!tk) { console.log('NO_TOKEN'); process.exit(1); }
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  await page.setCookie({ name: 'token', value: tk, domain: DOMAIN, path: '/', secure: true });
  const ev = {};
  await page.goto('https://' + DOMAIN + '/admin/#/forex/position_list', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(8000);
  let pt = await clickControl(page);
  ev.forexClicked = !!pt;
  if (pt) {
    await page.mouse.click(pt.x, pt.y);
    await sleep(2500);
    ev.forexCanvas = await page.evaluate(() => document.querySelectorAll('.el-dialog canvas').length);
    await capture(page, path.join(OUT, 'admin-forex-vertical-top.png'), path.join(OUT, 'admin-forex-vertical.png'));
  }
  await page.goto('https://' + DOMAIN + '/admin/#/swap/orderEntrustPage', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(8000);
  pt = await clickControl(page);
  ev.contractClicked = !!pt;
  if (pt) {
    await page.mouse.click(pt.x, pt.y);
    await sleep(2500);
    ev.contractCanvas = await page.evaluate(() => document.querySelectorAll('.el-dialog canvas').length);
    await capture(page, path.join(OUT, 'admin-contract-vertical-top.png'), path.join(OUT, 'admin-contract-vertical.png'));
  }
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
