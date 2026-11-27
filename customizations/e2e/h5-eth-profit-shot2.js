/* ETH 永续空单 +30% 收益率截图（滚动到持仓区域） */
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
  const ev = {};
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
  await page.goto(DOMAIN + '/#/pages/contract?currency_name=ETH&legal_name=USDT&currency_id=35', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(9000);
  // 滚动到“Estimated Income”所在持仓卡片
  ev.scrolled = await page.evaluate(() => {
    const all = Array.from(document.querySelectorAll('*'));
    const el = all.find(x => (x.innerText || '').includes('Estimated Income') && (x.innerText || '').length < 500);
    if (el) { el.scrollIntoView({ block: 'center' }); return true; }
    window.scrollTo(0, document.body.scrollHeight);
    return false;
  });
  await sleep(1500);
  ev.text = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1600));
  await page.screenshot({ path: path.join(OUT, 'h5-eth-contract-profit-30pct.png') });
  // 再截一张包含持仓细节的（重新滚动到底部附近的上方）
  await page.evaluate(() => window.scrollBy(0, 260));
  await sleep(800);
  await page.screenshot({ path: path.join(OUT, 'h5-eth-contract-profit-30pct-v2.png') });
  fs.writeFileSync(path.join(OUT, 'h5-eth-profit-evidence2.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
