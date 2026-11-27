/* 永续 ETH 拉低场景下：打开合约页，读取持仓盈亏截图 */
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
  const errs = []; page.on('pageerror', e => errs.push(String(e).slice(0,150)));
  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  const inputs = await page.$$('input');
  const vis = [];
  for (const el of inputs) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 20 });
    await vis[1].click(); await vis[1].type('123456', { delay: 20 });
    await sleep(500);
    const b = await page.evaluate(() => { const out = []; document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Login') { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 30) out.push({ x: r.x + r.width/2, y: r.y + r.height/2 }); } }); return out; });
    if (b.length) await page.mouse.click(b[b.length - 1].x, b[b.length - 1].y);
    await sleep(8000);
  }
  const ev = {};
  ev.token = await page.evaluate(() => { try { return uni.getStorageSync('token'); } catch(e) { return localStorage.getItem('token'); } });
  ev.loginOk = !!(ev.token && String(ev.token).length > 10);
  await page.goto(DOMAIN + '/#/pages/usdtcontract?currency_name=ETH&legal_name=USDT&currency_id=35', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(9000);
  ev.pageText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1500));
  ev.errors = errs.slice(0, 5);
  await page.screenshot({ path: path.join(OUT, 'h5-eth-contract-pulldown.png') });
  // 尝试点击“持仓”tab
  const tab = await page.evaluate(() => { const out=[]; document.querySelectorAll('*').forEach(el=>{ const t=(el.innerText||'').trim(); if(t==='持仓'||t==='Positions'){ const r=el.getBoundingClientRect(); if(r.width>5&&r.height>5) out.push({x:r.x+r.width/2,y:r.y+r.height/2,t}); } }); return out; });
  ev.tabs = tab;
  if (tab.length) { await page.mouse.click(tab[0].x, tab[0].y); await sleep(2500); }
  ev.afterTabText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1500));
  await page.screenshot({ path: path.join(OUT, 'h5-eth-contract-positions.png') });
  fs.writeFileSync(path.join(OUT, 'h5-eth-contract-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
