/* 在浏览器里直接连 market websocket2，检查是否收到 ETH 模拟推送 */
const puppeteer = require('puppeteer-core');
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors'] });
  const page = await browser.newPage();
  await page.goto('https://mt4.vexus.us.com/', { waitUntil: 'domcontentloaded', timeout: 60000 });
  const res = await page.evaluate(async () => {
    return await new Promise(resolve => {
      const wid = 'probe' + Date.now();
      const proto = location.protocol === 'https:' ? 'wss:' : 'ws:';
      const ws = new WebSocket(proto + '//' + location.host + '/market/websocket2/' + wid);
      const msgs = [];
      ws.onopen = () => { };
      ws.onmessage = ev => {
        try {
          const j = JSON.parse(ev.data);
          if (j.cmd === 'kline') {
            const coin = (j.coin || '').toLowerCase();
            let price = null;
            try { price = JSON.parse(j.msgTxt).k.c; } catch (e) {}
            msgs.push({ coin, price, change: j.change });
          }
        } catch (e) {}
      };
      setTimeout(() => { try { ws.close(); } catch (e) {} resolve({ total: msgs.length, eth: msgs.filter(m => m.coin === 'eth').slice(-5), btc: msgs.filter(m => m.coin === 'btc').slice(-2) }); }, 7000);
    });
  });
  console.log(JSON.stringify(res, null, 2));
  await browser.close();
})();
