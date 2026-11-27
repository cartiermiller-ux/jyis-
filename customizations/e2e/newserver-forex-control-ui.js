/* 新服务器：外汇订单单控 UI 截图 + H5 用户端收益截图 */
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
  const adminToken = raw.trim();
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const ev = {};

  // ---- admin 外汇订单 + 单控弹窗 ----
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  await page.setCookie({ name: 'token', value: adminToken, domain: DOMAIN, path: '/', secure: true });
  await page.goto('https://' + DOMAIN + '/admin/#/forex/position_list', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(6000);
  ev.pageText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1400));
  await page.screenshot({ path: path.join(OUT, 'newserver-forex-position-list.png') });
  // 找到含 AUDUSD 且 0.01 的行里的“单控”按钮
  const clicked = await page.evaluate(() => {
    const rows = Array.from(document.querySelectorAll('.el-table__row'));
    for (const r of rows) {
      const txt = (r.innerText || '').replace(/\s+/g, ' ');
      if (txt.includes('AUDUSD') && txt.includes('0.01')) {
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
    await page.screenshot({ path: path.join(OUT, 'newserver-forex-control-dialog.png') });
  }

  // ---- H5 用户端：登录并打开外汇页面 ----
  const u = await browser.newPage();
  await u.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  await u.goto('https://' + DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  const ins = await u.$$('input');
  const vis = [];
  for (const el of ins) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 20 });
    await vis[1].click(); await vis[1].type('123456', { delay: 20 });
    await sleep(500);
    const bt = await u.evaluate(() => { const o=[]; document.querySelectorAll('*').forEach(el=>{ const t=(el.innerText||'').trim(); if(t==='Login'){ const r=el.getBoundingClientRect(); if(r.width>80&&r.height>30) o.push({x:r.x+r.width/2,y:r.y+r.height/2}); } }); return o; });
    if (bt.length) await u.mouse.click(bt[bt.length-1].x, bt[bt.length-1].y);
    await sleep(9000);
  }
  await u.goto('https://' + DOMAIN + '/#/pages/usdforex?currency_name=AUDUSD&legal_name=USD', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(9000);
  ev.h5Text = await u.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1600));
  await u.screenshot({ path: path.join(OUT, 'newserver-h5-forex-profit.png') });

  fs.writeFileSync(path.join(OUT, 'newserver-forex-control-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
