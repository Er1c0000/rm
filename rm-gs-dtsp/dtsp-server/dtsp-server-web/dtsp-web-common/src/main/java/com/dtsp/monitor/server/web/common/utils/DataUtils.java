package com.dtsp.monitor.server.web.common.utils;

import org.apache.commons.collections.CollectionUtils;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * @author 30432
 * @date 2022/10/19 11:41
 */
public class DataUtils {
    /**
     * 获取到第二天凌晨的秒数
     * @param delayMinute 延迟分钟数
     * */
    public static long nextDaySecond(int delayMinute) {
        Calendar instance = Calendar.getInstance();
        instance.add(Calendar.DATE, 1);
        instance.set(Calendar.HOUR_OF_DAY, 0);
        instance.set(Calendar.MINUTE, 0);
        instance.set(Calendar.SECOND, 0);
        long data = TimeUnit.MILLISECONDS.toSeconds(instance.getTime().getTime() - System.currentTimeMillis())
                + TimeUnit.MINUTES.toSeconds(delayMinute);
        return data;
    }

    /**
     * 列表转字典
     * @param datalist
     * @param keyFunc 获取key操作
     * */
    public static <T, R> Map<R, T> toMap(List<T> datalist, Function<T, R> keyFunc){

        return toMap(datalist, keyFunc, null);
    }

    /**
     * 列表转字典
     * @param datalist
     * @param keyFunc 获取key操作
     * */
    public static <T, R> Map<R, T> toMap(List<T> datalist, Function<T, R> keyFunc, Function<T, T> operate){
        Map<R,T>  dataMap  = new HashMap<>();
        if (datalist == null || keyFunc == null) {
            return dataMap;
        }
        for (T data : datalist) {
            if (operate == null) {
                dataMap.put(keyFunc.apply(data), data);
            } else {
                dataMap.put(keyFunc.apply(data), operate.apply(data));
            }

        }
        return dataMap;
    }

    public static <T,R> Map<R, List<T>> sort(List<T> datalist, Function<T, R> keyFunc){
        Map<R,List<T>> dataMap = new HashMap<>();

        if (CollectionUtils.isEmpty(datalist) || keyFunc == null) {
            return dataMap;
        }
        for (T data : datalist) {

            R key = keyFunc.apply(data);
            List<T> sortList = dataMap.get(key);
            if (sortList == null) {
                sortList = new ArrayList<>();
                dataMap.put(key, sortList);
            }
            sortList.add(data);
        }
        return dataMap;
    }


    public static boolean isEven(int data){
        return data % 2 == 0;
    }


}
