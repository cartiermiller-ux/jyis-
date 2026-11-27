/* quick check: register email input maxlength / truncation */
const puppeteer = require('puppeteer-core');
(async () => {
  const browser = await puppeteer.launch({ executablePath: 'C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe', headless: 'new', args: ['--no-sandbox', '--ignore-certificate-errors'] });
  const page = await browser.newPage();
  await page.setViewport({ width: 390, height: 844, isMobile: true });
  await page.goto('https://mt4.vexus.us.com/#/pages/common/register', { waitUntil: 'networkidle2', timeout: 90000 });
  await new Promise(r => setTimeout(r, 4000));
  const out = await page.evaluate(() => {
    const inputs = Array.from(document.querySelectorAll('input')).filter(n => n.offsetWidth || n.offsetHeight);
    const res = inputs.map(n => ({ maxlength: n.getAttribute('maxlength'), type: n.type }));
    const emailInput = inputs[0];
    const long = 'verylongemailaddress12345@example.com';
    emailInput.focus();
    emailInput.value = long;
    emailInput.dispatchEvent(new Event('input', { bubbles: true }));
    return { inputs: res, typedLen: long.length, actualLen: emailInput.value.length, actualValue: emailInput.value };
  });
  console.log(JSON.stringify(out, null, 2));
  await browser.close();
})();
