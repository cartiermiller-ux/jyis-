/* 76483 exchange — deployed-site E2E v2: H5 user login + admin dashboard (token cookie) */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');

const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
fs.mkdirSync(OUT, { recursive: true });
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const TOKEN_SCRIPT = path.join(WS, 'deploy76483', 'scripts', 'admin_token.sh');
const DOMAIN = 'https://mt4.vexus.us.com';
const evidence = { started: new Date().toISOString(), admin: {}, h5: {}, errors: [] };

function sshRun(script) {
  return execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922',
    '--timeout', '90', '--script-file', script], { encoding: 'utf8', timeout: 120000 });
}

async function newPage(browser, viewport) {
  const page = await browser.newPage();
  await page.setViewport(viewport);
  const state = { consoleErrors: [], failed: [] };
  page.on('console', m => { if (m.type() === 'error') state.consoleErrors.push(m.text().slice(0, 200)); });
  page.on('requestfailed', r => state.failed.push(r.url().slice(0, 160) + ' :: ' + (r.failure() || {}).errorText));
  page.on('response', r => { if (r.status() >= 400 && !r.url().includes('.php')) state.failed.push('HTTP ' + r.status() + ' ' + r.url().slice(0, 160)); });
  return { page, state };
}

(async () => {
  const browser = await puppeteer.launch({
    executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe',
    headless: 'new',
    args: ['--no-sandbox', '--disable-gpu', '--ignore-certificate-errors', '--lang=zh-CN'],
  });
  try {
    /* ---------------- H5: login -> home ---------------- */
    const h5 = await newPage(browser, { width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
    await h5.page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 }).catch(e => evidence.errors.push('h5 goto: ' + e.message));
    await new Promise(r => setTimeout(r, 4000));
    evidence.h5.beforeLogin = { url: h5.page.url(), title: await h5.page.title() };
    await h5.page.screenshot({ path: path.join(OUT, 'h5-login.png') });

    const h5Inputs = await h5.page.$$('input');
    evidence.h5.inputs = [];
    for (const el of h5Inputs) evidence.h5.inputs.push(await el.evaluate(n => ({ type: n.type, placeholder: n.placeholder || '' })));
    if (h5Inputs.length >= 2) {
      const vis = [];
      for (const el of h5Inputs) { const ok = await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight)); if (ok) vis.push(el); }
      const use = vis.length >= 2 ? vis : h5Inputs;
      await use[0].click(); await use[0].type('user@ymkuzhan.com', { delay: 25 });
      await use[1].click(); await use[1].type('123456', { delay: 25 });
      // click the real Login button (last element whose clickable text is exactly "Login")
      const btns = await h5.page.evaluate(() => {
        const out = [];
        document.querySelectorAll('*').forEach(el => {
          const t = (el.innerText || '').trim();
          if (t === 'Login') { const r = el.getBoundingClientRect(); if (r.width > 80 && r.height > 30) out.push({ tag: el.tagName, x: r.x + r.width / 2, y: r.y + r.height / 2 }); }
        });
        return out;
      });
      evidence.h5.loginButtons = btns;
      if (btns.length) await h5.page.mouse.click(btns[btns.length - 1].x, btns[btns.length - 1].y);
      await new Promise(r => setTimeout(r, 9000));
      evidence.h5.afterLogin = {
        url: h5.page.url(),
        text: await h5.page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 700)),
        token: await h5.page.evaluate(() => (window.localStorage.getItem('token') || '').slice(0, 60)),
      };
      await h5.page.screenshot({ path: path.join(OUT, 'h5-home.png') });
      await h5.page.goto(DOMAIN + '/#/pages/market/market', { waitUntil: 'networkidle2', timeout: 60000 }).catch(() => {});
      await new Promise(r => setTimeout(r, 4000));
      evidence.h5.market = await h5.page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 400)).catch(() => '');
      await h5.page.screenshot({ path: path.join(OUT, 'h5-market.png') });
    }
    evidence.h5.consoleErrors = h5.state.consoleErrors.slice(-8);
    evidence.h5.failed = h5.state.failed.slice(-15);

    /* ---------------- Admin: token cookie -> dashboard ---------------- */
    const admin = await newPage(browser, { width: 1600, height: 1000 });
    await admin.page.goto(DOMAIN + '/admin/', { waitUntil: 'networkidle2', timeout: 90000 }).catch(e => evidence.errors.push('admin goto: ' + e.message));
    await new Promise(r => setTimeout(r, 2000));
    evidence.admin.loginTitle = await admin.page.title();
    await admin.page.screenshot({ path: path.join(OUT, 'admin-login.png') });

    let token = '';
    try {
      const raw = sshRun(TOKEN_SCRIPT);
      const m = /"AdminToken":"([^"]+)"/.exec(raw);
      token = m ? m[1] : '';
      evidence.admin.token = token.slice(0, 12) + '...';
    } catch (e) { evidence.errors.push('admin token: ' + e.message.slice(0, 200)); }

    if (token) {
      await admin.page.setCookie({ name: 'token', value: token, domain: 'mt4.vexus.us.com', path: '/', secure: true, httpOnly: false });
      for (const rt of ['#/home', '#/member/memberPage', '#/finance/rechargeRecord']) {
        await admin.page.goto(DOMAIN + '/admin/' + rt, { waitUntil: 'networkidle2', timeout: 90000 }).catch(() => {});
        await new Promise(r => setTimeout(r, 4500));
        const info = await admin.page.evaluate(() => ({
          text: document.body.innerText.replace(/\s+/g, ' ').slice(0, 300),
          rows: document.querySelectorAll('.el-table__row').length,
          cards: document.querySelectorAll('.el-card').length,
        }));
        evidence.admin['route_' + rt.replace(/[#/]/g, '_')] = info;
        await admin.page.screenshot({ path: path.join(OUT, 'admin' + rt.replace(/[#/]/g, '-') + '.png') });
      }
    }
    evidence.admin.consoleErrors = admin.state.consoleErrors.slice(-8);
    evidence.admin.failed = admin.state.failed.slice(-15);
  } catch (e) {
    evidence.errors.push('fatal: ' + (e && e.message));
  } finally {
    fs.writeFileSync(path.join(OUT, 'e2e-result.json'), JSON.stringify(evidence, null, 2));
    await browser.close();
    console.log(JSON.stringify(evidence, null, 2));
  }
})();
