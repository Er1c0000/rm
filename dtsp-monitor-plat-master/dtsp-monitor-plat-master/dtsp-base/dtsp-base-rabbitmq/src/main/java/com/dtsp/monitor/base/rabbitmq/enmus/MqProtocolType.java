package com.dtsp.monitor.base.rabbitmq.enmus;

/**
* @Description: TODO    mq消息处理类型
* @Author: mlx99
* @Date: 2022/4/24 10:58
* @version v1.0
*/
public enum MqProtocolType {
    /**
    * 收到监听消息不做处理
    */
    NONE,
    /**
     * 回调处理
     */
    CALLBACK;
}
