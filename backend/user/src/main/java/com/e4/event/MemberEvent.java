package com.e4.event;


import com.alibaba.fastjson.JSONObject;
import com.e4.entity.Member;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@Slf4j
public class MemberEvent {
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    public void onRegisterSuccess(Member member) throws InterruptedException {
        JSONObject json = new JSONObject();
        json.put("uid", member.getId());
        //发送给wallet项目consumer处理（）
        kafkaTemplate.send("member-register", json.toJSONString());


        //推广活动
//        if (!StringUtils.isEmpty(promotionCode)&&promotionCode.length()>=4) {
//            try {
//                Member parentMember = memberDao.findMemberByPromotionCode(promotionCode);
//                if (parentMember != null) {
//                    member.setInviterId(parentMember.getId());
//                    //如果不需要实名认证，直接发放奖励
//                    if (needRealName == 0) {
//                        promotion(parentMember, member);
//                    }
//                }
//            }catch (Exception e){
//                e.printStackTrace();
//            }
//        }
//
//        try {
//            //增加upper关系
//            memberWeightUpperService.saveMemberWeightUpper(member);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//
//        try {
//            String msg="您有新用户注册:用户名"+member.getEmail();
//            String url = "http://127.0.0.1:6004/market/binance/stomp/push?cmd=recharge&msg="+msg;
//            String result = HttpClientUtil.post2024(url);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
    }
}
