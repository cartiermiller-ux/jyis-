package com.e4.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class BIBTools {
    public static boolean is5minKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("0")||sd.equals("5")){
            return true;
        }
        return false;
    }
    public static boolean is15minKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("0")||sd.equals("15")||sd.equals("30")||sd.equals("45")){
            return true;
        }
        return false;
    }
    public static boolean is30minKline(long l){
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
        String sd = sdf.format(new Date(l));      // 时间戳转换成时间
        if (sd.endsWith("0")||sd.equals("30")){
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
