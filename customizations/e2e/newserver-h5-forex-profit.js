/* H5 外汇页：单控后收益率截图（AUDUSD 固定模拟价） */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = '38.14.197.87';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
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
  const ev = { text: await u.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1800)) };
  await u.screenshot({ path: path.join(OUT, 'newserver-h5-forex-profit30.png') });
  fs.writeFileSync(path.join(OUT, 'newserver-h5-forex-profit-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
