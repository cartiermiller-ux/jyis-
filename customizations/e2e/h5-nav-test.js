/* H5 页面切换/刷新 掉线复测：登录后连续切换底部 Tab + 详情页 + 整页刷新，监控 4000 未登录响应 */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox', '--disable-gpu', '--ignore-certificate-errors', '--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  const ev = { started: new Date().toISOString(), steps: [], bad: [], consoleErrors: [] };
  page.on('console', m => { if (m.type() === 'error' && !/uniCloud|服务空间|Permissions policy/.test(m.text())) ev.consoleErrors.push(m.text().slice(0, 160)); });
  page.on('response', async r => {
    const u = r.url();
    if ((u.includes('/uc/') || u.includes('/tx/') || u.includes('/market/')) && !u.includes('/info')) {
      let b = ''; try { b = (await r.text()).slice(0, 160); } catch (e) {}
      if (/"code":\s*(4000|401)/.test(b)) ev.bad.push({ t: new Date().toISOString(), url: u.replace(DOMAIN, ''), body: b });
    }
  });
  const snap = async label => {
    const s = await page.evaluate(() => ({ url: location.href, token: (localStorage.getItem('token') || '').slice(0, 20), txt: document.body.innerText.replace(/\s+/g, ' ').slice(0, 120) })).catch(() => ({}));
    ev.steps.push({ label, ...s });
  };

  await page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  const inputs = await page.$$('input');
  const vis = [];
  for (const el of inputs) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 30 });
    await vis[1].click(); await vis[1].type('123456', { delay: 30 });
    await sleep(700);
    const b = await page.evaluate(() => { const out = []; document.querySelectorAll('*').forEach(el => { const t = (el.innerText || '').trim(); if (t === 'Login') { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 30) out.push({ tag: el.tagName, x: r.x + r.width / 2, y: r.y + r.height / 2 }); } }); return out; });
    ev.loginButtons = b;
    if (b.length) await page.mouse.click(b[b.length - 1].x, b[b.length - 1].y);
    await sleep(9000);
  }
  await snap('logged-in');
  await page.screenshot({ path: path.join(OUT, 'h5-nav-1-home.png') });

  const tabs = ['Markets', 'Exchange', 'Second', 'Financial', 'Home'];
  for (const tab of tabs) {
    const clicked = await page.evaluate(t => {
      const out = [];
      document.querySelectorAll('*').forEach(el => {
        const x = (el.innerText || '').trim();
        if (x === t) { const r = el.getBoundingClientRect(); if (r.width > 10 && r.height > 10 && r.y > 600) out.push({ x: r.x + r.width / 2, y: r.y + r.height / 2 }); }
      });
      return out;
    }, tab);
    if (clicked.length) { await page.mouse.click(clicked[clicked.length - 1].x, clicked[clicked.length - 1].y); await sleep(5000); }
    await snap('tab-' + tab);
    await page.screenshot({ path: path.join(OUT, 'h5-nav-tab-' + tab + '.png') });
  }

  // 打开一个交易对详情页再返回
  await page.goto(DOMAIN + '/#/pages/usdforex?from=index&currency_name=BTC&legal_name=USDT&currency_id=32', { waitUntil: 'networkidle2', timeout: 60000 }).catch(() => {});
  await sleep(6000);
  await snap('detail-usdforex');
  await page.screenshot({ path: path.join(OUT, 'h5-nav-detail.png') });

  // 整页刷新
  await page.reload({ waitUntil: 'networkidle2', timeout: 90000 }).catch(() => {});
  await sleep(7000);
  await snap('after-reload');
  await page.screenshot({ path: path.join(OUT, 'h5-nav-after-reload.png') });
  await sleep(5000);
  await snap('5s-after-reload');

  ev.finalUrl = page.url();
  fs.writeFileSync(path.join(OUT, 'h5-nav-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
