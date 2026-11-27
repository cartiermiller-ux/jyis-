/* ETH 多头 +30%：手机 + PC 宽屏双截图 */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = 'https://mt4.vexus.us.com';
const URL_ETH = '/#/pages/contract?currency_name=ETH&legal_name=USDT&currency_id=35';
const sleep = ms => new Promise(r => setTimeout(r, ms));
async function login(page) {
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
}
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const out = {};
  // 手机视图
  const mob = await browser.newPage();
  await mob.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  await login(mob);
  await mob.goto(DOMAIN + URL_ETH, { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(9000);
  out.mobileText = await mob.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1600));
  await mob.screenshot({ path: path.join(OUT, 'h5-eth-long-profit-fullpage.png'), fullPage: true });
  // PC 宽屏视图（复用 cookie）
  const pc = await browser.newPage();
  await pc.setViewport({ width: 1600, height: 1000 });
  const cookies = await mob.cookies();
  await pc.setCookie(...cookies);
  await pc.goto(DOMAIN + URL_ETH, { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(9000);
  out.pcText = await pc.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 1600));
  await pc.screenshot({ path: path.join(OUT, 'pc-eth-long-profit.png'), fullPage: false });
  fs.writeFileSync(path.join(OUT, 'eth-long-evidence.json'), JSON.stringify(out, null, 2));
  console.log(JSON.stringify(out, null, 2));
  await browser.close();
})();
