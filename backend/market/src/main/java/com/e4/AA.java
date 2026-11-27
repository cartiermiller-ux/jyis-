package com.e4;


import java.time.Instant;
import java.util.Calendar;
import java.util.Date;

public class AA {
    public static void main(String[] args){
        long timestamp=1750943881000L;

        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        long s=cal.get(Calendar.SECOND);
        System.out.println("s==>"+s);

        Date now=new Date();
        System.out.println("s1==>"+now.getTime());
    }
}
