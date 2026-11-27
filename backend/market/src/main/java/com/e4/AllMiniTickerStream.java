package com.e4;


import com.e4.connector.client.WebSocketStreamClient;
import com.e4.connector.client.impl.WebSocketStreamClientImpl;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public final class AllMiniTickerStream {
    private AllMiniTickerStream() {
    }

    public static void main(String[] args) {
        WebSocketStreamClient client = new WebSocketStreamClientImpl();
        client.allMiniTickerStream(((event) -> {
            System.out.println(event);
            JSONArray array = JSONArray.parseArray(event);
            if (array!=null&&array.size()>0) {
                for (int i = 0; i < array.size(); i++) {
                    JSONObject object = array.getJSONObject(i);
                }
            }

        }));
    }
}