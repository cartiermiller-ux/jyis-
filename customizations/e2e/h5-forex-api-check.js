/* H5 页内验证：浏览器实际拿到的外汇数据 vs 页面显示 */
const puppeteer = require('puppeteer-core');
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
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
  const res = await page.evaluate(async () => {
    const out = {};
    try {
      const r = await fetch('/market/getForexList'); const j = await r.json();
      out.getForexList = (j.data || []).filter(x => x.code === 'USDCAD').map(x => ({ close: x.close, open: x.open }));
    } catch (e) { out.err1 = String(e); }
    try {
      const r2 = await fetch('/market/market/stock/getInitForexListData'); const j2 = await r2.json();
      out.getInit = (j2.data || []).filter(x => x.code === 'USDCAD').map(x => ({ close: x.close }));
    } catch (e) { out.err2 = String(e); }
    out.pageText = document.body.innerText.replace(/\s+/g, ' ').slice(0, 500);
    return out;
  });
  console.log(JSON.stringify(res, null, 2));
  await browser.close();
})();
