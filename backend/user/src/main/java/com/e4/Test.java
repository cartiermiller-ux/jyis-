package com.e4;

public class Test {
    public static void main(String[] args){
//        try {
//            String pwd = "123456";
//            String md5pwd = Md5.md5Digest(pwd);
//            System.out.println(md5pwd);
//        }catch (Exception e){
//            e.printStackTrace();
//        }

        Double priceOpen=2753.48;
                Double priceCurrent= 2736.08;

                Double volume= 100D;
                //"profit": -5.1,

                Double rateProfit= 1D;

        Double a=(priceOpen - priceCurrent);
        System.out.println(a);

        //  wss://quote.tradeswitcher.com/quote-b-ws-api?token=95406a110929d6bde0f821239940cfad-c-app


    }
}
