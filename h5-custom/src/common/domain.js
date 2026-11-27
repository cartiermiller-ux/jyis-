// #ifndef APP-PLUS
// Deployment patch (deploy76483): derive the API origin from the page origin so the
// H5 bundle always calls the host it is served from (https://mt4.vexus.us.com).
var host = window.location.host;
var domain = window.location.protocol + '//' + window.location.host;
// #endif
// #ifdef APP-PLUS
var host = 'h5.ymkuzhan.com';
var domain ='http://h5.ymkuzhan.com/'
// #endif

var nocontract=true;
var mnemonicWord="123456";
export {domain,mnemonicWord,host,nocontract}
