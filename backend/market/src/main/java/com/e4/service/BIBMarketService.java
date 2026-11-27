package com.e4.service;


import com.e4.vo.BIBKline;
import com.e4.vo.Kline;
import com.e4.vo.TimeClass;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

@Slf4j
@Service
public class BIBMarketService {
    public void saveTrendChart(Kline kline) {
        mongoTemplate.insert(kline, "kline");
    }

    public void delTrendChart(String symbol){

        Criteria criteria = new Criteria();

        criteria.andOperator(Criteria.where("symbol").is(symbol));

        Query query = new Query(criteria);
        mongoTemplate.remove(query, Kline.class);

    }



    public List<BIBKline> findKlineByTimeRangeV2(String symbol,String period,long startTime ,long endTime) {
        symbol=symbol.replace("usdt","");

        Criteria criteria =null;

        criteria = Criteria.where("time").gte(startTime).andOperator(Criteria.where("time").lte(endTime));

        Sort sort = Sort.by(Sort.Direction.DESC,"time");
        Query query = new Query(criteria).with(sort).limit(500);

        symbol=symbol.toLowerCase();

        period=period.toLowerCase();


        return mongoTemplate.find(query, BIBKline.class, "kline_" + symbol + "_"+period);
    }



    public void saveStartEndTimeV2(TimeClass timeClass) {
        mongoTemplate.insert(timeClass, "start_end");
    }

    @Autowired
    private MongoTemplate mongoTemplate;


    public BIBKline findBIBineById(long time,String symbol) {
        Query query = new Query(Criteria.where("time").is(time));
        symbol=symbol.toLowerCase();
        List<BIBKline> list = mongoTemplate.find(query, BIBKline.class, "kline_"+symbol+"_1m");
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }
    public BIBKline findBIBineById(long time,String symbol,String period) {
        Date date=new Date(time);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm"); // 日期格式
        String formattedDate = sdf.format(date); // 将Date对象格式化为字符串

        Query query = new Query(Criteria.where("timeStr").is(formattedDate));
        //symbol=symbol.toLowerCase();
        List<BIBKline> list = mongoTemplate.find(query, BIBKline.class, "kline_"+symbol+"_"+period);
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    public BIBKline findBIBineById(long time) {
        Query query = new Query(Criteria.where("time").is(time));
        List<BIBKline> list = mongoTemplate.find(query, BIBKline.class, "kline_rusk_1m");
        if (list.size() > 0) {
            return list.get(0);
        }
        return null;


    }

    public void saveKLine(BIBKline kLine) {
        mongoTemplate.insert(kLine, "kline_" + kLine.getSymbol() + "_" + kLine.getPeriod());
    }

    public void updateKLine(BIBKline kLine) {
        Query query = new Query(Criteria.where("time").is(kLine.getTime()));
        Update update = new Update();

        update.set("open", kLine.getOpen());

        update.set("volume", kLine.getVolume());
        update.set("low", kLine.getLow());

        mongoTemplate.updateFirst(query, update, "kline_" + kLine.getSymbol() + "_" + kLine.getPeriod());
    }

    public List<BIBKline> findKlineByTimeRange(String symbol,String period,Integer control) {
        symbol=symbol.replace("usdt","");
        Date now = new Date();
        Criteria criteria =null;
        if (control==1){
            criteria=Criteria.where("control").is(1);
        }else{
            criteria = Criteria.where("time").gte(1).andOperator(Criteria.where("time").lte(now.getTime()));
        }

        Sort sort = Sort.by(Sort.Direction.DESC, "time");

        Query query = new Query(criteria).with(sort).limit(500);

        symbol=symbol.toLowerCase();

        period=period.toLowerCase();

        return mongoTemplate.find(query, BIBKline.class, "kline_" + symbol + "_"+period);
    }

}
