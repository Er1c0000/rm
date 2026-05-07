package com.dtsp.monitor.base.rabbitmq.service;

/**
 * @version v1.0
 * @Description: TODO   消息队列回调处理
 * @Author: mlx99
 * @Date: 2022/4/24 14:29
 */

public interface MqCallBackService<T> {

    boolean callBackHandler(T t);

}
