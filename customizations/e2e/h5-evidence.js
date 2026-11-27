/* Final H5 acceptance evidence: login -> home -> market, with API/network capture */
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
  const ev = { started: new Date().toISOString(), consoleErrors: [], failed: [], api: [], steps: {} };
  page.on('console', m => { if (m.type() === 'error' && !/uniCloud|服务空间|Permissions policy/.test(m.text())) ev.consoleErrors.push(m.text().slice(0, 200)); });
  page.on('requestfailed', r => ev.failed.push(r.url().slice(0, 160) + ' :: ' + (r.failure() || {}).errorText));
  page.on('response', async r => {
    const u = r.url();
    if (/\/uc\/|\/market\/|\/tx\//.test(u) && r.request().method() !== 'OPTIONS') {
      let b = ''; try { if ((r.headers()['content-type'] || '').includes('json')) b = (await r.text()).slice(0, 160); } catch (e) {}
      ev.api.push(r.status() + ' ' + r.request().method() + ' ' + u.replace(DOMAIN, '') + ' :: ' + b);
    }
  });
  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  ev.steps.landing = { url: page.url(), title: await page.title() };
  await page.screenshot({ path: path.join(OUT, 'h5-login.png') });

  const inputs = await page.$$('input');
  const vis = [];
  for (const el of inputs) { const ok = await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight)); if (ok) vis.push(el); }
  await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 40 });
  await vis[1].click(); await vis[1].type('123456', { delay: 40 });
  await sleep(600);
  const btns = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Login') { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 30) out.push({ tag: el.tagName, x: r.x + r.width / 2, y: r.y + r.height / 2 }); } });
    return out;
  });
  ev.steps.loginButton = btns;
  if (btns.length) { await page.mouse.click(btns[btns.length - 1].x, btns[btns.length - 1].y); }
  await sleep(9000);
  ev.steps.afterLogin = { url: page.url(), token: await page.evaluate(() => (window.localStorage.getItem('token') || '').slice(0, 80)), text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 500)) };
  await page.screenshot({ path: path.join(OUT, 'h5-home.png') });

  // go to market tab via hash route
  await page.goto(DOMAIN + '/#/pages/market/market', { waitUntil: 'networkidle2', timeout: 60000 }).catch(() => {});
  await sleep(4000);
  ev.steps.market = { url: page.url(), text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400)) };
  await page.screenshot({ path: path.join(OUT, 'h5-market.png') });

  // go to a trading pair page (BTC/USDT)
  await page.goto(DOMAIN + '/#/pages/contract/contract?symbol=BTC', { waitUntil: 'networkidle2', timeout: 60000 }).catch(() => {});
  await sleep(4000);
  ev.steps.trade = { url: page.url(), text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400)) };
  await page.screenshot({ path: path.join(OUT, 'h5-trade.png') });

  await page.goto(DOMAIN + '/#/pages/user/user', { waitUntil: 'networkidle2', timeout: 60000 }).catch(() => {});
  await sleep(3500);
  ev.steps.user = { url: page.url(), text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400)) };
  await page.screenshot({ path: path.join(OUT, 'h5-user.png') });

  ev.api = ev.api.slice(0, 40);
  fs.writeFileSync(path.join(OUT, 'h5-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
