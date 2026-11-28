/* 验证 K线实时刷新：外汇/合约 K线页面在拉盘场景中的请求间隔与价格变化 */
const puppeteer = require('puppeteer-core');
const fs = require('fs');
const path = require('path');
const OUT = 'C:\\Users\\Admin\\Desktop\\新任务\\deploy76483\\shots';
const DOMAIN = '38.14.197.87';
const sleep = ms => new Promise(r => setTimeout(r, ms));

async function login(page) {
  await page.goto('https://' + DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(4000);
  const ins = await page.$$('input');
  const vis = [];
  for (const el of ins) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) vis.push(el); }
  if (vis.length >= 2) {
    await vis[0].click(); await vis[0].type('user@ymkuzhan.com', { delay: 15 });
    await vis[1].click(); await vis[1].type('123456', { delay: 15 });
    await sleep(400);
    const bt = await page.evaluate(() => { const o=[]; document.querySelectorAll('*').forEach(el=>{ const t=(el.innerText||'').trim(); if(t==='Login'){ const r=el.getBoundingClientRect(); if(r.width>80&&r.height>30) o.push({x:r.x+r.width/2,y:r.y+r.height/2}); } }); return o; });
    if (bt.length) await page.mouse.click(bt[bt.length-1].x, bt[bt.length-1].y);
    await sleep(8000);
  }
}

(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });

  const klineReqs = [], wsFrames = [];
  page.on('response', async r => {
    const u = r.url();
    if (/kline/i.test(u)) {
      let body = '';
      try { body = (await r.text()).slice(0, 600); } catch (e) {}
      klineReqs.push({ t: Date.now(), url: u, status: r.status(), body });
    }
  });
  page.on('websocket', ws => {
    ws.on('framereceived', e => {
      const s = e.payload;
      if (typeof s === 'string' && (s.includes('finance_kline') || s.includes('"cmd":"kline"'))) {
        wsFrames.push({ t: Date.now(), data: s.slice(0, 500) });
      }
    });
  });

  await login(page);
  const result = {};

  // ---- Forex KLine page ----
  const fUrl = 'https://' + DOMAIN + '/#/pages/stock/foreign_exchange_kline?currency_name=AUDUSD&legal_name=USD';
  klineReqs.length = 0; wsFrames.length = 0;
  await page.goto(fUrl, { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(6000);
  await page.screenshot({ path: path.join(OUT, 'kline-forex-t0.png') });
  await sleep(8000);
  await page.screenshot({ path: path.join(OUT, 'kline-forex-t8.png') });
  await sleep(8000);
  await page.screenshot({ path: path.join(OUT, 'kline-forex-t16.png') });
  result.forex = {
    url: fUrl,
    text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 800)),
    reqCount: klineReqs.length,
    reqTimes: klineReqs.map(x => new Date(x.t).toISOString().slice(11, 23)),
    reqBodies: klineReqs.slice(0, 3).concat(klineReqs.slice(-2)).map(x => ({ url: x.url.slice(0, 160), status: x.status, body: x.body.slice(0, 200) })),
    wsCount: wsFrames.length,
    wsSample: wsFrames.slice(0, 2).concat(wsFrames.slice(-2)).map(x => x.data.slice(0, 260)),
  };

  // ---- Contract KLine page ----
  const cUrl = 'https://' + DOMAIN + '/#/pages/transaction/contract_kline?currency_name=ETH&legal_name=USDT&currency_id=35';
  klineReqs.length = 0; wsFrames.length = 0;
  await page.goto(cUrl, { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(6000);
  await page.screenshot({ path: path.join(OUT, 'kline-contract-t0.png') });
  await sleep(8000);
  await page.screenshot({ path: path.join(OUT, 'kline-contract-t8.png') });
  await sleep(8000);
  await page.screenshot({ path: path.join(OUT, 'kline-contract-t16.png') });
  result.contract = {
    url: cUrl,
    text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 800)),
    reqCount: klineReqs.length,
    reqTimes: klineReqs.map(x => new Date(x.t).toISOString().slice(11, 23)),
    reqBodies: klineReqs.slice(0, 3).concat(klineReqs.slice(-2)).map(x => ({ url: x.url.slice(0, 160), status: x.status, body: x.body.slice(0, 200) })),
    wsCount: wsFrames.length,
    wsSample: wsFrames.slice(0, 2).concat(wsFrames.slice(-2)).map(x => x.data.slice(0, 260)),
  };

  fs.writeFileSync(path.join(OUT, 'kline-refresh-evidence.json'), JSON.stringify(result, null, 2));
  console.log(JSON.stringify({ forex: { reqCount: result.forex.reqCount, wsCount: result.forex.wsCount, times: result.forex.reqTimes, text: result.forex.text }, contract: { reqCount: result.contract.reqCount, wsCount: result.contract.wsCount, times: result.contract.reqTimes, text: result.contract.text } }, null, 2));
  await browser.close();
})();
