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
    try {
      const raw = execFileSync(PY, [SSHJ, 'run', '--host', DOMAIN, '--password', 'xiclBNJX3740', '--timeout', '120', '--', 'bash /www/ex76483/scripts/admin_token_robust.sh'], { encoding: 'utf8', timeout: 180000 }).trim();
      if (raw.length > 20) return raw;
    } catch (e) {}
    await sleep(2000);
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
(async () => {
  const tk = await token();
  if (!tk) { console.log(JSON.stringify({ error: 'no admin token' })); process.exit(1); }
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
    await page.screenshot({ path: path.join(OUT, 'admin-forex-control-preview2.png') });
  }

  await page.goto('https://' + DOMAIN + '/admin/#/swap/orderEntrustPage', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(8000);
  pt = await clickControl(page);
  ev.contractClicked = !!pt;
  if (pt) {
    await page.mouse.click(pt.x, pt.y);
    await sleep(2500);
    ev.contractCanvas = await page.evaluate(() => document.querySelectorAll('.el-dialog canvas').length);
    ev.contractDialogText = await page.evaluate(() => { const d = document.querySelector('.el-dialog'); return d ? d.innerText.replace(/\s+/g, ' ').slice(0, 900) : ''; });
    await page.screenshot({ path: path.join(OUT, 'admin-contract-control-preview.png') });
  }
  fs.writeFileSync(path.join(OUT, 'admin-preview-evidence2.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
