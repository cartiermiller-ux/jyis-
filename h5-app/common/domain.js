// #ifndef APP-PLUS
var host = 'h5.ymkuzhan.com';
//var host = window.location.host;
var domain ='http://'+host;
if(host.startsWith("localhost")) host='http://h5.ymkuzhan.com/';
// #endif
// #ifdef APP-PLUS
var host = 'h5.ymkuzhan.com';
var domain ='http://h5.ymkuzhan.com/'
// #endif

var nocontract=true;
var mnemonicWord="123456";
export {domain,mnemonicWord,host,nocontract}
