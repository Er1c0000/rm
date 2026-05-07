package com.dtsp.monitor.socket.core.reply;

import io.netty.channel.Channel;

import java.util.HashMap;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/4 上午11:51
 * @Version 1.0
 */

public class Msg0x8301 {
    public static Map<String, Channel> msg_0x8301 = new HashMap();

    public Msg0x8301() {
    }

    public static void setMsg(String phone, Channel channel) {
        msg_0x8301.put(phone, channel);
    }

    public static Channel getMsg(String phone) {
        return (Channel)msg_0x8301.get(phone);
    }

    public static void delMsg(String phone) {
        msg_0x8301.remove(phone);
    }
}

