package com.e4.controller;

import com.e4.service.BIBMarketService;
import com.e4.teach.TeachingScenarioService;
import com.e4.utils.BIBTools;
import com.e4.utils.DateUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.BIBKline;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;


//下降K线
@Slf4j
@RestController
public class BIBKlineDownController {
    @Autowired
    private BIBMarketService bibMarketService;

    @Autowired
    private TeachingScenarioService teachingScenarioService;

    //保存下降的K线数据
    @RequestMapping("/binance/kline/saveDownKline")
    public MessageResult saveDownKline(HttpServletRequest request){
        //{"e":"kline","E":1693335585216,"s":"BTCUSDT","k":{"t":1693335540000,"T":1693335599999,"s":"BTCUSDT","i":"1m","f":3201453381,"L":3201453810,"o":"27986.35000000","c":"27972.21000000","h":"27990.00000000","l":"27972.21000000","v":"19.65416000","n":430,"x":false,"q":"550049.55915090","V":"5.16848000","Q":"144646.11115020","B":"0"}}

        String fromDateStr= request.getParameter("fromDate");
        String fromTimeStr =request.getParameter("fromTime");

        String fromTime=fromDateStr+" "+fromTimeStr+":00";
        Date  fromDate= DateUtil.strToDate(fromTime);
        long  fromDateLong=fromDate.getTime();


        String toDateStr= request.getParameter("toDate");
        String toTimeStr =request.getParameter("toTime");

        String toTime=toDateStr+" "+toTimeStr+":00";

        Date toDate=DateUtil.strToDate(toTime);
        long  toDateLong=toDate.getTime();



        String minPrice=request.getParameter("minPrice");
        String maxPrice=request.getParameter("maxPrice");
        String symbol=request.getParameter("symbol");

        Double max=Double.valueOf(maxPrice);
        Double min=Double.valueOf(minPrice);

        // [教学行情模拟] 拉低场景
        try {
            teachingScenarioService.register(symbol, fromDateLong, toDateLong, min, max, false);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Long minute=(Long)((toDateLong-fromDateLong)/60000);


        int j=1;
        for (long i=fromDateLong;i<toDateLong;i+=60000){


            Double rand = (max-min)/minute;


            Double volume = DateUtil.getRandom(5D, 30D);

            BigDecimal close=BigDecimal.valueOf(max-j*rand);

            //close = close.setScale(6, RoundingMode.HALF_UP);
            close=close.setScale(6, RoundingMode.HALF_UP);



            BigDecimal open=BigDecimal.valueOf(max-(j-1)*rand);

            open = open.setScale(6, RoundingMode.HALF_UP);

            BigDecimal high=open;

            high = high.setScale(6, RoundingMode.HALF_UP);

            BIBKline hq1=new BIBKline();
            hq1.setCreateDate(new Date());
            hq1.setTime(i);
            hq1.setClose(close);
            log.info("close=====>"+close);
            hq1.setOpen(open);



            hq1.setLow(close);


            hq1.setVolume(BigDecimal.valueOf(volume));

            hq1.setHigh(high);

            symbol=symbol.toLowerCase();

            hq1.setSymbol(symbol);
            hq1.setControl(1);



            Calendar cal = Calendar.getInstance();
            cal.setTimeInMillis(i);
            Date date = cal.getTime();
            hq1.setTimeStr(DateUtil.dateToMinuteString(date));

            hq1.setPeriod("1m");
            try {
                bibMarketService.saveKLine(hq1);
            }catch (Exception e){
                e.printStackTrace();
            }
            //保存5分钟K线
            if (BIBTools.is5minKline(i)){
                hq1.setPeriod("5m");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            //保存15分钟K线
            if (BIBTools.is15minKline(i)){
                hq1.setPeriod("15m");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            //保存30分钟K线
            if (BIBTools.is30minKline(i)){
                hq1.setPeriod("30m");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }

            //保存1小时K线
            if (BIBTools.is1hKline(i)){
                hq1.setPeriod("1h");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            j=j+1;




        }

        return MessageResult.success();


    }


}
