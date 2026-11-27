/* Full H5 registration E2E: noreply@vexus.us.com verification code -> register */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const PEEK = path.join(WS, 'deploy76483', 'scripts', 'reg_code_peek.sh');
const DOMAIN = 'https://mt4.vexus.us.com';
const EMAIL = 'qatest7648@example.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));

function regCode() {
  try {
    const out = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922',
      '--timeout', '60', '--', 'bash /opt/ex76483/scripts/reg_code_peek.sh ' + EMAIL], {
      encoding: 'utf8', timeout: 90000,
      env: Object.assign({}, process.env, { PYTHONIOENCODING: 'utf-8' }),
    });
    const m = /\b(\d{6})\b/.exec(out || '');
    return m ? m[1] : '';
  } catch (e) { return ''; }
}

(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox', '--disable-gpu', '--ignore-certificate-errors', '--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
  const ev = { email: EMAIL, api: [], consoleErrors: [], steps: {} };
  page.on('console', m => { if (m.type() === 'error' && !/uniCloud|服务空间|Permissions policy/.test(m.text())) ev.consoleErrors.push(m.text().slice(0, 180)); });
  page.on('response', async r => {
    const u = r.url();
    if (u.includes('/uc/')) { let b = ''; try { b = (await r.text()).slice(0, 300); } catch (e) {} ev.api.push({ status: r.status(), method: r.request().method(), url: u.replace(DOMAIN, ''), body: b }); }
  });

  await page.goto(DOMAIN + '/#/pages/common/register', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);
  ev.steps.opened = { url: page.url(), text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400)) };
  await page.screenshot({ path: path.join(OUT, 'h5-register-page.png') });

  const visible = [];
  for (const el of await page.$$('input')) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) visible.push(el); }
  ev.visibleInputs = visible.length;

  // 1) email
  await visible[0].click(); await visible[0].type(EMAIL, { delay: 25 });
  // 2) click Send code
  const sendBtns = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('*').forEach(el => {
      const t = (el.innerText || '').trim();
      if (/^(send code|获取验证码)$/i.test(t)) { const r = el.getBoundingClientRect(); if (r.width > 50 && r.height > 20) out.push({ tag: el.tagName, x: r.x + r.width / 2, y: r.y + r.height / 2 }); }
    });
    return out;
  });
  ev.steps.sendCodeButtons = sendBtns;
  if (sendBtns.length) await page.mouse.click(sendBtns[sendBtns.length - 1].x, sendBtns[sendBtns.length - 1].y);
  await sleep(7000);
  ev.code = regCode();

  // 3) code + passwords
  if (ev.code) { await visible[1].click(); await visible[1].type(ev.code, { delay: 25 }); }
  await visible[2].click(); await visible[2].type('Test123456', { delay: 25 });
  await visible[3].click(); await visible[3].type('Test123456', { delay: 25 });
  await page.screenshot({ path: path.join(OUT, 'h5-register-filled.png') });

  // 4) click real register button
  const btns = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('uni-button, button').forEach(el => {
      const t = (el.innerText || '').trim();
      if (/register|注册/i.test(t)) { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 28) out.push({ tag: el.tagName, text: t, x: r.x + r.width / 2, y: r.y + r.height / 2 }); }
    });
    return out;
  });
  ev.steps.registerButtons = btns;
  if (btns.length) await page.mouse.click(btns[btns.length - 1].x, btns[btns.length - 1].y);
  await sleep(9000);

  ev.steps.afterSubmit = {
    url: page.url(),
    text: await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 500)),
    token: await page.evaluate(() => (window.localStorage.getItem('token') || '').slice(0, 60)),
  };
  await page.screenshot({ path: path.join(OUT, 'h5-register-result.png') });
  fs.writeFileSync(path.join(OUT, 'h5-register-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
