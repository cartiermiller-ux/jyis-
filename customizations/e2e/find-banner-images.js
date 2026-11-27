/* 找出 H5 首页轮播图的图片 URL 与接口 */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = '38.14.197.87';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  const apis = [], imgs = [];
  page.on('response', async r => {
    const u = r.url();
    if (/(news|banner|advert|upload)/i.test(u)) {
      let body = '';
      try { body = (await r.text()).slice(0, 800); } catch (e) {}
      apis.push({ url: u, status: r.status(), body });
    }
  });
  await page.goto('https://' + DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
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
    await sleep(9000);
  }
  const domImages = await page.evaluate(() => Array.from(document.querySelectorAll('img')).map(i => ({ src: i.src, w: i.naturalWidth, h: i.naturalHeight, cw: i.clientWidth, ch: i.clientHeight, y: i.getBoundingClientRect().y })).filter(x => x.w > 0).slice(0, 40));
  const perfImages = await page.evaluate(() => performance.getEntriesByType('resource').map(e => e.name).filter(n => /(upload|banner|news|\.png|\.jpg|\.jpeg|\.webp)/i.test(n)).slice(0, 80));
  await page.screenshot({ path: path.join(OUT, 'home-banner-before.png'), fullPage: false });
  const ev = { apis, domImages, perfImages };
  fs.writeFileSync(path.join(OUT, 'banner-src-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2).slice(0, 8000));
  await browser.close();
})();
