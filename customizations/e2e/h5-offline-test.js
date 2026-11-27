/* Long-run H5 session drop diagnostic: login, then watch 3 minutes for logout/kick/ws-close */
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
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--disable-gpu','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  const ev = { started: new Date().toISOString(), timeline: [], bad: [], console: [], ws: [] };
  page.on('console', m => {
    const t = m.text();
    if (/掉线|断线|离线|token|Token|登录|失效|超时|重连|异常/.test(t)) ev.console.push(m.type() + ': ' + t.slice(0, 200));
    if (/error/i.test(m.type()) && !/uniCloud|服务空间|Permissions policy/.test(t)) ev.console.push('ERR: ' + t.slice(0, 160));
  });
  page.on('response', async r => {
    const u = r.url();
    if (u.includes('/uc/') || u.includes('/market/') || u.includes('/tx/')) {
      let body = ''; try { body = (await r.text()).slice(0, 200); } catch (e) {}
      if (/"code":\s*(4000|401|3000)/.test(body)) ev.bad.push({ t: Date.now(), url: u.replace(DOMAIN, ''), status: r.status(), body });
    }
  });
  page.on('requestfailed', r => ev.bad.push({ t: Date.now(), url: r.url().slice(0, 150), err: (r.failure() || {}).errorText }));

  const snap = async label => {
    const s = await page.evaluate(() => ({ url: location.href, token: (localStorage.getItem('token') || '').slice(0, 50), txt: document.body.innerText.replace(/\s+/g, ' ').slice(0, 160) })).catch(() => ({}));
    ev.timeline.push({ t: new Date().toISOString(), label, ...s });
  };

  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  const inputs = await page.$$('input');
  const vis = [];
  for (const el of inputs) { const ok = await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight)); if (ok) vis.push(el); }
  await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 30 });
  await vis[1].click(); await vis[1].type('123456', { delay: 30 });
  await sleep(500);
  const btns = await page.evaluate(() => { const out = []; document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Login') { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 30) out.push({ x: r.x + r.width / 2, y: r.y + r.height / 2 }); } }); return out; });
  if (btns.length) await page.mouse.click(btns[btns.length - 1].x, btns[btns.length - 1].y);
  await sleep(8000);
  await snap('after-login');
  await page.screenshot({ path: path.join(OUT, 'h5-offline-test-start.png') });

  // install WS observers
  await page.evaluate(() => {
    window.__wsLog = [];
    const OE = WebSocket;
    // can't easily wrap existing; observe 'close' via monkey patch from now on
    window.WebSocket = function (url, p) { const s = new OE(url, p); window.__wsLog.push('open:' + url); s.addEventListener('close', e => window.__wsLog.push('close:' + url + ' code=' + e.code)); s.addEventListener('error', () => window.__wsLog.push('error:' + url)); return s; };
    window.WebSocket.prototype = OE.prototype;
  }).catch(() => {});

  for (let i = 1; i <= 18; i++) {
    await sleep(10000);
    await snap('t+' + i * 10 + 's');
    const badCount = ev.bad.length;
    if (i % 3 === 0) await page.screenshot({ path: path.join(OUT, 'h5-offline-test-' + i * 10 + 's.png') });
    if (badCount > 0) { ev.timeline.push({ t: new Date().toISOString(), label: 'BAD-RESPONSES', count: badCount }); }
  }
  ev.wsLog = await page.evaluate(() => window.__wsLog || []).catch(() => []);
  ev.finalUrl = page.url();
  fs.writeFileSync(path.join(OUT, 'h5-offline-test.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
