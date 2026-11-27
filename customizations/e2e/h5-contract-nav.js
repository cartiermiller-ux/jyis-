/* 登录后从首页导航到 USDT 永续合约页，抓取路径与截图 */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  const logs = []; page.on('pageerror', e => logs.push('ERR ' + String(e).slice(0,120)));
  page.on('console', m => { if (m.type()==='error') logs.push('CON ' + m.text().slice(0,120)); });
  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  const inputs = await page.$$('input');
  const vis = [];
  for (const el of inputs) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 20 });
    await vis[1].click(); await vis[1].type('123456', { delay: 20 });
    await sleep(500);
    const b = await page.evaluate(() => { const out=[]; document.querySelectorAll('*').forEach(el=>{ const t=(el.innerText||'').trim(); if(t==='Login'){ const r=el.getBoundingClientRect(); if(r.width>80&&r.height>30) out.push({x:r.x+r.width/2,y:r.y+r.height/2}); } }); return out; });
    if (b.length) await page.mouse.click(b[b.length-1].x, b[b.length-1].y);
    await sleep(9000);
  }
  const ev = {};
  ev.homeText = await page.evaluate(() => document.body.innerText.replace(/\s+/g,' ').slice(0, 1200));
  await page.screenshot({ path: path.join(OUT, 'h5-home-after-login.png') });
  // 找入口文本
  const cands = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('*').forEach(el => {
      const t = (el.innerText || '').trim();
      if (!t || t.length > 30) return;
      if (/(USDT-M|合约|Contracts|Futures|永续)/i.test(t)) {
        const r = el.getBoundingClientRect();
        if (r.width > 10 && r.height > 10) out.push({ t, x: r.x + r.width/2, y: r.y + r.height/2 });
      }
    });
    return out.slice(0, 20);
  });
  ev.cands = cands;
  if (cands.length) {
    await page.mouse.click(cands[0].x, cands[0].y);
    await sleep(6000);
    ev.afterClickUrl = page.url();
    ev.afterClickText = await page.evaluate(() => document.body.innerText.replace(/\s+/g,' ').slice(0, 1200));
    await page.screenshot({ path: path.join(OUT, 'h5-after-click-contract.png') });
  }
  ev.logs = logs.slice(0, 10);
  fs.writeFileSync(path.join(OUT, 'h5-contract-nav-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
