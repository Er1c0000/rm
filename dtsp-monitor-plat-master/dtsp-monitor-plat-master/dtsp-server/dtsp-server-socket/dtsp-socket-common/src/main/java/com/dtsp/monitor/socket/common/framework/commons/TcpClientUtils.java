package com.dtsp.monitor.socket.common.framework.commons;

import com.dtsp.monitor.socket.common.model.DeviceInfo;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:58
 * @Version 1.0
 */

public class TcpClientUtils {
    private static final Logger log = LoggerFactory.getLogger(TcpClientUtils.class);
    public static Map<String, Channel> clientMap = new ConcurrentHashMap<>();
    public static Map<String, DeviceInfo> clientDeviceMap = new ConcurrentHashMap<>();
    private static ChannelHandlerContext ctx;

    public static void setCtx(ChannelHandlerContext ctx1) {
        ctx = ctx1;
    }

    public static ChannelHandlerContext getCtx() {
        return ctx;
    }

    public static void setClientDevice(String phone, DeviceInfo deviceInfo) {
        clientDeviceMap.put(phone, deviceInfo);
    }

    public static DeviceInfo getClientDevice(String phone) {
        try {
            if (clientDeviceMap.containsKey(phone)) {
                return (DeviceInfo)clientDeviceMap.get(phone);
            }
        } catch (Exception var2) {
            Exception e = var2;
            e.printStackTrace();
        }

        return null;
    }

    public static void setClientChannel(String phone, Channel cx) {
        clientMap.put(phone, cx);
        log.info("clientMap:{}", clientMap);
    }

    public static Channel getClientChannel(String phone) {
        try {
            log.info("channelMap:{}", clientMap);
            if (clientMap.containsKey(phone)) {
                return (Channel)clientMap.get(phone);
            }
        } catch (Exception var2) {
            Exception e = var2;
            e.printStackTrace();
        }

        return null;
    }

    public static void removeClientChannel(String phone) {
        clientMap.remove(phone);
        clientDeviceMap.remove(phone);
    }

    public static void write(Channel channel, Object model) {
        if (channel != null && model != null) {
            log.info("send to client:{}", model);
            channel.writeAndFlush(model);
        }

    }
}
