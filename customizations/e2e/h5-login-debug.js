/* H5 login debug */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = 'https://mt4.vexus.us.com';
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--disable-gpu','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  const log = { console: [], requests: [], responses: [] };
  page.on('console', m => log.console.push(m.type() + ': ' + m.text().slice(0, 300)));
  page.on('request', r => { if (r.url().includes('/uc/') || r.url().includes('login')) log.requests.push(r.method() + ' ' + r.url() + ' body=' + (r.postData() || '').slice(0, 300)); });
  page.on('response', async r => { if (r.url().includes('/uc/') || r.url().includes('login')) { let body=''; try { body=(await r.text()).slice(0,400); } catch(e){} log.responses.push(r.status() + ' ' + r.url() + ' :: ' + body); } });
  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await new Promise(r => setTimeout(r, 5000));
  const inputs = await page.$$('input');
  const metas = [];
  for (const el of inputs) metas.push(await el.evaluate(n => ({ type: n.type, placeholder: n.placeholder || '', visible: !!(n.offsetWidth||n.offsetHeight) })));
  log.inputs = metas;
  const vis = [];
  for (const el of inputs) { const v = await el.evaluate(n => !!(n.offsetWidth||n.offsetHeight)); if (v) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click({ clickCount: 1 }); await vis[0].type('user@ymkuzhan.com', { delay: 40 });
    await vis[1].click({ clickCount: 1 }); await vis[1].type('123456', { delay: 40 });
  }
  const btns = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('*').forEach(el => {
      const t = (el.innerText || '').trim();
      if (t && t.length < 40 && /login/i.test(t)) { const r = el.getBoundingClientRect(); if (r.width > 40 && r.height > 20) out.push({ tag: el.tagName, text: t, cls: el.className, x: r.x + r.width/2, y: r.y + r.height/2 }); }
    });
    return out;
  });
  log.buttons = btns;
  if (btns.length) {
    await page.mouse.click(btns[btns.length-1].x, btns[btns.length-1].y);
  }
  await new Promise(r => setTimeout(r, 9000));
  log.afterUrl = page.url();
  log.afterText = await page.evaluate(() => document.body.innerText.replace(/\s+/g,' ').slice(0,500));
  log.storage = await page.evaluate(() => { const o={}; for (let i=0;i<localStorage.length;i++){const k=localStorage.key(i); o[k]=(localStorage.getItem(k)||'').slice(0,80);} return o; });
  await page.screenshot({ path: path.join(OUT, 'h5-login-debug.png') });
  fs.writeFileSync(path.join(OUT, 'h5-login-debug.json'), JSON.stringify(log, null, 2));
  console.log(JSON.stringify(log, null, 2));
  await browser.close();
})();
