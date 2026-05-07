package com.dtsp.monitor.socket.core.reply;

import io.netty.channel.Channel;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/4 上午11:52
 * @Version 1.0
 */

public class Msg0x8503 {
    public static Map<String, Channel> msg_0x8503 = new HashMap();

    public Msg0x8503() {
    }

    public static void setMsg(String phone, Channel channel) {
        msg_0x8503.put(phone, channel);
    }

    public static Channel getMsg(String phone) {
        return (Channel)msg_0x8503.get(phone);
    }

    public static void delMsg(String phone) {
        msg_0x8503.remove(phone);
    }
}

