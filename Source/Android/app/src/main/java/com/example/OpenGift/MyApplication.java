package com.example.OpenGift;

import android.app.Application;

import java.util.HashMap;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :全局
 * filename : MyApplication.java
 */
public class MyApplication extends Application {
    public HashMap<Integer, String> indexToGift;
    public HashMap<String, Integer> giftToIndex;
    public  String serverPath;
    @Override
    public void onCreate() {
        //初始化
        serverPath="81.69.7.50:8001";
        indexToGift = new HashMap<Integer, String>();
        indexToGift.put(0, "洗护");
        indexToGift.put(1, "美妆用品");
        indexToGift.put(2, "男装");
        indexToGift.put(3, "女装");
        indexToGift.put(4, "运动用品");
        indexToGift.put(5, "数码");
        indexToGift.put(6, "手机");
        indexToGift.put(7, "电器");
        indexToGift.put(8, "食品");
        indexToGift.put(9, "箱包");
        indexToGift.put(10, "鞋靴");
        indexToGift.put(11, "饰品");
        indexToGift.put(12, "车品");
        indexToGift.put(13, "保健");
        indexToGift.put(14, "鲜花");
        indexToGift.put(15, "盆栽");
        giftToIndex = new HashMap<String, Integer>();
        giftToIndex.put("洗护",0);
        giftToIndex.put("美妆用品",1);
        giftToIndex.put("男装",2);
        giftToIndex.put("女装",3);
        giftToIndex.put("运动用品",4);
        giftToIndex.put("数码",5);
        giftToIndex.put( "手机",6);
        giftToIndex.put( "电器",7);
        giftToIndex.put( "食品",8);
        giftToIndex.put( "箱包",9);
        giftToIndex.put( "鞋靴",10);
        giftToIndex.put("饰品",11);
        giftToIndex.put( "车品",12);
        giftToIndex.put("保健",13);
        giftToIndex.put("鲜花",14);
        giftToIndex.put("盆栽",15);
        super.onCreate();
    }
}
