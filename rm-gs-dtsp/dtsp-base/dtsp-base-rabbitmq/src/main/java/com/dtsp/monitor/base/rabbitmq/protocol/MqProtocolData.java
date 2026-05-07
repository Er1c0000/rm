package com.dtsp.monitor.base.rabbitmq.protocol;

import com.dtsp.monitor.base.rabbitmq.enmus.MqProtocolType;
import com.dtsp.monitor.base.rabbitmq.service.MqCallBackService;
import lombok.Data;

import java.io.Serializable;

/**
 * @version v1.0
 * @Description: TODO   mq消息类型
 * @Author: mlx99
 * @Date: 2022/4/24 10:52
 */
@Data
public class MqProtocolData<T, E extends MqCallBackService> implements Serializable {

    /**
    * 协议处理类型
    */
    private MqProtocolType protocolType;
    /**
     * 实现回调处理接口的BEAN
     */
    private E callBackService;
    /**
     * 回调报文
     */
    private T data;


    /**
     * 构建MQ消息
     * @param protocolType  消息类型
     * @param callBackService   回调消息实现类
     * @param data  消息报文
     * @return
     * @param <T>
     */
    public static <T, E extends MqCallBackService> MqProtocolData<T, E> build(MqProtocolType protocolType, E callBackService, T data) {
        MqProtocolData<T, E> build = new MqProtocolData<>();
        build.setProtocolType(protocolType);
        build.setCallBackService(callBackService);
        build.setData(data);
        return build;
    }

}
