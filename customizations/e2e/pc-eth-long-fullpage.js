/* PC 宽屏全页截图：ETH 做多 +30% */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = 'https://mt4.vexus.us.com';
const URL_ETH = '/#/pages/contract?currency_name=ETH&legal_name=USDT&currency_id=35';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  const ins = await page.$$('input');
  const vis = [];
  for (const el of ins) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 20 });
    await vis[1].click(); await vis[1].type('123456', { delay: 20 });
    await sleep(500);
    const bt = await page.evaluate(() => { const o=[]; document.querySelectorAll('*').forEach(el=>{ const t=(el.innerText||'').trim(); if(t==='Login'){ const r=el.getBoundingClientRect(); if(r.width>80&&r.height>30) o.push({x:r.x+r.width/2,y:r.y+r.height/2}); } }); return o; });
    if (bt.length) await page.mouse.click(bt[bt.length-1].x, bt[bt.length-1].y);
    await sleep(8500);
  }
  await page.goto(DOMAIN + URL_ETH, { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(9000);
  const ev = { text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1600)) };
  await page.screenshot({ path: path.join(OUT, 'pc-eth-long-profit-fullpage.png'), fullPage: true });
  fs.writeFileSync(path.join(OUT, 'pc-eth-long-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
