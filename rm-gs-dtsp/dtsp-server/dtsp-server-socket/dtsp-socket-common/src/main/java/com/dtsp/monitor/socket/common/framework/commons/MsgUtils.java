package com.dtsp.monitor.socket.common.framework.commons;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:57
 * @Version 1.0
 */

public class MsgUtils {
    private static final Logger log = LoggerFactory.getLogger(MsgUtils.class);
    private static int retransTimes = 3;
    private static int retransTime = 10;
    private static Map<Integer, Map<String, SendMsg>> msgMap = new HashMap();

    public MsgUtils() {
    }

    public static void delMsg(String key, Session session) {
        Map<String, SendMsg> channelMap = (Map)msgMap.get(session.getId());
        channelMap.remove(key);
    }

    public static void addMsg(String key, AbstractMessage msg, Session session) {
        SendMsg sendMsg = new SendMsg();
        log.info("初始：{}", sendMsg.times);
        sendMsg.times = 1;
        sendMsg.data = msg;
        sendMsg.time = System.currentTimeMillis() + (long)(retransTime * 1000);
        (new StringBuilder()).append(session.getId()).append("_").append(key).toString();
        Map<String, SendMsg> channelMap = new HashMap();
        channelMap.put(key, sendMsg);
        msgMap.put(session.getId(), channelMap);
    }

    public static void addMsg(String key, SendMsg sendMsg, Map<String, SendMsg> channelMap) {
        ++sendMsg.times;
        sendMsg.time = System.currentTimeMillis() + (long)(retransTime * sendMsg.times * 1000);
        channelMap.put(key, sendMsg);
    }

    public static void checkMsg(ChannelHandlerContext ctx) {
        int channelId = ctx.channel().id().hashCode();
        ctx.executor().scheduleAtFixedRate(() -> {
            Map<String, SendMsg> channelMap = (Map)msgMap.get(channelId);
            if (channelMap != null && channelMap.size() > 0) {
                channelMap.forEach((k, v) -> {
                    if (System.currentTimeMillis() - v.time >= 0L) {
                        log.info("定时第" + v.times + "次发送");
                        if (v.times <= retransTimes) {
                            ctx.writeAndFlush(v.data);
                            addMsg(k, v, channelMap);
                        } else {
                            log.info("超过" + retransTimes + "次发送未收到回复，该条信息不再发送");
                            channelMap.remove(k);
                        }
                    }

                });
            }

        }, 3L, 3L, TimeUnit.SECONDS);
    }

    public static class SendMsg {
        public int times;
        public long time;
        public AbstractMessage data;

        public SendMsg() {
        }
    }
}