package com.e4;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.e4.entity.Forex;
import com.e4.service.ForexService;
import com.e4.utils.AppConfig;
import com.e4.utils.GeneratorUtil;
import com.e4.vo.ForexVO;
import com.e4.ws.WebSocket2;
import jakarta.annotation.Resource;
import jakarta.websocket.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;
import java.net.URI;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

@Component
@Slf4j
public class ApplicationEvent implements ApplicationListener<ContextRefreshedEvent> {
    @Resource
    ForexService forexService;

    @Resource
    private RedisTemplate redisTemplate;


    @Resource
    private WebSocket2 webSocket2;

    @ClientEndpoint
    public class WebSocketForexKline {
        private Session session;

        @OnOpen
        public void onOpen(Session session) {
            log.info("Connected to server");
            this.session = session;
        }

        @OnMessage
        public void onMessage(String message) {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            log.info("接受到价格推送: " + message);
            try {
                JSONObject json = JSONObject.parseObject(message);
                //System.out.println(json);
                //log.info("外汇实时价格推送-->" + json.toJSONString());
                Integer cmd_id = json.getInteger("cmd_id");

                if (22998 == cmd_id) {//外汇实时价格
                    JSONObject data = json.getJSONObject("data");
                    String price = data.getString("price");
                    String code = data.getString("code");
                    String volume = data.getString("volume");
                    Long tick_time = data.getLong("tick_time");

                    Object obj = valueOperations.get(code);
                    if (obj != null) {
                        ForexVO stock = (ForexVO) obj;

                        stock.setClose(price);
                        if (StringUtils.isNotEmpty(volume)) {
                            stock.setVolume(volume);
                        }
                        //修正最高价
                        try {
                            Double priceDouble = Double.valueOf(price);
                            String high = stock.getHigh();
                            if (StringUtils.isNotBlank(high)) {
                                Double hightDouble = Double.valueOf(high);
                                if (priceDouble > hightDouble) {
                                    hightDouble = priceDouble;
                                }
                                stock.setHigh(hightDouble + "");
                            } else {
                                stock.setHigh(price);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        //修正最低价
                        try {
                            Double priceDouble = Double.valueOf(price);
                            String low = stock.getLow();
                            if (StringUtils.isNotBlank(low)) {
                                Double lowDouble = Double.valueOf(low);
                                if (lowDouble > priceDouble) {
                                    lowDouble = priceDouble;
                                }
                                stock.setLow(lowDouble + "");
                            } else {
                                stock.setLow(price);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        //
                        Instant instant = Instant.ofEpochMilli(tick_time); // 将时间戳转换为Instant对象
                        LocalDateTime datetime1 = LocalDateTime.ofInstant(instant, ZoneId.systemDefault()); // 将Instant对象转换为本地日期和时间
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // 日期格式
                        String newYmd = datetime1.format(formatter); // 将LocalDateTime对象格式化为字符串
                        //
                        String oldYmd = stock.getOpenCloseYmd();
                        String redisOpen = stock.getOpen();
                        if (!newYmd.equals(oldYmd) || StringUtils.isEmpty(redisOpen) || "0".equals(redisOpen)) {
                            stock.setOpenCloseYmd(newYmd);
                            stock.setOpen(price);
                        }

                        //
                        valueOperations.getOperations().delete(code);
                        valueOperations.set(code, stock);
                    } else {//第一次为空
                        ForexVO stock = new ForexVO();
                        stock.setCode(code);
                        stock.setClose(price);

                        stock.setVolume(volume);
                        stock.setLow(price);
                        stock.setHigh(price);

                        Instant instant = Instant.ofEpochMilli(tick_time); // 将时间戳转换为Instant对象
                        LocalDateTime datetime1 = LocalDateTime.ofInstant(instant, ZoneId.systemDefault()); // 将Instant对象转换为本地日期和时间
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // 日期格式
                        String newYmd = datetime1.format(formatter); // 将LocalDateTime对象格式化为字符串

                        stock.setOpenCloseYmd(newYmd);
                        stock.setOpen(price);
                        valueOperations.set(code, stock);

                    }
                }

                JSONObject obj = new JSONObject();
                obj.put("cmd", "finance_kline");//业务类型
                obj.put("msgTxt", json.toJSONString());//消息内容
                //msgWebSocket.s(new TextMessage(obj.toJSONString()));//uniapp打包app推送
                webSocket2.sendAllMessage(obj.toJSONString());

//                MyWebSocketHandler myWebSocketHandler1 = new MyWebSocketHandler();
//                myWebSocketHandler1.sendMessage(new TextMessage(msg));


            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        @OnClose
        public void onClose(Session session, CloseReason closeReason) {
            System.out.println("Disconnected from server");
        }

        @OnError
        public void onError(Throwable throwable) {
            System.err.println("Error: " + throwable.getMessage());
        }

        public void sendMessage(String message) throws Exception {
            this.session.getBasicRemote().sendText(message);
        }
    }

    @ClientEndpoint
    public class WSOrderBookInner {

        private Session session;

        @OnOpen
        public void onOpen(Session session) {
            System.out.println("Connected to server");
            this.session = session;
        }

        @OnMessage
        public void onMessage(String message) {
            log.info("接收到盘口推送: " + message);
            ValueOperations valueOperations = redisTemplate.opsForValue();
            JSONObject jo = JSONObject.parseObject(message);
            Integer cmd_id = jo.getInteger("cmd_id");
            if (cmd_id == 22999) {//外汇盘口
                JSONObject data = jo.getJSONObject("data");
                JSONArray bids = data.getJSONArray("bids");
                JSONArray asks = data.getJSONArray("asks");
                String code = data.getString("code");
                Object obj = valueOperations.get(code);
                if (bids!=null&&bids.size()>0){
                    JSONObject bid= bids.getJSONObject(0);
                    JSONObject ask= asks.getJSONObject(0);

                    Double bidPrice=bid.getDouble("price");
                    Double askPrice=ask.getDouble("price");
                    //log.info("卖价==>"+askPrice+"  买价==>"+bidPrice);

                    if (obj != null&&bidPrice!=null&&askPrice!=null) {
                        ForexVO stock = (ForexVO) obj;
                        stock.setBidPrice(bidPrice);
                        stock.setAskPrice(askPrice);

                        if (askPrice!=null&&askPrice>0){
                            Double spread=(askPrice-bidPrice)*100;
                            //log.info("点差==>"+spread);
                            if(spread>0) {
                                Integer spreadInt = spread.intValue();
                                stock.setSpread(spreadInt);
                            }
                        }
                        //特别注意:  0点定时清空

                        if (stock!=null){
                            Double bidOpenTmp=stock.getBidOpen();
                            if (bidOpenTmp==null||bidOpenTmp==0) {
                                stock.setAskOpen(askPrice);
                                stock.setBidOpen(bidPrice);
                            }
                        }
                        valueOperations.getOperations().delete(code);
                        valueOperations.set(code, stock);
                    }
                }
//                if (asks!=null&&asks.size()>0){
//                    JSONObject ask= asks.getJSONObject(0);
//                    Double askPrice=ask.getDouble("price");
//                    if (obj != null&&askPrice!=null) {
//                        ForexVO stock = (ForexVO) obj;
//                        stock.setAskPrice(askPrice);
//                        //
//                        Double bidPrice=stock.getBidPrice();
//                        if (bidPrice!=null&&bidPrice>0){
//                            Double spread=(askPrice-bidPrice)*100;
//                            if(spread>0) {
//                                Integer spreadInt = spread.intValue();
//                                stock.setSpread(spreadInt);
//                            }
//                        }
//
//
//
//                        //
//
//                        valueOperations.getOperations().delete(code);
//                        valueOperations.set(code, stock);
//                    }
//                }


                JSONObject jsonObject = new JSONObject();
                jsonObject.put("cmd", "depth_forex");//业务类型
                jsonObject.put("coin", code);//消息id
                jsonObject.put("msgTxt", data);//消息内容
                //log.info("外汇盘口推送-->" + jsonObject.toJSONString());
                webSocket2.sendAllMessage(jsonObject.toJSONString());//uniapp打包app推送
            }

        }

        @OnClose
        public void onClose(Session session, CloseReason closeReason) {
            System.out.println("Disconnected from server");
        }

        @OnError
        public void onError(Throwable throwable) {
            System.err.println("Error: " + throwable.getMessage());
        }

        public void sendMessage(String message) throws Exception {
            this.session.getBasicRemote().sendText(message);
        }

    }


    @Override
    public void onApplicationEvent(ContextRefreshedEvent contextRefreshedEvent) {


               try {
                   log.info("====应用初始化完成，开启CoinProcessor====");

                   List<Forex> forexList = forexService.findAll();


                   //外汇盘口
                   if (false) {
                       WebSocketContainer container = ContainerProvider.getWebSocketContainer();
                       //外汇实时价格推送
                       URI uri = new URI("wss://quote.tradeswitcher.com/quote-b-ws-api?token=" + AppConfig.ALLTICK_TOKEN); // Replace with your websocket endpoint URL
                       WSOrderBookInner forexOrderBookClient = new WSOrderBookInner();
                       container.connectToServer(forexOrderBookClient, uri);
                       Timer timer = new Timer();
                       TimerTask task = new TimerTask() {
                           @Override
                           public void run() {
                               try {
                                   JSONObject heartbeat = new JSONObject();
                                   heartbeat.put("cmd_id", 22000);
                                   heartbeat.put("seq_id", GeneratorUtil.getRandomNumber(9000, 9999));
                                   String trace = GeneratorUtil.getUUID();
                                   heartbeat.put("trace", trace);
                                   JSONObject data = new JSONObject();
                                   heartbeat.put("data", data);
                                   String heartbeatStr = heartbeat.toJSONString();
                                   //log.info("发送心跳==>" + heartbeatStr);
                                   forexOrderBookClient.sendMessage(heartbeatStr);
                               } catch (Exception e) {
                                   e.printStackTrace();
                               }
                           }
                       };
                       // 定时任务安排在1000毫秒后执行，然后每2000毫秒执行一次
                       timer.schedule(task, 1000, 10000);
                       //外汇盘口推送
                       //forexOrderBookClient.sendMessage("{\"cmd_id\": 22002, \"seq_id\": 123,\"trace\":\"3baaa938-f92c-4a74-a228-fd49d5e2f8bc-1678419657806\",\"data\":{\"symbol_list\":[{\"code\": \"EURUSD\",\"depth_level\": 5},{\"code\": \"AUDUSD\",\"depth_level\": 5}]}}");

                       JSONObject jo = new JSONObject();

                       //
                       Integer cmd_id = 22002;
                       jo.put("cmd_id", cmd_id);

                       String trace = GeneratorUtil.getUUID();
                       jo.put("trace", trace);

                       Integer seq_id = GeneratorUtil.getRandomNumber(10000, 999999);
                       jo.put("seq_id", seq_id);
                       //
                       JSONObject data = new JSONObject();

                       JSONArray symbol_list = new JSONArray();
                       for (Forex stock : forexList) {
                           String code = stock.getCode();
                           JSONObject symbol = new JSONObject();
                           symbol.put("code", code);
                           //
                           symbol.put("depth_level", 2);
                           symbol_list.add(symbol);
                       }
                       data.put("symbol_list", symbol_list);

                       jo.put("data", data);
                       String wsReqParams = jo.toJSONString();

                       //log.info("wsReqParams-2024-11-01==>" + wsReqParams);
                       forexOrderBookClient.sendMessage(wsReqParams);

                   }


                   //


                   if (false) {
                       WebSocketContainer container = ContainerProvider.getWebSocketContainer();
                       //外汇实时价格推送
                       URI uri = new URI("wss://quote.tradeswitcher.com/quote-b-ws-api?token=" + AppConfig.ALLTICK_TOKEN); // Replace with your websocket endpoint URL
                       WebSocketForexKline client = new WebSocketForexKline();
                       container.connectToServer(client, uri);
                       Timer timer = new Timer();
                       TimerTask task = new TimerTask() {
                           @Override
                           public void run() {
                               try {
                                   JSONObject heartbeat = new JSONObject();
                                   heartbeat.put("cmd_id", 22000);
                                   heartbeat.put("seq_id", GeneratorUtil.getRandomNumber(9000, 9999));
                                   String trace = GeneratorUtil.getUUID();
                                   heartbeat.put("trace", trace);
                                   JSONObject data = new JSONObject();
                                   heartbeat.put("data", data);
                                   String heartbeatStr = heartbeat.toJSONString();
                                   //System.out.println("发送心跳==>" + heartbeatStr);
                                   client.sendMessage(heartbeatStr);
                               } catch (Exception e) {
                                   e.printStackTrace();
                               }
                           }
                       };
                       // 定时任务安排在1000毫秒后执行，然后每2000毫秒执行一次
                       timer.schedule(task, 1000, 10000);
                       //实时价格
                       //client.sendMessage("{\"cmd_id\": 22004, \"seq_id\": 123,\"trace\":\"3baaa938-f92c-4a74-a228-fd49d5e2f8bc-1678419657806\",\"data\":{\"symbol_list\":[{\"code\": \"EURUSD\"},{\"code\": \"AUDUSD\"}]}}");
                       JSONObject jo = new JSONObject();

                       //
                       Integer cmd_id = 22004;
                       jo.put("cmd_id", cmd_id);

                       String trace = GeneratorUtil.getUUID();
                       jo.put("trace", trace);

                       Integer seq_id = GeneratorUtil.getRandomNumber(10000, 999999);
                       jo.put("seq_id", seq_id);
                       //
                       JSONObject data = new JSONObject();

                       JSONArray symbol_list = new JSONArray();
                       for (Forex stock : forexList) {
                           String code = stock.getCode();
                           JSONObject symbol = new JSONObject();
                           symbol.put("code", code);
                           symbol_list.add(symbol);
                       }
                       data.put("symbol_list", symbol_list);

                       jo.put("data", data);
                       String wsReqParams = jo.toJSONString();

                       //log.info("wsReqParams-2024-08-23==>" + wsReqParams);
                       client.sendMessage(wsReqParams);
                   }

                   //


               } catch (Exception e) {
                   e.printStackTrace();
               }





    }
}
