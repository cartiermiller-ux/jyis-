/* 后台：插针设置 & 外汇单控 的 K线预览截图验证 */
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

async function adminToken() {
  const raw = execFileSync(PY, [SSHJ, 'run', '--host', DOMAIN, '--password', 'xiclBNJX3740', '--timeout', '120', '--', 'bash /www/ex76483/scripts/newserver_admin_login_token.sh'], { encoding: 'utf8', timeout: 180000 });
  return raw.trim();
}

(async () => {
  const token = await adminToken();
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  await page.setCookie({ name: 'token', value: token, domain: DOMAIN, path: '/', secure: true });
  const ev = {};

  // ---------- 插针设置 ----------
  await page.goto('https://' + DOMAIN + '/admin/#/kline_control/index', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  const setInput = async (ph, val) => {
    const el = await page.$(`input[placeholder="${ph}"]`);
    if (el) {
      await el.click({ clickCount: 3 });
      await el.type(String(val), { delay: 20 });
      await page.keyboard.press('Tab');
      return true;
    }
    return false;
  };
  ev.minFilled = await setInput('请输入最低价格', '60000');
  ev.maxFilled = await setInput('请输入最高价格', '62000');
  await sleep(2500);
  ev.klineControlCanvas = await page.evaluate(() => document.querySelectorAll('canvas').length);
  ev.klineControlText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1200));
  await page.screenshot({ path: path.join(OUT, 'admin-kline-preview.png'), fullPage: true });

  // ---------- 外汇单控 ----------
  await page.goto('https://' + DOMAIN + '/admin/#/forex/position_list', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(12000);
  const clicked = await page.evaluate(() => {
    const rows = Array.from(document.querySelectorAll('.el-table__row'));
    for (const r of rows) {
      const b = Array.from(r.querySelectorAll('button')).find(x => (x.innerText || '').trim() === '单控');
      if (b) { const rect = b.getBoundingClientRect(); return { x: rect.x + rect.width / 2, y: rect.y + rect.height / 2 }; }
    }
    return null;
  });
  ev.forexClicked = !!clicked;
  if (clicked) {
    await page.mouse.click(clicked.x, clicked.y);
    await sleep(2500);
    ev.forexCanvas = await page.evaluate(() => document.querySelectorAll('.el-dialog canvas').length);
    ev.forexDialogText = await page.evaluate(() => { const d = document.querySelector('.el-dialog'); return d ? d.innerText.replace(/\s+/g, ' ').slice(0, 1200) : ''; });
    await page.screenshot({ path: path.join(OUT, 'admin-forex-control-preview.png') });
  }
  fs.writeFileSync(path.join(OUT, 'admin-kline-preview-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2).slice(0, 5000));
  await browser.close();
})();
