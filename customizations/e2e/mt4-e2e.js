/* 76483 exchange — deployed-site E2E (admin login + H5 smoke), screenshots + evidence JSON */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');

const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
fs.mkdirSync(OUT, { recursive: true });
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const CAP_SCRIPT = path.join(WS, 'deploy76483', 'scripts', 'captcha_code.sh');
const DOMAIN = 'https://mt4.vexus.us.com';
const evidence = { started: new Date().toISOString(), admin: {}, h5: {}, errors: [] };

function captchaCode() {
  try {
    const out = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922',
      '--timeout', '60', '--script-file', CAP_SCRIPT], { encoding: 'utf8', timeout: 90000 });
    return (out || '').trim();
  } catch (e) {
    evidence.errors.push('captcha ssh failed: ' + e.message.slice(0, 300));
    return '';
  }
}

async function newPage(browser, viewport) {
  const page = await browser.newPage();
  await page.setViewport(viewport);
  const state = { consoleErrors: [], failed: [] };
  page.on('console', m => { if (m.type() === 'error') state.consoleErrors.push(m.text().slice(0, 220)); });
  page.on('requestfailed', r => state.failed.push(r.url().slice(0, 180) + ' :: ' + (r.failure() || {}).errorText));
  page.on('response', r => { if (r.status() >= 400) state.failed.push('HTTP ' + r.status() + ' ' + r.url().slice(0, 180)); });
  return { page, state };
}

(async () => {
  const browser = await puppeteer.launch({
    executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe',
    headless: 'new',
    args: ['--no-sandbox', '--disable-gpu', '--ignore-certificate-errors', '--lang=zh-CN'],
  });
  try {
    /* ---------------- H5 smoke ---------------- */
    const h5 = await newPage(browser, { width: 390, height: 844, isMobile: true, deviceScaleFactor: 2 });
    await h5.page.goto(DOMAIN + '/', { waitUntil: 'networkidle2', timeout: 90000 }).catch(e => evidence.errors.push('h5 goto: ' + e.message));
    await new Promise(r => setTimeout(r, 5000));
    evidence.h5.url = h5.page.url();
    evidence.h5.title = await h5.page.title();
    evidence.h5.text = (await h5.page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 500)));
    evidence.h5.consoleErrors = h5.state.consoleErrors.slice(0, 10);
    evidence.h5.failed = h5.state.failed.slice(0, 15);
    await h5.page.screenshot({ path: path.join(OUT, 'h5-home.png'), fullPage: false });
    // try common uni-app hash routes
    for (const route of ['#/pages/index/index', '#/pages/user/user']) {
      await h5.page.goto(DOMAIN + '/' + route, { waitUntil: 'domcontentloaded', timeout: 45000 }).catch(() => {});
      await new Promise(r => setTimeout(r, 2500));
      const txt = await h5.page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 200)).catch(() => '');
      evidence.h5['route_' + route.replace(/[#/]/g, '_')] = txt;
    }
    await h5.page.screenshot({ path: path.join(OUT, 'h5-user.png') });

    /* ---------------- Admin login + dashboard ---------------- */
    const admin = await newPage(browser, { width: 1600, height: 1000 });
    const capSeen = { hit: false };
    admin.page.on('response', r => { if (r.url().includes('/admin/captcha')) capSeen.hit = true; });
    await admin.page.goto(DOMAIN + '/admin/', { waitUntil: 'networkidle2', timeout: 90000 }).catch(e => evidence.errors.push('admin goto: ' + e.message));
    await new Promise(r => setTimeout(r, 2500));
    await admin.page.screenshot({ path: path.join(OUT, 'admin-login.png') });
    evidence.admin.loginTitle = await admin.page.title();
    evidence.admin.loginText = await admin.page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 300));

    const inputs = await admin.page.$$('input');
    const meta = [];
    for (const el of inputs) meta.push(await el.evaluate(n => ({ type: n.type, placeholder: n.placeholder || '', cls: n.className || '' })));
    evidence.admin.inputs = meta;
    let userIdx = meta.findIndex(m => m.placeholder.includes('用户名') || m.type === 'text');
    const pwIdx = meta.findIndex(m => m.type === 'password');
    // prefer the real captcha field, NOT the optional "Google验证码" 2FA field
    let capIdx = meta.findIndex(m => m.placeholder === '请输入验证码');
    if (capIdx < 0) capIdx = meta.findIndex(m => m.placeholder.includes('验证码') && !m.placeholder.toLowerCase().includes('google'));
    if (userIdx < 0) userIdx = 0;
    if (capIdx < 0) capIdx = meta.length > 2 ? 2 : -1;
    evidence.admin.idx = { userIdx, pwIdx, capIdx };

    await inputs[userIdx].click(); await inputs[userIdx].type('admin', { delay: 30 });
    if (pwIdx >= 0) { await inputs[pwIdx].click(); await inputs[pwIdx].type('123456', { delay: 30 }); }
    if (capSeen.hit) {
      const code = captchaCode();
      evidence.admin.captcha = code;
      if (capIdx >= 0 && code) { await inputs[capIdx].click(); await inputs[capIdx].type(code, { delay: 30 }); }
    }
    // click login button
    await admin.page.evaluate(() => {
      const els = Array.from(document.querySelectorAll('button, .el-button, span, div'));
      const b = els.find(x => (x.innerText || '').trim() === '登录' || (x.innerText || '').trim() === '登 录');
      if (b) b.click();
    });
    await new Promise(r => setTimeout(r, 6000));
    evidence.admin.afterLoginUrl = admin.page.url();
    evidence.admin.afterLoginText = await admin.page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 600));
    evidence.admin.consoleErrors = admin.state.consoleErrors.slice(0, 10);
    evidence.admin.failed = admin.state.failed.slice(0, 15);
    await admin.page.screenshot({ path: path.join(OUT, 'admin-dashboard.png') });

    if (evidence.admin.afterLoginUrl.includes('#/')) {
      const routes = ['#/home', '#/member/memberPage', '#/finance/rechargeRecord'];
      for (const rt of routes) {
        await admin.page.goto(DOMAIN + '/admin/' + rt, { waitUntil: 'networkidle2', timeout: 60000 }).catch(() => {});
        await new Promise(r => setTimeout(r, 3000));
        const info = await admin.page.evaluate(() => ({
          text: document.body.innerText.replace(/\s+/g, ' ').slice(0, 260),
          rows: document.querySelectorAll('.el-table__row').length,
        }));
        evidence.admin['route_' + rt.replace(/[#/]/g, '_')] = info;
        await admin.page.screenshot({ path: path.join(OUT, 'admin' + rt.replace(/[#/]/g, '-') + '.png') });
      }
    }
  } catch (e) {
    evidence.errors.push('fatal: ' + (e && e.message));
  } finally {
    fs.writeFileSync(path.join(OUT, 'e2e-result.json'), JSON.stringify(evidence, null, 2));
    await browser.close();
    console.log(JSON.stringify(evidence, null, 2));
  }
})();
