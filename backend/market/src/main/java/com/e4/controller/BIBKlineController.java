package com.e4.controller;

import com.e4.service.BIBMarketService;
import com.e4.teach.TeachingScenarioService;
import com.e4.utils.GateIOTools;
import com.e4.utils.DateUtil;
import com.e4.utils.MessageResult;
import com.e4.vo.BIBKline;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
public class BIBKlineController {
    @Resource
    private BIBMarketService bibMarketService;

    @Autowired
    private TeachingScenarioService teachingScenarioService;
    //http://127.0.0.1:6004/market/binance/kline/findKline?symbol=XAUUSD&fromTime=1&toTime=1750949977000&period=1m
    //https://java.testmall.xyz/market/binance/kline/findKline?symbol=btc&fromTime=1&toTime=2693422180000&period=1m
    //后台查询管理员添加的自定义行情
    @RequestMapping("/binance/kline/findKline")
    public MessageResult findKlineByTimeRange(@RequestParam("symbol") String symbol, @RequestParam("period") String period){
        List<BIBKline> list=this.bibMarketService.findKlineByTimeRange(symbol,period,1);
        MessageResult messageResult=MessageResult.success();
        messageResult.setData(list);
        return  messageResult;
    }
    //
    @RequestMapping("/binance/kline/saveKline")
    public MessageResult  saveKline(HttpServletRequest request){
        //{"e":"kline","E":1693335585216,"s":"BTCUSDT","k":{"t":1693335540000,"T":1693335599999,"s":"BTCUSDT","i":"1m","f":3201453381,"L":3201453810,"o":"27986.35000000","c":"27972.21000000","h":"27990.00000000","l":"27972.21000000","v":"19.65416000","n":430,"x":false,"q":"550049.55915090","V":"5.16848000","Q":"144646.11115020","B":"0"}}

        String fromDateStr= request.getParameter("fromDate");
        String fromTimeStr =request.getParameter("fromTime");

        String fromTime=fromDateStr+" "+fromTimeStr+":00";
        Date fromDate= DateUtil.strToDate(fromTime);
        long  fromDateLong=fromDate.getTime();


        String toDateStr= request.getParameter("toDate");
        String toTimeStr =request.getParameter("toTime");

        String toTime=toDateStr+" "+toTimeStr+":00";

        Date toDate=DateUtil.strToDate(toTime);
        long  toDateLong=toDate.getTime();

        String minPrice=request.getParameter("minPrice");
        if (StringUtils.isEmpty(minPrice)){
            return MessageResult.error("最低价不能为空");
        }
        String maxPrice=request.getParameter("maxPrice");
        if (StringUtils.isEmpty(maxPrice)){
            return MessageResult.error("最高价不能为空");
        }
        String symbol=request.getParameter("symbol");
        if (StringUtils.isEmpty(symbol)){
            return MessageResult.error("控制币种不能为空");
        }

        Double max=Double.valueOf(maxPrice);
        Double min=Double.valueOf(minPrice);

        // [教学行情模拟] 若 symbol 是外汇代码/平台币种，则登记实时行情模拟场景（拉盘）
        try {
            teachingScenarioService.register(symbol, fromDateLong, toDateLong, min, max, true);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Long minute=(Long)((toDateLong-fromDateLong)/60000);

        Double  tmp=min;
        int j=0;
        for (long i=fromDateLong;i<toDateLong;i+=60000){

            Double rand = 0D;
            if (minute==0||minute==1){
                rand=max-min;
            }else{
                rand = (max-min)/minute;
            }

            Double volume = DateUtil.getRandom(5D, 30D);
            BigDecimal close=BigDecimal.valueOf(tmp+rand);

            close=close.setScale(6, RoundingMode.HALF_UP);

            BigDecimal open=BigDecimal.valueOf(tmp);
            open = open.setScale(6, RoundingMode.HALF_UP);

            BigDecimal high=BigDecimal.valueOf(tmp+rand);
            high = high.setScale(6, RoundingMode.HALF_UP);

            BIBKline hq1=new BIBKline();
            hq1.setCreateDate(new Date());
            hq1.setTime(i);
            hq1.setClose(close);
            hq1.setOpen(open);

            hq1.setLow(new BigDecimal(tmp));

            hq1.setVolume(BigDecimal.valueOf(volume));

            hq1.setHigh(high);

            symbol=symbol.toLowerCase();
            hq1.setSymbol(symbol);

            hq1.setControl(1);//表示控制的行情 其他值表示直接采集自币安



            Calendar cal = Calendar.getInstance();
            cal.setTimeInMillis(i);
            Date date = cal.getTime();
            hq1.setTimeStr(DateUtil.dateToMinuteString(date));

            //保存5分钟K线
            if (GateIOTools.is5minKline(i)){
                hq1.setPeriod("5m");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            //保存15分钟K线
            if (GateIOTools.is15minKline(i)){
                hq1.setPeriod("15m");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
            //
            //保存30分钟K线
            if (GateIOTools.is30minKline(i)){
                hq1.setPeriod("30m");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }

            //保存1小时K线
            if (GateIOTools.is1hKline(i)){
                hq1.setPeriod("1h");
                try {
                    bibMarketService.saveKLine(hq1);
                }catch (Exception e){
                    e.printStackTrace();
                }
            }

            //保存1分钟K线
            hq1.setPeriod("1m");
            try {
                bibMarketService.saveKLine(hq1);
            }catch (Exception e){
                e.printStackTrace();
            }


            tmp=tmp+rand;
        }

        return MessageResult.success();


    }
}
