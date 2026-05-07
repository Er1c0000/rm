package com.dtsp.monitor.socket.common.framework.codec;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:56
 * @Version 1.0
 */

public enum MultiPacketManager {
    Instance;

    private static final Logger log = LoggerFactory.getLogger(MultiPacketManager.class.getSimpleName());
    private static final ConcurrentHashMap<String, MultiPacket> multiPacketsMap = new ConcurrentHashMap();
    private MultiPacketListener multiPacketListener;

    private MultiPacketManager() {
    }

    public static MultiPacketManager getInstance() {
        return Instance;
    }

    protected byte[][] addAndGet(AbstractHeader header, byte[] packetData) {
        String clientId = header.getClientId();
        int messageId = header.getMessageId();
        int packageTotal = header.getPackageTotal();
        int packetNo = header.getPackageNo();
        String key = (new StringBuilder(21)).append(clientId).append("/").append(messageId).append("/").append(packageTotal).toString();
        MultiPacket multiPacket = (MultiPacket)multiPacketsMap.get(key);
        if (multiPacket == null) {
            multiPacketsMap.put(key, multiPacket = new MultiPacket(messageId, clientId, packageTotal));
        }

        if (packetNo == 1) {
            multiPacket.setSerialNo(header.getSerialNo());
        }

        byte[][] packages = multiPacket.addAndGet(packetNo, packetData);
        if (packages == null) {
            return (byte[][])null;
        } else {
            multiPacketsMap.remove(key);
            return packages;
        }
    }

    private void startListener() {
        (new Thread(() -> {
            while(true) {
                Iterator var1 = multiPacketsMap.entrySet().iterator();

                while(var1.hasNext()) {
                    Map.Entry<String, MultiPacket> entry = (Map.Entry)var1.next();
                    MultiPacket packet = (MultiPacket)entry.getValue();
                    if (packet.getWaitTime() >= this.multiPacketListener.timeout) {
                        boolean keepWaiting = this.multiPacketListener.receiveTimeout(packet);
                        if (!keepWaiting) {
                            log.warn(">>>>>>>>>>分包接收超时{}", packet);
                            multiPacketsMap.remove(entry.getKey());
                        }
                    }
                }

                try {
                    Thread.sleep((long)(this.multiPacketListener.timeout * 1000 / 4));
                } catch (InterruptedException var5) {
                    InterruptedException e = var5;
                    log.error("分包管理器", e);
                }
            }
        }, "MultiPacketListener")).start();
    }

    public synchronized void addListener(MultiPacketListener multiPacketListener) {
        if (this.multiPacketListener == null) {
            this.multiPacketListener = multiPacketListener;
            this.startListener();
        }

    }
}
