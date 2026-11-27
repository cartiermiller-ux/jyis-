/* 订单控制页面 UI 端到端：新增规则 -> 表格出现 -> 截图 */
const puppeteer = require('puppeteer-core');
const { execFileSync } = require('child_process');
const fs = require('fs');
const path = require('path');
const WS = 'C:\\Users\\Admin\\Desktop\\新任务';
const OUT = path.join(WS, 'deploy76483', 'shots');
const PY = 'C:\\Users\\Admin\\.dsh\\dsh-runtimes\\dsh-primary-runtime\\dependencies\\python\\python.exe';
const SSHJ = path.join(WS, 'tools', 'sshx.py');
const TOKEN_SCRIPT = path.join(WS, 'deploy76483', 'scripts', 'admin_token.sh');
const DOMAIN = 'https://mt4.vexus.us.com';
const sleep = ms => new Promise(r => setTimeout(r, ms));
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox','--ignore-certificate-errors','--lang=zh-CN'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 1600, height: 1000 });
  const errs = [], failed = [];
  page.on('pageerror', e => errs.push('pageerror: ' + e.message.slice(0, 160)));
  page.on('requestfailed', r => failed.push(r.url()));
  page.on('response', r => { if (r.status() >= 400) failed.push(r.status() + ' ' + r.url()); });
  const raw = execFileSync(PY, [SSHJ, 'run', '--host', '103.42.182.238', '--password', 'ujcjVAKM9922', '--timeout', '90', '--script-file', TOKEN_SCRIPT], { encoding: 'utf8', timeout: 120000 });
  const m = /"AdminToken":"([^"]+)"/.exec(raw);
  await page.setCookie({ name: 'token', value: m ? m[1] : '', domain: 'mt4.vexus.us.com', path: '/', secure: true });
  await page.goto(DOMAIN + '/admin/#/option/control_order', { waitUntil: 'networkidle2', timeout: 90000 });
  await sleep(5000);

  const ev = {};
  ev.beforeText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 500));

  // 点击“新增”
  const addBtn = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('button').forEach(b => { const t = (b.innerText || '').replace(/\s+/g, ''); if (t === '新增') { const r = b.getBoundingClientRect(); out.push({ x: r.x + r.width/2, y: r.y + r.height/2 }); } });
    return out;
  });
  ev.addClicked = addBtn.length > 0;
  if (addBtn.length) await page.mouse.click(addBtn[0].x, addBtn[0].y);
  await sleep(1500);

  // 填表单：规则名称 / 最小金额 / 最大金额
  const inputs = await page.$$('input');
  const visInputs = [];
  for (const el of inputs) { if (await el.evaluate(n => !!(n.offsetWidth || n.offsetHeight))) visInputs.push(el); }
  ev.inputCount = visInputs.length;
  if (visInputs.length >= 3) {
    await visInputs[0].click(); await visInputs[0].type('UI测试-包赢规则', { delay: 15 });
    await visInputs[1].click(); await visInputs[1].type('100', { delay: 15 });
    await visInputs[2].click(); await visInputs[2].type('200', { delay: 15 });
  }
  // 选择输赢结果 = 包赢
  const selects = await page.$$('.el-select');
  if (selects.length) {
    await selects[selects.length - 1].click();
    await sleep(800);
    const opts = await page.evaluate(() => {
      const out = [];
      document.querySelectorAll('.el-select-dropdown__item').forEach(n => { const t = (n.innerText || '').trim(); if (t) { const r = n.getBoundingClientRect(); out.push({ t, x: r.x + r.width/2, y: r.y + r.height/2 }); } });
      return out;
    });
    ev.options = opts.map(o => o.t);
    const target = opts.find(o => o.t === '包赢') || opts.find(o => o.t.includes('赢'));
    if (target) await page.mouse.click(target.x, target.y);
  }
  await sleep(600);
  // 点击弹窗“确 定 / 保 存”
  const submit = await page.evaluate(() => {
    const out = [];
    document.querySelectorAll('button').forEach(b => { const t = (b.innerText || '').replace(/\s+/g, ''); if (['确定', '保存', '提交', '确认'].includes(t)) { const r = b.getBoundingClientRect(); if (r.width > 10) out.push({ t, x: r.x + r.width/2, y: r.y + r.height/2 }); } });
    return out;
  });
  ev.submitTexts = submit.map(s => s.t);
  if (submit.length) await page.mouse.click(submit[submit.length - 1].x, submit[submit.length - 1].y);
  await sleep(2500);
  ev.afterText = await page.evaluate(() => document.body.innerText.replace(/\s+/g, ' ').slice(0, 800));
  ev.errors = errs.slice(0, 10);
  ev.failed = [...new Set(failed)].slice(0, 10);
  await page.screenshot({ path: path.join(OUT, 'admin-option-control-order-ui.png') });
  fs.writeFileSync(path.join(OUT, 'admin-option-control-ui-evidence.json'), JSON.stringify(ev, null, 2));
  console.log(JSON.stringify(ev, null, 2));
  await browser.close();
})();
