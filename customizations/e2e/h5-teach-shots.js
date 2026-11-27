/* H5 教学演示截图：登录后首页/行情页（外汇 USDCAD 拉盘进行中） */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--disable-gpu','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  const inputs = await page.$$('input');
  const vis = [];
  for (const el of inputs) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 25 });
    await vis[1].click(); await vis[1].type('123456', { delay: 25 });
    await sleep(600);
    const b = await page.evaluate(() => { const out = []; document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Login') { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 30) out.push({ x: r.x + r.width/2, y: r.y + r.height/2 }); } }); return out; });
    if (b.length) await page.mouse.click(b[b.length - 1].x, b[b.length - 1].y);
    await sleep(9000);
  }
  const ev = {};
  ev.homeText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 700));
  await page.screenshot({ path: path.join(OUT, 'h5-teach-home-forexpump.png') });

  // 切换 Markets 页
  const tab = await page.evaluate(() => { const out = []; document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Markets') { const r = el.getBoundingClientRect(); if (r.width > 10 && r.height > 10 && r.y > 600) out.push({ x: r.x + r.width/2, y: r.y + r.height/2 }); } }); return out; });
  if (tab.length) await page.mouse.click(tab[tab.length - 1].x, tab[tab.length - 1].y);
  await sleep(5000);
  // 点 Forex 分类
  const forexTab = await page.evaluate(() => { const out = []; document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Forex') { const r = el.getBoundingClientRect(); if (r.width > 10 && r.height > 10) out.push({ x: r.x + r.width/2, y: r.y + r.height/2 }); } }); return out; });
  if (forexTab.length) await page.mouse.click(forexTab[0].x, forexTab[0].y);
  await sleep(5000);
  ev.marketText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 900));
  await page.screenshot({ path: path.join(OUT, 'h5-teach-market-forex.png') });
  fs.writeFileSync(path.join(OUT, 'h5-teach-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
