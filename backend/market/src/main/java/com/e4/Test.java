package com.e4;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.e4.utils.AppConfig;
import com.e4.utils.GeneratorUtil;
import com.e4.utils.HttpClientUtil;
import com.e4.utils.MessageResult;
import org.apache.commons.lang3.StringUtils;

import java.net.URLEncoder;

public class Test {
   //1750930457000
    public static void main(String[] args) {
        String apiKey= AppConfig.ALLTICK_TOKEN;
        try {
            String code = "USDJPY";
            String interval = interval = "30min";//30min
            int kline_type=4;//默认是30分钟


            JSONObject jo=new JSONObject();
            String trace= GeneratorUtil.getUUID();
            jo.put("trace",trace);

            JSONObject data=new JSONObject();

            data.put("code",code);
            data.put("kline_type",kline_type);//k线类型，1分钟K，2为5分钟K，3为15分钟K，4为30分钟K，5为小时K，6为2小时K，7为4小时K，8为日K，9为周K，10为月K
            data.put("kline_timestamp_end",0);
            data.put("query_kline_num",100);
            data.put("adjust_type",0);//复权类型,对于股票类的code才有效，例如：0:除权,1:前复权
            jo.put("data",data);

            String queryData= URLEncoder.encode(jo.toJSONString());
            //https://quote.tradeswitcher.com/quote-b-api/kline?token=你的token&query=queryData

            String url = "https://quote.tradeswitcher.com/quote-b-api/kline?token="+apiKey+"&query="+queryData;
            System.out.println("URL==>"+url);
            String result = HttpClientUtil.get(url);
            System.out.println("行情数据==>"+result);

            JSONObject valuesJO=JSONObject.parseObject(result);
            Integer ret=valuesJO.getInteger("ret");
            JSONObject dataJO=valuesJO.getJSONObject("data");
            JSONArray kline_list = dataJO.getJSONArray("kline_list");
            System.out.println("kline_list==>"+kline_list.toJSONString());
//            for (int i = 0; i < kline_list.size(); i++) {
//                JSONObject kline = kline_list.getJSONObject(i);
//                Date datetime = kline.getDate("datetime");
//                Long datetimeLong = datetime.getTime();
//                kline.put("datetime", datetimeLong);
//            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
