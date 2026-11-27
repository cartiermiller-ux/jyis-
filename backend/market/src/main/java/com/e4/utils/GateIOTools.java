package com.e4.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import jakarta.servlet.http.HttpServletRequest;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

public class GateIOTools {
    public static void main(String[] args) {
        JSONObject jo=getLatestHq("XAUUSD");
        System.out.println(jo.toJSONString());
    }
    private static String apiKey= AppConfig.ALLTICK_TOKEN;
    public  static JSONObject getLatestHq(String code) {
        try {
            //String code = request.getParameter("symbol");


            JSONObject jo=new JSONObject();
            String trace= GeneratorUtil.getUUID();
            jo.put("trace",trace);

            JSONObject data=new JSONObject();

            data.put("code",code);
            data.put("kline_type",1);//k线类型，1分钟K，2为5分钟K，3为15分钟K，4为30分钟K，5为小时K，6为2小时K，7为4小时K，8为日K，9为周K，10为月K
            data.put("kline_timestamp_end",0);
            data.put("query_kline_num",1);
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

            JSONObject jsonObject = kline_list.getJSONObject(0);

            return jsonObject;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }




    public static boolean isMonday(long l){
        LocalDate localDate = LocalDate.ofEpochDay(l);
        return false;
    }


    public static boolean is5minKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("0")||sd.endsWith("5")){
            return true;
        }
        return false;
    }
    public static boolean is15minKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("00")||sd.endsWith("15")||sd.endsWith("30")||sd.endsWith("45")){
            return true;
        }
        return false;
    }
    public static boolean is30minKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("00")||sd.endsWith("30")){
            return true;
        }
        return false;
    }
    public static boolean is1hKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("00")){
            return true;
        }
        return false;
    }
}
