package com.e4.consumer;

import com.alibaba.fastjson.JSON;
import com.e4.entity.ContractOrderEntrust;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.List;

@Slf4j
@Component
public class MatchConsumer {
//    @KafkaListener(topics = "swap-order-close-v2",containerFactory = "kafkaListenerContainerFactory")
//    public void onOrderCloseSubmittedV2(List<ConsumerRecord<String, String>> records){
//        for (int i = 0; i < records.size(); i++) {
//            ConsumerRecord<String, String> record = records.get(i);
//            log.info("【平仓订单】接收订单>>topic={},value={},size={}", record.topic(), record.value(), records.size());
//            ContractOrderEntrust order = JSON.parseObject(record.value(), ContractOrderEntrust.class);
//            if (order == null) {
//                System.out.println("平仓订单转化失败");
//                return;
//            }
//            // 加入处理引擎
//            try {
//                System.out.println("平仓加入处理引擎==>0816");
//                contractCoinMatchService.trade(order);
//            } catch (ParseException e) {
//                e.printStackTrace();
//            }
//        }
//    }
}
