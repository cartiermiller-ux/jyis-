package com.e4;

import com.e4.connector.client.SpotClient;
import com.e4.connector.client.impl.SpotClientImpl;
import org.apache.commons.lang3.StringUtils;

import java.util.LinkedHashMap;
import java.util.Map;

public class Test2 {
    public static void main(String[] args) {
        String period = "1w";
        String coin="BTCUSDT";

        Map<String, Object> parameters = new LinkedHashMap<>();

        SpotClient client = new SpotClientImpl(PrivateConfig.API_KEY, PrivateConfig.SECRET_KEY);
        coin = coin.toUpperCase();
        parameters.put("symbol", coin);
        parameters.put("interval", period);
        String limit="7";
        parameters.put("limit", Integer.valueOf(limit));


        String result = client.createMarket().klines(parameters);
        result = StringUtils.replace(result, "\\", "");//去掉反斜杠
        System.out.println(result);
    }
}
