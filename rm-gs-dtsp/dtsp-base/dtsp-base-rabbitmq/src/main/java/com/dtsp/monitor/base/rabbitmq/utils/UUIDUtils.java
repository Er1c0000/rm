package com.dtsp.monitor.base.rabbitmq.utils;


import java.util.UUID;

/**
 * UUID工具类
 *
 * @author GuoXiang
 */
public class UUIDUtils {



    public static String random36() {
        return UUID.randomUUID().toString();
    }


    public static String random36(boolean uppercase) {
        return uppercase ? random36().toUpperCase() : random36();
    }


    public static String random32() {
        return random36().replace("-", "");
    }


    public static String random32(boolean uppercase) {
        return uppercase ? random32().toUpperCase() : random32();
    }

}
